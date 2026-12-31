# Write your MySQL query statement below
select patient_id , patient_name , conditions
from Patients
where conditions like "% DIAB1%" OR conditions like "%DIAB1%"
ORDER BY patient_id asc;