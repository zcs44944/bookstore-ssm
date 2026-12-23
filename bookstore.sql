/*
SQLyog Ultimate v12.08 (64 bit)
MySQL - 5.7.26-log : Database - bookstore
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`bookstore` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `bookstore`;

/*Table structure for table `notice` */

DROP TABLE IF EXISTS `notice`;

CREATE TABLE `notice` (
  `n_id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(10) DEFAULT NULL,
  `details` varchar(255) DEFAULT NULL,
  `n_time` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`n_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

/*Data for the table `notice` */

insert  into `notice`(`n_id`,`title`,`details`,`n_time`) values (1,'公共告1','11111111111','2018-04-05 00:00:00'),(2,'公告2','本周图书销售量再创新高','2018-04-14 15:40:34'),(3,'公告3','你好吗','2018-04-14 15:42:13'),(4,NULL,'儿童袜无无无无无无无无拖无无无无无','2018-04-14 15:43:34');

/*Table structure for table `orderitem` */

DROP TABLE IF EXISTS `orderitem`;

CREATE TABLE `orderitem` (
  `order_id` varchar(100) NOT NULL DEFAULT '',
  `product_id` varchar(100) NOT NULL DEFAULT '',
  `buynum` int(11) DEFAULT NULL,
  PRIMARY KEY (`order_id`,`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `orderitem` */

insert  into `orderitem`(`order_id`,`product_id`,`buynum`) values ('15f0c0bd-5e13-48c3-bdcc-0e5c4c68e336','2',1),('1b2a940d-08c3-45c0-bdc6-635ab3857189','2',1),('1c6368c4-fcdd-4fbc-ba00-49f93e52ec18','2',2),('32622d69-1a6a-40e9-9d04-c9a710622d65','2',1),('3bd317c7-0d6a-4139-a916-00a546864fa6','1',1),('3ec21bf2-8817-4c2c-9acd-1c605206cd7e','1',1),('3ec21bf2-8817-4c2c-9acd-1c605206cd7e','2',1),('4244854b-1ee5-46e5-b9e3-7a5ab2313d81','2',1),('45abfac8-1d29-4a7c-8ad6-b0c44c6eecd9','2',1),('662d2949-7d26-4ac8-bed9-bd740ef05653','1',1),('662d2949-7d26-4ac8-bed9-bd740ef05653','2',1),('66a70e53-4328-4801-943d-18cf8262d8c3','2',2),('69842ff1-8013-47e8-903d-61606b7bcbca','1',4),('69842ff1-8013-47e8-903d-61606b7bcbca','3',2),('6e375e30-c333-4d4f-a44b-96285d73b65b','1',1),('6e375e30-c333-4d4f-a44b-96285d73b65b','2',1),('88d91237-f8f4-4975-8fb4-3fc55715f4d6','1',1),('8e784e52-f0bd-43d7-bd26-565540395159','2',1),('8fc052b4-39fd-44fb-84eb-87f5ee924f47','2',1),('a420067a-ab21-4f3f-9c2a-846ec66e64fe','1',1),('d1d81bff-fcff-48f4-bbaf-d2d7ac5b0eea','1',1),('d1d81bff-fcff-48f4-bbaf-d2d7ac5b0eea','2',1),('dc3866d1-3776-4d3c-8e14-2052df55f1e2','1',1),('dc3866d1-3776-4d3c-8e14-2052df55f1e2','2',1),('e8597d2c-05c2-4651-a46b-93ff0bd9a495','2',1);

/*Table structure for table `orders` */

DROP TABLE IF EXISTS `orders`;

CREATE TABLE `orders` (
  `id` varchar(100) NOT NULL,
  `money` double DEFAULT NULL,
  `receiverAddress` varchar(255) DEFAULT NULL,
  `receiverName` varchar(20) DEFAULT NULL,
  `receiverPhone` varchar(20) DEFAULT NULL,
  `paystate` int(11) DEFAULT '0',
  `ordertime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `user_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `orders` */

insert  into `orders`(`id`,`money`,`receiverAddress`,`receiverName`,`receiverPhone`,`paystate`,`ordertime`,`user_id`) values ('69842ff1-8013-47e8-903d-61606b7bcbca',183,'北京最代码科技有限公司','zuidaima','13520109202',0,'2019-06-19 19:03:28',8),('e8597d2c-05c2-4651-a46b-93ff0bd9a495',34,'安阳','于亚芳','123456',0,'2018-04-14 21:29:31',7);

/*Table structure for table `products` */

DROP TABLE IF EXISTS `products`;

CREATE TABLE `products` (
  `id` varchar(100) NOT NULL DEFAULT '',
  `name` varchar(40) DEFAULT NULL,
  `price` double DEFAULT NULL,
  `category` varchar(40) DEFAULT NULL,
  `pnum` int(11) DEFAULT NULL,
  `imgurl` varchar(100) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `products` */

insert  into `products`(`id`,`name`,`price`,`category`,`pnum`,`imgurl`,`description`) values ('1','java web',32,'计算机',1,'/productImg/10/5/36ee63bc-c251-49ce-9b9a-b5e1e2e75ec0.jpg','111111111111111111111111111111111111111111111111'),('2','时空穿行',34,'科技',4,'/productImg/11/4/d79dc124-de69-4b77-847e-bc461bfdb857.jpg','222222222222222222222222222222222222222222222222222222'),('3','大勇和小花的欧洲日记',27.5,'少儿',8,'/productImg/12/1/986b5e98-ee73-4717-89fd-b6ac26a8dc2c.jpg','大勇和小花的欧洲日记大勇和小花的欧洲日记大勇和小花的欧洲日记大勇和小花的欧洲日记大勇和小花的欧洲日记大勇和小花的欧洲日记'),('4','Java基础入门',38,'计算机',8,'/productImg/12/14/a1ace169-b53a-41c6-bdea-000e5946b2a5.png','Java基础入门Java基础入门Java基础入门Java基础入门Java基础入门Java基础入门'),('5','别做正常的傻瓜',19.5,'励志',3,'/productImg/14/1/792116e7-6d83-4be4-b3e5-4dd11b0b4565.jpg','别做正常的傻瓜别做正常的傻瓜别做正常的傻瓜别做正常的傻瓜'),('6','中国国家地理',23.8,'社科',20,'/productImg/2/0/2105fbe5-400f-4193-a7db-d7ebac389550.jpg','中国国家地理中国国家地理中国国家地理中国国家地理中国国家地理'),('7','学会宽容',28,'zuidaima',15,'/productImg/6/5/a2da626c-c72d-4972-83de-cf48405c5563.jpg','学会宽容学会宽容学会宽容');

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(20) NOT NULL,
  `PASSWORD` varchar(20) NOT NULL,
  `gender` varchar(2) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `introduce` varchar(100) DEFAULT NULL,
  `activeCode` varchar(50) DEFAULT NULL,
  `state` int(11) DEFAULT '0',
  `role` varchar(10) DEFAULT '普通用户',
  `registTime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8;

/*Data for the table `user` */

insert  into `user`(`id`,`username`,`PASSWORD`,`gender`,`email`,`telephone`,`introduce`,`activeCode`,`state`,`role`,`registTime`) values (8,'zuidaima','111111','男','zuidaima@qq.com','13520109202','','38ea92ab-26c2-4725-aa73-b5e899e9767a',1,'普通用户','2019-06-19 19:00:14'),(16,'aaa','111111','男','yuyafangh@163.com','','','9039c221-fef5-4f2a-b1b1-5f6944252cca',1,'普通用户','2018-04-15 22:50:35');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
