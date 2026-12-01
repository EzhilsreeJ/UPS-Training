# UPS Training – Day 33

## 1. Linux User Management

Learned how to create, modify, manage and delete user accounts in Ubuntu.

### A. Create Users

Practised commands for creating Linux user accounts.

| Command | Purpose |
|---|---|
| `sudo useradd username` | Creates a new user. |
| `sudo adduser username` | Creates a user interactively in Ubuntu. |
| `sudo useradd -m username` | Creates a user with a home directory. |
| `sudo useradd -m -s /bin/bash username` | Creates a user with Bash as the login shell. |
| `sudo passwd username` | Sets or changes a user's password. |
| `id username` | Displays user ID and group ID. |
| `whoami` | Displays the current username. |
| `who` | Displays logged-in users. |
| `w` | Displays logged-in users and their activities. |
| `cat /etc/passwd` | Displays user account information. |

**Practical Example:**

```bash
sudo adduser user1
```

Creates a user named `user1` and prompts for password and other account details.

### B. Modify Users

Learned how to modify existing user accounts.

| Command | Purpose |
|---|---|
| `sudo usermod -l new old` | Renames an existing user. |
| `sudo usermod -d /home/newuser -m username` | Changes the user's home directory. |
| `sudo usermod -s /bin/bash username` | Changes the login shell. |
| `sudo usermod -aG group username` | Adds a user to a supplementary group. |
| `sudo usermod -L username` | Locks a user account. |
| `sudo usermod -U username` | Unlocks a user account. |
| `sudo passwd -l username` | Locks the user's password. |
| `sudo passwd -u username` | Unlocks the user's password. |

**Adding a User to the Sudo Group:**

```bash
sudo usermod -aG sudo user1
```

- `-a` – Append.
- `-G` – Supplementary groups.

Always use `-aG` when adding users to supplementary groups to preserve their existing group memberships.

### C. Delete Users

| Command | Purpose |
|---|---|
| `sudo userdel username` | Deletes a user account. |
| `sudo userdel -r username` | Deletes a user account and its home directory. |

### D. Important User Files

| File | Purpose |
|---|---|
| `/etc/passwd` | Stores user account information. |
| `/etc/shadow` | Stores password hashes and password aging information. |
| `/etc/group` | Stores group information. |
| `/etc/gshadow` | Stores secure group information. |

## 2. Linux Group Management

Learned how Linux groups help administrators manage permissions for multiple users.

### A. Create Groups

```bash
sudo groupadd developers
sudo groupadd testers
sudo groupadd administrators
```

Creates groups named `developers`, `testers` and `administrators`.

### B. Modify Groups

| Command | Purpose |
|---|---|
| `sudo groupmod -n programmers developers` | Renames a group. |
| `sudo groupmod -g 2000 programmers` | Changes the group's GID to 2000. |

### C. Add Users to Groups

```bash
sudo usermod -aG developers user1
```

Adds `user1` to the developers group.

To add a user to multiple groups:

```bash
sudo usermod -aG developers,testers user1
```

### D. Delete Groups

```bash
sudo groupdel developers
```

Deletes the specified group.

### E. Check Group Information

| Command | Purpose |
|---|---|
| `groups username` | Displays the groups associated with a user. |
| `id username` | Displays user and group IDs. |
| `cat /etc/group` | Displays group information. |
| `getent group developers` | Retrieves information about a specific group. |

## 3. Linux File Permissions Management

Studied how Linux controls access to files and directories through permissions.

### A. Permission Categories

Linux has three main permission categories:

- `u` – User (Owner).
- `g` – Group.
- `o` – Others.

**Basic Permissions:**

| Permission | Symbol | Numeric Value | Meaning |
|---|---|---|---|
| Read | `r` | 4 | Read file contents. |
| Write | `w` | 2 | Modify file contents. |
| Execute | `x` | 1 | Execute a file. |

### B. Understand Permission Output

Used the following command to view file permissions:

```bash
ls -l
```

Example:

```text
-rwxr-xr--
```

Permission breakdown:

| Section | Permission | Description |
|---|---|---|
| Owner | `rwx` | Read, write and execute. |
| Group | `r-x` | Read and execute. |
| Others | `r--` | Read only. |

The first character `-` indicates a regular file.

### C. chmod – Change File Permissions

Used `chmod` to modify file and directory permissions.

**Numeric Method:**

| Command | Owner | Group | Others |
|---|---|---|---|
| `chmod 777 file.txt` | RWX | RWX | RWX |
| `chmod 755 file.txt` | RWX | R-X | R-X |
| `chmod 644 file.txt` | RW- | R-- | R-- |
| `chmod 700 file.txt` | RWX | --- | --- |
| `chmod 600 file.txt` | RW- | --- | --- |

**Symbolic Method:**

```bash
chmod u+x file.sh
chmod u-w file.txt
chmod g+w file.txt
chmod o-r file.txt
chmod a+r file.txt
```

**Symbols Used:**

- `+` – Adds permission.
- `-` – Removes permission.
- `=` – Sets exact permission.
- `a` – All users.

Example:

```bash
chmod u=rwx,g=rx,o=r file.txt
```

### D. chown – Change Ownership

Used `chown` to change file ownership.

```bash
sudo chown user1 file.txt
```

Changes the file owner.

```bash
sudo chown user1:developers file.txt
```

Changes both owner and group.

```bash
sudo chown -R user1:developers /home/project
```

Changes ownership recursively for a directory and its contents.

### E. chgrp – Change Group Ownership

```bash
sudo chgrp developers file.txt
```

Changes the group ownership of a file.

```bash
sudo chgrp -R developers /home/project
```

Changes group ownership recursively.

## 4. Linux File and Directory Management

