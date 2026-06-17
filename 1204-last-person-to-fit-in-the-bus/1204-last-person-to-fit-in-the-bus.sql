with cts as(
    select *,
    sum(weight)over ( order by turn) as wei
    from Queue 
)
select person_name from cts
where wei<=1000 order by wei desc limit 1;