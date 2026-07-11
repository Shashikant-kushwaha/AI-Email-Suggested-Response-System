# AI Email Suggested Response System

## Project Overview

This project is an AI-powered Email Suggested Response System developed in Java.

The system takes an incoming email, searches a dataset of previously answered emails, retrieves the most relevant email, generates a professional response using a Large Language Model (LLM), and evaluates the quality of the generated response.

---

## Features

- Email dataset stored in JSON format
- Retrieval of the most similar email
- AI-generated email response using OpenRouter LLM
- Response evaluation using custom accuracy metrics
- JSON report generation
- End-to-End execution

---

## Project Structure

```
src
│
├── model
│     ├── EmailPair.java
│     └── EvaluationResult.java
│
├── service
│     ├── DatasetService.java
│     ├── RetrievalService.java
│     ├── AIService.java
│     ├── EvaluationService.java
│     └── LLMEvaluationService.java
│
├── evaluation
│     └── AccuracyCalculator.java
│
├── util
│     ├── ConfigUtil.java
│     ├── JsonUtil.java
│     └── OutputWriter.java
│
├── resources
│     ├── emails.json
│     └── config.properties
│
└── Main.java
```

---

## Dataset

The dataset consists of 30 manually created email-response pairs.

Categories include:

- Password Reset
- Login Issues
- Leave Requests
- Meetings
- Application Errors
- VPN Support
- Salary Queries
- HR Questions
- Account Management
- Job Applications

The dataset is synthetic but designed to represent common workplace support emails.

---

## Response Generation

The system follows a Retrieval-Augmented Generation (RAG) approach.

Workflow:

1. User enters an email.
2. RetrievalService finds the most similar email.
3. Previous email and reply are sent to the LLM.
4. OpenRouter generates a professional response.

Model Used:

- OpenRouter
- Google Gemma

---

## Evaluation Method

The generated response is evaluated using three metrics.

### 1. Similarity Score

Measures similarity between expected and generated responses.

### 2. Keyword Score

Measures how many important keywords are preserved.

### 3. Length Score

Ensures the generated response is not too short or excessively long.

Overall Score:

```
Overall Score =
40% Similarity
+40% Keyword Score
+20% Length Score
```

---

## Sample Output

Incoming Email

```
Hi Team, I forgot my account password.
```

Generated Reply

```
Hello,

To regain access to your account, please use the Forgot Password link on the login page to set a new password.
```

Evaluation

```
Similarity Score : 29

Keyword Score : 67

Length Score : 45

Overall Score : 45.2
```

---

## Technologies Used

- Java 17
- Maven
- Jackson
- OkHttp
- OpenRouter API

---

## How to Run

Clone the repository

```
git clone <repository-url>
```

Open the project in IntelliJ IDEA.

Install Maven dependencies.

Add your OpenRouter API key inside

```
src/main/resources/config.properties
```

Run

```
Main.java
```

---

## Output

The application displays:

- Incoming Email
- Retrieved Email
- Expected Reply
- Generated Reply
- Evaluation Scores

It also generates:

```
output.json
```

---

## Limitations

The current evaluation uses lexical similarity and keyword overlap.

Semantically correct responses with different wording may receive lower scores.

Future improvements can include:

- Sentence embeddings
- BERTScore
- LLM-as-a-Judge
- Vector Database

---

## AI Tools Used

This project was developed with assistance from ChatGPT for:

- Project planning
- Code generation
- Refactoring
- Documentation
- Debugging