Debugging Flaky CI/CD Pipelines:
--------------------------------

* Core concept: If your CI pipeline passes locally but fails intermittently in Jenkins or another CI system, don't simply rerun the pipeline. Find the condition that causes the failure.

* This is called a Flaky Pipeline or Intermittent Pipeline Failure.

* Let's understand the three causes from your screenshot and how to troubleshoot them in production.

<img width="977" height="622" alt="image" src="https://github.com/user-attachments/assets/fe388b7b-6ab8-432a-8551-eab5ae57de91" />

<img width="977" height="751" alt="image" src="https://github.com/user-attachments/assets/da1e8973-d1f4-4ed4-82da-e2b08a7419b6" />

<img width="840" height="411" alt="image" src="https://github.com/user-attachments/assets/f209e142-dd05-4ce4-aa61-27e5842f41c9" />

<img width="982" height="570" alt="image" src="https://github.com/user-attachments/assets/134f66aa-05a5-4aab-81d6-1437652362ca" />

<img width="1002" height="657" alt="image" src="https://github.com/user-attachments/assets/9b82c66f-cde0-4ccc-8675-a45e417f2da0" />

<img width="982" height="805" alt="image" src="https://github.com/user-attachments/assets/274d94bb-d554-47b9-9df5-f05ee0485782" />

<img width="977" height="475" alt="image" src="https://github.com/user-attachments/assets/0ab8dc5f-96ef-4bf0-9524-ac88219d6107" />

<img width="1000" height="665" alt="image" src="https://github.com/user-attachments/assets/2251dbf0-fc94-4cfa-b44b-1f8e68a25db3" />

<img width="1041" height="786" alt="image" src="https://github.com/user-attachments/assets/74225e9b-7d48-4e55-bb80-56bebddd578e" />

<img width="973" height="566" alt="image" src="https://github.com/user-attachments/assets/b6b4b0ed-be7a-45ac-923b-3edc01d2d8aa" />


    pipeline {
        agent any
    
        stages {
            stage('Build') {
                steps {
                    sh 'docker build -t myapp:v1 .'
                }
            }
    
            stage('Push') {
                steps {
                    sh 'docker push myapp:v1'
                }
            }
    
            stage('Deploy') {
                steps {
                    sh 'kubectl set image deployment/myapp app=myapp:v1'
                }
            }
        }
    }


<img width="691" height="496" alt="image" src="https://github.com/user-attachments/assets/67ad12a4-6692-4dcf-a052-c4cdf5c6870e" />

<img width="862" height="715" alt="image" src="https://github.com/user-attachments/assets/b5fc9089-4f69-4e33-a32a-ae2e46cffed1" />

<img width="955" height="632" alt="image" src="https://github.com/user-attachments/assets/2e42466e-17d0-4996-a4db-bbd55b381058" />



