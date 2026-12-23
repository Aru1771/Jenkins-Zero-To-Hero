1. Production scenario

* You are working as an AWS DevOps Engineer.

Your Jenkins pipeline successfully completes:

    1. Git checkout.
    2. Maven build.
    3. Docker image build.
    4. Docker image push to Docker Hub.

But the deployment to AWS EKS fails.

Jenkins console output

    [Pipeline] stage
    [Pipeline] { (Deploy to EKS)
    
    + kubectl apply -f deployment.yaml
    
    error: You must be logged in to the server
    (Unauthorized)
    
    ERROR: script returned exit code 1
    
    Finished: FAILURE

2. Possible root causes

Some common reasons:

    1. AWS credentials are missing or incorrect in Jenkins.
    2. The IAM user or role lacks required EKS access.
    3. Jenkins is using an outdated kubeconfig.
    4. EKS access entries or Kubernetes RBAC permissions are missing.
    5. The configured AWS region or cluster name is incorrect.

<img width="988" height="798" alt="image" src="https://github.com/user-attachments/assets/78608b8b-71d5-4a18-840e-08686571fd57" />

<img width="1005" height="288" alt="image" src="https://github.com/user-attachments/assets/092c45b9-8d20-45c8-aee4-08c128aeef86" />

