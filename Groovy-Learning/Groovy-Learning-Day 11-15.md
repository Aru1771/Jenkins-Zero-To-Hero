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


Day 14 – Conditions and Loops Inside Jenkins Shared Library Steps:
------------------------------------------------------------------

Today's goal: Create reusable Shared Library steps that build multiple microservices, apply environment conditions, and handle different deployment scenarios.

1. Why do we need conditions and loops in Shared Libraries?

* Imagine you have four microservices:

      - user-service
      - order-service
      - payment-service
      - inventory-service
* You want to build all four services using one reusable Shared Library function.

* Instead of writing four separate build stages, we can use a List and a loop.
* We can also use conditions to decide whether an application should be deployed to Dev, QA, or Prod.

2. Using if/else inside a Shared Library

Let's create a deployment step.

File: vars/deployApplication.groovy

      def call(Map config) {
      
          def appName = config.appName
          def environment = config.environment
      
          if (environment == 'Dev') {
      
              echo "Deploying ${appName} to Dev"
      
          } else if (environment == 'QA') {
      
              echo "Deploying ${appName} to QA"
      
          } else if (environment == 'Prod') {
      
              echo "Deploying ${appName} to Production"
      
          } else {
      
              error("Invalid deployment environment")
          }
      }


* Here, the Shared Library decides what to do based on the environment received from the Jenkinsfile.

Jenkinsfile:

      @Library('my-shared-library') _
      
      pipeline {
          agent any
      
          stages {
              stage('Deploy') {
                  steps {
                      deployApplication(
                          appName: 'payment-service',
                          environment: 'Prod'
                      )
                  }
              }
          }
      }


Expected output:

      Deploying payment-service to Production

3. Using each inside a Shared Library

* Now let's build multiple microservices.
File: vars/buildMultipleApplications.groovy

      def call(Map config) {
      
          def services = config.services
      
          services.each { service ->
      
              echo "Building ${service}"
      
              sh 'mvn clean package'
      
              echo "Build completed for ${service}"
          }
      }

Jenkinsfile:

      @Library('my-shared-library') _
      
      pipeline {
          agent any
      
          stages {
              stage('Build Microservices') {
                  steps {
                      buildMultipleApplications(
                          services: [
                              'user-service',
                              'order-service',
                              'payment-service'
                          ]
                      )
                  }
              }
          }
      }


Important real-world note: This example demonstrates looping over service names. In a real multi-repository setup, you would also need to select the correct repository or working directory for each service. Running the same Maven command repeatedly in one directory does not automatically build separate microservices.

4. Using for loop with conditions

* Suppose you want to build only services that are enabled.

File: vars/buildEnabledServices.groovy

      def call(Map config) {
      
          def services = config.services
      
          for (service in services) {
      
              if (service.enabled) {
      
                  echo "Building ${service.name}"
      
              } else {
      
                  echo "Skipping ${service.name}"
              }
          }
      }


Jenkinsfile:

      buildEnabledServices(
          services: [
              [name: 'user-service', enabled: true],
              [name: 'order-service', enabled: false],
              [name: 'payment-service', enabled: true]
          ]
      )


Expected output:

      Building user-service
      Skipping order-service
      Building payment-service

* Here, we are using a List of Maps.
* Each Map contains the service name and its enabled status.
* This is a useful pattern when managing multiple applications in an enterprise CI/CD pipeline.


5. Using switch inside Shared Library

* Sometimes we want to execute different deployment commands based on the environment.

File: vars/deployApplication.groovy

      def call(Map config) {
      
          def environment = config.environment
      
          switch (environment) {
      
              case 'Dev':
                  echo "Running Dev deployment"
                  break
      
              case 'QA':
                  echo "Running QA deployment"
                  break
      
              case 'Prod':
                  echo "Running Production deployment"
                  break
      
              default:
                  error("Unsupported environment: ${environment}")
          }
      }

This is useful when deployment logic differs across environments.

For example:

      - Dev → deploy to development namespace.
      - QA → deploy to testing namespace.
      - Prod → deploy to production namespace.

