# Consecutive Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Table: `Logs`

```
+-------------+---------+
| Column Name | Type |
+-------------+---------+
| id | int |
| num | varchar |
+-------------+---------+
In SQL, id is the primary key for this table.
id is an autoincrement column starting from 1.

```

 

Find all numbers that appear at least three times consecutively.

Return the result table in **any order**.

The result format is in the following example.

 

 **Example 1:** 

```
Input: 
Logs table:
+----+-----+
| id | num |
+----+-----+
| 1 | 1 |
| 2 | 1 |
| 3 | 1 |
| 4 | 2 |
| 5 | 1 |
| 6 | 2 |
| 7 | 2 |
+----+-----+
Output: 
+-----------------+
| ConsecutiveNums |
+-----------------+
| 1 |
+-----------------+
Explanation: 1 is the only number that appears consecutively for at least three times.

```

## Solution

**Language:** SQL  
**Runtime:** 476 ms (beats 81.79%)  
**Memory:** 0B (beats 100.00%)  
**Submitted:** 2026-12-23T13:00:11.961Z  

```sql
select distinct l1.num as ConsecutiveNums 
from Logs l1 
join Logs l2
on l1.id = l2.id - 1 and l1.num = l2.num
join Logs l3
on l2.id = l3.id - 1 and l2.num = l3.num; 

```

---

[View on LeetCode](https://leetcode.com/problems/consecutive-numbers/)