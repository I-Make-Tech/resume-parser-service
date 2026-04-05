# Resume Parser Service

A microservice component of the Folio project that transforms PDF resumes into structured text data for generating live portfolio websites.

## Overview

The Resume Parser Service is a Spring Boot-based microservice designed to extract textual content from PDF resume files. It serves as a critical backend component in the Folio ecosystem, enabling users to upload their resumes and automatically generate professional portfolio sites.

## Features

- **PDF Text Extraction**: Utilizes Apache Tika for robust text extraction from PDF documents
- **RESTful API**: Simple REST endpoints for resume upload and processing
- **Spring Boot Integration**: Built with Spring Boot for easy deployment and scalability
- **Error Handling**: Comprehensive error handling for file processing failures

## Technology Stack

- **Java 17**
- **Spring Boot 3.3.5**
- **Apache Tika 2.9.2** for PDF parsing
- **Gradle** for build management

## Prerequisites

- Java 17 or higher
- Gradle 7.0+ (or use the included Gradle wrapper)

## Installation

1. Clone the repository:
   ```bash
   git clone git@github.com:I-Make-Tech/resume-parser-service.git
   cd resume-parser-service
   ```

2. Build the project:
   ```bash
   ./gradlew build
   ```

## Running the Service

Start the service using Gradle:

```bash
./gradlew bootRun
```

The service will start on port 8081 by default.

## API Endpoints

### GET /resume/test
Returns a simple test message to verify the service is running.


### POST /resume/upload
Uploads a PDF resume and extracts its text content.

**Parameters:**
- `file` (multipart/form-data): The PDF file to process

**Response:**
```json
{
  "filename": "resume.pdf",
  "extractedText": "Extracted text content from the PDF..."
}
```

**Error Response:**
- 500 Internal Server Error if text extraction fails

## Usage

1. Start the service as described above
2. Use a tool like curl or Postman to upload a PDF:

   ```bash
   curl -X POST -F "file=@resume.pdf" http://localhost:8081/resume/upload
   ```

3. The service returns the filename and extracted text, which can then be processed by other Folio components to generate the portfolio site.

## Integration with Folio

This service is part of the larger Folio project, which aims to automatically create live portfolio websites from user resumes. The extracted text from this service feeds into downstream processing for content analysis, template generation, and site deployment.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request