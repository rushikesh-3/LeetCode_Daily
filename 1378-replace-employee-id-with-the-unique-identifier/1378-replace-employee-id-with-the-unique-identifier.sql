# Write your MySQL query statement below
select ifnull(e.unique_id,null) as unique_id , ee.name from Employees ee
left join EmployeeUNI e on e.id=ee.id