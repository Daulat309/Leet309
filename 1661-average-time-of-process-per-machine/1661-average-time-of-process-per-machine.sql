SELECT a.machine_id AS machine_id, round(sum(b.timestamp-a.timestamp)/count(*),3) AS processing_time
    FROM Activity a
    JOIN Activity b
        ON a.machine_id = b.machine_id
        and a.process_id = b.process_id
        AND a.activity_type = 'start' and b.activity_type = 'end'
GROUP BY a.machine_id
order by machine_id asc;