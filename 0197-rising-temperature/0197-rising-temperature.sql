select a1.id from Weather a1
join Weather a2
on date_sub(a1.recordDate,interval 1 day)=a2.recordDate
and a1.temperature>a2.temperature