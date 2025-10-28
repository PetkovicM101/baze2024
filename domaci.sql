-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 08, 2024 at 09:31 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `domaci`
--

-- --------------------------------------------------------

--
-- Table structure for table `gasovi`
--

CREATE TABLE `gasovi` (
  `gas_id` int(11) NOT NULL,
  `naziv` varchar(30) NOT NULL,
  `kolicina_gasa` int(11) NOT NULL,
  `opasan` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `gasovi`
--

INSERT INTO `gasovi` (`gas_id`, `naziv`, `kolicina_gasa`, `opasan`) VALUES
(1, 'azot', 60, 0),
(2, 'helijum', 70, 1),
(3, 'kriptonom', 49, 0),
(4, 'fluor', 65, 1),
(5, 'ksenonom', 57, 1);

-- --------------------------------------------------------

--
-- Table structure for table `korisnik`
--

CREATE TABLE `korisnik` (
  `id_korisnika` int(11) NOT NULL,
  `ime` varchar(30) NOT NULL,
  `prezime` varchar(30) NOT NULL,
  `username` varchar(30) NOT NULL,
  `password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `korisnik`
--

INSERT INTO `korisnik` (`id_korisnika`, `ime`, `prezime`, `username`, `password`) VALUES
(1, 'Luka', 'Trajkovic', 'tluka03', 'lukateli22'),
(2, 'Mihajlo', 'Petkovic', 'ngami', 'ngami'),
(3, 'pera', 'peric', 'pera123', 'pera123'),
(4, 'nikola', 'nikolic', 'nikola123', 'nikola123'),
(5, 'zika', 'zikic', 'zika123', 'zika123');

-- --------------------------------------------------------

--
-- Table structure for table `kupljena_karta`
--

CREATE TABLE `kupljena_karta` (
  `kupljena_id` int(11) NOT NULL,
  `broj_karte` int(11) NOT NULL,
  `vlasnik_karte` int(11) NOT NULL,
  `destinacija` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kupljena_karta`
--

INSERT INTO `kupljena_karta` (`kupljena_id`, `broj_karte`, `vlasnik_karte`, `destinacija`) VALUES
(13, 13, 1, 'europa'),
(14, 14, 1, 'europa'),
(15, 15, 1, 'europa'),
(16, 16, 1, 'europa'),
(92, 92, 1, 'europa'),
(93, 93, 1, 'europa'),
(94, 94, 1, 'europa'),
(95, 95, 1, 'europa');

-- --------------------------------------------------------

--
-- Table structure for table `kupljeni_stanovi`
--

CREATE TABLE `kupljeni_stanovi` (
  `kupljen_stan_id` int(11) NOT NULL,
  `naziv_objekta` varchar(30) NOT NULL,
  `kvadratura` int(11) NOT NULL,
  `vlasnik_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `planeta`
--

CREATE TABLE `planeta` (
  `planeta_id` int(11) NOT NULL,
  `udaljenost_od_zvezda` int(11) NOT NULL,
  `najniza_temperatura` int(11) NOT NULL,
  `najvisa_temperatura` int(11) NOT NULL,
  `kiseonik` int(11) NOT NULL,
  `maksimalna_visina_atmosfere` int(11) NOT NULL,
  `broj_preminulih` int(11) NOT NULL,
  `naziv` varchar(30) NOT NULL,
  `gas` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `planeta`
--

INSERT INTO `planeta` (`planeta_id`, `udaljenost_od_zvezda`, `najniza_temperatura`, `najvisa_temperatura`, `kiseonik`, `maksimalna_visina_atmosfere`, `broj_preminulih`, `naziv`, `gas`) VALUES
(1, 150, 175, 275, 17, 1000, 3, 'europa', 1),
(2, 100, 175, 300, 10, 1500, 0, 'venera', 2),
(3, 150, 150, 225, 46, 1040, 5, 'mars', 3),
(4, 110, 100, 299, 44, 1500, 3, 'saturn', 5),
(5, 131, 156, 225, 23, 1188, 23, 'neptun', 2);

-- --------------------------------------------------------

--
-- Table structure for table `prevoz`
--

CREATE TABLE `prevoz` (
  `prevoz_id` int(11) NOT NULL,
  `datum_polaska` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `planeta` int(11) NOT NULL,
  `vrsta_prevoza` varchar(30) NOT NULL,
  `broj_prevoza` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `prevoz`
--

INSERT INTO `prevoz` (`prevoz_id`, `datum_polaska`, `planeta`, `vrsta_prevoza`, `broj_prevoza`) VALUES
(1, '2024-06-08 19:21:37', 1, 'spejs_satl', 11),
(2, '2024-06-08 19:21:39', 1, 'raketa', 90),
(3, '2024-06-08 19:29:05', 3, 'spejs_satl', 24),
(4, '2024-06-08 19:29:05', 4, 'raketa', 35),
(5, '2024-06-08 19:29:32', 5, 'spejs_satl', 50);

-- --------------------------------------------------------

--
-- Table structure for table `stanovi`
--

CREATE TABLE `stanovi` (
  `stan_id` int(11) NOT NULL,
  `naziv` varchar(30) NOT NULL,
  `planeta` int(11) NOT NULL,
  `broj_stanova` int(11) NOT NULL,
  `kvadratura` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `stanovi`
--

INSERT INTO `stanovi` (`stan_id`, `naziv`, `planeta`, `broj_stanova`, `kvadratura`) VALUES
(1, 'stan_europa', 1, 21, 100),
(2, 'stan_europa2', 1, 9, 75),
(3, 'stan_mars', 3, 45, 80),
(4, 'stan_mars3', 4, 23, 46),
(5, 'stan_mars2', 3, 23, 45);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `gasovi`
--
ALTER TABLE `gasovi`
  ADD PRIMARY KEY (`gas_id`);

--
-- Indexes for table `korisnik`
--
ALTER TABLE `korisnik`
  ADD PRIMARY KEY (`id_korisnika`);

--
-- Indexes for table `kupljena_karta`
--
ALTER TABLE `kupljena_karta`
  ADD PRIMARY KEY (`kupljena_id`),
  ADD KEY `korisnik` (`vlasnik_karte`);

--
-- Indexes for table `kupljeni_stanovi`
--
ALTER TABLE `kupljeni_stanovi`
  ADD PRIMARY KEY (`kupljen_stan_id`),
  ADD KEY `vlasnik_id` (`vlasnik_id`);

--
-- Indexes for table `planeta`
--
ALTER TABLE `planeta`
  ADD PRIMARY KEY (`planeta_id`),
  ADD KEY `gas` (`gas`);

--
-- Indexes for table `prevoz`
--
ALTER TABLE `prevoz`
  ADD PRIMARY KEY (`prevoz_id`),
  ADD KEY `planeta` (`planeta`);

--
-- Indexes for table `stanovi`
--
ALTER TABLE `stanovi`
  ADD PRIMARY KEY (`stan_id`),
  ADD KEY `planeta` (`planeta`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `gasovi`
--
ALTER TABLE `gasovi`
  MODIFY `gas_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `korisnik`
--
ALTER TABLE `korisnik`
  MODIFY `id_korisnika` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `kupljena_karta`
--
ALTER TABLE `kupljena_karta`
  MODIFY `kupljena_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=96;

--
-- AUTO_INCREMENT for table `kupljeni_stanovi`
--
ALTER TABLE `kupljeni_stanovi`
  MODIFY `kupljen_stan_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT for table `planeta`
--
ALTER TABLE `planeta`
  MODIFY `planeta_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `prevoz`
--
ALTER TABLE `prevoz`
  MODIFY `prevoz_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `stanovi`
--
ALTER TABLE `stanovi`
  MODIFY `stan_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `kupljena_karta`
--
ALTER TABLE `kupljena_karta`
  ADD CONSTRAINT `korisnik` FOREIGN KEY (`vlasnik_karte`) REFERENCES `korisnik` (`id_korisnika`);

--
-- Constraints for table `kupljeni_stanovi`
--
ALTER TABLE `kupljeni_stanovi`
  ADD CONSTRAINT `vlasnik_id` FOREIGN KEY (`vlasnik_id`) REFERENCES `korisnik` (`id_korisnika`);

--
-- Constraints for table `planeta`
--
ALTER TABLE `planeta`
  ADD CONSTRAINT `planeta_ibfk_1` FOREIGN KEY (`gas`) REFERENCES `gasovi` (`gas_id`);

--
-- Constraints for table `prevoz`
--
ALTER TABLE `prevoz`
  ADD CONSTRAINT `prevoz_ibfk_1` FOREIGN KEY (`planeta`) REFERENCES `planeta` (`planeta_id`);

--
-- Constraints for table `stanovi`
--
ALTER TABLE `stanovi`
  ADD CONSTRAINT `stanovi_ibfk_1` FOREIGN KEY (`planeta`) REFERENCES `planeta` (`planeta_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
