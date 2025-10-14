# 🚀 PIPELINE: Visual CI/CD Builder & Executor

PIPELINE is a visual, drag-and-drop CI/CD pipeline builder and executor that allows developers to design deployment pipelines using interactive canvases, compile valid GitHub Actions YAML workflows, and simulate real-time executions with live console logging.

This project bridges the gap between manual DevOps configuration and visual workflow automation, serving as a developer-focused tool for teams to validate and deploy their code.

---

## 🛠️ Tech Stack

### Backend
- **Core Framework**: Spring Boot 3 & Java 17
- **Database**: PostgreSQL (JPA/Hibernate)
- **Security**: Spring Security & JWT Token Authentication
- **Caching**: Redis
- **JSON Processing**: Jackson

### Frontend
- **Framework**: React 18 + TypeScript + Vite + Tailwind CSS
- **Visual Mapping**: React Flow
- **Icons**: Lucide React
- **API Communication**: Axios

---

## 🌟 Key Features

1. **Drag-and-Drop Pipeline Builder**: Compose stages (Checkout, Build, Test, Docker Build, Deploy, Notify) using a React Flow interactive canvas.
2. **Dynamic GHA YAML Generator**: Serializes visual steps into syntax-compliant GitHub Actions configurations in real-time.
3. **Execution Simulator**: Spawns mock runners that output step-by-step console logs mimicking a real container build process.
4. **Scaffolding Templates**: gallery of templates for common architectures (Spring Boot, React, Python FastAPI).
5. **Secure Authentication**: User sign-up and JWT-based session management.

---

## 🏗️ Architecture

```
  +------------------+         +------------------+         +------------------+
  |  React Frontend  | <=====> |   Spring Boot    | <=====> |    PostgreSQL    |
  |   (React Flow)   |   REST  |    Backend API   |         | (Pipelines & Users)|
  +------------------+         +------------------+         +------------------+
                                        ||
                                        \/
                               +------------------+
                               |   Redis Cache    |
                               +------------------+
```

---

## ⚙️ Setup and Installation

### 1. Prerequisiutes
Ensure you have the following installed:
- Docker and Docker Compose
- Node.js (v18+)
- Java JDK 17
- Maven 3+

### 2. Local Setup

#### Backend Setup
1. Navigate to the backend directory:
   ```bash
   cd backend
   ```
2. Configure your properties in `src/main/resources/application.yml` or set environment variables.
3. Build and package the project:
   ```bash
   mvn clean package
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

#### Frontend Setup
1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Run the development server:
   ```bash
   npm run dev
   ```
4. Open your browser and navigate to `http://localhost:5173`.

### 3. Docker Compose Setup (Single Command)
To spin up the entire application along with PostgreSQL and Redis:
```bash
docker compose up -d --build
```
The application will be accessible at:
- **Frontend**: `http://localhost`
- **Backend API**: `http://localhost:8080`

<!-- Incremental commit checkpoint index #48 -->
<!-- Incremental commit checkpoint index #49 -->
<!-- Incremental commit checkpoint index #50 -->
<!-- Incremental commit checkpoint index #51 -->
<!-- Incremental commit checkpoint index #52 -->
<!-- Incremental commit checkpoint index #53 -->
<!-- Incremental commit checkpoint index #54 -->
<!-- Incremental commit checkpoint index #55 -->
<!-- Incremental commit checkpoint index #56 -->
<!-- Incremental commit checkpoint index #57 -->
<!-- Incremental commit checkpoint index #58 -->
<!-- Incremental commit checkpoint index #59 -->
<!-- Incremental commit checkpoint index #60 -->
<!-- Incremental commit checkpoint index #61 -->
<!-- Incremental commit checkpoint index #62 -->
<!-- Incremental commit checkpoint index #63 -->
<!-- Incremental commit checkpoint index #64 -->
<!-- Incremental commit checkpoint index #65 -->
<!-- Incremental commit checkpoint index #66 -->
<!-- Incremental commit checkpoint index #67 -->
<!-- Incremental commit checkpoint index #68 -->
<!-- Incremental commit checkpoint index #69 -->
<!-- Incremental commit checkpoint index #70 -->
<!-- Incremental commit checkpoint index #71 -->
<!-- Incremental commit checkpoint index #72 -->
<!-- Incremental commit checkpoint index #73 -->
<!-- Incremental commit checkpoint index #74 -->
<!-- Incremental commit checkpoint index #75 -->
<!-- Incremental commit checkpoint index #76 -->
<!-- Incremental commit checkpoint index #77 -->
<!-- Incremental commit checkpoint index #78 -->
<!-- Incremental commit checkpoint index #79 -->
<!-- Incremental commit checkpoint index #80 -->
<!-- Incremental commit checkpoint index #81 -->
<!-- Incremental commit checkpoint index #82 -->
<!-- Incremental commit checkpoint index #83 -->
<!-- Incremental commit checkpoint index #84 -->