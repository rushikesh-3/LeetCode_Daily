with ranked as(
    select *,
        dense_rank() over(
            partition by departmentId 
            order by salary desc
            ) as rn 
        from Employee
)
select d.name as Department,
    r.name as Employee ,
    r.salary as Salary
    from ranked r
    join Department d
    on r.departmentId = d.id
    where rn<=3