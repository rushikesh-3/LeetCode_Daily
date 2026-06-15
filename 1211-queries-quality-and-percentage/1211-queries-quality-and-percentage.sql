SELECT query_name as query_name,
    round(avg(1.0*rating/position),2) as quality ,
    round(100*avg(rating<3),2) as poor_query_percentage
    from Queries group by query_name;


-- SELECT
--     query_name,
--     ROUND(AVG(position / rating), 2) AS quality,
--     ROUND(
--         100 * AVG(rating < 3),
--         2
--     ) AS poor_query_percentage
-- FROM Queries
-- GROUP BY query_name;