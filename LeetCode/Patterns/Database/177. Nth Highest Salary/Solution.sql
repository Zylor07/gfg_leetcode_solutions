CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.
      
SELECT (
    SELECT DISTINCT salary
    FROM(
        SELECT salary,
                DENSE_RANK() OVER(ORDER BY SALARY DESC)
                AS rnk
        FROM Employee
    )ranked
    WHERE rnk=N


)

  );
END