6. Real-world combined CI/CD example

* Let's combine a Map, List, each, and if.

File: vars/buildMultipleApplications.groovy

      def call(Map config) {
      
          def services = config.services
          def environment = config.environment
      
          if (!services) {
              error("Service list is required")
          }
      
          if (environment != 'Dev' && environment != 'QA' && environment != 'Prod') {
              error("Invalid environment")
          }
      
          services.each { service ->
      
              echo "Starting build for ${service}"
      
              sh 'mvn clean package'
      
              if (environment == 'Prod') {
      
                  echo "Production build completed for ${service}"
      
              } else {
      
                  echo "Non-production build completed for ${service}"
              }
          }
      }

Jenkinsfile:

      @Library('my-shared-library') _
      
      pipeline {
          agent any
      
          stages {
              stage('Build Services') {
                  steps {
                      buildMultipleApplications(
                          services: [
                              'user-service',
                              'payment-service'
                          ],
                          environment: 'Prod'
                      )
                  }
              }
          }
      }


This demonstrates how a reusable Shared Library step can contain configuration validation, loops, conditions, and pipeline commands.


Day 15 – Error Handling with error, try/catch in Jenkins Shared Libraries:
--------------------------------------------------------------------------

* Today we'll learn how to handle failures inside Jenkins Shared Library steps and control what happens when a build, test, or deployment fails.

* Today's goal: Create reusable Shared Library functions that detect errors, display meaningful messages, and handle pipeline failures correctly.

<img width="840" height="612" alt="image" src="https://github.com/user-attachments/assets/327a22e8-1483-43e4-a702-366dc185827a" />

<img width="988" height="792" alt="image" src="https://github.com/user-attachments/assets/d66e9a3b-f202-400c-8043-08094ba5f377" />

<img width="986" height="317" alt="image" src="https://github.com/user-attachments/assets/1dd7c259-1e37-4312-a603-05d46e7f2159" />

Jenkins marks the build as failed, and normal execution stops.

Remember: error() is a Jenkins pipeline step, not a standard Groovy method.

<img width="1015" height="825" alt="image" src="https://github.com/user-attachments/assets/6ceb9dde-a532-445d-81e9-70dfeac3e6eb" />

<img width="1000" height="866" alt="image" src="https://github.com/user-attachments/assets/765aa126-e560-4ea9-903e-18512c391e2b" />

<img width="1015" height="842" alt="image" src="https://github.com/user-attachments/assets/6f36b490-65c6-497e-a1dc-a2039bcea446" />

<img width="1056" height="781" alt="image" src="https://github.com/user-attachments/assets/0618a394-5203-46e8-8a6a-a72860cb3e2e" />

* Important: This can allow the pipeline to appear successful even though tests failed. Only suppress a failure intentionally, with an explicit decision about how the build result should be recorded.

* For Jenkins pipelines, catchError is another useful Jenkins step when you need to catch a failure while explicitly controlling the stage and build results. We'll focus on error() and try/catch today.

6. Real-world example – Multi-microservice build error handling

* Let's apply this to the multi-service Shared Library work from Day 14.

File: vars/multideployapp.groovy

      def call(Map config) {
      
          def services = config.services
      
          if (!services) {
              error("No services provided")
          }
      
          services.each { service ->
      
              def serviceName = service.name
      
              try {
      
                  echo "Starting build for ${serviceName}"
      
                  sh 'mvn clean package'
      
                  echo "Build completed for ${serviceName}"
      
              } catch (Exception e) {
      
                  echo "Build failed for ${serviceName}"
                  echo "Reason: ${e.message}"
      
                  throw e
              }
          }
      }


What happens if the first microservice build fails?

      1. Jenkins enters the catch block.
      2. It prints the service name and failure reason.
      3. throw e propagates the exception.
      4. The current pipeline execution fails instead of silently continuing to the next service.
      This is useful when all microservices must build successfully before deployment.

Note: This example uses the same workspace and Maven command for each service. A production multi-repository pipeline should also select the correct service directory or repository.
