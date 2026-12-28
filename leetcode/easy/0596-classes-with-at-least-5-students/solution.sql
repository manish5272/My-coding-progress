# Write your MySQL query statement below
select class
from Courses
group by class
order by count(student) desc
limit 1;