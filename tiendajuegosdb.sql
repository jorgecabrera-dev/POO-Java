-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 14-12-2026 a las 07:10:14
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `tiendajuegosdb`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `id_cliente` int(10) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `rut` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`id_cliente`, `nombre`, `rut`) VALUES
(1001, 'Carlos Mendoza', '18.345.678-9'),
(1002, 'María José Silva', '15.234.567-2'),
(1003, 'Gonzalo Araya', '19.876.543-1'),
(1004, 'Valentina Rojas', '17.654.321-K'),
(1005, 'Sebastián Contreras', '20.123.456-7'),
(1006, 'Camila Fuentes', '16.789.012-3'),
(1007, 'Felipe Morales', '18.901.234-5'),
(1008, 'Daniela Espinoza', '19.456.789-0'),
(1009, 'Matías Sepúlveda', '17.321.654-8'),
(1010, 'Javiera Torres', '21.098.765-4'),
(1011, 'Enrique Iglesias', '10.456.324.3');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `venta`
--

CREATE TABLE `venta` (
  `id_venta` int(10) NOT NULL,
  `id_cliente` int(10) NOT NULL,
  `id_juego` int(10) NOT NULL,
  `total_pagado` double NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `venta`
--

INSERT INTO `venta` (`id_venta`, `id_cliente`, `id_juego`, `total_pagado`, `created_at`) VALUES
(10001, 1011, 1011, 17991, '2026-12-14 05:56:22');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `videojuego`
--

CREATE TABLE `videojuego` (
  `id_juego` int(10) NOT NULL,
  `titulo` varchar(100) NOT NULL,
  `genero` varchar(50) NOT NULL,
  `precio_base` double NOT NULL,
  `stock` int(10) NOT NULL,
  `es_digital` tinyint(1) NOT NULL,
  `costo_envio` double DEFAULT 0,
  `tamano_gb` double DEFAULT 0,
  `descuento_digital` double DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `videojuego`
--

INSERT INTO `videojuego` (`id_juego`, `titulo`, `genero`, `precio_base`, `stock`, `es_digital`, `costo_envio`, `tamano_gb`, `descuento_digital`) VALUES
(1001, 'The Legend of Zelda: Tears of the Kingdom', 'Aventura', 49990, 15, 0, 3990, NULL, NULL),
(1002, 'God of War Ragnarök', 'Acción', 44990, 10, 0, 3990, NULL, NULL),
(1003, 'Elden Ring', 'RPG', 39990, 8, 0, 3990, NULL, NULL),
(1004, 'Super Mario Bros. Wonder', 'Plataformas', 42990, 20, 0, 3990, NULL, NULL),
(1005, 'Grand Theft Auto V', 'Acción', 24990, 12, 0, 3990, NULL, NULL),
(1006, 'Cyberpunk 2077', 'RPG', 34990, 30, 1, 0, 70, 0.1),
(1007, 'Tu madre', 'Simulación', 620, 25, 1, 0, 1.2, 0.1),
(1008, 'Hollow Knight', 'Indie', 12990, 50, 1, 0, 9, 0.1),
(1009, 'Red Dead Redemption 2', 'Aventura', 29990, 18, 1, 0, 115, 0.1),
(1010, 'Femboy Futa House', 'Adultos', 8300, 14, 1, 0, 1.6, 0.1),
(1011, 'Zenless Zone Zero', 'RPG', 19990, 83, 1, 0, 38, 0.1),
(1012, 'Aristoputas', 'Eroge', 5500, 78, 0, 3990, NULL, NULL);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`id_cliente`);

--
-- Indices de la tabla `venta`
--
ALTER TABLE `venta`
  ADD PRIMARY KEY (`id_venta`);

--
-- Indices de la tabla `videojuego`
--
ALTER TABLE `videojuego`
  ADD PRIMARY KEY (`id_juego`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `id_cliente` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=1012;

--
-- AUTO_INCREMENT de la tabla `venta`
--
ALTER TABLE `venta`
  MODIFY `id_venta` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10002;

--
-- AUTO_INCREMENT de la tabla `videojuego`
--
ALTER TABLE `videojuego`
  MODIFY `id_juego` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=1013;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
