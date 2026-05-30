select b.id as Id
    from Weather a 
    join Weather b
    on a.recordDate=date_sub(b.recordDate,interval 1 day)
    where b.temperature>a.temperature;