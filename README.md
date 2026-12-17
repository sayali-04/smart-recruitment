# Smart Recruitment & Job Matching Platform

**A Spring Boot REST API application that connects candidates with recruiters through job postings, applications, and skill-based job matching.**

**Project Status:** Backend Development Completed

---

## 📌 Project Overview

The **Smart Recruitment & Job Matching Platform** is a backend web application developed using Java and Spring Boot to simplify the recruitment process.

The application connects candidates and recruiters through separate role-based workflows. Candidates can explore available job opportunities, apply for suitable positions, and track their applications. Recruiters can create and manage job postings, review applications, and update application statuses.

The project focuses on REST API development, JWT authentication, role-based authorization, database management, and secure backend development.

## ✨ Features

### 1. Candidate Management
- Candidate registration and login.
- Secure password storage using BCrypt.
- Candidate profile management.
- View available job opportunities.
- Apply for jobs.
- View personal job applications.

### 2. Recruiter Management
- Recruiter registration and login.
- Secure password storage using BCrypt.
- Create job postings.
- Update and delete own job postings.
- View applications received for own jobs.
- Update application statuses.

### 3. Job Management
- Create, retrieve, update, and delete job postings.
- Store job title, company name, location, description, required skills, and salary.
- Restrict job modifications to the recruiter who created the posting.

### 4. Job Application Management
- Candidates can apply for available jobs.
- Prevent duplicate applications.
- Store application date and status.
- Candidates can access only their own applications.
- Recruiters can access applications for their own job postings.

### 5. Skill-Based Job Matching
- Compare candidate skills with job-required skills.
- Calculate skill matching percentages.
- Identify job opportunities based on candidate technical skills.

### 6. Authentication and Authorization
- JWT-based authentication.
- Role-based access control for Candidates and Recruiters.
- Password encryption using BCrypt.
- Secure REST API endpoints.
- Ownership validation to prevent unauthorized access.

### 7. Exception Handling and Validation
- Input validation using Jakarta Validation.
- Global exception handling.
- Custom exceptions for duplicate applications, duplicate emails, and missing records.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend application development |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Dependency management |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies for unit tests |
| Postman | REST API testing |
| Git & GitHub | Version control |

## 👥 User Roles

| Candidate | Recruiter |
|---|---|
| Register and Login | Register and Login |
| View Jobs | Create Jobs |
| Apply for Jobs | Update Own Jobs |
| View Own Applications | Delete Own Jobs |
| | View Applications for Own Jobs |
| | Update Application Status |

## 🗄️ Database Design

MySQL is used as the relational database.

The application contains the following main entities:

- **Candidate:** Stores candidate details and login credentials.
- **Recruiter:** Stores recruiter and company details.
- **Job:** Stores job posting information and recruiter relationship.
- **Application:** Stores candidate job applications, application date, and status.

## 🔗 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/candidates/register` | Register candidate |
| POST | `/api/recruiters/register` | Register recruiter |
| POST | `/api/auth/login` | User login |
| GET | `/api/candidates` | Retrieve candidates |
| GET | `/api/jobs` | Retrieve jobs |
| POST | `/api/jobs` | Create job |
| PUT | `/api/jobs/{id}` | Update job |
| DELETE | `/api/jobs/{id}` | Delete job |
| POST | `/api/applications/candidate/{candidateId}/job/{jobId}` | Apply for job |
| GET | `/api/applications/candidate/{candidateId}` | View candidate applications |
| GET | `/api/applications/job/{jobId}` | View job applications |
| PUT | `/api/applications/{applicationId}/status?status={status}` | Update application status |

**Note:** Protected endpoints require a valid JWT token and the appropriate role.

## 🔐 Security Testing

The application has been tested for authentication, role-based authorization, and ownership restrictions.

Examples:
- Unauthorized requests are rejected.
- Candidates cannot view another candidate's applications.
- Recruiters cannot modify jobs created by other recruiters.
- Recruiters cannot view applications belonging to other recruiters' jobs.
- Recruiters cannot update application statuses for jobs owned by other recruiters.

## 🧪 Unit Testing

JUnit 5 and Mockito are used for unit testing the skill-matching service.

- Tested skill-matching functionality.
- All 6 unit tests are passing.

## 📂 Project Structure

The application follows a standard Maven and Spring Boot project layout.

```text
smart-recruitment/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/smart_recruitment/
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java 21 or later
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/Sayali-04/smart-recruitment.git
```

Navigate to the project directory:

```bash
cd smart-recruitment
```

### Step 2: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE smart_recruitment_db;
```

### Step 3: Configure Database Connection

Open `src/main/resources/application.properties` and configure:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smart_recruitment_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Configure the required JWT secret and expiration properties as well.

Replace the placeholders with your local configuration.

**Security Note:** Never commit actual database passwords or JWT secret keys to GitHub.

### Step 4: Run the Application

For Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend application will start at:

```text
http://localhost:8080
```

### Step 5: Run Unit Tests

For Windows:

```bash
mvnw.cmd test
```

### Step 6: Test APIs Using Postman

Use Postman to test the following functionalities:

- Candidate and recruiter registration.
- User login and JWT authentication.
- Job creation and management.
- Candidate job applications.
- Application status management.
- Role-based access and security restrictions.

## 🚀 Future Improvements

- Improve job search and filtering.
- Enhance skill-based job recommendations.
- Add more integration tests.
- Develop a frontend interface in the future.

## 🤝 Contributing

Contributions, suggestions, and feedback are welcome.

If you would like to contribute:

1. Fork the repository.
2. Create a new feature branch.
3. Make your changes.
4. Commit your changes.
5. Push the branch to your fork.
6. Open a Pull Request.

## 📄 License

No license has been specified for this project yet. A license can be added when the project is ready for distribution or external contributions.

---

## 👩‍💻 Author

**Sayali Pawar**

Computer Engineering Graduate

Interested in Java Development and Backend Engineering.

- GitHub: [Sayali-04](https://github.com/Sayali-04)
- LinkedIn: [Sayali Pawar](https://www.linkedin.com/in/sayali-pawar-3015532b5/)

---

⭐ If you find this project interesting, consider giving it a star!
