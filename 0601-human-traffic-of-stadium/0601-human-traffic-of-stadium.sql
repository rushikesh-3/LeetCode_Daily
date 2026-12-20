with cts as(
    select *,
    lag(people,2) over(order by id) as lg2,
    lag(people) over(order by id) as lg1,
    lead(people,2) over(order by id) as ld2,
    lead(people) over(order by id) as ld1
    from Stadium
)
select id,
    visit_date,
    people
    from cts
    where people>=100 and
    (
        (lg2>=100 && lg1>=100)
        or
        (lg1>=100 && ld1>=100)
        or
        (ld1>=100 && ld2>=100)
    )
    order by visit_date 