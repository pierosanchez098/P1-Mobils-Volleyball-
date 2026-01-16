-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 16-01-2026 a las 21:15:31
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `voleyball`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `equips`
--

CREATE TABLE `equips` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) NOT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `first_competition` varchar(100) DEFAULT NULL,
  `last_competition` varchar(100) DEFAULT NULL,
  `participated_competitions` int(10) UNSIGNED DEFAULT 0,
  `victories` int(10) UNSIGNED DEFAULT 0,
  `podiums` int(10) UNSIGNED DEFAULT 0,
  `nacionalitat` char(2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `equips`
--

INSERT INTO `equips` (`id`, `nom`, `logo`, `first_competition`, `last_competition`, `participated_competitions`, `victories`, `podiums`, `nacionalitat`) VALUES
(1, 'Incheon Heungkuk Life Pink Spiders', '/img/equips/pink.png', 'KR V-League 2005', 'KR V-League 2025', 25, 10, 15, 'KR'),
(2, 'JT Marvelous', '/img/equips/Jtmarvelous.png', 'JP V.Premier League 2009', 'JP V.Premier League 2011', 12, 4, 6, 'JP'),
(3, 'Fenerbahçe İstanbul', '/img/equips/fenerbahce.png', 'TR Turkish League 2011', 'TR CEV Champions League 2017', 30, 10, 18, 'TR'),
(4, 'Shanghai Bright Ubest', '/img/equips/shanghai_bright.png', 'CN Chinese League 2017', 'CN Chinese League 2022', 15, 5, 8, 'CN'),
(5, 'Eczacıbaşı Dynavit', '/img/equips/eczacibasi.png', 'TR Turkish League 2018', 'TR FIVB Club World 2020', 18, 6, 10, 'TR'),
(6, 'CSKA Moscow', '/img/equips/cska.png', 'RU Russian League 1992', 'RU Russian League 1995', 10, 3, 5, 'RU'),
(7, 'Rossy Moscow', '/img/equips/rossy.png', 'RU Russian League 1995', 'RU Russian League 1996', 8, 2, 4, 'RU'),
(8, 'Mladost Zagreb', '/img/equips/mladost.png', 'HR Croatian League 1997', 'HR Croatian League 1998', 10, 4, 6, 'HR'),
(9, 'Hitachi Bellefille', '/img/equips/hitachi.png', 'JP V.League 1998', 'JP V.League 1999', 9, 3, 5, 'JP'),
(10, 'Uralochka NTMK Ekaterinburg', '/img/equips/uralochka.png', 'RU Russian Superliga 1999', 'RU Russian Superliga 2000', 12, 5, 7, 'RU'),
(11, 'Radio 105 Foppapedretti Bergamo', '/img/equips/bergamo.png', 'IT Italian League 2002', 'IT CEV Champions League 2005', 28, 12, 16, 'IT'),
(12, 'Monte Schiavo Banca Marche Jesi', '/img/equips/jesi.png', 'IT Italian League 2005', 'IT Italian League 2010', 20, 8, 11, 'IT'),
(13, 'Grupo 2002 Murcia', '/img/equips/murcia.png', 'ES Spanish League 2006', 'ES CEV Top Teams Cup 2007', 12, 5, 7, 'ES'),
(14, 'Zarechye Odintsovo', '/img/equips/zar.png', 'RU Russian Superliga 2007', 'RU Russian Superliga 2009', 14, 4, 6, 'RU'),
(15, 'Dinamo Krasnodar', '/img/equips/dynamo_krasnodar.png', 'RU Russian Superliga 2013', 'RU Russian Superliga 2018', 18, 6, 9, 'RU'),
(16, 'ŽOK Hercegovac', '/img/equips/her.png', 'BA Bosnia League 2010', 'BA Bosnia League 2011', 8, 2, 4, 'BA'),
(17, 'ŽOK Partizan Vizura', '/img/equips/vizura.png', 'RS Serbian League 2011', 'RS Serbian League 2015', 16, 7, 10, 'RS'),
(18, 'VakıfBank İstanbul', '/img/equips/vakifbank.png', 'TR Turkish League 2025', 'TR CEV Champions League 2026', 10, 4, 6, 'TR');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `jugadors`
--

CREATE TABLE `jugadors` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) NOT NULL,
  `nacionalitat` varchar(25) NOT NULL,
  `ruta_foto` varchar(255) NOT NULL,
  `data_naix` date NOT NULL,
  `debut_year` smallint(6) NOT NULL,
  `current_team` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `jugadors`
