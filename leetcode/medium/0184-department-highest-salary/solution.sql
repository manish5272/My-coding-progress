# Write your MySQL query statement below
select d.name as Department , e.name as Employee , e.salary
from Employee e 
join Department d
on e.departmentId = d.id
where (e.departmentId,e.salary) IN (

    select departmentId, Max(salary)
    from Employee
    Group by departmentId

);

