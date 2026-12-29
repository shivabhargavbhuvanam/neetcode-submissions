-- Write your query below

SELECT s.name FROM SALES_PERSON s 
    where s.sales_id not in 
        (
            SELECT o.sales_id FROM ORDERS o 
            where o.com_id in 
                (
                    select c.com_id from COMPANY c 
                    where c.name = 'CRIMSON'
                )
        );


