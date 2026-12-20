with cts as(
    select person_name,
    sum(weight) over(order by turn) as wt
    from Queue
)
select person_name 
    from cts
    where wt<=1000
    order by wt desc 
    limit 1;