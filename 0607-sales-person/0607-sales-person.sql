select name from SalesPerson
    where sales_id not in(
        select sales_id from orders where com_id not in(
            select com_id from Company where name not like "RED"
        )
    )