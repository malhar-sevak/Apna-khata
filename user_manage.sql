-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 29, 2024 at 07:14 AM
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
-- Database: `user_manage`
--

-- --------------------------------------------------------

--
-- Table structure for table `budget_buddymode`
--

CREATE TABLE `budget_buddymode` (
  `User_ID` int(20) NOT NULL,
  `BB_id` int(20) NOT NULL,
  `Monthly_goal` bigint(50) NOT NULL,
  `BB_amount` bigint(50) NOT NULL,
  `daily_allowance` bigint(50) NOT NULL,
  `date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `expense_manager`
--

CREATE TABLE `expense_manager` (
  `u_id` int(5) NOT NULL,
  `exp_id` varchar(100) NOT NULL,
  `amount` bigint(10) NOT NULL,
  `exp_category` varchar(20) NOT NULL,
  `payment_type` varchar(20) NOT NULL,
  `exp_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `expense_manager`
--

INSERT INTO `expense_manager` (`u_id`, `exp_id`, `amount`, `exp_category`, `payment_type`, `exp_date`) VALUES
(12345, '83466637-29aa-4234-95e1-bb484a76974d', 2000, 'sports', 'upi', '2024-08-27');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `user_id` int(20) NOT NULL,
  `user_name` varchar(10) NOT NULL,
  `user_pn` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`user_id`, `user_name`, `user_pn`) VALUES
(12345, 'Malhar', '9898502188'),
(45231, 'Joe', '1234567890'),
(45698, 'John', '7383428684');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `budget_buddymode`
--
ALTER TABLE `budget_buddymode`
  ADD PRIMARY KEY (`BB_id`),
  ADD KEY `buddy_id` (`User_ID`);

--
-- Indexes for table `expense_manager`
--
ALTER TABLE `expense_manager`
  ADD PRIMARY KEY (`exp_id`),
  ADD KEY `User_ID` (`u_id`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `budget_buddymode`
--
ALTER TABLE `budget_buddymode`
  MODIFY `BB_id` int(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `user_id` int(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=123456790;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `budget_buddymode`
--
ALTER TABLE `budget_buddymode`
  ADD CONSTRAINT `buddy_id` FOREIGN KEY (`User_ID`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `expense_manager`
--
ALTER TABLE `expense_manager`
  ADD CONSTRAINT `User_ID` FOREIGN KEY (`u_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
