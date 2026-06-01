with ranked as(
    select *,dense_rank() over(partition by departmentId order by salary desc) as rn from Employee
)
select d.name as Department,
    e.name as Employee ,
    e.salary as Salary
    from Employee e
    join Department d
    on e.departmentId = d.id
    where (e.departmentId ,e.salary) in (
        select departmentId ,salary
        from ranked where rn between 1 and 3
    )