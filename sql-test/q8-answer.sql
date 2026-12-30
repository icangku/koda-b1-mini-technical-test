select id as product_id, name product_name, price
from products
where price > (SELECT AVG(price) as avg_price from products)
order by price desc;
