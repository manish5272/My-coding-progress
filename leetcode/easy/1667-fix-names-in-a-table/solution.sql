# Write your MySQL query statement below
select user_id , Concat ( UPPER(LEFT(name,1)) , Lower(substring(name,2) )) as name 
from Users
ORDER BY user_id;