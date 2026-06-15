with cts as(
    select * ,
    row_number() over(partition by customer_id order by order_date) as rn
    from Delivery
)
Select round(100*(sum(
    case 
        when order_date = customer_pref_delivery_date then 1
        else 0
        end
)/count(*)),2) as immediate_percentage from cts where rn=1;