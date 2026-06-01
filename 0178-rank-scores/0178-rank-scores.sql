select score as score ,
    dense_rank() over (order by score desc) as 'rank'
    from  Scores ;