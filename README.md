# Smart Recruitment & Job Matching Platform

## About the Project

Smart Recruitment & Job Matching Platform is a backend web application developed using Java and Spring Boot. It is designed to simplify the recruitment process by connecting candidates with recruiters through job postings, job applications and skill-based job matching.

The application provides separate roles for Candidates and Recruiters. Candidates can view available jobs and apply for suitable opportunities, while recruiters can manage job postings and track applications.

The project focuses on REST API development, authentication, authorization, database management and secure backend development.

**Project Status:** Ongoing

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend application development |
| Spring Security | Application security |
| JWT | User authentication |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Relational database |
| Maven | Dependency management |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies for unit tests |
| Postman | REST API testing |
| Git & GitHub | Version control |

## Features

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
- Update and delete their own job postings.
- View applications received for their jobs.
- Update application status.

### 3. Job Management
- Create, retrieve, update and delete job postings.
- Store job details such as job title, company name, location, description, required skills and salary.
- Restrict job modifications to the recruiter who created the job.

### 4. Job Application Management
- Candidates can apply for available jobs.
- Prevent duplicate applications.
- Store application date and status.
- Candidates can access only their own applications.
- Recruiters can access applications for their own job postings.

### 5. Skill-Based Job Matching
- Compare candidate skills with job-required skills.
- Calculate a skill matching percentage.
- Help identify jobs that match a candidate's technical skills.

### 6. Authentication and Authorization
- JWT-based authentication.
- Role-based access control for Candidates and Recruiters.
- Password encryption using BCrypt.
- Secure REST API endpoints.
- Ownership validation to prevent unauthorized access.

### 7. Exception Handling and Validation
- Input validation using Jakarta Validation.
- Global exception handling.
- Custom exceptions for duplicate applications, duplicate emails and missing records.

## User Roles

| Candidate | Recruiter |
|---|---|
| Register and Login | Register and Login |
| View Jobs | Create Jobs |
| Apply for Jobs | Update Own Jobs |
| View Own Applications | Delete Own Jobs |
| | View Applications for Own Jobs |
| | Update Application Status |

## Database Design

MySQL is used as the relational database.

The application contains the following main entities:

- **Candidate:** Stores candidate details and login credentials.
- **Recruiter:** Stores recruiter and company details.
- **Job:** Stores job posting information and recruiter relationship.
- **Application:** Stores candidate job applications, application date and status.

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/candidates/register` | Register candidate |
| POST | `/api/recruiters/register` | Register recruiter |
| POST | `/api/auth/login` | Login |
| GET | `/api/candidates` | Retrieve candidates |
| GET | `/api/jobs` | Retrieve jobs |
| POST | `/api/jobs` | Create job |
| PUT | `/api/jobs/{id}` | Update job |
| DELETE | `/api/jobs/{id}` | Delete job |
| POST | `/api/applications/candidate/{candidateId}/job/{jobId}` | Apply for job |
| GET | `/api/applications/candidate/{candidateId}` | View candidate applications |
| GET | `/api/applications/job/{jobId}` | View job applications |

**Note:** Protected endpoints require a valid JWT token and the appropriate role. Additional application endpoints may be added as development continues.

## Security Testing

The application has been tested for authentication, role-based authorization and ownership restrictions.

Examples:
- Unauthorized requests are rejected.
- Candidates cannot view another candidate's applications.
- Recruiters cannot modify jobs created by other recruiters.
- Recruiters cannot view applications belonging to other recruiters' jobs.

## Unit Testing

JUnit 5 and Mockito are used for unit testing the skill-matching service.

## How to Run the Project

### Prerequisites
- Java 21 or later
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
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

Use your own database credentials. Never upload actual passwords or secret keys to GitHub.

### Step 4: Run the Application

For Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend application will run at:

`http://localhost:8080`

### Step 5: Test APIs Using Postman

Use Postman to test:
- Candidate and recruiter registration.
- User login and JWT authentication.
- Job creation and management.
- Candidate job applications.
- Application status management.
- Role-based access and security restrictions.

## Future Enhancements

- Complete remaining backend functionality and testing.
- Create a Postman collection for API documentation.
- Improve job search and filtering.
- Enhance skill-based job recommendations.
- Add more integration tests.

## Author

**Sayali Pawar**

Computer Engineering Graduate

Interested in Java Development and Backend Engineering.
