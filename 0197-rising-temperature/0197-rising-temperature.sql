select w1.id as id
    from Weather w1
    join Weather w2
    where DateDiff(w1.recordDate ,w2.recordDate )=1
    && w1.temperature >w2.temperature 
