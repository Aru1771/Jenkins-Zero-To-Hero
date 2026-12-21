Day 11 – Passing Parameters to Reusable Jenkins Shared Library Steps
--------------------------------------------------------------------

* Today's goal: Create flexible Shared Library functions that can build different microservices using the same reusable code.

1. Why do we need parameters?
   Without parameters, you might create separate Shared Library files for each service.Instead, we can create one reusable function and pass the service name as a parameter.

2. Passing a single parameter using call()
   

         def call(String appName) {
      
          echo "Starting build for ${appName}"
      
          sh 'mvn clean package'
      
          echo "Build completed for ${appName}"
      }

- call() is the entry point.
- String specifies the parameter data type.
- appName receives the value from the Jenkinsfile.

Now call it from your Jenkinsfile:

    @Library('my-shared-library') _
    
    pipeline {
        agent any
    
        stages {
            stage('Build User Service') {
                steps {
                    buildApplication('user-service')
                }
            }
    
            stage('Build Order Service') {
                steps {
                    buildApplication('order-service')
                }
            }
        }
    }

<img width="975" height="470" alt="image" src="https://github.com/user-attachments/assets/d6cc71df-59c7-49a3-a7fa-91ffbf539198" />

3. Passing multiple parameters

* Now suppose you want to pass both the application name and its version.

<img width="982" height="822" alt="image" src="https://github.com/user-attachments/assets/e0c90432-78ce-4b0a-9c6e-39e348b21a38" />

4. Passing Jenkins parameters into Shared Library

* In real CI/CD pipelines, values often come from Jenkins build parameters.


        pipeline {
            agent any
        
            parameters {
                string(name: 'APP_NAME', defaultValue: 'user-service')
                string(name: 'APP_VERSION', defaultValue: '1.0')
            }
        
            stages {
                stage('Build') {
                    steps {
                        buildApplication(
                            params.APP_NAME,
                            params.APP_VERSION
                        )
                    }
                }
            }
        }
        
* The Shared Library receives the values selected or entered when the Jenkins job runs.

* Important: This example assumes the Shared Library is loaded using @Library('my-shared-library') _ at the top of the Jenkinsfile.        


Day 12 – Using Map config in Jenkins Shared Libraries:
------------------------------------------------------

* Today we'll learn how to pass multiple configuration values to a single reusable Shared Library step using a Groovy Map.

* A Map stores information as key-value pairs.

<img width="1007" height="733" alt="image" src="https://github.com/user-attachments/assets/f5fec7a0-e526-41a1-bc26-8b4993160281" />

<img width="976" height="745" alt="image" src="https://github.com/user-attachments/assets/820ef083-241a-42b6-80c2-a101555cc91c" />

<img width="975" height="871" alt="image" src="https://github.com/user-attachments/assets/fd9e868a-03c9-4802-b316-15548cafd138" />

4. Calling the Shared Library from Jenkinsfile

         @Library('my-shared-library') _
         
         pipeline {
             agent any
         
             stages {
                 stage('Build') {
                     steps {
                         buildApplication(
                             appName: 'payment-service',
                             version: '2.0',
                             environment: 'Prod'
                         )
                     }
                 }
             }
         }


Important concept:

Groovy supports a convenient named-argument syntax for methods that accept a Map as their first parameter.

This:

      buildApplication(
          appName: 'payment-service',
          version: '2.0',
          environment: 'Prod'
      )

is effectively passing a Map to call(Map config).

The values are received inside config.

5. Accessing Map values inside vars/

* Let's understand this code carefully.

      def call(Map config) {
      
          def appName = config.appName
          def version = config.version
          def environment = config.environment
      
          echo "Building ${appName}"
          echo "Version: ${version}"
          echo "Target environment: ${environment}"
      
          sh 'mvn clean package'
      }

<img width="965" height="766" alt="image" src="https://github.com/user-attachments/assets/a80322f7-a3b1-4a57-9ac5-3028414be1dc" />


Day 13 – Default Values and Input Validation in Jenkins Shared Libraries
------------------------------------------------------------------------

Today's goal: Create a reusable Jenkins build step that checks configuration values before executing a Maven build.

<img width="972" height="666" alt="image" src="https://github.com/user-attachments/assets/f9eb474b-3548-4a5b-baa2-fe0950411fe0" />

2. Using default values with the Elvis operator

* Remember Day 8? We learned the Elvis operator (?:).

Example:

      ]def appName = null
      
      def name = appName ?: 'default-service'
      
      println(name)
      
      
      Output:
      default-service


* Now let's use it inside a Shared Library.

Now let's use it inside a Shared Library.

File: vars/buildApplication.groovy

      def call(Map config) {
      
          def appName = config.appName ?: 'default-service'
          def version = config.version ?: '1.0'
          def environment = config.environment ?: 'Dev'
      
          echo "Application: ${appName}"
          echo "Version: ${version}"
          echo "Environment: ${environment}"
      
          sh 'mvn clean package'
      }


Now if the Jenkinsfile doesn't pass environment, the Shared Library uses Dev.

Example:

      buildApplication(
          appName: 'payment-service',
          version: '2.0'
      )

Important: Elvis treats null, empty strings and other false-like values as missing. That's useful for many defaults, but sometimes we need stricter validation.

3. What is input validation?

* Input validation means checking whether the values received from Jenkins are correct before executing the build or deployment.

For example, suppose a user enters:

      buildApplication(
          appName: '',
          version: '2.0',
          environment: 'Prod'
      )

An empty application name is not acceptable.

We should validate it before running Maven.
Using if conditions


      def call(Map config) {
      
          def appName = config.appName
          def version = config.version
      
          if (!appName) {
              error("Application name is required")
          }
      
          if (!version) {
              error("Application version is required")
          }
      
          echo "Building ${appName}:${version}"
      
          sh 'mvn clean package'
      }

<img width="976" height="545" alt="image" src="https://github.com/user-attachments/assets/6fe828dc-8fed-42cb-9527-450c0c5a5141" />

<img width="970" height="747" alt="image" src="https://github.com/user-attachments/assets/c6cc69cc-fc44-4fd0-93ed-b507bc016500" />

5. Combine default values and validation

* Now let's create a more realistic Shared Library step.
File: vars/buildApplication.groovy

      def call(Map config) {
      
          // Default values
          def appName = config.appName
          def version = config.version ?: '1.0'
          def environment = config.environment ?: 'Dev'
      
          // Input validation
          if (!appName) {
              error("Application name is required")
          }
      
          if (!['Dev', 'QA', 'Prod'].contains(environment)) {
              error("Invalid deployment environment: ${environment}")
          }
      
          // Build execution
          echo "Application: ${appName}"
          echo "Version: ${version}"
          echo "Environment: ${environment}"
      
          sh 'mvn clean package'
      
          echo "Build completed successfully"
      }

<img width="882" height="332" alt="image" src="https://github.com/user-attachments/assets/8a54d464-f920-45ae-91dd-32c7cb671f99" />
