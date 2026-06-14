SELECT DATE_FORMAT(trans_date, '%Y-%m') as `month`,
    country as country,
    count(*) as trans_count,
    count(
        case 
            when state <>'declined' then 1
            else null end
            ) as approved_count,
    sum(amount) as trans_total_amount,
    sum(amount)-sum(ifnull(
        case 
            when state ='declined' then amount
            else null end,0
    )) as approved_total_amount
    from Transactions
    GROUP BY DATE_FORMAT(trans_date, '%Y-%m'),country
