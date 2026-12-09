Day 3 – Jenkins Agent Offline

* Difficulty: Intermediate

* Production scenario
* Your development team triggers a Jenkins pipeline.
* But the pipeline remains stuck in the queue.

Jenkins displays:

    Waiting for next available executor
    
    There are no nodes with the label 'linux-agent'
    
    Build is waiting for an available executor.


Your troubleshooting questions:
1. What could be the root cause?
2. How will you troubleshoot this issue?
3. How will you permanently fix it?
Hint: Think about Jenkins agents, node configuration, labels, executors, and agent connectivity.

Let's investigate this like a real production incident!

Your investigation sequence is good.

I would follow this order:

    1. Check whether the pipeline's requested label matches the agent label.
    2. Check whether the agent is online or offline.
    3. Check whether the agent has available executors.
    4. Check whether the agent is temporarily disconnected.
    5. Check the agent connection logs.

If Jenkins uses SSH to connect to a Linux agent, investigate:

    - Is the SSH private key configured correctly in Jenkins?
    - Is the corresponding public key present in the agent's authorized_keys?
    - Is the SSH username correct?
    - Is port 22 accessible?
    - Is the SSH service running on the agent?

