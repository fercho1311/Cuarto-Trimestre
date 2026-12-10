CREATE DATABASE  IF NOT EXISTS `controlpersonal` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `controlpersonal`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: controlpersonal
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `asigna`
--

DROP TABLE IF EXISTS `asigna`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `asigna` (
  `CodigoAsigna` int NOT NULL,
  `CodPersona` int NOT NULL,
  `CodDepto` int NOT NULL,
  `CodPuesto` int NOT NULL,
  `FechaAsigna` date DEFAULT NULL,
  `FechainicioLab` date DEFAULT NULL,
  `FechfinLab` date DEFAULT NULL,
  PRIMARY KEY (`CodigoAsigna`),
  UNIQUE KEY `indice_unique_asigna` (`CodigoAsigna`),
  KEY `CodPersona` (`CodPersona`),
  KEY `CodDepto` (`CodDepto`),
  KEY `CodPuesto` (`CodPuesto`),
  CONSTRAINT `asigna_ibfk_1` FOREIGN KEY (`CodPersona`) REFERENCES `personal` (`CodPersona`),
  CONSTRAINT `asigna_ibfk_2` FOREIGN KEY (`CodDepto`) REFERENCES `departamento` (`CodDepto`),
  CONSTRAINT `asigna_ibfk_3` FOREIGN KEY (`CodPuesto`) REFERENCES `puesto` (`CodPuesto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `asigna`
--

LOCK TABLES `asigna` WRITE;
/*!40000 ALTER TABLE `asigna` DISABLE KEYS */;
INSERT INTO `asigna` VALUES (1,1,1,1,'2025-01-10','2025-10-15',NULL),(2,2,2,2,'2025-02-05','2025-02-10',NULL),(3,3,3,3,'2025-03-01','2025-03-05',NULL),(4,4,4,4,'2025-04-12','2025-04-15',NULL);
/*!40000 ALTER TABLE `asigna` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bitacoraelimina`
--

DROP TABLE IF EXISTS `bitacoraelimina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bitacoraelimina` (
  `idReg` int NOT NULL AUTO_INCREMENT,
  `CodPersonaOld` int NOT NULL,
  `FechaHoraEliminacion` datetime NOT NULL,
  `UsuarioEliminacion` varchar(100) NOT NULL,
  PRIMARY KEY (`idReg`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bitacoraelimina`
--

LOCK TABLES `bitacoraelimina` WRITE;
/*!40000 ALTER TABLE `bitacoraelimina` DISABLE KEYS */;
INSERT INTO `bitacoraelimina` VALUES (1,5,'2026-12-05 21:49:00','root@localhost');
/*!40000 ALTER TABLE `bitacoraelimina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `departamento`
--

DROP TABLE IF EXISTS `departamento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `departamento` (
  `CodDepto` int NOT NULL,
  `NombreDepto` varchar(45) DEFAULT NULL,
  `Descripcion` varchar(45) DEFAULT NULL,
  `CanEmpleados` int DEFAULT NULL,
  PRIMARY KEY (`CodDepto`),
  UNIQUE KEY `indice_unique_departamento` (`CodDepto`),
  KEY `nombredepto_indice` (`NombreDepto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `departamento`
--

LOCK TABLES `departamento` WRITE;
/*!40000 ALTER TABLE `departamento` DISABLE KEYS */;
INSERT INTO `departamento` VALUES (1,'Recursos Humanos','Gestion del personal',1),(2,'Informatica','Area de tecnologia',1),(3,'Proyectos','Gestion de proyectos',1),(4,'Administracion','Gestion administrativa',1),(5,'Contabilidad','Control financiero',1);
/*!40000 ALTER TABLE `departamento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personal`
--

DROP TABLE IF EXISTS `personal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personal` (
  `CodPersona` int NOT NULL,
  `DPI` varchar(15) DEFAULT NULL,
  `Nombres` varchar(45) DEFAULT NULL,
  `Apellidos` varchar(45) DEFAULT NULL,
  `FechaNacimiento` date DEFAULT NULL,
  `Direccion` varchar(45) DEFAULT NULL,
  `CorreoE` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`CodPersona`),
  UNIQUE KEY `indice_unique_personal` (`CodPersona`),
  KEY `nombres_indice` (`Nombres`),
  KEY `apellidos_indice` (`Apellidos`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personal`
--

LOCK TABLES `personal` WRITE;
/*!40000 ALTER TABLE `personal` DISABLE KEYS */;
INSERT INTO `personal` VALUES (1,'1234567890101','Carlos','Pineda','1990-05-15','Zona 1','carlos@gmail.com'),(2,'2345678901202','Maria','Torres','1988-08-20','Zona 2','maria@gmail.com'),(3,'3456789012303','Jose','Madero','1995-03-10','Zona 3','jose@gmail.com'),(4,'4567890123404','Ana','Dardon','1992-11-25','Zona 4','ana@gmail.com');
/*!40000 ALTER TABLE `personal` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `tr_bitacora_personal` AFTER DELETE ON `personal` FOR EACH ROW BEGIN
    INSERT INTO BitacoraElimina (
        CodPersonaOld,
        FechaHoraEliminacion,
        UsuarioEliminacion)
    VALUES (OLD.CodPersona, NOW(), USER());
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Temporary view structure for view `personalpuesto`
--

DROP TABLE IF EXISTS `personalpuesto`;
/*!50001 DROP VIEW IF EXISTS `personalpuesto`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `personalpuesto` AS SELECT 
 1 AS `Nombres`,
 1 AS `Apellidos`,
 1 AS `NombrePuesto`,
 1 AS `SueldoBase`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `puesto`
--

DROP TABLE IF EXISTS `puesto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `puesto` (
  `CodPuesto` int NOT NULL,
  `NombrePuesto` varchar(45) DEFAULT NULL,
  `Descrip` varchar(45) DEFAULT NULL,
  `SueldoBase` decimal(6,2) DEFAULT NULL,
  `Bono` decimal(6,2) DEFAULT NULL,
  `Bonificacion` decimal(6,2) DEFAULT NULL,
  PRIMARY KEY (`CodPuesto`),
  UNIQUE KEY `indice_unique_puesto` (`CodPuesto`),
  KEY `nombrepuesto_indice` (`NombrePuesto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `puesto`
--

LOCK TABLES `puesto` WRITE;
/*!40000 ALTER TABLE `puesto` DISABLE KEYS */;
INSERT INTO `puesto` VALUES (1,'Supervisor','Supervisa al personal',5000.00,250.00,500.00),(2,'Administrador de redes','Administra redes',6000.00,300.00,600.00),(3,'Adm-proyectos','Administra proyectos',7000.00,350.00,700.00),(4,'Gerente','Dirige la empresa',9000.00,500.00,1000.00),(5,'Cajero','Gestiona los cobros',3500.00,150.00,300.00),(6,'Asistente','Apoyo administrativo',4000.00,600.00,300.00);
/*!40000 ALTER TABLE `puesto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'controlpersonal'
--
/*!50003 DROP FUNCTION IF EXISTS `fnbono` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` FUNCTION `fnbono`(valor DECIMAL(6,2)) RETURNS decimal(6,2)
    DETERMINISTIC
BEGIN
    RETURN valor * 0.15;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `InsertarPuesto` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertarPuesto`(
    IN varCodPuesto INT,
    IN varNombrePuesto VARCHAR(45),
    IN varDescrip VARCHAR(45),
    IN varSueldoBase DECIMAL(6,2),
    IN varBonificacion DECIMAL(6,2)
)
BEGIN
    INSERT INTO Puesto
    VALUES (varCodPuesto,
        varNombrePuesto,
        varDescrip,
        varSueldoBase,
        fnbono(varSueldoBase),
        varBonificacion);
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Final view structure for view `personalpuesto`
--

/*!50001 DROP VIEW IF EXISTS `personalpuesto`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `personalpuesto` AS select `personal`.`Nombres` AS `Nombres`,`personal`.`Apellidos` AS `Apellidos`,`puesto`.`NombrePuesto` AS `NombrePuesto`,`puesto`.`SueldoBase` AS `SueldoBase` from ((`personal` join `asigna` on((`personal`.`CodPersona` = `asigna`.`CodPersona`))) join `puesto` on((`asigna`.`CodPuesto` = `puesto`.`CodPuesto`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-05 21:54:27
