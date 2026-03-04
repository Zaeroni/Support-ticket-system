# Support Ticket System

A console based support ticket management system built with Java, JDBC, and Microsoft SQL Server (Dockerized).

## Overview

This project demonstrates a layered backend architecture using:

- Java 17
- Maven
- JDBC
- Microsoft SQL Server 2022 (Docker)
- Repository pattern
- Enum-based domain validation
- SQL CHECK constraints

The system allows users to:

- Create support tickets
- List tickets
- View ticket by ID
- Update ticket status
- Close tickets

Data is persisted in a relational database and validated at both the application and database levels.

---

## Database Design

Table: dbo.tickets

Columns:

- id (BIGINT, Identity, Primary Key)
- client_name (VARCHAR)
- email (VARCHAR)
- category (VARCHAR)
- priority (VARCHAR)
- status (VARCHAR with CHECK constraint)
- summary (VARCHAR)
- details (VARCHAR)
- created_at (DATETIME2)
- updated_at (DATETIME2)
- closed_at (DATETIME2)

Status is restricted to:

OPEN  
IN_PROGRESS  
CLOSED  

---

## Validation Layers

Application Layer:
- Java enum enforces valid status values.

Database Layer:
- SQL CHECK constraint prevents invalid status insertion.

---

## How to Run

1. Start Docker SQL Server container.
2. Run schema.sql to create database and tables.
3. Update DB.java if needed.
4. Run Main.java.

---

## Example SQL Verification

```sql
SELECT id, status, updated_at, closed_at
FROM dbo.tickets;