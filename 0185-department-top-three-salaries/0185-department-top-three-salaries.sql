Select Department ,
Employee ,
Salary
from (
    select d.name as Department,
    e.name as Employee ,
    e.salary as Salary,
    dense_rank() over(partition by  e.departmentId 
    order by salary desc) as rk
    from Employee e
    join Department d
    on e.departmentId = d.id
)x where rk<=3 order by Department asc,salary desc;