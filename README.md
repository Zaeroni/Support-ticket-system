# Support Ticket System

A command line support ticket management system built with Java and SQL Server.

This application allows users to create, update, view, and close support tickets while storing ticket data in a relational database. The project demonstrates how Java applications interact with databases using JDBC.

## Features

- Create new support tickets
- Update ticket status (OPEN, IN_PROGRESS, CLOSED)
- Retrieve tickets by ID
- View all tickets
- Close support tickets
- Persistent storage using SQL Server

## Technologies Used

- Java
- JDBC
- SQL Server
- Maven

## Project Structure

Ticket – Data model representing a support ticket  
TicketRepo – Handles database operations  
DB – Manages database connections  
Main – Command line interface for interacting with the system  
schema.sql – SQL script used to create the database schema

## How to Run

1. Create the database using `schema.sql`
2. Update database connection details in `DB.java`
3. Run the application from `Main.java`
4. Use the CLI menu to create and manage tickets
