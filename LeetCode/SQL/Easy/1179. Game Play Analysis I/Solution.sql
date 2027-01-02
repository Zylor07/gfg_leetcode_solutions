# Write your MySQL query statement below
select player_id, MIN(event_date) as first_login
From Activity
Group BY player_id;