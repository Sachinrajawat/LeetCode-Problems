# Write your MySQL query statement below
select distinct l1.num as consecutiveNums from logs l1
join logs as l2 on l2.id=l1.id+1 and l1.num=l2.num
join logs as l3 on l3.id=l2.id+1 and l2.num=l3.num;