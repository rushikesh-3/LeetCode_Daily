WITH low AS (
    SELECT 'Low Salary' AS category, COUNT(*) AS accounts_count
    FROM Accounts
    WHERE income < 20000
),
avg_sal AS (
    SELECT 'Average Salary' AS category, COUNT(*) AS accounts_count
    FROM Accounts
    WHERE income BETWEEN 20000 AND 50000
),
high AS (
    SELECT 'High Salary' AS category, COUNT(*) AS accounts_count
    FROM Accounts
    WHERE income > 50000
)
SELECT * FROM low
UNION ALL
SELECT * FROM avg_sal
UNION ALL
SELECT * FROM high;