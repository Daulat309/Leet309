# Write your MySQL query statement below
select p.name
from SalesPerson p
where p.sales_id not in(
    select o.sales_id
    from Company c
    join Orders o
    on c.com_id=o.com_id
    where c.name = "RED"
);