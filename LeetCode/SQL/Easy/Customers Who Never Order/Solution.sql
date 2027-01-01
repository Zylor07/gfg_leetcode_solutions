# Write your MySQL query statement below
SELECT c.name As Customers 
FROM Customers c
LEFT JOIN orders o ON c.id=o.CustomerID
WHERE o.CustomerID IS NULL;