# Write your MySQL query statement below
SELECT s.score,
         (SELECT COUNT(DISTINCT score)
         FROM scores
         WHERE score>s.score)+1 AS 'rank'
FROM scores s
ORDER BY s.score DESC;