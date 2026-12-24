# Write your MySQL query statement below
(select u.name as results
from MovieRating mr 
left join Users u
on u.user_id = mr.user_id
GROUP BY u.user_id, u.name
order by COUNT(*) desc ,u.name asc
limit 1
)
union all
(
    select m.title as results
    from MovieRating mr join Movies m
    on mr.movie_id = m.movie_id
    WHERE mr.created_at >= '2020-02-01'
      AND mr.created_at <  '2020-03-01'
    group by m.movie_id, m.title
    order by avg(mr.rating) desc , m.title asc
    limit 1
);