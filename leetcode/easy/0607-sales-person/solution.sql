# Write your MySQL query statement below
select distinct s.name
from SalesPerson s
left join Orders o on o.sales_id = s.sales_id
left join Company c on o.com_id = c.com_id

where s.sales_id not in (
    select s.sales_id
    from SalesPerson s left join Orders o
    on s.sales_id = o.sales_id
    inner join Company c on c.com_id = o.com_id
    where c.name = 'RED'
);
