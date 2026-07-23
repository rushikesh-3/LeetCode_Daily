select distinct num as ConsecutiveNums 
    from(
        select num,
            lead(num,1) over(order by id) n1,
            lag(num,1) over(order by id) n2
            from Logs
    )t where num=n1 and num=n2