# Write your MySQL query statement below
select x, y, z, 
if(x+y>z and X+z>y and y+z>x, 'Yes', 'No') as triangle
from triangle;