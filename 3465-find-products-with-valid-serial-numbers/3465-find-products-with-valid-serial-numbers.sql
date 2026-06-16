SELECT product_id, product_name, description
FROM Products
WHERE REGEXP_like( description,
    '\\bSN[0-9]{4}-[0-9]{4}\\b' ,'c') order by product_id;