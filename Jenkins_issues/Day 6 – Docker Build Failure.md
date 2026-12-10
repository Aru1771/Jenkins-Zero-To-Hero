Production scenario

* Your Jenkins pipeline executes the Docker build stage, but the pipeline fails.

Console output:

    [Pipeline] stage
    [Pipeline] { (Docker Build)
    
    + docker build -t payment-service:v1 .
    
    Got permission denied while trying to connect
    to the Docker daemon socket at
    unix:///var/run/docker.sock
    
    ERROR: script returned exit code 1
    
    Finished: FAILURE

<img width="570" height="437" alt="image" src="https://github.com/user-attachments/assets/53ef6f0a-6d30-483f-b190-773b5ec48fb7" />

<img width="1118" height="882" alt="image" src="https://github.com/user-attachments/assets/4b94f055-9578-4655-b123-f6798f99129c" />

<img width="992" height="562" alt="image" src="https://github.com/user-attachments/assets/30e5356f-2e98-4efd-b05f-44b4923ae1eb" />

<img width="995" height="783" alt="image" src="https://github.com/user-attachments/assets/31f9fd30-ea09-4eaf-b80d-613b356ca2fc" />

If successful, retry the pipeline.

Production security warning

Membership in the Docker group effectively grants root-level control over the host. Don't grant it casually. In production, consider isolated Docker build agents or rootless/containerized build solutions.