--

INSERT INTO `jugadors` (`id`, `nom`, `nacionalitat`, `ruta_foto`, `data_naix`, `debut_year`, `current_team`) VALUES
(1, 'Kim Yeon-koung', 'KR', '/img/jugadors/kim.jpeg', '1988-02-26', 2005, 'Retirada'),
(2, 'Liubov Sokolova', 'RU', '/img/jugadors/soko.jpg', '1977-12-04', 1992, 'Retirada'),
(3, 'Tijana Bošković', 'RS', '/img/jugadors/tijana.jpg', '1997-03-08', 2011, 'VakıfBank Spor Kulübü');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `stints`
--

CREATE TABLE `stints` (
  `id` int(11) NOT NULL,
  `jugador_id` int(11) NOT NULL,
  `equip_id` int(11) NOT NULL,
  `date_begin` date NOT NULL,
  `date_end` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `stints`
--

INSERT INTO `stints` (`id`, `jugador_id`, `equip_id`, `date_begin`, `date_end`) VALUES
(1, 1, 1, '2005-09-01', '2009-05-31'),
(2, 1, 2, '2009-10-01', '2011-05-31'),
(3, 1, 3, '2011-10-01', '2017-05-31'),
(4, 1, 4, '2017-11-01', '2018-05-31'),
(5, 1, 5, '2018-10-01', '2020-05-31'),
(6, 1, 1, '2020-10-01', '2021-05-31'),
(7, 1, 4, '2021-11-01', '2022-05-31'),
(8, 1, 1, '2022-10-01', NULL),
(9, 2, 6, '1992-09-01', '1995-05-31'),
(10, 2, 7, '1995-09-01', '1996-05-31'),
(11, 2, 8, '1997-09-01', '1998-05-31'),
(12, 2, 9, '1998-10-01', '1999-05-31'),
(13, 2, 10, '1999-09-01', '2000-05-31'),
(14, 2, 5, '2000-10-01', '2001-05-31'),
(15, 2, 11, '2002-10-01', '2005-05-31'),
(16, 2, 12, '2005-10-01', '2006-05-31'),
(17, 2, 13, '2006-10-01', '2007-05-31'),
(18, 2, 14, '2007-09-01', '2009-05-31'),
(19, 2, 12, '2009-10-01', '2010-05-31'),
(20, 2, 3, '2010-10-01', '2012-05-31'),
(21, 2, 5, '2012-10-01', '2013-05-31'),
(22, 2, 15, '2013-10-01', '2016-05-31'),
(23, 2, 15, '2017-10-01', '2018-05-31'),
(24, 3, 16, '2010-09-01', '2011-05-31'),
(25, 3, 17, '2011-09-01', '2015-05-31'),
(26, 3, 5, '2015-10-01', '2025-05-31'),
(27, 3, 18, '2025-10-01', NULL);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `equips`
--
ALTER TABLE `equips`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `jugadors`
--
ALTER TABLE `jugadors`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `stints`
--
ALTER TABLE `stints`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `jugador_id` (`jugador_id`,`equip_id`,`date_begin`),
  ADD KEY `equip_id` (`equip_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `equips`
--
ALTER TABLE `equips`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT de la tabla `jugadors`
--
ALTER TABLE `jugadors`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `stints`
--
ALTER TABLE `stints`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `stints`
--
ALTER TABLE `stints`
  ADD CONSTRAINT `stints_ibfk_1` FOREIGN KEY (`jugador_id`) REFERENCES `jugadors` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `stints_ibfk_2` FOREIGN KEY (`equip_id`) REFERENCES `equips` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
