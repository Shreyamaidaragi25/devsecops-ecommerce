# 🚀 End-to-End DevSecOps CI/CD Pipeline for Spring Boot Application

![Jenkins](https://img.shields.io/badge/Jenkins-CI-red?logo=jenkins)
![Docker](https://img.shields.io/badge/Docker-Container-blue?logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Orchestration-326CE5?logo=kubernetes)
![Helm](https://img.shields.io/badge/Helm-Package_Manager-0F1689?logo=helm)
![ArgoCD](https://img.shields.io/badge/ArgoCD-GitOps-EF7B4D?logo=argo)
![Prometheus](https://img.shields.io/badge/Prometheus-Monitoring-orange?logo=prometheus)
![Grafana](https://img.shields.io/badge/Grafana-Dashboard-F46800?logo=grafana)
![SonarQube](https://img.shields.io/badge/SonarQube-Code_Quality-4E9BCD?logo=sonarqube)
![Trivy](https://img.shields.io/badge/Trivy-Security-green)

---

# 📌 Project Overview

This project demonstrates a complete **production-style DevSecOps CI/CD pipeline** for deploying a Spring Boot application on Kubernetes.

The project automates the complete software delivery lifecycle including:

- Continuous Integration
- Static Code Analysis
- Security Scanning
- Docker Image Build
- Kubernetes Deployment
- Helm Packaging
- GitOps Deployment using ArgoCD
- Infrastructure Monitoring using Prometheus & Grafana

---

# 🏗 Architecture

```
                GitHub
                   │
            Source Code Push
                   │
                   ▼
             Jenkins Pipeline
      ┌────────────┼─────────────┐
      ▼            ▼             ▼
 Maven Build   SonarQube     Trivy Scan
      │
      ▼
 Docker Image Build
      │
      ▼
 Docker Hub
      │
      ▼
 Kubernetes (Minikube)
      │
 Deployment + Service
      │
      ▼
 Ingress Controller
      │
      ▼
 Spring Boot Backend
      │
      ▼
 Helm
      │
      ▼
 ArgoCD
      │
      ▼
 Prometheus
      │
      ▼
 Grafana
```

---

# ⚙ Tech Stack

| Category | Technology |
|-----------|------------|
| Language | Java 21 |
| Framework | Spring Boot |
| Build Tool | Maven |
| Source Control | Git, GitHub |
| CI/CD | Jenkins |
| Code Quality | SonarQube |
| Security | Trivy |
| Containerization | Docker |
| Registry | Docker Hub |
| Orchestration | Kubernetes (Minikube) |
| Package Manager | Helm |
| GitOps | ArgoCD |
| Monitoring | Prometheus + Grafana |

---

# 📂 Repository Structure

```
devsecops-ecommerce/
│
├── app/
│   └── ecommerce-backend/
│       ├── src/
│       ├── pom.xml
│       ├── Dockerfile
│       ├── Jenkinsfile
│       └── k8s/
│
├── ecommerce-chart/
│
├── screenshots/
│
├── architecture/
│
├── README.md
│
└── .gitignore
```

---

# 🚀 CI/CD Workflow

1. Developer pushes code to GitHub
2. Jenkins automatically triggers pipeline
3. Maven builds Spring Boot application
4. SonarQube performs static code analysis
5. Trivy performs vulnerability scanning
6. Docker builds container image
7. Image pushed to Docker Hub
8. Kubernetes deploys application
9. Helm manages Kubernetes resources
10. ArgoCD continuously syncs deployment
11. Prometheus collects cluster metrics
12. Grafana visualizes monitoring dashboards

---

# 📊 Features

✔ Automated CI/CD Pipeline

✔ Static Code Analysis

✔ Security Vulnerability Scanning

✔ Dockerized Spring Boot Application

✔ Kubernetes Deployment

✔ Helm Chart Deployment

✔ GitOps using ArgoCD

✔ Monitoring using Prometheus

✔ Visualization using Grafana

---

# 📸 Project Screenshots

## Jenkins Pipeline

> screenshots/01-jenkins-success.png

---

## SonarQube Dashboard

> screenshots/02-sonarqube-dashboard.png

---

## Trivy Scan

> screenshots/03-trivy-scan.png

---

## Kubernetes Deployment

> screenshots/04-kubernetes-pods.png

---

## ArgoCD

> screenshots/05-argocd.png

---

## Prometheus

> screenshots/06-prometheus.png

---

## Grafana

> screenshots/07-grafana.png

---

# 🧪 Deployment Steps

```bash
git clone <repository-url>

cd devsecops-ecommerce

mvn clean package

docker build -t ecommerce-backend .

kubectl apply -f k8s/

helm install ecommerce-app ecommerce-chart/

argocd app create ...

```

---

# 📈 Monitoring

The project includes:

- Prometheus
- Grafana
- Kubernetes Metrics
- Node Metrics

Future enhancement:

- Spring Boot Actuator
- Micrometer
- Application Metrics
- AlertManager
- Loki Logging

---

# 🎯 Learning Outcomes

This project demonstrates practical experience with:

- Jenkins Pipeline Development
- Docker Containerization
- Kubernetes Deployments
- Helm Charts
- GitOps using ArgoCD
- Security Scanning
- Infrastructure Monitoring
- DevSecOps Best Practices

---

# 🔮 Future Improvements

- React Frontend
- MySQL Database
- Full Stack Ecommerce Platform
- Spring Boot Actuator
- Micrometer Metrics
- Application Dashboard
- AlertManager
- Loki + Promtail
- Automated Testing
- Terraform Infrastructure

---

# 👩‍💻 Author

**Shreya Maidaragi**

DevOps | Cloud | Kubernetes | AWS | CI/CD
