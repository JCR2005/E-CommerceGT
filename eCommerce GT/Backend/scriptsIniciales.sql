psql -U CarlosRodriguez -d postgres -h localhost


Create database ECommerce_GT;
\c ecommerce_gt;

Create table "ecommerce_gt".usuario(
	id SERIAL PRIMARY KEY,
	nombre varchar(100) ,
	idGoogle varchar(100),
	password varchar(255),
	correo varchar(100), 
	rol varchar(100), 
	fechaRegistro Date,
	edad int,
	cambioDeContraceña bool
);	

TRUNCATE TABLE ecommerce_gt.usuario RESTART IDENTITY CASCADE;
INSERT INTO ecommerce_gt.usuario(nombre, idGoogle, password,correo, rol, fechaRegistro,edad,cambioDeContraceña) values 
('admin','','admin','correoAdmin@ecommerce.com','administrador','2024-02-12',32,false),
('Melisa Orozco','','mod_1','correoMod_1@eccommerceGT.com','moderador','2024-03-03',28,false),
('Carlos Palacios','','mod_2','correoMod_2@eccommerceGT.com','moderador','2024-04-01',22,false),
('Anlly Gonzales','','mod_3','correoMod_3@eccommerceGT.com','moderador','2024-05-23',38,false),
('Sofia Reynosa','','mod_4','correoMod_4@eccommerceGT.com','moderador','2024-06-16',44,false),
('Alex Figueroa','','mod_5','correoMod_5@eccommerceGT.com','moderador','2024-07-10',23,false),
('Ana Gomes','','log_1','correoLog_1@eccommerceGT.com','logistica','2024-05-23',32,false),
('Pedro Enriquez','','log_2','correoLog_2@eccommerceGT.com','logistica','2024-06-16',25,false),
('Manuel Estrada','','log_3','correoLog_3@eccommerceGT.com','logistica','2024-07-10',26,false);



