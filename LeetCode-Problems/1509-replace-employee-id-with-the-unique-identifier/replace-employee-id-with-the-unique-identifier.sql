# Write your MySQL query statement below
select em.unique_id, e.name from employees as e
left join employeeUNI as em on em.id=e.id;