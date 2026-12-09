Jenkins Pipeline Permission and Access Denied Errors

Production error:

    [Pipeline] stage
    [Pipeline] { (Deploy)
    
    + ./deploy.sh
    
    bash: ./deploy.sh: Permission denied
    
    ERROR: script returned exit code 126
    
    Finished: FAILURE

You'll investigate:

    - Linux file permissions.
    - Jenkins user permissions.
    - chmod and chown.
    - Workspace ownership.
    - SSH and deployment permissions.
We'll continue with the same 10-minute troubleshooting format.


The script exists, but execution is denied.

<img width="1000" height="532" alt="image" src="https://github.com/user-attachments/assets/7ba1ba58-ac12-4e8b-a000-8dd156853f5c" />

<img width="983" height="558" alt="image" src="https://github.com/user-attachments/assets/c013f607-a55e-4cfe-afb8-da248d5dc407" />

<img width="982" height="577" alt="image" src="https://github.com/user-attachments/assets/ab0f9446-bd80-417f-ad52-dd1879d58ff7" />

<img width="968" height="742" alt="image" src="https://github.com/user-attachments/assets/db1efbfa-a089-455b-a631-ef03f6b1216f" />

<img width="987" height="717" alt="image" src="https://github.com/user-attachments/assets/5fda425b-5530-4b8f-84f8-cb4400d86897" />


