-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: examen2_moreno
-- ------------------------------------------------------
-- Server version	8.4.8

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
-- Table structure for table `asegurado`
--

DROP TABLE IF EXISTS `asegurado`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `asegurado` (
  `id_asegurado` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nombre` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id_asegurado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `asegurado`
--

LOCK TABLES `asegurado` WRITE;
/*!40000 ALTER TABLE `asegurado` DISABLE KEYS */;
INSERT INTO `asegurado` VALUES ('A001','Juan Soto'),('A002','María López');
/*!40000 ALTER TABLE `asegurado` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `seguro`
--

DROP TABLE IF EXISTS `seguro`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `seguro` (
  `numero` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_exp` varchar(7) COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  `asegurado_id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`numero`),
  KEY `fk_seguro_asegurado` (`asegurado_id`),
  CONSTRAINT `fk_seguro_asegurado` FOREIGN KEY (`asegurado_id`) REFERENCES `asegurado` (`id_asegurado`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `seguro`
--

LOCK TABLES `seguro` WRITE;
/*!40000 ALTER TABLE `seguro` DISABLE KEYS */;
INSERT INTO `seguro` VALUES ('4000056655665556','09/2025',0,'A002'),('4100076655612356','04/2026',1,'A001'),('4111111111111111','12/2027',1,'A001'),('5105105105105100','03/2027',1,'A002'),('5500005555555559','06/2026',1,'A001');
/*!40000 ALTER TABLE `seguro` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `seguro_vehiculo`
--

DROP TABLE IF EXISTS `seguro_vehiculo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `seguro_vehiculo` (
  `numero` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `placa` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`numero`),
  CONSTRAINT `fk_seguro_vehiculo_seguro` FOREIGN KEY (`numero`) REFERENCES `seguro` (`numero`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `seguro_vehiculo`
--

LOCK TABLES `seguro_vehiculo` WRITE;
/*!40000 ALTER TABLE `seguro_vehiculo` DISABLE KEYS */;
INSERT INTO `seguro_vehiculo` VALUES ('4000056655665556','XYZ789'),('4111111111111111','ABC123');
/*!40000 ALTER TABLE `seguro_vehiculo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `seguro_vida`
--

DROP TABLE IF EXISTS `seguro_vida`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `seguro_vida` (
  `numero` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `montoCobertura` double NOT NULL DEFAULT '0',
  PRIMARY KEY (`numero`),
  CONSTRAINT `fk_seguro_vida_seguro` FOREIGN KEY (`numero`) REFERENCES `seguro` (`numero`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `seguro_vida`
--

LOCK TABLES `seguro_vida` WRITE;
/*!40000 ALTER TABLE `seguro_vida` DISABLE KEYS */;
INSERT INTO `seguro_vida` VALUES ('4100076655612356',1000000),('5105105105105100',2000000),('5500005555555559',5000000);
/*!40000 ALTER TABLE `seguro_vida` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-16 10:32:05
