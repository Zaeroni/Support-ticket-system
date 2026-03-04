SELECT name
FROM sys.check_constraints
WHERE name = 'CK_Tickets_Status';

INSERT INTO dbo.tickets
(client_name, email, category, priority, status, summary, details)
VALUES
('Test Person', 'test@test.com', 'Tech', 'MEDIUM', 'BAD_STATUS', 'Test', 'Test');
