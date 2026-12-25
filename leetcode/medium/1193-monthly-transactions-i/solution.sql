# Write your MySQL query statement below
SELECT DATE_FORMAT(trans_date,'%Y-%m') as month, country , count(*) as trans_count , sum(state ='approved') as approved_count, sum(amount) as trans_total_amount,
sum( CASE WHEN state = 'approved' THEN amount else 0 END) AS approved_total_amount
FROM Transactions
group by month,country;