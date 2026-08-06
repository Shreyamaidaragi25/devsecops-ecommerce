# 🚀 End-to-End DevSecOps CI/CD Pipeline for Spring Boot E-Commerce Application

<p align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-green?style=for-the-badge&logo=springboot)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)
![Jenkins](https://img.shields.io/badge/Jenkins-CI-blue?style=for-the-badge&logo=jenkins)
![SonarQube](https://img.shields.io/badge/SonarQube-Code%20Quality-4E9BCD?style=for-the-badge&logo=sonarqube)
![Trivy](https://img.shields.io/badge/Trivy-Security-blue?style=for-the-badge)
![Docker](https://img.shields.io/badge/Docker-Containers-2496ED?style=for-the-badge&logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Orchestration-326CE5?style=for-the-badge&logo=kubernetes)
![Helm](https://img.shields.io/badge/Helm-Packaging-0F1689?style=for-the-badge&logo=helm)
![ArgoCD](https://img.shields.io/badge/ArgoCD-GitOps-EF7B4D?style=for-the-badge&logo=argo)
![Prometheus](https://img.shields.io/badge/Prometheus-Monitoring-E6522C?style=for-the-badge&logo=prometheus)
![Grafana](https://img.shields.io/badge/Grafana-Dashboard-F46800?style=for-the-badge&logo=grafana)

</p>

---

# 📌 Project Overview

This project demonstrates a **production-style End-to-End DevSecOps CI/CD Pipeline** for deploying a Spring Boot E-Commerce application using modern DevSecOps practices.

Instead of simply deploying an application, this project automates the complete Software Development Lifecycle (SDLC), including:

- Continuous Integration
- Static Code Analysis
- Security Scanning
- Docker Image Creation
- Container Registry Integration
- Kubernetes Deployment
- Helm Packaging
- GitOps using ArgoCD
- Infrastructure Monitoring
- Application Visualization

The entire workflow closely resembles how enterprise organizations build, secure, deploy, and monitor cloud-native applications.

---

# 🎯 Objectives

This project aims to demonstrate:

- DevSecOps Best Practices
- CI/CD Pipeline Automation
- Shift-Left Security
- Infrastructure as Code
- GitOps Deployment Strategy
- Kubernetes Orchestration
- Continuous Monitoring
- Cloud-Native Application Deployment

---

# ❓ Why DevSecOps?

Traditional software delivery often performs security testing at the end of the development lifecycle, making vulnerabilities expensive and time-consuming to fix.

DevSecOps integrates security directly into every stage of the CI/CD pipeline, enabling teams to detect and resolve issues earlier while maintaining rapid delivery.

### Benefits

- Faster software releases
- Automated testing
- Continuous security validation
- Reduced production risks
- Consistent deployments
- Improved software quality

---

# ☸ Why Kubernetes?

Kubernetes provides enterprise-grade container orchestration for deploying, scaling, and managing applications.

### Key Advantages

- Auto Healing
- Rolling Updates
- Load Balancing
- Horizontal Scaling
- Self-Healing Pods
- High Availability

---

# 🔄 Why GitOps?

GitOps uses Git as the single source of truth for infrastructure and application deployments.

Instead of manually deploying applications, ArgoCD continuously synchronizes the Kubernetes cluster with the desired state stored in GitHub.

Benefits include:

- Automated deployments
- Version-controlled infrastructure
- Easy rollback
- Better auditing
- Improved reliability

---

# 📈 Why Monitoring?

Deploying an application is only one part of the DevOps lifecycle.

Continuous monitoring helps identify:

- Performance bottlenecks
- Resource utilization
- Pod failures
- Application downtime
- Infrastructure health

This project integrates Prometheus and Grafana to provide real-time observability.

---

# 🎥 Project Demo

> *(Optional)*

Add your demo video here.

```
https://your-demo-video-link
```

---

# 🏗 Architecture Diagram

The complete DevSecOps workflow is illustrated below.

> Replace the placeholder with your architecture image.

```markdown
![Architecture](architecture/architecture.png)
```

---

## High-Level Workflow

```
Developer
      │
      ▼
 GitHub Repository
      │
      ▼
 Jenkins Pipeline
      │
 ┌──────────────────────────┐
 │ Checkout Source Code     │
 │ Maven Build              │
 │ Unit Testing             │
 │ SonarQube Analysis       │
 │ Trivy Security Scan      │
 │ Docker Image Build       │
 │ Push Image to DockerHub  │
 └──────────────────────────┘
      │
      ▼
 Kubernetes Cluster
      │
      ▼
 Helm Deployment
      │
      ▼
 ArgoCD GitOps Sync
      │
      ▼
 Prometheus Monitoring
      │
      ▼
 Grafana Dashboards
```

---

# 📚 Table of Contents

- Project Overview
- Objectives
- Why DevSecOps
- Why Kubernetes
- Why GitOps
- Why Monitoring
- Architecture
- Tech Stack
- Repository Structure
- Installation Guide
- Jenkins Pipeline
- SonarQube
- Trivy
- Docker
- Kubernetes
- Helm
- ArgoCD
- Prometheus
- Grafana
- Screenshots
- Troubleshooting
- Future Enhancements
- Author

---

# ⚙ Tech Stack

| Category | Technologies |
|-----------|-------------|
| Language | Java 17 |
| Framework | Spring Boot |
| Build Tool | Maven |
| CI Tool | Jenkins |
| Code Quality | SonarQube |
| Security | Trivy |
| Containerization | Docker |
| Container Registry | DockerHub |
| Container Orchestration | Kubernetes (Minikube) |
| Package Manager | Helm |
| GitOps | ArgoCD |
| Monitoring | Prometheus |
| Visualization | Grafana |
| Version Control | Git & GitHub |

---

# 📂 Repository Structure

```
devsecops-ecommerce/
│
├── README.md
├── LICENSE
├── .gitignore
│
├── app/
│   └── ecommerce-backend/
│       ├── src/
│       ├── k8s/
│       ├── pom.xml
│       ├── Dockerfile
│       ├── Jenkinsfile
│
├── ecommerce-chart/
│
├── architecture/
│   ├── architecture.png
│   └── pipeline-flow.png
│
├── screenshots/
│   ├── 01-jenkins-dashboard.png
│   ├── 02-sonarqube-analysis.png
│   ├── 03-trivy-scan.png
│   ├── 04-docker-image.png
│   ├── 05-kubernetes-pods.png
│   ├── 06-argocd-sync.png
│   ├── 07-prometheus-targets.png
│   ├── 08-grafana-dashboard.png
│   └── 09-ecommerce-application.png
│
└── docs/
    ├── setup-guide.md
    ├── deployment-guide.md
    └── troubleshooting.md
```

---

## 📁 Folder Description

| Folder | Purpose |
|---------|----------|
| app | Contains the Spring Boot E-Commerce application source code |
| ecommerce-backend | Backend microservice containing REST APIs and business logic |
| k8s | Kubernetes deployment and service manifests |
| ecommerce-chart | Helm chart used for Kubernetes deployments |
| architecture | Project architecture diagrams |
| screenshots | Screenshots captured during each implementation stage |
| docs | Additional setup, deployment, and troubleshooting guides |

---

# 🚀 Features

✔ CI/CD Automation

✔ Static Code Analysis

✔ Security Scanning

✔ Docker Image Creation

✔ Kubernetes Deployment

✔ Helm Packaging

✔ GitOps Synchronization

✔ Continuous Monitoring

✔ Dashboard Visualization

✔ Production-Style Project Structure

---
# 🚀 Complete Setup Guide

This section walks through the complete setup of the DevSecOps pipeline from source code checkout to application deployment and monitoring.

---

# 📋 Prerequisites

Ensure the following tools are installed before proceeding.

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.8+ |
| Git | Latest |
| Docker | Latest |
| Minikube | Latest |
| kubectl | Latest |
| Helm | Latest |
| Jenkins | LTS |
| SonarQube | Community Edition |
| Trivy | Latest |
| ArgoCD | Latest |

---

# Step 1: Clone the Repository

```bash
git clone https://github.com/<your-github-username>/devsecops-ecommerce.git

cd devsecops-ecommerce
```

### Expected Output

```
Cloning into 'devsecops-ecommerce'...
Receiving objects...
Resolving deltas...
```

---

# Step 2: Build the Spring Boot Application

Navigate to the backend application.

```bash
cd app/ecommerce-backend

mvn clean package
```

### What This Does

- Downloads project dependencies
- Compiles Java source code
- Executes tests
- Packages the application into an executable JAR

### Expected Output

```
BUILD SUCCESS
```

The generated artifact can be found inside:

```
target/
```

---

# Step 3: Run the Spring Boot Application

```bash
java -jar target/*.jar
```

Visit:

```
http://localhost:8080
```

Verify that the application starts successfully.

---

# Step 4: Build Docker Image

```bash
docker build -t <dockerhub-username>/ecommerce-backend:latest .
```

### Verify

```bash
docker images
```

Expected Output

```
REPOSITORY

<dockerhub-username>/ecommerce-backend
```

---

# Step 5: Push Docker Image

Authenticate Docker.

```bash
docker login
```

Push the image.

```bash
docker push <dockerhub-username>/ecommerce-backend:latest
```

Verify from DockerHub that the image has been uploaded successfully.

---

# Step 6: Start Minikube

```bash
minikube start
```

Verify

```bash
kubectl get nodes
```

Expected Output

```
STATUS

Ready
```

---

# Step 7: Deploy Application to Kubernetes

```bash
kubectl apply -f k8s/
```

Verify Pods

```bash
kubectl get pods
```

Verify Services

```bash
kubectl get svc
```

Expected Output

```
Running Pods

ClusterIP Service
```

---

# Step 8: Install Helm Chart

Deploy using Helm.

```bash
helm install ecommerce ./ecommerce-chart
```

Verify

```bash
helm list
```

Expected Output

```
STATUS

deployed
```

---

# Step 9: Install ArgoCD

Install ArgoCD.

```bash
kubectl create namespace argocd

kubectl apply -n argocd \
-f https://raw.githubusercontent.com/argoproj/argo-cd/stable/manifests/install.yaml
```

Verify

```bash
kubectl get pods -n argocd
```

Expected Output

```
All Pods Running
```

---

# Step 10: Install Prometheus

```bash
helm install prometheus prometheus-community/prometheus
```

Verify

```bash
kubectl get pods
```

---

# Step 11: Install Grafana

```bash
helm install grafana grafana/grafana
```

Retrieve Admin Password

```bash
kubectl get secret grafana \
-o jsonpath="{.data.admin-password}" | base64 --decode
```

Login

```
Username : admin
Password : ********
```

---

# 🔄 Jenkins CI/CD Pipeline

The Jenkins Pipeline automates the entire software delivery process from source code checkout to deployment.

Instead of manually executing every step, Jenkins performs all tasks automatically whenever code is pushed to GitHub.

---

## Pipeline Flow

```
GitHub Push

↓

Checkout Source

↓

Maven Build

↓

SonarQube Analysis

↓

Trivy Scan

↓

Docker Build

↓

Docker Push

↓

Update Kubernetes Manifest

↓

Git Push

↓

ArgoCD Sync

↓

Deployment Complete
```

---

# Jenkins Pipeline Stages

## 1️⃣ Checkout

Downloads the latest source code from the GitHub repository.

**Purpose**

- Fetch latest changes
- Ensure pipeline always uses current source code

---

## 2️⃣ Maven Build

Builds the Spring Boot application.

Command executed

```bash
mvn clean package
```

This stage:

- Resolves dependencies
- Compiles source code
- Runs tests
- Generates executable JAR

Expected Output

```
BUILD SUCCESS
```

---

## 3️⃣ SonarQube Analysis

Static code analysis is performed before deployment.

Checks include

- Bugs
- Code Smells
- Vulnerabilities
- Maintainability
- Security Hotspots
- Technical Debt

Quality Gate ensures only quality code proceeds further.

---

## 4️⃣ Trivy Security Scan

Trivy scans the project for security vulnerabilities.

Two scans are performed:

### Filesystem Scan

Detects vulnerable project dependencies.

```bash
trivy fs .
```

---

### Docker Image Scan

Scans the built Docker image.

```bash
trivy image ecommerce-backend
```

Reports include

- Critical Vulnerabilities
- High Vulnerabilities
- Medium Vulnerabilities
- Low Vulnerabilities

---

## 5️⃣ Docker Build

Packages the application inside a Docker container.

Command

```bash
docker build -t ecommerce-backend .
```

Benefits

- Portable deployment
- Environment consistency
- Faster release process

---

## 6️⃣ Docker Push

Uploads the container image to DockerHub.

```bash
docker push <dockerhub-username>/ecommerce-backend
```

This image becomes the deployment artifact.

---

## 7️⃣ Update Kubernetes Manifest

Jenkins automatically updates the deployment YAML with the latest Docker image tag.

This ensures Kubernetes always deploys the newest application version.

---

## 8️⃣ Git Commit

The updated deployment manifests are committed back to GitHub automatically.

This enables GitOps.

---

## 9️⃣ ArgoCD Synchronization

ArgoCD continuously monitors the GitHub repository.

Whenever a new commit is detected:

- Pulls latest manifests
- Compares desired state
- Detects configuration drift
- Synchronizes Kubernetes automatically

No manual deployment is required.

---

# 🔍 SonarQube

SonarQube performs Continuous Code Inspection.

It improves software quality by detecting:

- Bugs
- Vulnerabilities
- Code Smells
- Duplications
- Maintainability Issues

Example Metrics

- Reliability Rating
- Security Rating
- Coverage
- Duplicated Lines
- Maintainability Rating

---

# 🛡 Trivy Security Scanner

Trivy is integrated into the pipeline to identify security vulnerabilities before deployment.

Scans include:

- Maven Dependencies
- Operating System Packages
- Docker Images
- Secrets
- Misconfigurations

The pipeline can be configured to fail if Critical vulnerabilities are detected.

---

# 🐳 Docker

Docker containerizes the Spring Boot application.

Advantages include:

- Environment consistency
- Lightweight deployment
- Fast startup
- Easy portability
- Cloud-native compatibility

Image Workflow

```
Application

↓

Dockerfile

↓

Docker Build

↓

Docker Image

↓

DockerHub
```

---

# ☸ Kubernetes

Kubernetes manages container deployment and scaling.

Resources used in this project:

- Deployment
- Service
- Namespace
- ReplicaSet
- Pods

Deployment Features

- Self-Healing
- Rolling Updates
- High Availability
- Auto Restart
- Service Discovery

---

# ⚓ Helm

Helm simplifies Kubernetes application deployment.

Benefits

- Versioned deployments
- Reusable templates
- Easy upgrades
- Easy rollback
- Parameterized configuration

The# 📈 Prometheus Monitoring

Prometheus is an open-source monitoring and alerting toolkit that continuously collects metrics from your infrastructure and applications.

In this project, Prometheus monitors the Kubernetes cluster, nodes, pods, and application performance, providing real-time operational visibility.

## Features

- Kubernetes Cluster Monitoring
- Pod Monitoring
- CPU Usage
- Memory Usage
- Network Metrics
- Storage Metrics
- Application Metrics
- Historical Time-Series Data

---

## Monitoring Architecture

```
Application
      │
      ▼
 Kubernetes Cluster
      │
      ▼
 Prometheus Server
      │
      ▼
 Time-Series Database
      │
      ▼
 Grafana Dashboard
```

---

## Metrics Collected

| Component | Metrics |
|-----------|----------|
| Kubernetes | Node Health |
| Pods | CPU Usage |
| Pods | Memory Usage |
| Containers | Restart Count |
| Cluster | Resource Utilization |
| Application | Availability |
| Nodes | Disk Usage |
| Network | Throughput |

---

# 📊 Grafana Dashboard

Grafana provides rich dashboards to visualize the metrics collected by Prometheus.

The dashboards enable administrators to monitor infrastructure health and identify performance bottlenecks in real time.

## Dashboard Features

- CPU Utilization
- Memory Utilization
- Pod Status
- Node Status
- Cluster Health
- Network Usage
- Storage Metrics
- Historical Trends

---

## Why Grafana?

Grafana provides:

- Beautiful Dashboards
- Custom Panels
- Alert Visualization
- Interactive Charts
- Time-Series Analysis
- Performance Monitoring

---

# 📸 Screenshots

This section showcases the successful implementation of each phase of the DevSecOps pipeline.

---

## 1️⃣ Jenkins Pipeline

The Jenkins pipeline automates the complete CI/CD workflow, from source code checkout to Docker image creation and deployment.

```markdown
![Jenkins](screenshots/01-jenkins-dashboard.png)
```

---

## 2️⃣ SonarQube Code Analysis

SonarQube performs static code analysis to identify bugs, vulnerabilities, security hotspots, and maintainability issues before deployment.

```markdown
![SonarQube](screenshots/02-sonarqube-analysis.png)
```

---

## 3️⃣ Trivy Vulnerability Scan

Trivy scans both the application filesystem and Docker image to detect known vulnerabilities and improve software security.

```markdown
![Trivy](screenshots/03-trivy-scan.png)
```

---

## 4️⃣ Docker Image

Docker packages the Spring Boot application into a portable container image, ensuring consistent deployments across environments.

```markdown
![Docker](screenshots/04-docker-image.png)
```

---

## 5️⃣ Kubernetes Deployment

Kubernetes orchestrates container deployment, automatically managing scaling, networking, and self-healing capabilities.

```markdown
![Kubernetes](screenshots/05-kubernetes-pods.png)
```

---

## 6️⃣ ArgoCD Synchronization

ArgoCD continuously synchronizes Kubernetes with the GitHub repository, ensuring the cluster always reflects the desired state.

```markdown
![ArgoCD](screenshots/06-argocd-sync.png)
```

---

## 7️⃣ Prometheus Monitoring

Prometheus continuously collects infrastructure and application metrics for monitoring and alerting.

```markdown
![Prometheus](screenshots/07-prometheus-targets.png)
```

---

## 8️⃣ Grafana Dashboard

Grafana visualizes Prometheus metrics through interactive dashboards, enabling proactive monitoring and troubleshooting.

```markdown
![Grafana](screenshots/08-grafana-dashboard.png)
```

---

## 9️⃣ Spring Boot E-Commerce Application

Final deployed Spring Boot E-Commerce application running successfully inside the Kubernetes cluster.

```markdown
![Application](screenshots/09-ecommerce-application.png)
```

---

# 🔄 Complete DevSecOps Workflow

```
Developer
      │
      ▼
GitHub Repository
      │
      ▼
Jenkins Pipeline
      │
      ├───────────── Checkout
      ├───────────── Maven Build
      ├───────────── SonarQube Analysis
      ├───────────── Trivy Scan
      ├───────────── Docker Build
      ├───────────── Docker Push
      ├───────────── Update Manifest
      └───────────── Git Push
      │
      ▼
DockerHub
      │
      ▼
ArgoCD
      │
      ▼
Kubernetes Cluster
      │
      ▼
Prometheus
      │
      ▼
Grafana
```

---

# 🛠 Troubleshooting

Throughout the implementation of this project, several real-world issues were encountered and resolved. These challenges provided valuable hands-on troubleshooting experience.

| Issue | Resolution |
|------|------------|
| Jenkins pipeline executed an older Jenkinsfile | Cleared the Jenkins workspace and rebuilt directly from SCM. |
| SonarQube scanner authentication failed | Generated a new authentication token and updated Jenkins credentials. |
| SonarQube Quality Gate failed | Fixed identified code quality issues and reran the analysis. |
| Trivy scan failed due to unsupported output format | Updated the Trivy command to use the supported report format. |
| Docker image push failed | Logged into DockerHub and verified repository permissions. |
| Kubernetes ImagePullBackOff | Corrected the Docker image name and ensured the latest image was pushed. |
| Kubernetes CrashLoopBackOff | Reviewed pod logs using `kubectl logs` and fixed application configuration issues. |
| Helm installation failed because resources already existed | Deleted conflicting Kubernetes resources before reinstalling the Helm release. |
| ArgoCD application remained OutOfSync | Verified repository path, corrected manifests, and manually synchronized the application. |
| Prometheus services inaccessible | Accessed services using `minikube service` or port-forwarding. |
| Grafana login failed | Retrieved the admin password from the Kubernetes secret and logged in with the correct credentials. |
| Git rejected large Minikube binaries | Removed the binary from Git history and updated `.gitignore`. |
| Jenkins Docker permission denied | Added the Jenkins user to the Docker group and restarted the Jenkins service. |
| Maven dependency resolution issues | Cleaned the local Maven repository and rebuilt the project. |
| Minikube failed to start | Verified virtualization support, Docker runtime, and allocated sufficient CPU and memory. |

---

# 🚀 Future Enhancements

The project can be extended further to simulate a complete production-grade cloud-native application.

### Planned Enhancements

- React-based Frontend
- MySQL Database Integration
- Spring Boot Actuator Metrics
- Micrometer Integration
- Alertmanager Notifications
- Loki for Centralized Log Management
- Promtail Log Collection
- Terraform Infrastructure Provisioning
- AWS EKS Deployment
- GitHub Actions CI/CD
- Multi-Environment Deployments (Dev, QA, UAT, Production)
- Horizontal Pod Autoscaler (HPA)
- Kubernetes Ingress Controller
- SSL/TLS with Cert-Manager
- Secret Management using HashiCorp Vault
- Container Image Signing
- OWASP Dependency Check Integration
- Kubernetes Network Policies
- Disaster Recovery Strategy

---

# 🎯 Key Learnings

This project strengthened practical knowledge in:

- DevSecOps Principles
- Continuous Integration
- Continuous Deployment
- Static Code Analysis
- Container Security
- Docker
- Kubernetes
- Helm
- GitOps
- ArgoCD
- Infrastructure Monitoring
- Troubleshooting Production Issues
- Cloud-Native Application Deployment

---

# 👩‍💻 Author

**Shreya Maidaragi**

**Cloud | DevOps | DevSecOps | AWS | Kubernetes | Docker | Jenkins | Terraform | GitOps | CI/CD | Monitoring**

- GitHub: https://github.com/<your-github-username>
- LinkedIn: https://linkedin.com/in/shreya-maidaragi-a5a5b0214

---

# 📜 License

This project is licensed under the MIT License.

For more information, see the `LICENSE` file.

---

# ⭐ Support

If you found this project useful:

⭐ Star this repository

🍴 Fork this repository

📢 Share it with others

---

# 🙌 Acknowledgements

Special thanks to the open-source community and the maintainers of the amazing tools used in this project:

- Spring Boot
- Jenkins
- SonarQube
- Trivy
- Docker
- Kubernetes
- Helm
- ArgoCD
- Prometheus
- Grafana
- GitHub

---

<p align="center">

## 🚀 Happy Learning & Happy Building!

**"Automate Everything. Secure Everything. Monitor Everything."**

⭐ **If you like this project, don't forget to star the repository!** ⭐

</p> application is packaged as a Helm Chart for simplified deployment.

---

# 🚀 ArgoCD

ArgoCD provides GitOps-based Continuous Deployment.

Workflow

```
GitHub

↓

ArgoCD

↓

Kubernetes

↓

Application Updated
```
