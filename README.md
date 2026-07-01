# Candidate Data Transformer

A Java-based application that transforms candidate information from multiple sources into a single canonical profile.

This project was developed as part of the Eightfold Engineering Intern Assignment.

---

## Features

- Parse candidate information from a CSV file (Structured Source)
- Parse candidate information from a Resume (PDF/TXT) (Unstructured Source)
- Merge candidate data into one canonical profile
- Remove duplicate emails, phones, and skills
- Calculate confidence scores for extracted fields
- Track provenance (source of each field)
- Generate configurable JSON output
- Export final candidate profile as formatted JSON

---

## Technologies Used

- Java 21
- Maven
- Jackson Databind
- Apache Commons CSV
- Apache PDFBox
- IntelliJ IDEA

---

## Project Structure

```
candidate-transformer
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.eightfold
│   │   │       ├── confidence
│   │   │       ├── config
│   │   │       ├── merger
│   │   │       ├── model
│   │   │       ├── output
│   │   │       ├── parser
│   │   │       └── Main.java
│   │   │
│   │   └── resources
│   │       ├── config
│   │       ├── data
│   │       └── output
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

## Input Sources

### Structured Source

CSV file containing

- Candidate ID
- Name
- Email
- Phone
- Company
- Title

### Unstructured Source

Resume (PDF/TXT) containing

- Name
- Email
- Phone
- Skills
- Experience
- Education

---

## Workflow

```
CSV ------------\
                 \
                  --> Parser
                 /
Resume --------/

        ↓

Normalization

        ↓

Candidate Merger

        ↓

Confidence Calculation

        ↓

Provenance Tracking

        ↓

Configurable JSON Output

        ↓

mergedCandidate.json
```

---

## How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Open Project

Open the project in IntelliJ IDEA.

### Build

Maven downloads all required dependencies automatically.

### Run

Run

```
Main.java
```

---

## Sample Input

### CSV

```
candidateId,fullName,email,phone,currentCompany,currentTitle
1,John Doe,john@example.com,+919876543210,Google,Software Engineer
```

### Resume

```
John Doe

Email: john@example.com

Phone: +91 9876543210

Skills:
Java
Spring Boot
MySQL
Docker
```

---

## Sample Output

```json
{
  "candidateId": "1",
  "fullName": "John Doe",
  "emails": [
    "john@example.com"
  ],
  "phones": [
    "+91 9876543210"
  ],
  "currentCompany": "Google",
  "currentTitle": "Software Engineer",
  "skills": [
    {
      "name": "Java"
    },
    {
      "name": "Spring Boot"
    }
  ],
  "confidenceScores": {
    "fullName": 0.95,
    "emails": 0.98
  },
  "provenance": [
    {
      "field": "fullName",
      "source": "CSV",
      "method": "Merged"
    }
  ]
}
```

---

## Design Decisions

- Separate parser implementations for structured and unstructured sources.
- Merge candidate information into a canonical profile.
- Confidence scores are assigned to each extracted field.
- Provenance records the source of every merged field.
- Output fields are configurable using `config.json`.
- JSON generation is handled using Jackson.

---

## Current Limitations

- Resume parsing expects a consistent resume format.
- Candidate matching currently demonstrates merging using the provided sample data.
- Confidence scores are static values for demonstration purposes.
- OCR is not implemented for scanned/image-based PDF resumes.

---

## Future Improvements

- Automatic candidate matching using email or phone.
- Dynamic confidence calculation.
- Skill normalization and synonym handling.
- OCR support for scanned resumes.
- Support for multiple resume files.

---

## Author

Vemula Bala Sai Kumar

Developed for the Eightfold Engineering Intern Assignment.