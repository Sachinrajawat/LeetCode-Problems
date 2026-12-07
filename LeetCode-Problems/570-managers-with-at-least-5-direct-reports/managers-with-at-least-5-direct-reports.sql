# Write your MySQL query statement below
select e.name from employee e
join (
    select managerId from employee
    where managerId is not null
    group by managerid
    having count(*)>=5
) m on e.id=m.managerId;