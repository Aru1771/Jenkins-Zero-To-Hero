Day 11 – Passing Parameters to Reusable Jenkins Shared Library Steps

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


