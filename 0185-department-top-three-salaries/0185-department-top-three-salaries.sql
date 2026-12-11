with rnkemp as(
    select
    d.name as Department,
    e.name as Employee,
    e.salary as Salary,
    dense_rank() over (
        partition by e.departmentid
        order by e.salary desc
    ) as rnk
    from Employee e
    join Department d
        on e.departmentId = d.id
)

select Department, Employee, Salary
from rnkemp where rnk<=3;