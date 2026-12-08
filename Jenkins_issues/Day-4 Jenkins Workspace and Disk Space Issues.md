<img width="990" height="695" alt="image" src="https://github.com/user-attachments/assets/8e2a8295-1ca9-43dd-8dba-1cee9fc9fca2" />

1. Check large files in workspace – Correct

* Yes. First identify which directories are consuming disk space.

Useful commands:

    du -sh /var/lib/jenkins/workspace/*


To find the largest files:

    find /var/lib/jenkins/workspace \
    -type f -size +500M -exec ls -lh {} \;


2. Check disk and inode utilization – Correct
        
        df -h
        df -i

Understand the difference:
Command	What it checks

    df -h	Disk space utilization
    df -i	Inode utilization

<img width="981" height="521" alt="image" src="https://github.com/user-attachments/assets/868f2025-0e32-43a1-98af-eb66723bf36f" />

4. Permanent solution – Correct

        - Configure log rotation.
        - Clean unnecessary workspaces.
        - Remove obsolete artifacts.
        - Extend disk capacity when required.
        - Monitor disk usage.


<img width="973" height="671" alt="image" src="https://github.com/user-attachments/assets/177f80c9-55ed-4ea7-ad7b-17b3c89e4687" />

To investigate:

      df -i


Find directories containing huge numbers of files:

    find /var/lib/jenkins/workspace \
    -xdev -type f | wc -l


Find directories with many files:

      find /var/lib/jenkins/workspace \
      -xdev -type f | cut -d/ -f1-6 | sort | uniq -c | sort -nr | head


The second command gives a rough directory-level count; adjust the path depth if needed.

Important: Don't blindly delete files. Identify which jobs own them and whether they are required.
