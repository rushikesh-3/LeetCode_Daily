with cts as(
    select d.name  as Department ,
    e.name as Employee ,
    e.salary as Salary ,
    dense_rank() over(partition by e.departmentId  order by e.salary desc) as rn
    from Employee  e
    join Department  d
    on e.departmentId =d.id
)
select Department,
    Employee,
    Salary from cts where rn<=3;