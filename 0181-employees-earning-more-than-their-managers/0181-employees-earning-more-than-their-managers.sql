SELECT a1.name AS 'Employee'
    FROM Employee a1
    join Employee a2
    on a1.managerId  = a2.id
    where  a1.salary>a2.salary