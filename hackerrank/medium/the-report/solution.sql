/*
Enter your query here.
*/

select 
    case
        when g.Grade < 8 THEN null
        else s.Name
    END as Name,

g.Grade , s.Marks

from Students s
join Grades g

    on s.Marks BETWEEN g.Min_Mark and g.Max_Mark
order by
    g.Grade desc,
    
    CASE when g.Grade >= 8 Then s.Name End asc,
    
    Case when g.Grade < 8 Then s.Marks End asc;
