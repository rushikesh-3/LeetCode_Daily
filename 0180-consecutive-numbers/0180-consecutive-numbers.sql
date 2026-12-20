with cts as(
    select num,
    lead(num) over(order by id) as ld,
    lag(num) over(order by id) as lg
    from Logs
)
select distinct num as ConsecutiveNums 
    from cts
    where lg=num && num=ld;
