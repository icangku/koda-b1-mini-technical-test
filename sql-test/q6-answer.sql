select o.id as order_id, c.name as customer_name, sum(oi.unit_price * oi.quantity) as total_amount
from public.customers c
join public.orders o on c.id = o.customer_id
join public.order_items oi on o.id = oi.order_id
group by o.id, c.name
order by o.id, c.name;