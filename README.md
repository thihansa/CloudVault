# ☁️ CloudVault

**A cloud-based file management application powered by Java Spring Boot and Amazon S3.**

CloudVault is a backend application designed to provide simple and reliable cloud file storage and management. Built with Java Spring Boot and the AWS SDK for Java, it integrates with Amazon S3 to perform essential file management operations through RESTful APIs.

The project explores cloud storage integration, AWS services, and backend application development while following a layered architecture for maintainability and scalability.

## 🚀 Features

- **File Upload:** Upload files directly to Amazon S3 through REST APIs.
- **File Listing:** Retrieve a list of files stored in the S3 bucket, including their names, sizes, and last-modified dates.
- **File Download:** Download stored files using their S3 object keys.
- **File Deletion:** Remove files from Amazon S3.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Spring Boot | REST API development |
| Maven | Dependency management and build automation |
| AWS SDK for Java 2.x | AWS service integration |
| Amazon S3 | Cloud object storage |
| AWS CLI | AWS resource and storage management |
| Postman | API testing |

## 🏗️ Architecture

CloudVault follows a layered architecture to separate API handling, business logic, and AWS integration.

```text
Client (Postman)
       |
       v
  FileController
       |
       v
   FileService
       |
       v
  FileServiceImpl
       |
       v
    S3Service
       |
       v
   Amazon S3
```

## ⚙️ Getting Started

### Prerequisites

- Java 21 or later
- Maven
- An AWS account
- AWS CLI
- An Amazon S3 bucket
- An IAM user or role with the required S3 permissions

### AWS Configuration

1. Create an S3 bucket in your preferred AWS region.
2. Configure an IAM identity with the necessary S3 permissions.
3. Configure AWS CLI credentials locally.

For local development, configure a named AWS CLI profile:

```bash
aws configure --profile cloudvault
```

Provide your AWS access key, secret access key, region, and output format when prompted.

### Application Configuration

Configure the following properties in `application.yml`:

```yaml
spring:
  application:
    name: cloudvault

server:
  port: 8080

cloudvault:
  aws:
    region: ap-south-1
    bucket-name: your-s3-bucket-name
    profile: cloudvault
```

**Security note:** Never commit AWS access keys, secret keys, or other sensitive credentials to the repository.

### Run the Application

Clone the repository:

```bash
git clone <your-repository-url>
```

Navigate to the project directory:

```bash
cd CloudVault
```

Run the application:

```bash
./mvnw spring-boot:run
```

The application will be available at:

```text
http://localhost:8080
```

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/files/upload` | Upload a file |
| GET | `/api/v1/files` | Retrieve all files |
| GET | `/api/v1/files/download/{objectKey}` | Download a file |
| DELETE | `/api/v1/files/{objectKey}` | Delete a file |

### File Upload

Send a POST request to:

```text
/api/v1/files/upload
```

Use `multipart/form-data` with a field named `file`.

### File Listing

Send a GET request to:

```text
/api/v1/files
```

Returns file details including the original filename, S3 object key, file size, and last-modified timestamp.

### File Download

Send a GET request to:

```text
/api/v1/files/download/{objectKey}
```

### File Deletion

Send a DELETE request to:

```text
/api/v1/files/{objectKey}
```

## 🔮 Future Enhancements

The following features are planned for future development:

- PostgreSQL integration for file metadata management.
- User registration and authentication using Spring Security and JWT.
- User-specific file management.
- Secure file sharing using pre-signed S3 URLs.
- File validation and improved exception handling.
- S3 versioning and multipart uploads.
- Next.js frontend dashboard.
- Dockerization and AWS deployment.
- Automated testing and CI/CD integration.

## 🎯 Project Goals

CloudVault was developed as a hands-on project to gain practical experience with:

- Integrating Java Spring Boot applications with AWS.
- Working with Amazon S3 and cloud object storage.
- Using the AWS SDK for Java.
- Designing and implementing RESTful APIs.
- Applying layered architecture and separation of concerns.
- Managing AWS resources and permissions securely.

---

**CloudVault – Your files, securely stored in the cloud.** ☁️
