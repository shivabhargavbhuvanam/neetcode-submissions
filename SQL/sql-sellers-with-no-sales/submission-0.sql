-- Write your query below
SELECT s.seller_name FROM SELLER s
    WHERE s.seller_id not in
        (select o.seller_id from ORDERS o where o.sale_date>= '2020-01-01' and o.sale_date<= '2020-12-31')
        ORDER BY s.seller_name;