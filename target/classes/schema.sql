-- Create DB if it doesn't exist
IF DB_ID('supportdesk') IS NULL
BEGIN
    EXEC('CREATE DATABASE supportdesk');
END;

-- Switch database
USE supportdesk;

-- Create table if it doesn't exist
IF OBJECT_ID('dbo.tickets', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.tickets (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        client_name VARCHAR(100) NOT NULL,
        email VARCHAR(120) NULL,
        category VARCHAR(60) NOT NULL,
        priority VARCHAR(10) NOT NULL,
        status VARCHAR(15) NOT NULL,
        summary VARCHAR(255) NOT NULL,
        details VARCHAR(MAX) NULL,
        created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
        updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
        closed_at DATETIME2 NULL
    );
END;