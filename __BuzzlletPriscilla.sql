CREATE DATABASE  IF NOT EXISTS `buzzletdb` /*!40100 DEFAULT CHARACTER SET latin1 */;
USE `buzzletdb`;
-- MySQL dump 10.13  Distrib 8.0.26, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: buzzletdb
-- ------------------------------------------------------
-- Server version	5.7.31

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
-- Table structure for table `question`
--

DROP TABLE IF EXISTS `question`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `question` (
  `question_id` int(11) NOT NULL AUTO_INCREMENT,
  `question` varchar(255) NOT NULL,
  `answer` varchar(255) NOT NULL,
  `quiz_id` int(11) NOT NULL,
  `date_created` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`question_id`),
  KEY `quiz_id_idx` (`quiz_id`)
) ENGINE=MyISAM AUTO_INCREMENT=40 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `question`
--

LOCK TABLES `question` WRITE;
/*!40000 ALTER TABLE `question` DISABLE KEYS */;
INSERT INTO `question` VALUES (1,'What is the color of the sky','blue',1,'2020-09-08 12:16:25'),(2,'What is the capital of Canada','Ottawa',1,'2020-09-08 12:16:25'),(3,'Where is Moncton Beach?','NB',38,'2021-12-14 10:18:38'),(4,'Where is St John beach?','NB',38,'2021-12-14 10:29:32'),(5,'Where is Fredericton beach?','NB',38,'2021-12-14 10:42:25'),(6,'Where is DaNang?','Vietnam',38,'2021-12-14 10:48:51'),(7,'Where is Vung Tau?','Vietnam',38,'2021-12-14 10:52:05'),(8,'Where is SamSon?','Vietnam',38,'2021-12-14 11:16:12'),(9,'Where is Hoi An?','Vietnam',38,'2021-12-14 11:24:32'),(36,'1+1=?','2',69,'2021-12-16 01:37:57'),(12,'Where is Hai Phong?','Vietnam',38,'2021-12-14 14:45:45'),(13,'How many legs has an ant?','4',36,'2021-12-14 14:49:42'),(14,'What is PHO?','Vietnamese food',42,'2021-12-14 14:51:27'),(16,'Where is QuangNam?','center',41,'2021-12-15 06:22:46'),(17,'What is the biggest city?','Hochiminh city',41,'2021-12-15 07:58:31'),(37,'1+2=?','3',69,'2021-12-16 01:38:13'),(20,'What is SQL?','Structured Query Language',52,'2021-12-15 20:08:39'),(21,'What colors can be in an image?','blue',53,'2021-12-15 21:09:38'),(22,'What colors can be in an image?','blue',53,'2021-12-15 21:10:00'),(23,'What is P','P',54,'2021-12-15 22:00:19'),(24,'What is PHO?','Pho',54,'2021-12-15 22:00:32'),(25,'what is JSF?','Jakarta Server Faces',55,'2021-12-15 22:48:47'),(26,'What is your favorite grade?','A+',56,'2021-12-15 23:10:30'),(38,'what is EJB?','enterprise java bean',70,'2021-12-16 01:38:56'),(35,'What is your favorite subject?','Java',68,'2021-12-16 00:47:55'),(34,'What is my favorite subject?','Math',68,'2021-12-16 00:47:32'),(39,'What is your favorite gym?','YMCA',71,'2021-12-16 08:01:55');
/*!40000 ALTER TABLE `question` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `quiz`
--

DROP TABLE IF EXISTS `quiz`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `quiz` (
  `quiz_id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(45) NOT NULL,
  `date_created` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `user_id` int(11) NOT NULL,
  PRIMARY KEY (`quiz_id`),
  KEY `userid_idx` (`user_id`),
  CONSTRAINT `userid` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=72 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `quiz`
--

LOCK TABLES `quiz` WRITE;
/*!40000 ALTER TABLE `quiz` DISABLE KEYS */;
INSERT INTO `quiz` VALUES (1,'Nick\'s quiz','2020-09-08 12:14:42',1),(36,'Animals','2021-12-13 22:51:19',16),(38,'Beaches','2021-12-13 23:16:49',16),(41,'Vietnam','2021-12-13 23:41:15',16),(52,'Data','2021-12-15 20:08:01',20),(68,'Subjects','2021-12-16 00:47:04',27),(69,'Math','2021-12-16 01:37:45',28),(70,'EJB','2021-12-16 01:37:49',28),(71,'Gym','2021-12-16 08:01:43',29);
/*!40000 ALTER TABLE `quiz` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `user_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(45) NOT NULL,
  `password` varchar(45) NOT NULL,
  `date_created` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'nicktaggart','password','2020-09-08 12:13:26'),(2,'priscilla','asdf','2021-12-11 11:13:46'),(3,'priscilla1','asdf','2021-12-11 11:21:27'),(4,'priscilla2','asdf','2021-12-11 11:22:16'),(5,'priscilla3','asdf','2021-12-11 11:31:15'),(6,'priscilla4','asdf','2021-12-11 11:55:16'),(7,'priscilla5','asdf','2021-12-12 05:37:00'),(8,'priscilla6','asdf','2021-12-12 10:12:54'),(9,'priscilla7','asdf','2021-12-12 22:45:56'),(10,'q','q','2021-12-12 22:46:20'),(11,'priscilla8','a','2021-12-12 22:48:02'),(12,'priscilla0','asdf','2021-12-12 22:59:05'),(13,'priscilla11','a','2021-12-13 14:19:25'),(14,'priscilla13','a','2021-12-13 14:25:16'),(15,'priscilla14','a','2021-12-13 14:26:27'),(16,'priscilla16','a','2021-12-13 14:33:07'),(17,'priscilla17','a','2021-12-13 15:03:20'),(18,'priscilla18','a','2021-12-13 20:05:17'),(19,'p1','a','2021-12-15 06:26:21'),(20,'priscillaNguyen','a','2021-12-15 20:06:30'),(21,'p','p','2021-12-15 21:59:47'),(22,'priscilla19','a','2021-12-15 22:47:53'),(23,'priscilla22','a','2021-12-16 00:13:36'),(24,'hnh','aa','2021-12-16 00:28:31'),(25,'qq','qq','2021-12-16 00:39:01'),(26,'sss','ss','2021-12-16 00:43:09'),(27,'test','a','2021-12-16 00:46:48'),(28,'priscilla32','q','2021-12-16 01:37:31'),(29,'p23','a','2021-12-16 08:01:23');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2021-12-16  8:07:08
