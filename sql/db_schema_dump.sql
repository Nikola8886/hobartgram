-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: ey_social_network_db
-- ------------------------------------------------------
-- Server version	9.3.0


CREATE
DATABASE IF NOT EXISTS ey_social_network_db;
USE
ey_social_network_db;


--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`
(
	`id`                int          NOT NULL AUTO_INCREMENT,
	`address`           varchar(255) DEFAULT NULL,
	`bio`               varchar(255) DEFAULT NULL,
	`birthdate`         date         DEFAULT NULL,
	`email`             varchar(255) NOT NULL,
	`first_name`        varchar(255) DEFAULT NULL,
	`last_name`         varchar(255) DEFAULT NULL,
	`password`          varchar(255) NOT NULL,
	`phone_number`      varchar(255) DEFAULT NULL,
	`profile_image_url` varchar(255) DEFAULT NULL,
	`username`          varchar(255) NOT NULL,
	PRIMARY KEY (`id`),
	UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
	UNIQUE KEY `UKr43af9ap4edm43mmtq01oddj6` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


--
-- Table structure for table `posts`
--

DROP TABLE IF EXISTS `posts`;
CREATE TABLE `posts`
(
	`id`         int NOT NULL AUTO_INCREMENT,
	`content`    varchar(1000) DEFAULT NULL,
	`created_at` datetime(6) NOT NULL,
	`updated_at` datetime(6) NOT NULL,
	`created_by` int NOT NULL,
	PRIMARY KEY (`id`),
	KEY          `FK4s8wtgwpo1h8p5tsy9f04ybjg` (`created_by`),
	CONSTRAINT `FK4s8wtgwpo1h8p5tsy9f04ybjg` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


--
-- Table structure for table `comments`
--

DROP TABLE IF EXISTS `comments`;
CREATE TABLE `comments`
(
	`id`         int          NOT NULL AUTO_INCREMENT,
	`content`    varchar(255) NOT NULL,
	`created_at` datetime(6) DEFAULT NULL,
	`updated_at` datetime(6) DEFAULT NULL,
	`created_by` int          NOT NULL,
	`post_id`    int          NOT NULL,
	PRIMARY KEY (`id`),
	KEY          `FK44lfn5qjtv4kjiuvwnq6nl0e7` (`created_by`),
	KEY          `FKh4c7lvsc298whoyd4w9ta25cr` (`post_id`),
	CONSTRAINT `FK44lfn5qjtv4kjiuvwnq6nl0e7` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`),
	CONSTRAINT `FKh4c7lvsc298whoyd4w9ta25cr` FOREIGN KEY (`post_id`) REFERENCES `posts` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


--
-- Table structure for table `follows`
--

DROP TABLE IF EXISTS `follows`;
CREATE TABLE `follows`
(
	`id`           int NOT NULL AUTO_INCREMENT,
	`followed_at`  datetime(6) DEFAULT NULL,
	`follower_id`  int NOT NULL,
	`following_id` int NOT NULL,
	PRIMARY KEY (`id`),
	UNIQUE KEY `UK4faelgsm2rxl2jf3iyjy981ro` (`follower_id`,`following_id`),
	KEY            `FKonkdkae2ngtx70jqhsh7ol6uq` (`following_id`),
	CONSTRAINT `FKonkdkae2ngtx70jqhsh7ol6uq` FOREIGN KEY (`following_id`) REFERENCES `users` (`id`),
	CONSTRAINT `FKqnkw0cwwh6572nyhvdjqlr163` FOREIGN KEY (`follower_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


--
-- Table structure for table `reactions`
--

DROP TABLE IF EXISTS `reactions`;
CREATE TABLE `reactions`
(
	`id`            bigint NOT NULL AUTO_INCREMENT,
	`reaction_type` enum('ANGRY','HAHA','LIKE','LOVE','SAD','WOW') DEFAULT NULL,
	`comment_id`    int DEFAULT NULL,
	`post_id`       int DEFAULT NULL,
	`user_id`       int    NOT NULL,
	PRIMARY KEY (`id`),
	KEY             `FK49rifnmyo1sd243acaysemlbw` (`comment_id`),
	KEY             `FKh8b4h9wybhu8tc5w11e8t3krc` (`post_id`),
	KEY             `FKqmewaibcp5bxtlqxc2cawhuln` (`user_id`),
	CONSTRAINT `FK49rifnmyo1sd243acaysemlbw` FOREIGN KEY (`comment_id`) REFERENCES `comments` (`id`) ON DELETE CASCADE,
	CONSTRAINT `FKh8b4h9wybhu8tc5w11e8t3krc` FOREIGN KEY (`post_id`) REFERENCES `posts` (`id`) ON DELETE CASCADE,
	CONSTRAINT `FKqmewaibcp5bxtlqxc2cawhuln` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


--
-- Table structure for table `uploaded_files`
--

DROP TABLE IF EXISTS `uploaded_files`;
CREATE TABLE `uploaded_files`
(
	`id`          bigint       NOT NULL AUTO_INCREMENT,
	`extension`   varchar(255) NOT NULL,
	`filename`    varchar(255) NOT NULL,
	`size`        bigint       NOT NULL,
	`uploaded_at` datetime(6) NOT NULL,
	`url`         varchar(255) NOT NULL,
	`uploaded_by` int DEFAULT NULL,
	PRIMARY KEY (`id`),
	UNIQUE KEY `UKmaaiyfj998c9s7maf4surfq7a` (`url`),
	KEY           `FKgneoxxht5xb6ebn8rno4g5a37` (`uploaded_by`),
	CONSTRAINT `FKgneoxxht5xb6ebn8rno4g5a37` FOREIGN KEY (`uploaded_by`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

