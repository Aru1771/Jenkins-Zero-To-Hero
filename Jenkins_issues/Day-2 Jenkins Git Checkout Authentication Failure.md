1. Production situation

You are working as a DevOps Engineer.

* Your development team pushes new code to the GitHub repository. Jenkins automatically triggers the pipeline through a webhook.

* But the pipeline fails during the Checkout stage.

Jenkins Console Output:

    Started by GitHub push
    
    [Pipeline] stage
    [Pipeline] { (Checkout)
    
    Fetching changes from Git repository
    
    ERROR: Authentication failed
    
    fatal: Authentication failed for
    'https://github.com/company/payment-service.git'
    
    Finished: FAILURE

* Understand the possible root causes

Some common reasons:

    1. GitHub Personal Access Token (PAT) has expired.
    2. Incorrect username or token.
    3. Jenkins Credentials contain an outdated token.
    4. Token doesn't have the required repository permissions.
    5. Repository access has been revoked.

# How to troubleshoot

Follow this investigation sequence.

Step 1 – Verify repository access

* Check whether the repository exists and whether the configured GitHub account has access.

Step 2 – Check Jenkins Credentials

Navigate to:

    Jenkins → Manage Jenkins → Credentials

Verify:

    - Credential ID.
    - Username.
    - Secret/token.
    - Credential type.

Step 3 – Verify GitHub token

Check whether the token is:

    - Expired.
    - Revoked.
    - Missing required repository permissions.

Step 4 – Test checkout

* After correcting the credential, trigger the pipeline again and verify that checkout succeeds.

# Permanent production fix

* Avoid hardcoding GitHub tokens inside Jenkinsfiles.

Use Jenkins Credentials.

Example:

    pipeline {
        agent any
    
        stages {
            stage('Checkout') {
                steps {
                    git branch: 'main',
                        credentialsId: 'github-token',
                        url: 'https://github.com/company/payment-service.git'
                }
            }
        }
    }


* Here, github-token is the ID of the Jenkins credential containing the GitHub username and PAT.

* For production, use an appropriately scoped token or GitHub App credentials, rotate credentials regularly, and monitor expiration.
