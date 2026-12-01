-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 01-12-2026 a las 13:04:27
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `veterinaria_bd`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `consultas`
--

CREATE TABLE `consultas` (
  `id` int(11) NOT NULL,
  `id_mascota` int(11) NOT NULL,
  `fecha` date NOT NULL,
  `motivo` varchar(150) NOT NULL,
  `diagnostico` varchar(255) NOT NULL,
  `observaciones` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `consultas`
--

INSERT INTO `consultas` (`id`, `id_mascota`, `fecha`, `motivo`, `diagnostico`, `observaciones`) VALUES
(1, 1, '2026-12-01', 'El dueño solicita la aplicación de la vacuna anual.', 'Paciente en buen estado general.', 'Se aplica la vacuna correspondiente y se registra la próxima fecha de vacunación.'),
(2, 2, '2026-12-01', 'Presenta vómitos frecuentes y decaimiento desde el día anterior.', 'Cuadro gastrointestinal en evaluación.', 'Se indica hidratación, estudios según evolución y seguimiento veterinario.'),
(3, 3, '2026-12-01', 'El dueño lleva a su mascota para un chequeo de rutina.', 'Buen estado general, sin alteraciones aparentes.', 'Se controla peso, temperatura y estado general. Se recomienda continuar con controles periódicos.'),
(4, 4, '2026-12-01', 'El dueño trae a su perro porque se rasca mucho una oreja y sacude constantemente la cabeza.', 'Otitis externa.', '- Se realiza limpieza del oído y se indica tratamiento. Se recomienda control en 7 días.'),
(5, 5, '2026-12-01', 'El dueño trae a su perro porque presenta diarrea, vómitos y falta de apetito desde hace dos días.', 'Gastroenteritis aguda, pendiente de evaluación de la evolución.', 'Se recomienda mantener una buena hidratación, realizar una dieta adecuada y controlar los síntomas. Se indica seguimiento veterinario en 48 horas.');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `mascotas`
--

CREATE TABLE `mascotas` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `especie` varchar(50) NOT NULL,
  `raza` varchar(50) DEFAULT NULL,
  `nombre_dueno` varchar(100) NOT NULL,
  `telefono` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `mascotas`
--

INSERT INTO `mascotas` (`id`, `nombre`, `especie`, `raza`, `nombre_dueno`, `telefono`) VALUES
(1, 'Mimoo', 'Perro', 'Caniche', 'Lourdes', '1122334455'),
(2, 'Reina', 'Perro', 'Callejero', 'Cata', '12345678'),
(3, 'Negro', 'Perro', 'Callejero', 'Javier', '1234556'),
(4, 'Curly', 'Perro', 'Caniche', 'Luciana', '1138897851'),
(5, 'Ringo', 'Perro', 'Mestizo', 'Lisandro', '1133445566');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `consultas`
--
ALTER TABLE `consultas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_consulta_mascota` (`id_mascota`);

--
-- Indices de la tabla `mascotas`
--
ALTER TABLE `mascotas`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `consultas`
--
ALTER TABLE `consultas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `mascotas`
--
ALTER TABLE `mascotas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `consultas`
--
ALTER TABLE `consultas`
  ADD CONSTRAINT `fk_consulta_mascota_rel` FOREIGN KEY (`id_mascota`) REFERENCES `mascotas` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
