with cts as (
    select d.name as dname,
        e.name as ename ,
        salary ,
        rank() over(partition by d.name order by salary desc) as rn
        from Employee e 
        left join Department d
        ON e.departmentId = d.id

)
select dname as Department ,
    ename as Employee ,
    salary as Salary
    from cts where rn=1;
