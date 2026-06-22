select s.user_id as user_id,
    round(ifnull(sum(action='confirmed')/count(action),0.00),2) as confirmation_rate
    from Signups s
    left join Confirmations c 
    on  s.user_id=c.user_id
    group by s.user_id