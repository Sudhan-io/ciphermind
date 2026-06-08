# CipherMind

## Project Title

AI-powered cognite pattern analysis system

## Project Overview

CipherMind is an AI-powered reflective journaling and cognitive analysis platform designed to help users record their thoughts, emotions, and experiences while receiving meaningful insights through artificial intelligence.

The system combines secure user management, thought storage, and AI-driven analysis to help users better understand patterns in their thinking, emotional states, and personal growth over time.

---

## Problem Statement

Many individuals maintain journals or personal notes to reflect on their experiences and emotions. However, traditional journaling systems only store information and do not help users extract meaningful insights from their thoughts.

There is a need for an intelligent platform that can securely store personal reflections and leverage artificial intelligence to analyze emotional patterns, summarize thoughts, identify recurring themes, and provide actionable insights for self-improvement.

---

## Project Objectives

* Develop a secure user authentication system.
* Enable users to record and manage personal thoughts and reflections.
* Analyze journal entries using artificial intelligence.
* Detect emotional and behavioral patterns over time.
* Provide personalized insights and recommendations.
* Maintain user privacy and data security.
* Create an intuitive and scalable platform for reflective growth.

---

## Features

### Current Features

* User Registration
* Email Validation
* BCrypt Password Hashing
* Spring Boot REST APIs
* MySQL Database Integration

### Planned Features

* User Login
* JWT Authentication
* Thought Submission System
* Thought History Management
* AI-Based Sentiment Analysis
* Emotion Detection
* Insight Generation
* Analytics Dashboard
* Thought Search and Filtering

---
## Module List

### 1. User Management Module

Responsible for user registration, authentication, profile management, and account security.

#### Functions

* User Registration
* User Login
* Password Encryption (BCrypt)
* JWT Authentication
* User Profile Management

---

### 2. Thought Management Module

Allows users to create, update, delete, and organize personal thoughts and journal entries.

#### Functions

* Create Thought Entry
* Edit Thought Entry
* Delete Thought Entry
* View Thought History
* Search Thoughts

---

### 3. AI Analysis Module

Processes user thoughts using AI models to extract insights and emotional patterns.

#### Functions

* Sentiment Analysis
* Emotion Detection
* Thought Summarization
* Theme Extraction
* Behavioral Pattern Recognition

---

### 4. Insight Generation Module

Converts AI analysis results into understandable recommendations and observations.

#### Functions

* Personal Insights
* Growth Recommendations
* Pattern Identification
* Reflection Suggestions

---

### 5. Analytics Module

Visualizes user progress and emotional trends over time.

#### Functions

* Mood Trends
* Activity Statistics
* Reflection Frequency
* Emotional Distribution
* Growth Tracking

---

### 6. Security Module

Ensures data privacy and secure access.

#### Functions

* Password Hashing
* Authentication
* Authorization
* Secure API Access
* Session Management

---

### 7. Administration Module (Future Scope)

#### Functions

* User Monitoring
* System Analytics
* Usage Reports
* AI Model Monitoring

## System Use Case Diagram

The following diagram illustrates interactions between the User, AI Engine, and Administrator within the CipherMind system.

![CipherMind Use Case Diagram](diagrams/use-case-diagram.png)

## Database Table List

| Table Name | Description |
|------------|-------------|
| users | Stores user account and authentication information |
| thoughts | Stores journal entries, reflections, and thoughts created by users |
| analyses | Stores AI-generated sentiment analysis and summaries |
| insights | Stores personalized recommendations and insights generated from analyses |
| emotions | Stores detected emotions and their intensity levels |
| user_statistics | Stores aggregated user activity and analytics data |
| tags | Stores categories and labels for organizing thoughts |
| thought_tags | Junction table used to establish a many-to-many relationship between thoughts and tags |

## ER Diagram 
![CipherMind ER Diagram](diagrams/ER_diagram.png)

## System Architecture

Client Application

↓

REST API (Spring Boot)

↓

Service Layer

↓

Repository Layer

↓

MySQL Database

↓

AI Analysis Engine

---

## Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* Maven

### Database

* MySQL

### Tools

* VS Code
* Postman
* Git
* GitHub

### Future Integration

* Gemini API / OpenAI API
* React Frontend

---

## Current Progress

* Backend Foundation Completed
* Database Connectivity Implemented
* Registration Module Implemented
* Password Hashing Implemented
* Authentication Module In Progress

---

## Future Enhancements

* JWT-Based Authentication
* AI-Powered Thought Analysis
* Mood Tracking
* Cognitive Pattern Recognition
* Personalized Recommendations
* Data Visualization Dashboard
* Multi-Device Synchronization

---

## Author

Sudhan

---

## License

MIT License
