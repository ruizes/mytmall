
#用户表
CREATE TABLE IF NOT EXISTS `user`(
id INT NOT NULL AUTO_INCREMENT,
name VARCHAR(255) NOT NULL,
password VARCHAR(255) NOT NULL,
PRIMARY KEY(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#分类表
CREATE TABLE IF NOT EXISTS category(
id INT NOT NULL AUTO_INCREMENT,
`name` VARCHAR(255) NOT NULL,
PRIMARY KEY(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#产品表
CREATE TABLE IF NOT EXISTS product(
id INT NOT NULL AUTO_INCREMENT,
`name` VARCHAR(255) NOT NULL,
subTitle VARCHAR(255) NOT NULL,
originalPrice FLOAT NOT NULL,
promotePrice FLOAT NOT NULL,
stock INT NOT NULL,
cid INT NOT NULL,
createDate DATETIME NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_product_category FOREIGN KEY(cid) REFERENCES category(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#产品图片表
CREATE TABLE IF NOT EXISTS productimage(
id INT NOT NULL AUTO_INCREMENT,
pid INT NOT NULL,
`type` VARCHAR(255) NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_productimage_product FOREIGN KEY(pid) REFERENCES product(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#属性表
CREATE TABLE IF NOT EXISTS property(
id INT NOT NULL AUTO_INCREMENT,
cid INT NOT NULL,
`name` VARCHAR(255) NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_property_category FOREIGN KEY(cid) REFERENCES category(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#属性值表
CREATE TABLE IF NOT EXISTS propertyvalue(
id INT NOT NULL AUTO_INCREMENT,
pid INT NOT NULL,
ptid INT NOT NULL,
`value` VARCHAR(255) NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_propertyvalue_product FOREIGN KEY(pid) REFERENCES product(id),
CONSTRAINT fk_propertyvalue_property FOREIGN KEY(ptid) REFERENCES property(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;


#订单表
CREATE TABLE IF NOT EXISTS `order`(
id INT NOT NULL AUTO_INCREMENT,
orderCode VARCHAR(255) NOT NULL,
address VARCHAR(255) NOT NULL,
post VARCHAR(255) NOT NULL,
receiver VARCHAR(255) NOT NULL,
mobile VARCHAR(255) NOT NULL,
userMessage VARCHAR(255) NOT NULL,
createDate DATETIME NOT NULL,
payDate DATETIME,
deliveryDate DATETIME,
confirmDate DATETIME,
uid INT NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_order_user FOREIGN KEY(uid) REFERENCES `user`(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;


#订单项目表
CREATE TABLE IF NOT EXISTS orderitem(
id INT NOT NULL AUTO_INCREMENT,
oid INT NOT NULL,
pid INT NOT NULL,
uid INT NOT NULL,
numer INT NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_orderitem_order FOREIGN KEY(oid) REFERENCES `order`(id),
CONSTRAINT fk_orderitem_product FOREIGN KEY(pid) REFERENCES product(id),
CONSTRAINT fk_orderitem_user FOREIGN KEY(uid) REFERENCES `user`(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#评价表
CREATE TABLE IF NOT EXISTS review(
id INT NOT NULL AUTO_INCREMENT,
content VARCHAR(4000) NOT NULL,
uid INT NOT NULL,
pid INT NOT NULL,
createDate DATETIME NOT NULL,
PRIMARY KEY(id),
CONSTRAINT fk_review_user FOREIGN KEY(uid) REFERENCES `user`(id),
CONSTRAINT fk_review_product FOREIGN KEY(pid) REFERENCES product(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;


#创建折扣活动表
CREATE TABLE IF NOT EXISTS discount(
id INT NOT NULL AUTO_INCREMENT,
`name` VARCHAR(255) NOT NULL,
discountRate FLOAT NOT NULL,
startTime DATETIME NOT NULL,
endTime DATETIME NOT NULL,
isActive BOOLEAN NOT NULL DEFAULT TRUE,
PRIMARY KEY(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;

#创建折扣商品关联表
CREATE TABLE IF NOT EXISTS discount_product(
did INT NOT NULL,
pid INT NOT NULL,
PRIMARY KEY(did, pid),
CONSTRAINT fk_discount_product_discount FOREIGN KEY(did) REFERENCES discount(id),
CONSTRAINT fk_discount_product_product FOREIGN KEY(pid) REFERENCES product(id)
)ENGINE=INNODB DEFAULT CHARSET=utf8;


#添加示例分类
INSERT INTO category(`name`) VALUES ('Electronics'), ('Clothing');

#添加示例商品
INSERT INTO product(`name`, subTitle, originalPrice, promotePrice, stock, cid, createDate) VALUES 
('iPhone 14', 'Apple Latest Phone', 7999, 6999, 100, 1, '2023-01-01 10:00:00'),
('Huawei Mate 50', 'Huawei Flagship Phone', 6999, 5999, 80, 1, '2023-02-01 10:00:00'),
('Xiaomi 13', 'Xiaomi Premium Phone', 5999, 4999, 120, 1, '2023-03-01 10:00:00'),
('Cotton T-Shirt', 'Summer Cotton T-Shirt', 199, 99, 200, 2, '2023-04-01 10:00:00');

#添加示例折扣活动
INSERT INTO discount(`name`, discountRate, startTime, endTime, isActive) VALUES 
('Summer Promotion', 0.8, '2023-06-01 00:00:00', '2023-08-31 23:59:59', TRUE),
('Anniversary Sale', 0.7, '2023-10-01 00:00:00', '2023-10-07 23:59:59', TRUE);

#将示例商品添加到折扣活动
INSERT INTO discount_product(did, pid) VALUES 
(1, 1),
(1, 2),
(1, 4),
(2, 3),
(2, 1);





