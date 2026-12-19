-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 27, 2022 at 03:18 PM
-- Server version: 10.4.24-MariaDB
-- PHP Version: 8.1.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_aplikasi`
--

-- --------------------------------------------------------

--
-- Table structure for table `tbl_admin`
--

CREATE TABLE `tbl_admin` (
  `id_user` varchar(10) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `nama_lengkap` varchar(100) NOT NULL,
  `jenis_kelamin` varchar(50) NOT NULL,
  `no_telp` varchar(16) NOT NULL,
  `alamat` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tbl_admin`
--

INSERT INTO `tbl_admin` (`id_user`, `username`, `password`, `nama_lengkap`, `jenis_kelamin`, `no_telp`, `alamat`) VALUES
('A0001', 'admin', 'admin', 'Muhammad Pradana', 'Laki - Laki', '08966238014', 'JL. Sutan Syahrir Gg. Teratai No. 10'),
('A0002', 'denny', '1234567890', 'Denny Kurniawan', 'Laki - Laki', '089662381480', 'JL. Manggis 2'),
('A0003', 'siti', '123456789', 'Siti Aisyah', 'Perempuan', '08234679012', 'JL. Anggur');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_barang`
--

CREATE TABLE `tbl_barang` (
  `kode_barang` varchar(10) NOT NULL,
  `nama_barang` varchar(50) NOT NULL,
  `vendor_barang` varchar(15) NOT NULL,
  `stok_barang` int(15) NOT NULL,
  `harga_barang` int(15) NOT NULL,
  `tanggal_masuk` date NOT NULL,
  `id_user` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tbl_barang`
--

INSERT INTO `tbl_barang` (`kode_barang`, `nama_barang`, `vendor_barang`, `stok_barang`, `harga_barang`, `tanggal_masuk`, `id_user`) VALUES
('B0001', 'Apple iMac Pro MQ2Y2ID/A', 'Apple', 19, 22150000, '2022-07-27', 'A0001'),
('B0002', 'Lenovo Yoga A940 AIO Desktop', 'Lenovo', 23, 50155250, '2022-07-27', 'A0001'),
('B0003', 'Lenovo AIO IdeaCentre 3 22ADA05', 'Lenovo', 25, 6003500, '2022-07-27', 'A0001'),
('B0004', 'Lenovo IdeaCentre AIO520', 'Lenovo', 43, 12007500, '2022-07-27', 'A0001'),
('B0005', 'Asus AIO V241EPT-BA7811TS /Core i7', 'Asus', 34, 20680000, '2022-07-27', 'A0001');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_detail_transaksi`
--

CREATE TABLE `tbl_detail_transaksi` (
  `id_transaksi` varchar(10) NOT NULL,
  `kode_barang` varchar(10) NOT NULL,
  `harga` int(15) NOT NULL,
  `banyak_barang` int(15) NOT NULL,
  `sub_total` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tbl_detail_transaksi`
--

INSERT INTO `tbl_detail_transaksi` (`id_transaksi`, `kode_barang`, `harga`, `banyak_barang`, `sub_total`) VALUES
('T0001', 'B0001', 22150000, 2, 44300000),
('T0001', 'B0002', 50155250, 1, 50155250),
('T0002', 'B0005', 20680000, 1, 20680000),
('T0002', 'B0004', 12007500, 2, 24015000),
('T0002', 'B0002', 50155250, 1, 50155250);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_transaksi`
--

CREATE TABLE `tbl_transaksi` (
  `id_transaksi` varchar(10) NOT NULL,
  `total` int(15) NOT NULL,
  `cash` int(15) NOT NULL,
  `kembali` int(15) NOT NULL,
  `tanggal_transaksi` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tbl_transaksi`
--

INSERT INTO `tbl_transaksi` (`id_transaksi`, `total`, `cash`, `kembali`, `tanggal_transaksi`) VALUES
('T0001', 94455250, 100000000, 5544750, '2022-07-27'),
('T0002', 94850250, 100000000, 5149750, '2022-07-27');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tbl_admin`
--
ALTER TABLE `tbl_admin`
  ADD PRIMARY KEY (`id_user`);

--
-- Indexes for table `tbl_barang`
--
ALTER TABLE `tbl_barang`
  ADD PRIMARY KEY (`kode_barang`),
  ADD KEY `ID_FK` (`id_user`) USING BTREE;

--
-- Indexes for table `tbl_detail_transaksi`
--
ALTER TABLE `tbl_detail_transaksi`
  ADD KEY `ID_TR` (`id_transaksi`) USING BTREE,
  ADD KEY `iD_KB` (`kode_barang`) USING BTREE;

--
-- Indexes for table `tbl_transaksi`
--
ALTER TABLE `tbl_transaksi`
  ADD PRIMARY KEY (`id_transaksi`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `tbl_barang`
--
ALTER TABLE `tbl_barang`
  ADD CONSTRAINT `FK_ID` FOREIGN KEY (`id_user`) REFERENCES `tbl_admin` (`id_user`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Constraints for table `tbl_detail_transaksi`
--
ALTER TABLE `tbl_detail_transaksi`
  ADD CONSTRAINT `FK_KB` FOREIGN KEY (`kode_barang`) REFERENCES `tbl_barang` (`kode_barang`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Constraints for table `tbl_transaksi`
--
ALTER TABLE `tbl_transaksi`
  ADD CONSTRAINT `FK_TR` FOREIGN KEY (`id_transaksi`) REFERENCES `tbl_detail_transaksi` (`id_transaksi`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
