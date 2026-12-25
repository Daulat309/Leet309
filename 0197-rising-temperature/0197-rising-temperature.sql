# Write your MySQL query statement below
SELECT today.id
FROM Weather yesterday 
JOIN Weather today on DATEDIFF(today.recordDate,yesterday.recordDate) = 1
where today.temperature > yesterday.temperature
;