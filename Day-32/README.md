# UPS Training – Day 32

## 1. Introduction to Cloud Computing

Learned the fundamentals of cloud computing and its role in modern application development and deployment.

**Concepts Covered:**
- Definition of Cloud Computing.
- On-demand availability of computing resources.
- Cloud-based storage and processing.
- Hosting applications on remote servers.
- Scalability and flexibility of cloud infrastructure.
- Difference between local hosting and cloud hosting.

**Cloud Service Models:**

| Model | Description |
|---|---|
| IaaS (Infrastructure as a Service) | Provides virtual machines, storage and networking resources. |
| PaaS (Platform as a Service) | Provides a platform to develop and deploy applications. |
| SaaS (Software as a Service) | Provides software applications over the internet. |

## 2. Ubuntu Installation and Setup

Installed and configured Ubuntu to practise Linux commands and basic system administration.

Used the Ubuntu terminal environment on Windows.

Verified the terminal using the Linux command line.

**Terminal Prompt:**

```bash
user@DESKTOP:~$
```

## 3. Linux Basic Commands

Practised fundamental Linux commands for terminal navigation, directory management and file operations.

**Commands Practised:**

| Command | Purpose |
|---|---|
| `clear` | Clears the terminal screen. |
| `who am i` | Displays current login session information. |
| `pwd` | Displays the present working directory. |
| `touch sample.txt` | Creates an empty file. |
| `echo "Hello World"` | Prints text in the terminal. |
| `echo "Hello" >> sample.txt` | Appends text to a file. |
| `cat sample.txt` | Displays file contents. |
| `mkdir myfolder` | Creates a directory. |
| `cd myfolder` | Changes the current directory. |
| `cd ~` | Navigates to the home directory. |
| `cd ..` | Moves to the parent directory. |
| `history` | Displays previously executed commands. |
| `l` | Displays directory contents when the alias is configured. |

## 4. Linux User Management

Practised basic user administration and learned how to manage user accounts in Ubuntu.

**Commands Practised:**

| Command | Purpose |
|---|---|
| `sudo adduser user1` | Creates a new user account. |
| `sudo -i` | Opens an interactive root login shell. |
| `sudo` | Executes a command with elevated privileges. |

**Concepts Covered:**
- Linux user accounts.
- Root user and root privileges.
- Administrative permissions.
- User creation.
- Switching to root access.
- Difference between normal users and root users.

## 5. Linux File System and Directory Navigation

Practised navigating the Linux file system and managing files and directories.

**Operations Performed:**
- Created files using `touch`.
- Added text to files using `echo`.
- Displayed file contents using `cat`.
- Created directories using `mkdir`.
- Navigated between directories using `cd`.
- Accessed the home directory using `cd ~`.
- Returned to the parent directory using `cd ..`.
- Checked the current location using `pwd`.

## 6. Introduction to Docker and Containerization

Introduced Docker as a containerization platform for packaging and running applications in isolated environments.

**Concepts Covered:**
- Introduction to Docker.
- Containerization.
- Docker images and containers.
- Application packaging.
- Environment consistency.
- Benefits of containerization in application deployment.

Discussed containerizing Java Spring Boot backends and React frontends.

## 7. Dockerfile and Multi-Stage Builds

Learned about Dockerfiles and their role in creating application images.

**Concepts Covered:**
- Dockerfile structure.
- Base images.
- Application dependencies.
- Build and runtime environments.
- Multi-stage Docker builds.
- Reducing unnecessary dependencies in production images.

Discussed separate multi-stage Dockerfile configurations for Java 21 Spring Boot backend and React frontend applications.

## 8. Docker Compose and Multi-Container Applications

Introduced Docker Compose for managing applications that require multiple containers.

**Concepts Covered:**
- Purpose of Docker Compose.
- `docker-compose.yml` configuration.
- Multi-container application architecture.
- Service definitions.
- Container communication.
- Managing backend and frontend services together.

## 9. Production Configuration and Cloud Deployment

Introduced application configuration for production environments.

**Concepts Covered:**
- Development and production environments.
- Spring Boot profiles.
- Production profile (`prod`).
- Environment-specific configuration.
- Cloud deployment preparation.
- Containerized application deployment.

## Key Takeaways

- Understood cloud computing fundamentals and service models.
- Installed and explored Ubuntu.
- Practised Linux commands for file and directory management.
- Learned basic Linux user administration.
- Understood root privileges and `sudo`.
- Explored Docker and application containerization.
- Learned multi-stage Docker builds.
- Understood Docker Compose and multi-container applications.
- Explored Spring Boot production profiles.
- Learned cloud deployment and DevOps fundamentals.

## Technologies and Tools Used

- Ubuntu Linux
- Windows Subsystem for Linux (WSL)
- Linux Terminal
- Bash Shell
- Docker
- Docker Compose
- Java 21
- Spring Boot
- React
- YAML