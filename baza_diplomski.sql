/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - seminarski
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`seminarski` /*!40100 DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci */;

USE `seminarski`;

/*Table structure for table `nastavnik` */

DROP TABLE IF EXISTS `nastavnik`;

CREATE TABLE `nastavnik` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `ime` varchar(30) NOT NULL,
  `prezime` varchar(30) NOT NULL,
  `username` varchar(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `nastavnik` */

insert  into `nastavnik`(`id`,`ime`,`prezime`,`username`) values 
(2,'Jelena','Djapovic','wojihe2512@fanchatu.com'),
(7,'Mirjana','Boskovic','djapovicanja@gmail.com'),
(8,'Darko','Petrovic','uo9qz@dollicons.com'),
(9,'Violeta','Burblic','dicovi8612@exespay.com'),
(10,'Jelena','Marinkovic','djapovicanja@gmail.com'),
(11,'Jelena','Nedić','nedicjelena.78@gmail.com'),
(12,'Jelena','Simovic','jelena.s@gmail.com'),
(13,'Petar','Perišić','petar.p@gmail.com'),
(14,'Rastko','Milivojević','r.milivojevic@gmail.com'),
(15,'Ana','Rogić','ana@gmail.com');

/*Table structure for table `nivo_takmicenja` */

DROP TABLE IF EXISTS `nivo_takmicenja`;

CREATE TABLE `nivo_takmicenja` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `naziv` varchar(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `nivo_takmicenja` */

insert  into `nivo_takmicenja`(`id`,`naziv`) values 
(1,'Skolsko takmicenje'),
(2,'Opštinsko takmičenje'),
(3,'Okružno takmičenje'),
(4,'Republičko takmičenje');

/*Table structure for table `predmet` */

DROP TABLE IF EXISTS `predmet`;

CREATE TABLE `predmet` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `naziv` varchar(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `predmet` */

insert  into `predmet`(`id`,`naziv`) values 
(1,'Matematika'),
(2,'Srpski jezik i književnost'),
(3,'Fizika'),
(4,'Hemija'),
(5,'Engleski jezik'),
(6,'Biologija'),
(7,'Istorija'),
(8,'Informatika i računarstvo'),
(9,'Geografija'),
(10,'Francuski jezik');

/*Table structure for table `razred` */

DROP TABLE IF EXISTS `razred`;

CREATE TABLE `razred` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `redni_broj` int(11) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `razred` */

insert  into `razred`(`id`,`redni_broj`) values 
(1,5),
(2,6),
(3,7),
(4,8);

/*Table structure for table `sala` */

DROP TABLE IF EXISTS `sala`;

CREATE TABLE `sala` (
  `id_nastavnik` bigint(20) unsigned NOT NULL,
  `id_takmicenja` bigint(20) unsigned NOT NULL,
  `id_stavka` bigint(20) unsigned NOT NULL,
  `broj_sale` int(11) NOT NULL,
  `vreme_pocetka_dezurstva` varchar(30) NOT NULL,
  `trajanje_dezurstva` varchar(30) NOT NULL,
  PRIMARY KEY (`id_nastavnik`,`id_takmicenja`,`id_stavka`),
  KEY `id_takmicenja` (`id_takmicenja`),
  KEY `id_stavka` (`id_stavka`),
  CONSTRAINT `sala_ibfk_1` FOREIGN KEY (`id_nastavnik`) REFERENCES `nastavnik` (`id`),
  CONSTRAINT `sala_ibfk_2` FOREIGN KEY (`id_takmicenja`) REFERENCES `takmicenje` (`id`),
  CONSTRAINT `sala_ibfk_3` FOREIGN KEY (`id_stavka`) REFERENCES `stavka_takmicenja` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `sala` */

insert  into `sala`(`id_nastavnik`,`id_takmicenja`,`id_stavka`,`broj_sale`,`vreme_pocetka_dezurstva`,`trajanje_dezurstva`) values 
(2,8,8,55,'10:15:00','2h 45min'),
(7,8,8,25,'10:15:00','2h 15min'),
(9,8,8,35,'14:30:00','2h 30min'),
(10,8,9,5,'10:00:00','1h 30min');

/*Table structure for table `skola` */

DROP TABLE IF EXISTS `skola`;

CREATE TABLE `skola` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `naziv` varchar(30) NOT NULL,
  `grad` varchar(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `skola` */

insert  into `skola`(`id`,`naziv`,`grad`) values 
(1,'OS \"Dusan Jerkovic\"','Uzice'),
(2,'OS \"Aleksa Santic\"','Beograd'),
(3,'OS \"Vuk Karadjic\"','Novi Sad'),
(4,'OS \"Desanka Maksimovic\"','Beograd'),
(5,'OS \"Jovan Jovanovic Zmaj\"','Kragujevac'),
(6,'OS \"Vladislav Petkovic Dis\"','Nis'),
(7,'OS \"Branislav Nusic\"','Negotin');

/*Table structure for table `stavka_stavke_takmicenja` */

DROP TABLE IF EXISTS `stavka_stavke_takmicenja`;

CREATE TABLE `stavka_stavke_takmicenja` (
  `id_takmicenja` bigint(20) unsigned NOT NULL,
  `id_stavke` bigint(20) unsigned NOT NULL,
  `rb` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `broj_poena` int(11) NOT NULL,
  `rang` enum('BEZ_NAGRADE','PRVO_MESTO','DRUGO_MESTO','TRECE_MESTO') NOT NULL,
  `id_ucenik` bigint(20) unsigned NOT NULL,
  PRIMARY KEY (`id_takmicenja`,`id_stavke`,`rb`),
  KEY `rb` (`rb`),
  KEY `id_stavke` (`id_stavke`),
  KEY `id_ucenik` (`id_ucenik`),
  CONSTRAINT `stavka_stavke_takmicenja_ibfk_1` FOREIGN KEY (`id_takmicenja`) REFERENCES `takmicenje` (`id`),
  CONSTRAINT `stavka_stavke_takmicenja_ibfk_2` FOREIGN KEY (`id_stavke`) REFERENCES `stavka_takmicenja` (`id`),
  CONSTRAINT `stavka_stavke_takmicenja_ibfk_3` FOREIGN KEY (`id_ucenik`) REFERENCES `ucenik` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `stavka_stavke_takmicenja` */

insert  into `stavka_stavke_takmicenja`(`id_takmicenja`,`id_stavke`,`rb`,`broj_poena`,`rang`,`id_ucenik`) values 
(8,8,25,85,'DRUGO_MESTO',17),
(8,8,28,22,'BEZ_NAGRADE',18),
(8,9,27,25,'BEZ_NAGRADE',13),
(8,16,40,0,'BEZ_NAGRADE',21),
(8,18,43,0,'BEZ_NAGRADE',19),
(8,18,46,0,'BEZ_NAGRADE',14),
(22,13,32,0,'BEZ_NAGRADE',15),
(22,13,33,0,'BEZ_NAGRADE',17),
(22,13,35,0,'BEZ_NAGRADE',18),
(25,19,47,0,'BEZ_NAGRADE',15),
(25,19,48,0,'BEZ_NAGRADE',17),
(25,19,49,0,'BEZ_NAGRADE',18),
(25,19,58,0,'BEZ_NAGRADE',29),
(26,20,50,0,'BEZ_NAGRADE',18),
(26,20,51,0,'BEZ_NAGRADE',38),
(26,20,52,0,'BEZ_NAGRADE',29),
(27,21,53,0,'BEZ_NAGRADE',31),
(27,21,54,0,'BEZ_NAGRADE',34),
(28,22,55,0,'BEZ_NAGRADE',27),
(28,22,56,0,'BEZ_NAGRADE',36),
(28,23,57,0,'BEZ_NAGRADE',32);

/*Table structure for table `stavka_takmicenja` */

DROP TABLE IF EXISTS `stavka_takmicenja`;

CREATE TABLE `stavka_takmicenja` (
  `id_takmicenja` bigint(20) unsigned NOT NULL,
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `broj_nagrada` int(11) NOT NULL,
  `id_razreda` bigint(20) unsigned NOT NULL,
  PRIMARY KEY (`id_takmicenja`,`id`),
  KEY `id` (`id`),
  KEY `id_razreda` (`id_razreda`),
  CONSTRAINT `stavka_takmicenja_ibfk_1` FOREIGN KEY (`id_takmicenja`) REFERENCES `takmicenje` (`id`),
  CONSTRAINT `stavka_takmicenja_ibfk_2` FOREIGN KEY (`id_razreda`) REFERENCES `razred` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `stavka_takmicenja` */

insert  into `stavka_takmicenja`(`id_takmicenja`,`id`,`broj_nagrada`,`id_razreda`) values 
(8,8,0,4),
(8,9,0,1),
(8,16,0,3),
(8,18,0,2),
(22,13,0,4),
(25,19,0,4),
(26,20,0,4),
(27,21,0,3),
(28,22,0,2),
(28,23,0,3);

/*Table structure for table `takmicenje` */

DROP TABLE IF EXISTS `takmicenje`;

CREATE TABLE `takmicenje` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `datum_odrzavanja` date NOT NULL,
  `id_predmeta` bigint(20) unsigned NOT NULL,
  `id_skole` bigint(20) unsigned NOT NULL,
  `id_nivoa` bigint(20) unsigned NOT NULL,
  PRIMARY KEY (`id`),
  KEY `id_predmeta` (`id_predmeta`),
  KEY `id_skole` (`id_skole`),
  KEY `id_nivoa` (`id_nivoa`),
  CONSTRAINT `takmicenje_ibfk_1` FOREIGN KEY (`id_predmeta`) REFERENCES `predmet` (`id`),
  CONSTRAINT `takmicenje_ibfk_2` FOREIGN KEY (`id_skole`) REFERENCES `skola` (`id`),
  CONSTRAINT `takmicenje_ibfk_3` FOREIGN KEY (`id_nivoa`) REFERENCES `nivo_takmicenja` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `takmicenje` */

insert  into `takmicenje`(`id`,`datum_odrzavanja`,`id_predmeta`,`id_skole`,`id_nivoa`) values 
(8,'2026-02-20',1,4,1),
(22,'2026-05-27',2,4,1),
(25,'2026-06-15',3,2,2),
(26,'2026-06-15',4,3,1),
(27,'2026-06-15',6,7,2),
(28,'2026-06-17',2,5,3);

/*Table structure for table `ucenik` */

DROP TABLE IF EXISTS `ucenik`;

CREATE TABLE `ucenik` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `ime` varchar(30) NOT NULL,
  `prezime` varchar(30) NOT NULL,
  `jmbg` varchar(255) NOT NULL,
  `id_razred` bigint(20) unsigned NOT NULL,
  `pol` varchar(20) NOT NULL,
  `drzavljanstvo` varchar(50) NOT NULL,
  `mesto_rodjenja` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `id_razred` (`id_razred`),
  CONSTRAINT `ucenik_ibfk_1` FOREIGN KEY (`id_razred`) REFERENCES `razred` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

/*Data for the table `ucenik` */

insert  into `ucenik`(`id`,`ime`,`prezime`,`jmbg`,`id_razred`,`pol`,`drzavljanstvo`,`mesto_rodjenja`) values 
(13,'Anja','Đapović','BrdsldQgaPhHurYszW7/LA==',1,'Zenski','Republika Srbija','Uzice'),
(14,'Stefan','Djordjevic','Il0lra9Ws6/CBkA8MADuUw==',2,'Muski','Republika Srbija','Beograd'),
(15,'Ivana','Kostic Djordjevic','e3etPrUE35yAvWfRNyxEOw==',4,'Zenski','Republika Srbija','Leskovac, Vranje'),
(17,'Djurdja','Djapovic','yKwy8KYADIahatToWfC6Cw==',4,'Ženski','Republika Srbija','Uzice'),
(18,'Petar','Peric','+j/ZyWcWlPvynS7sXAUnkA==',4,'Muški','Republika Srbija','Uzice'),
(19,'Teodora','Dragic','7iUhi9GdA+VlHkQUKIk1SQ==',2,'Ženski','Republika Srbija','Beograd'),
(21,'Lazar','Hrebeljanovic','v7YvnojvfBRs39j5mvDNXw==',3,'Muški','Republika Srbija','Leskovac, Vranje'),
(22,'Milivoje','Rakić','WQaKlSCBYXLCpAufuubY9w==',1,'Muški','Bosna i Hercegovina','Banja Luka'),
(23,'Nemanja','Drobnjak','TSLPEWLyOt+kUpCgxkA/Rw==',1,'Muški','Republika Srbija','Smederevo, Požarevac'),
(24,'Viktor','Zelenski','XG9Z2+M4PW1FL1KLMPcKVw==',1,'Muški','Republika Srbija','Pančevo'),
(25,'Sofija','Simić','e4Ck7GsBe2GiWsapepGYIg==',1,'Ženski','Republika Srbija','Novi Sad'),
(26,'Radmila','Petrović','mgSv7gGdrsIu/8xcRKfiaA==',2,'Ženski','Republika Srbija','Peć'),
(27,'Teodosije','Žunić','tbkhx0eysKyYqaSK6h2AVw==',2,'Muški','Republika Crna Gora','Podgorica'),
(28,'Petra','Đorđević','1WmXiEEruYUWKdpNRs5j7A==',2,'Ženski','Republika Crna Gora','Cetinje'),
(29,'Vuk','Urošević','ZYAyXU8FwWrijtQqrygxDQ==',4,'Muški','Republika Srbija','Užice'),
(30,'Isidora','Mandić','HooOdBi8kXWq+dJWJD4EwQ==',4,'Ženski','Republika Srbija','Leskovac, Vranje'),
(31,'Oliver','Tešić','dgAlMomjAq5Gd1vs4OvEMw==',3,'Muški','Republika Hrvatska','Zagreb'),
(32,'Marko','Jovićević','c3A2EV2dfpyAtpGYVi4ITw==',3,'Muški','Republika Srbija','Užice'),
(33,'Đurđa','Đokić','tgiiGyeDJN9Yrg4zJAlyOg==',3,'Ženski','Republika Severna Makedonija','Skoplje'),
(34,'Jovana','Marković','r0TjArLdeyEkpiO0IUlnNw==',3,'Ženski','Republika Srbija','Bor, Zaječar'),
(35,'Igor','Obućina','M7WTP1cI1Y9BWMUT0RKQhQ==',1,'Muški','Republika Srbija','Kraljevo, Kruševac'),
(36,'Dejan','Perišić','qRxQnuAQvuV6Vjw1ipKmww==',2,'Muški','Republika Srbija','Vršac'),
(37,'Žaklina','Ivković','XmmuG0cI5EUyEYGu5m2OPQ==',3,'Ženski','Republika Srbija','Bor, Zaječar'),
(38,'Olivera','Ognjenović','fUxoFEm+evC52BSyPq3uNQ==',4,'Ženski','Republika Srbija','Užice');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
