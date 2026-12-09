Jenkins Pipeline Build Failure

* Your development team reports that the Jenkins pipeline was working yesterday, but today the pipeline is failing during the Build stage.

      pipeline {
          agent any
      
          stages {
              stage('Checkout') {
                  steps {
                      git branch: 'main',
                          url: 'https://github.com/company/payment-service.git'
                  }
              }
      
              stage('Build') {
                  steps {
                      sh 'mvn clean package'
                  }
              }
      
              stage('Deploy') {
                  steps {
                      echo 'Deploying application'
                  }
              }
          }
      }

  Jenkins console output

      Started by user admin
      
      [Pipeline] stage
      [Pipeline] { (Checkout)
      
      Checking out from Git
      Cloning repository...
      Successfully checked out main
      
      [Pipeline] stage
      [Pipeline] { (Build)
      
      + mvn clean package
      
      mvn: command not found
      
      ERROR: script returned exit code 127
      
      Finished: FAILURE

<img width="902" height="336" alt="image" src="https://github.com/user-attachments/assets/b9a054d7-b2e0-4cd7-a39f-be5971e55a72" />

How a DevOps Engineer investigates

The error:

    mvn: command not found
    ERROR: script returned exit code 127
    

* This means the Jenkins execution environment cannot find the mvn executable.

* Possible reasons include Maven not being installed, Maven's bin directory missing from PATH, or the pipeline running on a different agent.

<img width="830" height="687" alt="image" src="https://github.com/user-attachments/assets/3d72298a-9cb9-40b3-8272-ab23215b2d93" />

<img width="847" height="630" alt="image" src="https://github.com/user-attachments/assets/48b4a7e6-0c69-46a6-afff-98240f9dd9da" />

