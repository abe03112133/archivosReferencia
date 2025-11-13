-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 18-03-2025 a las 00:26:32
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
-- Base de datos: `smartreport_bd`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `datolinea`
--

CREATE TABLE `datolinea` (
  `IDDATOLINEA` int(11) NOT NULL,
  `ALTO` double DEFAULT NULL,
  `ANCHO` double DEFAULT NULL,
  `HORAREVISION` varchar(255) DEFAULT NULL,
  `LARGO` double DEFAULT NULL,
  `PESO` double DEFAULT NULL,
  `TEMSALIDA` double DEFAULT NULL,
  `id_equipo` int(11) DEFAULT NULL,
  `id_empleado` int(11) DEFAULT NULL,
  `id_produccion` int(11) DEFAULT NULL,
  `id_linea` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `equipo`
--

CREATE TABLE `equipo` (
  `IDEQUIPO` int(11) NOT NULL,
  `NOMBREEQUIPO` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `equipo`
--

INSERT INTO `equipo` (`IDEQUIPO`, `NOMBREEQUIPO`) VALUES
(1, 'Formadora'),
(2, 'Divisora'),
(3, 'Horno'),
(4, 'Enfriador'),
(5, 'Congelador'),
(6, 'Calidad');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `linea`
--

CREATE TABLE `linea` (
  `NOLINEA` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `linea`
--

INSERT INTO `linea` (`NOLINEA`) VALUES
(1),
(2),
(3),
(4),
(5),
(6),
(7),
(8),
(9);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `lote`
--

CREATE TABLE `lote` (
  `BATCHID` int(11) NOT NULL,
  `AZUCAR` double DEFAULT NULL,
  `BATIDORA` int(11) DEFAULT NULL,
  `CANTAGUA` double DEFAULT NULL,
  `HARINA` double DEFAULT NULL,
  `HORADESCARGA` varchar(255) DEFAULT NULL,
  `HORAFINALBATIDO` varchar(255) DEFAULT NULL,
  `HORAINICIOBATIDO` varchar(255) DEFAULT NULL,
  `SILO` int(11) DEFAULT NULL,
  `TEMPAGUA` double DEFAULT NULL,
  `TEMPFINAL` double DEFAULT NULL,
  `TEMPHARINA` double DEFAULT NULL,
  `id_empleado` int(11) DEFAULT NULL,
  `id_produccion` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `merma`
--

CREATE TABLE `merma` (
  `IDMERMA` int(11) NOT NULL,
  `ABIERTO` double DEFAULT NULL,
  `ARRUGADODESCONGELADO` double DEFAULT NULL,
  `CHAROLAS` double DEFAULT NULL,
  `DEFORME` double DEFAULT NULL,
  `DORADO` double DEFAULT NULL,
  `MASA` double DEFAULT NULL,
  `MEDICIONES` double DEFAULT NULL,
  `OBSERVACION` varchar(255) DEFAULT NULL,
  `OTRO` double DEFAULT NULL,
  `PEGADAODOBLE` double DEFAULT NULL,
  `PISO` double DEFAULT NULL,
  `PRODUCCION` double DEFAULT NULL,
  `SINCORTE` double DEFAULT NULL,
  `id_empleado` int(11) DEFAULT NULL,
  `id_produccion` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `permiso`
--

CREATE TABLE `permiso` (
  `IDPERMISOS` int(11) NOT NULL,
  `DESCRIPCION` varchar(255) DEFAULT NULL,
  `NOMBRE` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `permiso`
--

INSERT INTO `permiso` (`IDPERMISOS`, `DESCRIPCION`, `NOMBRE`) VALUES
(1, 'Visualizacion de Dashboard', 'Operador'),
(2, 'Escritura y Lectura para ingreso de tarimas en almacen', 'Acomodador'),
(3, 'Escritura y Lectura para baja de tarimas en almacen', 'Surtidor'),
(4, 'Permisos de Acomodador y de Surtidor', 'Supervisor de Mercancias'),
(5, 'Escritura y Lectura de produccion', 'Konig'),
(6, 'Escritura y Lectura de produccion', 'Mecatherm'),
(7, 'Escritura y Lectura de merma y revisiones', 'Calidad'),
(8, 'Todos los permisos de produccion', 'Supervisor'),
(9, 'Todos los permisos de produccion y permisos de aplicacion', 'Administrador');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `produccion`
--

CREATE TABLE `produccion` (
  `IDPRODUCCION` int(11) NOT NULL,
  `ESTADO` tinyint(1) DEFAULT 0,
  `FECHA` date DEFAULT NULL,
  `id_producto` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
  `CODIGO` int(11) NOT NULL,
  `NOMBRE` varchar(255) DEFAULT NULL,
  `CODNOMBRE` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`CODIGO`, `NOMBRE`, `CODNOMBRE`) VALUES
(223125, 'Telera', 'TEL'),
(232044, 'Pan Integral', 'PIG'),
(242052, 'Pan Blanco Grande', 'PBG'),
(242125, 'Pan Blanco Chico', 'PBCH'),
(324562, 'Virginia', 'VIR');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `puestoempleado`
--

CREATE TABLE `puestoempleado` (
  `IDPUESTO` int(11) NOT NULL,
  `CODIGO` int(11) DEFAULT NULL,
  `PUESTO` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `puestoempleado`
--

INSERT INTO `puestoempleado` (`IDPUESTO`, `CODIGO`, `PUESTO`) VALUES
(1, 1303, 'PESADOR'),
(2, 1304, 'SUPERVISOR DE REC DE MATERIALES'),
(3, 1291, 'SURTIDOR'),
(4, 1255, 'DIRECTOR DE PLANTA'),
(5, 1294, 'ANALISTA DE MANUFACTURA'),
(6, 1305, 'SUPERVISOR DE CALIDAD'),
(7, 1341, 'INSPECTOR DE CALIDAD'),
(8, 1343, 'AUXILIAR DE CALIDAD'),
(9, 1280, 'MANTENIMIENTO'),
(10, 1313, 'SUPERVISOR DE PRODUCCION'),
(11, 1312, 'SUPERINTENDENTE'),
(12, 1299, 'HORNERO'),
(13, 1300, 'ACOMODADOR'),
(14, 1306, 'DESCANSERO'),
(15, 1293, 'MASERO'),
(16, 1296, 'DIVISOR - FORMADOR'),
(17, 1297, 'AUXILIAR EMPAQUE');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `slot`
--

CREATE TABLE `slot` (
  `IDSLOT` int(11) NOT NULL,
  `CODSLOT` varchar(255) DEFAULT NULL,
  `ESPACIOS` longblob DEFAULT NULL,
  `ESTADO` tinyint(1) DEFAULT 0,
  `NIVEL` int(11) DEFAULT NULL,
  `NUMERO` int(11) DEFAULT NULL,
  `TIPO` tinyint(1) DEFAULT 0,
  `VERSION` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tarima`
--

CREATE TABLE `tarima` (
  `IDTARIMA` int(11) NOT NULL,
  `CODTARIMA` int(11) DEFAULT NULL,
  `FECHASURTIDO` date DEFAULT NULL,
  `HORAALMACEN` varchar(255) DEFAULT NULL,
  `TIPO` varchar(255) DEFAULT NULL,
  `id_empleado` int(11) DEFAULT NULL,
  `id_produccion` int(11) NOT NULL,
  `idSlot` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `IDEMPLEADO` int(11) NOT NULL,
  `APELLIDO` varchar(255) DEFAULT NULL,
  `CONTRASENA` varchar(255) DEFAULT NULL,
  `INGRESO` date DEFAULT NULL,
  `NOEMPLEADO` int(11) DEFAULT NULL,
  `NOMBRE` varchar(255) DEFAULT NULL,
  `STATUS` tinyint(1) DEFAULT 0,
  `id_puesto` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`IDEMPLEADO`, `APELLIDO`, `CONTRASENA`, `INGRESO`, `NOEMPLEADO`, `NOMBRE`, `STATUS`, `id_puesto`) VALUES
(1, 'Mendez', 'a1234', '2022-08-30', 73, 'Abel', 1, 10);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario_permisos`
--

CREATE TABLE `usuario_permisos` (
  `id_usuario` int(11) NOT NULL,
  `id_permiso` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuario_permisos`
--

INSERT INTO `usuario_permisos` (`id_usuario`, `id_permiso`) VALUES
(1, 9);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `datolinea`
--
ALTER TABLE `datolinea`
  ADD PRIMARY KEY (`IDDATOLINEA`),
  ADD KEY `FK_DATOLINEA_id_equipo` (`id_equipo`),
  ADD KEY `FK_DATOLINEA_id_linea` (`id_linea`),
  ADD KEY `FK_DATOLINEA_id_produccion` (`id_produccion`),
  ADD KEY `FK_DATOLINEA_id_empleado` (`id_empleado`);

--
-- Indices de la tabla `equipo`
--
ALTER TABLE `equipo`
  ADD PRIMARY KEY (`IDEQUIPO`);

--
-- Indices de la tabla `linea`
--
ALTER TABLE `linea`
  ADD PRIMARY KEY (`NOLINEA`);

--
-- Indices de la tabla `lote`
--
ALTER TABLE `lote`
  ADD PRIMARY KEY (`BATCHID`),
  ADD KEY `FK_LOTE_id_produccion` (`id_produccion`),
  ADD KEY `FK_LOTE_id_empleado` (`id_empleado`);

--
-- Indices de la tabla `merma`
--
ALTER TABLE `merma`
  ADD PRIMARY KEY (`IDMERMA`),
  ADD KEY `FK_MERMA_id_produccion` (`id_produccion`),
  ADD KEY `FK_MERMA_id_empleado` (`id_empleado`);

--
-- Indices de la tabla `permiso`
--
ALTER TABLE `permiso`
  ADD PRIMARY KEY (`IDPERMISOS`);

--
-- Indices de la tabla `produccion`
--
ALTER TABLE `produccion`
  ADD PRIMARY KEY (`IDPRODUCCION`),
  ADD KEY `FK_PRODUCCION_id_producto` (`id_producto`);

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`CODIGO`);

--
-- Indices de la tabla `puestoempleado`
--
ALTER TABLE `puestoempleado`
  ADD PRIMARY KEY (`IDPUESTO`);

--
-- Indices de la tabla `slot`
--
ALTER TABLE `slot`
  ADD PRIMARY KEY (`IDSLOT`);

--
-- Indices de la tabla `tarima`
--
ALTER TABLE `tarima`
  ADD PRIMARY KEY (`IDTARIMA`),
  ADD KEY `FK_TARIMA_id_produccion` (`id_produccion`),
  ADD KEY `FK_TARIMA_id_empleado` (`id_empleado`),
  ADD KEY `FK_TARIMA_idSlot` (`idSlot`);

--
-- Indices de la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`IDEMPLEADO`),
  ADD KEY `FK_USUARIO_id_puesto` (`id_puesto`);

--
-- Indices de la tabla `usuario_permisos`
--
ALTER TABLE `usuario_permisos`
  ADD PRIMARY KEY (`id_usuario`,`id_permiso`),
  ADD KEY `FK_usuario_permisos_id_permiso` (`id_permiso`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `datolinea`
--
ALTER TABLE `datolinea`
  MODIFY `IDDATOLINEA` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `equipo`
--
ALTER TABLE `equipo`
  MODIFY `IDEQUIPO` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `linea`
--
ALTER TABLE `linea`
  MODIFY `NOLINEA` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `merma`
--
ALTER TABLE `merma`
  MODIFY `IDMERMA` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `permiso`
--
ALTER TABLE `permiso`
  MODIFY `IDPERMISOS` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `produccion`
--
ALTER TABLE `produccion`
  MODIFY `IDPRODUCCION` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `puestoempleado`
--
ALTER TABLE `puestoempleado`
  MODIFY `IDPUESTO` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT de la tabla `slot`
--
ALTER TABLE `slot`
  MODIFY `IDSLOT` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `tarima`
--
ALTER TABLE `tarima`
  MODIFY `IDTARIMA` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `usuario`
--
ALTER TABLE `usuario`
  MODIFY `IDEMPLEADO` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `datolinea`
--
ALTER TABLE `datolinea`
  ADD CONSTRAINT `FK_DATOLINEA_id_empleado` FOREIGN KEY (`id_empleado`) REFERENCES `usuario` (`IDEMPLEADO`),
  ADD CONSTRAINT `FK_DATOLINEA_id_equipo` FOREIGN KEY (`id_equipo`) REFERENCES `equipo` (`IDEQUIPO`),
  ADD CONSTRAINT `FK_DATOLINEA_id_linea` FOREIGN KEY (`id_linea`) REFERENCES `linea` (`NOLINEA`),
  ADD CONSTRAINT `FK_DATOLINEA_id_produccion` FOREIGN KEY (`id_produccion`) REFERENCES `produccion` (`IDPRODUCCION`);

--
-- Filtros para la tabla `lote`
--
ALTER TABLE `lote`
  ADD CONSTRAINT `FK_LOTE_id_empleado` FOREIGN KEY (`id_empleado`) REFERENCES `usuario` (`IDEMPLEADO`),
  ADD CONSTRAINT `FK_LOTE_id_produccion` FOREIGN KEY (`id_produccion`) REFERENCES `produccion` (`IDPRODUCCION`);

--
-- Filtros para la tabla `merma`
--
ALTER TABLE `merma`
  ADD CONSTRAINT `FK_MERMA_id_empleado` FOREIGN KEY (`id_empleado`) REFERENCES `usuario` (`IDEMPLEADO`),
  ADD CONSTRAINT `FK_MERMA_id_produccion` FOREIGN KEY (`id_produccion`) REFERENCES `produccion` (`IDPRODUCCION`);

--
-- Filtros para la tabla `produccion`
--
ALTER TABLE `produccion`
  ADD CONSTRAINT `FK_PRODUCCION_id_producto` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`CODIGO`);

--
-- Filtros para la tabla `tarima`
--
ALTER TABLE `tarima`
  ADD CONSTRAINT `FK_TARIMA_idSlot` FOREIGN KEY (`idSlot`) REFERENCES `slot` (`IDSLOT`),
  ADD CONSTRAINT `FK_TARIMA_id_empleado` FOREIGN KEY (`id_empleado`) REFERENCES `usuario` (`IDEMPLEADO`),
  ADD CONSTRAINT `FK_TARIMA_id_produccion` FOREIGN KEY (`id_produccion`) REFERENCES `produccion` (`IDPRODUCCION`);

--
-- Filtros para la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD CONSTRAINT `FK_USUARIO_id_puesto` FOREIGN KEY (`id_puesto`) REFERENCES `puestoempleado` (`IDPUESTO`);

--
-- Filtros para la tabla `usuario_permisos`
--
ALTER TABLE `usuario_permisos`
  ADD CONSTRAINT `FK_usuario_permisos_id_permiso` FOREIGN KEY (`id_permiso`) REFERENCES `permiso` (`IDPERMISOS`),
  ADD CONSTRAINT `FK_usuario_permisos_id_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`IDEMPLEADO`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
