select p.firstName,
    p.lastName ,
    a.city,
    ifnull(a.state,null) as state 
    from Person p 
    left join Address a 
    on p.personId =a.personId ;