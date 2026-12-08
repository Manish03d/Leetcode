select MAX(salary) as SecondHighestSalary
From Employee
Where salary <(select MAX(salary) From Employee);