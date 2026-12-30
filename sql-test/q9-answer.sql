select c.id, c.name as customer_name
from orders o
right join customers c on o.customer_id = c.id
where (o.status = 'CANCELLED' or o.status = 'PENDING')
or customer_id is null
group by c.id, c.name
order by c.id;

-- select id from customers where not exists(select 1 from orders);
