-- MySQL dump 10.13  Distrib 8.0.33, for Win64 (x86_64)
--
-- Host: localhost    Database: mydb
-- ------------------------------------------------------
-- Server version	8.0.33

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `attendence`
--

DROP TABLE IF EXISTS `attendence`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `attendence` (
  `memberID` varchar(45) NOT NULL,
  `classType` varchar(45) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `loginTime` time DEFAULT NULL,
  `logoutTime` time DEFAULT NULL,
  `attendenceID` int NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`attendenceID`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `attendence`
--

LOCK TABLES `attendence` WRITE;
/*!40000 ALTER TABLE `attendence` DISABLE KEYS */;
INSERT INTO `attendence` VALUES ('M2','Fitness','2024-08-02','07:00:00','10:00:00',1),('M1','Yoga','2024-08-12','07:30:00','11:00:00',3),('M1','Yoga','2024-08-13','07:30:00','11:00:00',4),('M1','Yoga','2024-08-14','07:30:00','11:00:00',5),('M1','Yoga','2024-08-15','07:30:00','11:00:00',6),('M1','Yoga','2024-08-17','07:30:00','11:00:00',10),('M1','Yoga','2024-08-18','07:30:00','11:00:00',15),('M1','Yoga','2024-08-19','07:30:00','11:00:00',16),('M1','Yoga','2024-08-20','07:30:00','11:00:00',17),('M1','Yoga','2024-08-21','07:30:00','11:00:00',18),('M1','Yoga','2024-08-22','07:30:00','11:00:00',19),('M1','Yoga','2024-08-23','07:30:00','11:00:00',20),('M1','Yoga','2024-08-11','07:30:00','11:00:00',22),('M1','Yoga','2024-08-10','07:30:00','11:00:00',23);
/*!40000 ALTER TABLE `attendence` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipment`
--

DROP TABLE IF EXISTS `equipment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `equipment` (
  `eqID` int NOT NULL,
  `eqName` varchar(100) DEFAULT NULL,
  `condition` varchar(100) DEFAULT NULL,
  `usedFor` varchar(255) DEFAULT NULL,
  `locationUsed` varchar(145) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `purchaseDate` date DEFAULT NULL,
  `supplierID` int DEFAULT NULL,
  `lastlyServicedDate` date DEFAULT NULL,
  `warrantyStatus` varchar(45) DEFAULT NULL,
  `Note` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`eqID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipment`
--

LOCK TABLES `equipment` WRITE;
/*!40000 ALTER TABLE `equipment` DISABLE KEYS */;
INSERT INTO `equipment` VALUES (1,'Treadmill','Good','Cardio','Cardio Area	',7,'2022-03-15',101,'2024-02-15','active','Needs a speed calibration	'),(2,'Dumbbells','New','Strength','Weight Room	',30,'2021-11-20',102,'2024-04-10','Expired',''),(3,'Rowing Machine	','Needs Repair	','Cardio','Cardio Area	',3,'2023-01-10',103,'2024-07-12','Active','Belt issue, ordered part'),(4,'Bench Press	','Good','Strength','Strength Area	',2,'2022-05-12',101,'2024-02-10','Expired','Tighten screws periodically'),(5,'Stationery Bike','Good','Cardio','Cardio Area',4,'2023-04-25',105,'2024-05-01','Active','Adjust seat height	'),(6,'Kettlebell set','New','Strength','Weight Room',25,'2022-06-14',104,'2024-01-15','ExActivepired',NULL),(7,'Lat Pulldown Machine','Good','Strength','Strength Area',2,'2022-01-29',111,'2024-01-25','Active','Check cable tension	'),(8,'Elliptical Trainer','New','Cardio','Cardio Area',4,'2022-05-28',120,'2024-02-20','Active','Regular cleaning required	'),(9,'Barbell Set','Good','Strength','Weight Room',10,'2022-02-14',105,'2024-03-25','Active','Repaint weights	'),(10,'Squat Rack','Good','Strength','Strength aArea',2,'2023-01-05',106,'2024-01-22','Active','Lubricate moving parts	'),(11,'Smith Machine','Needs Repair','Strength','Strength Area',1,'2023-01-19',108,'2024-02-25','Expired','Check safety locks	'),(12,'Leg Press Machine','Good','Strength','Strength Area',2,'2022-10-04',106,'2024-01-05','Active','Clean footrests	'),(13,'Pull-Up Bar','Good','Strength','Strength Area',4,'2022-04-08',115,'2024-01-19','Active','Check mounting stability	'),(14,'Stepper','Good','Cardio','Cardio Area',4,'2022-10-29',126,'2024-01-08','Expired','Lubricate every 3 months	'),(15,'Resistance Bands','New','Weight','Weight Room',55,'2022-08-11',140,'2024-02-01','Active','Replace old bands	'),(16,'Medicine Balls','Good','Strength','Weight Room',20,'2022-11-06',125,'2024-02-04','Active','Replace every 2 years	'),(17,'Battle Ropes','Good ','Strength','Functional Area',3,'2023-04-05',136,'2024-02-05','Expired','Replace ropes if frayed	'),(18,'Leg Curl Machine','New','Strength','Strength Area',1,'2023-09-14',103,'2024-03-14','Expired','Lubricate rollers	'),(19,'Foam Roller','Good ','Mobility','Mobility Area',50,'2022-04-09',106,'2024-03-19','Active','Replace if worn	');
/*!40000 ALTER TABLE `equipment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `logintable`
--

DROP TABLE IF EXISTS `logintable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `logintable` (
  `id` varchar(255) NOT NULL,
  `password` int DEFAULT NULL,
  `options` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `logintable`
--

LOCK TABLES `logintable` WRITE;
/*!40000 ALTER TABLE `logintable` DISABLE KEYS */;
INSERT INTO `logintable` VALUES ('M1',1234,'User'),('M2',1236,'User'),('M3',7895,'User'),('M4',7896,'User'),('M6',45689,'User'),('S1',1236,'Admin'),('S2',4569,'Admin');
/*!40000 ALTER TABLE `logintable` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `memberpayment`
--

DROP TABLE IF EXISTS `memberpayment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `memberpayment` (
  `paymentID` int NOT NULL AUTO_INCREMENT,
  `memberID` varchar(25) NOT NULL,
  `classType` varchar(20) NOT NULL,
  `classAmount` double NOT NULL,
  `visits` int NOT NULL,
  `amount` double NOT NULL,
  `paymentDate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`paymentID`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `memberpayment`
--

LOCK TABLES `memberpayment` WRITE;
/*!40000 ALTER TABLE `memberpayment` DISABLE KEYS */;
/*!40000 ALTER TABLE `memberpayment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `membertable`
--

DROP TABLE IF EXISTS `membertable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `membertable` (
  `memberID` varchar(255) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `DOB` date DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  `contactNo` int DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `options` varchar(255) DEFAULT 'User',
  PRIMARY KEY (`memberID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `membertable`
--

LOCK TABLES `membertable` WRITE;
/*!40000 ALTER TABLE `membertable` DISABLE KEYS */;
INSERT INTO `membertable` VALUES ('M1','rohit perera','2001-11-14','Galle','rohit@gmail.com',771234567,'1234','User'),('M2','Lisa Fernando','2002-04-20','Kandy','lisa@gmail.com',182456781,'1236','User'),('M3','Sakura Ari','2002-01-16','Matara','ari@gmail.com',779514236,'7895','User'),('M4','Ravi Gun','1991-04-15','Colombo 05','ravi@gmail.com',774569852,'7896','User'),('M6','Renuri Asoka','1992-12-30','Colombo','renu@gmail.com',754658951,'45689','User');
/*!40000 ALTER TABLE `membertable` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stafftable`
--

DROP TABLE IF EXISTS `stafftable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stafftable` (
  `staffID` varchar(255) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `contactNo` int DEFAULT NULL,
  `password` varchar(45) DEFAULT NULL,
  `options` varchar(45) DEFAULT 'Admin',
  PRIMARY KEY (`staffID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stafftable`
--

LOCK TABLES `stafftable` WRITE;
/*!40000 ALTER TABLE `stafftable` DISABLE KEYS */;
INSERT INTO `stafftable` VALUES ('S1','ranu weerakoon',774569871,'1236','Admin'),('S2','sandu renuka',751593574,'4569','Admin');
/*!40000 ALTER TABLE `stafftable` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `trainer`
--

DROP TABLE IF EXISTS `trainer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `trainer` (
  `trainerID` varchar(10) NOT NULL,
  `tName` varchar(100) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `specialization` varchar(100) DEFAULT NULL,
  `experience` int DEFAULT NULL,
  `contact` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `availability` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`trainerID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `trainer`
--

LOCK TABLES `trainer` WRITE;
/*!40000 ALTER TABLE `trainer` DISABLE KEYS */;
INSERT INTO `trainer` VALUES ('1','Mr. Yamada Saruki','Male','Yoga',8,'0771234567','yamada.saruki@gmail.com',NULL),('2','Mrs. Roshini Abeya','Female','Yoga',5,'0772234567','roshini.abeya@gmail.com',NULL),('3','Mrs. Riyona Fernando','Female','Fitness',6,'0773234567','riyona.fernando@gmail.com',NULL),('4','Mr. Kevin Aliyagora','Male','Fitness',10,'0774234567','kevin.aliyagora@gmail.com',NULL),('5','Mr. Ravindra Sen','Male','Fitness',12,'0775234567','ravindra.sen@gmail.com',NULL),('6','Mrs. Kamila Kumari','Female','Heavy Exercise',7,'0776234567','kamila.kumari@gmail.com',NULL),('7','Mr. Ruk Kevin','Male','Heavy Exercise',9,'0777234567','ruk.kevin@gmail.com',NULL),('8','Mr. Suriya Rion','Male','Heavy Exercise',4,'0778234567','suriya.rion@gmail.com',NULL);
/*!40000 ALTER TABLE `trainer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'mydb'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-09-25 23:31:17
