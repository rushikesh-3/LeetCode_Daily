SELECT e.name AS name,
    b.bonus AS bonus
    FROM Employee e
    Left join Bonus b
    on e.empId=b.empId
    where b.bonus < 1000 or b.empId is null;