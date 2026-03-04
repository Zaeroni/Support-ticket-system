SELECT * FROM dbo.tickets;

SELECT id, client_name, status, updated_at
FROM dbo.tickets
WHERE id = 1;

SELECT id, status, updated_at
FROM dbo.tickets
WHERE id = 1;

SELECT id, status, closed_at
FROM dbo.tickets
WHERE id = 1;

SELECT DB_NAME() AS current_db;

SELECT id, client_name, status, created_at, updated_at, closed_at
FROM dbo.tickets
ORDER BY id DESC;

SELECT status, COUNT(*) AS total
FROM dbo.tickets
GROUP BY status;


