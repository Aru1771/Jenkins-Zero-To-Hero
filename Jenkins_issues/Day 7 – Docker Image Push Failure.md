Production scenario

* Your Jenkins pipeline successfully builds a Docker image.
* But when pushing it to Docker Hub, the pipeline fails.

      Console output:
      [Pipeline] stage
      [Pipeline] { (Docker Push)
      
      + docker push myuser/payment-service:v1
      
      denied: requested access to the resource is denied
      
      ERROR: script returned exit code 1
      
      Finished: FAILURE


<img width="995" height="680" alt="image" src="https://github.com/user-attachments/assets/f4026e8b-ba34-473d-b8ef-9c665f75c498" />

<img width="743" height="268" alt="image" src="https://github.com/user-attachments/assets/4c5ec7ef-c596-43d4-8751-e07f69a5c106" />

<img width="988" height="640" alt="image" src="https://github.com/user-attachments/assets/f08a8282-402a-415f-8527-49f9f1ec5d70" />

<img width="1051" height="426" alt="image" src="https://github.com/user-attachments/assets/355e3401-d679-4c8d-9e9e-cc86990c0ce1" />
