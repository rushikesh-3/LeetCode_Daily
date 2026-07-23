CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      select (
        select salary from
            (
                select distinct salary,
                    dense_rank() over(order by salary desc) rn
                    from Employee
            )t where rn = N
      ) 

  );
END