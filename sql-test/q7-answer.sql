select o.customer_id, c.name as customer_name, sum(oi.unit_price * oi.quantity) total_spending
from customers c
join orders o on c.id = o.customer_id
join order_items oi on o.id = oi.order_id
where o.status = 'COMPLETED'
group by customer_id, c.name
having sum(oi.unit_price * oi.quantity) > 1000000;