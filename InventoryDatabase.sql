create database Inventorymanagement;
use Inventorymanagement;

create table suppliers(
id int primary key auto_increment,
name varchar(100) not null,
contact varchar(10) not null
);
insert into suppliers(name,contact) values('ABC Traders','9875432412'),
		('DigitalHub','7563438209'),
        ('DeviceMart','7748575573'),
        ('ScreenPoint','5342316784'),
		('PrintSolutions','6353956302');
select * from suppliers;

create table products(
p_id int primary key auto_increment,
p_name varchar(100) not null,
price double,
supplier_id int ,
foreign key(supplier_id) references suppliers(id)
);
insert into products(p_name,price,supplier_id) values('Laptop',49999.56,2),
('Mobile Phone',30000.00,3),
('Water Bottles',250.50,1),
('Table Fan','30450.45',4),
('Titan Watches',7000.00,4),
('HP Printers',20000.00,5);
select * from products;

create table inventory(
product_id int primary key,
quantity int,
foreign key(product_id) references products(p_id)
);
insert into inventory values(1,50),
(2,70),
(3,30),
(4,60),
(5,100),
(6,80);
select * from inventory;

create table orders(
id int primary key auto_increment,
total double,
created_at timestamp default current_timestamp 
);
insert into orders(total) values(80000),
(110000),
(200000),
(5000);
select * from orders;

create table order_items(
id int primary key auto_increment,
order_id int ,
product_id int,
quantity int,
price double,
foreign key(order_id) references orders(id),
foreign key(product_id) references products(p_id)
);
insert into order_items(order_id,product_id,quantity,price) values(1,1,1,49999.56);
select * from order_items;


