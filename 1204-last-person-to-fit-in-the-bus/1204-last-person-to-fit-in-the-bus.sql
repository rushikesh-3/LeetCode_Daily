with cts as (
    select person_name ,
        sum(weight) over (order by turn) as we
        from Queue 
)
select person_name from cts
where we<=1000 order by we desc limit 1;