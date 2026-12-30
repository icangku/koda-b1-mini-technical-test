with completed as(
    select p.id, p.name as product_name, p.category, sum(oi.quantity) total_sold from orders o
    join order_items oi on o.id = oi.order_id
    join products p on oi.product_id = p.id
    where status = 'COMPLETED' -- status completed only
    group by p.category, p.name, oi.product_id, p.id
    order by p.category, p.id
)
-- select category, product_name, max(total_sold) total_sold from (
--
-- group by category, product_name;
select category, product_name, total_sold
from (select category, product_name, max(total_sold) total_sold from completed group by category, product_name, completed.id order by completed.category, completed.id)




