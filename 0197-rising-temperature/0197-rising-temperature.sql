with cts as (
    select id,
    temperature as cur,
    recordDate ,
    lag(temperature) over(order by recordDate ) as lg,
    lag(recordDate ) over(order by recordDate ) as pd
    from Weather
)
select id from cts
where lg<cur && datediff(recordDate ,pd)=1;