Practised commands for creating, viewing, copying, moving and deleting files and directories.

| Command | Purpose |
|---|---|
| `pwd` | Displays the current directory. |
| `ls` | Lists files and directories. |
| `ls -l` | Displays detailed file information. |
| `ls -la` | Displays all files, including hidden files. |
| `cd directory` | Changes the current directory. |
| `mkdir folder` | Creates a directory. |
| `mkdir -p a/b/c` | Creates nested directories. |
| `touch file.txt` | Creates an empty file. |
| `cat file.txt` | Displays file contents. |
| `less file.txt` | Reads a file page by page. |
| `head file.txt` | Displays the first 10 lines. |
| `tail file.txt` | Displays the last 10 lines. |
| `cp file.txt backup.txt` | Copies a file. |
| `cp -r folder backup` | Copies a directory recursively. |
| `mv old.txt new.txt` | Renames or moves a file. |
| `rm file.txt` | Deletes a file. |
| `rm -r folder` | Deletes a directory recursively. |
| `find /home -name "*.txt"` | Searches for text files. |

### Append and Overwrite File Content

**Overwrite:**

```bash
echo "Hello Linux" > file.txt
```

Creates a file or replaces its existing contents.

**Append:**

```bash
echo "Welcome to Linux" >> file.txt
```

Adds content to the end of an existing file.

**Display Content:**

```bash
cat file.txt
```

Displays the file contents.

## 5. Advanced Linux Permission Commands

Explored advanced permission management techniques used in Linux administration.

### A. umask

`umask` controls the default permissions assigned to newly created files and directories.

**Commands:**

```bash
umask
umask 022
```

With `umask 022`, the default permissions are:

| Type | Default Permission |
|---|---|
| Files | 644 |
| Directories | 755 |

### B. Special Permissions

Learned about special Linux permissions.

| Permission | Numeric Value | Purpose |
|---|---|---|
| SUID | 4000 | Executes a file with the file owner's effective privileges. |
| SGID | 2000 | Uses group privileges; directories inherit group ownership. |
| Sticky Bit | 1000 | Restricts deletion of files in shared directories. |

**Examples:**

```bash
sudo chmod 4755 file
sudo chmod 2775 shared_folder
sudo chmod 1777 shared_folder
```

The sticky bit is commonly used in the `/tmp` directory.

### C. ACL – Access Control Lists

ACL provides additional permission control by allowing specific users and groups to access files without changing the standard owner and group permissions.

**Commands:**

| Command | Purpose |
|---|---|
| `getfacl file.txt` | Displays ACL permissions. |
| `sudo setfacl -m u:user1:rw file.txt` | Grants read and write permissions to a user. |
| `sudo setfacl -m g:developers:r file.txt` | Grants read permission to a group. |
| `sudo setfacl -x u:user1 file.txt` | Removes a user's ACL entry. |
| `sudo setfacl -b file.txt` | Removes all extended ACL entries. |

## 6. Linux Process and System Management

Learned how to monitor running processes, check system resources and manage system services.

### A. Process Management

| Command | Purpose |
|---|---|
| `top` | Monitors running processes. |
| `htop` | Provides an interactive process monitor. |
| `ps aux` | Displays running processes. |
| `kill PID` | Terminates a process. |
| `kill -9 PID` | Forcefully terminates a process. |

### B. System Resource Monitoring

| Command | Purpose |
|---|---|
| `free -h` | Displays memory usage. |
| `df -h` | Displays disk space usage. |
| `du -sh folder` | Displays the size of a folder. |

### C. System Information

| Command | Purpose |
|---|---|
| `uname -a` | Displays kernel and system information. |
| `hostname` | Displays the system hostname. |
| `uptime` | Displays system running time. |
| `date` | Displays the current date and time. |
| `sudo reboot` | Restarts the system. |
| `sudo shutdown now` | Shuts down the system. |

### D. Service Management

Used `systemctl` to manage Linux services.

| Command | Purpose |
|---|---|
| `sudo systemctl status ssh` | Checks SSH service status. |
| `sudo systemctl start ssh` | Starts the SSH service. |
| `sudo systemctl stop ssh` | Stops the SSH service. |
| `sudo systemctl restart ssh` | Restarts the SSH service. |
| `sudo systemctl enable ssh` | Enables the service at startup. |
| `sudo systemctl disable ssh` | Disables automatic service startup. |

## 7. Linux Networking Commands

Studied networking commands used to inspect network configurations, test connectivity and troubleshoot network issues.

| Command | Purpose |
|---|---|
| `ip addr` | Displays IP addresses and network interfaces. |
| `ip route` | Displays the routing table. |
| `ping google.com` | Tests network connectivity. |
| `hostname -I` | Displays local IP addresses. |
| `ss -tulnp` | Displays listening ports and associated processes. |
| `curl https://example.com` | Sends an HTTP request to a URL. |
| `wget URL` | Downloads files from the internet. |
| `nslookup google.com` | Performs DNS lookup. |
| `traceroute google.com` | Displays the network route to a destination. |

## Key Takeaways

- Learned Linux user creation, modification and deletion.
- Practised group management and user-group assignments.
- Understood Linux file permissions and ownership.
- Worked with `chmod`, `chown` and `chgrp`.
- Practised file and directory management.
- Learned advanced permissions using `umask`, SUID, SGID and Sticky Bit.
- Explored Access Control Lists (ACL).
- Learned process monitoring and system resource management.
- Practised Linux service management using `systemctl`.
- Explored networking commands for connectivity and troubleshooting.

## Technologies and Tools Used

- Ubuntu Linux
- Linux Terminal
- Bash Shell
- Linux User and Group Management
- Linux File System
- Linux Permissions
- ACL
- systemctl
- Linux Networking Utilities