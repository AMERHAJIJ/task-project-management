-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: 12 ديسمبر 2025 الساعة 18:16
-- إصدار الخادم: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `todo`
--

-- --------------------------------------------------------

--
-- بنية الجدول `projects`
--

CREATE TABLE `projects` (
  `id` int(11) NOT NULL,
  `name` varchar(150) NOT NULL,
  `description` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- إرجاع أو استيراد بيانات الجدول `projects`
--

INSERT INTO `projects` (`id`, `name`, `description`, `created_at`, `updated_at`) VALUES
(1, 'Veri Madenciliği Final', 'Analiz ve sınıflandırma için görev yönetim sistemi', '2025-12-10 12:13:37', '2025-12-10 12:13:37'),
(2, 'qw', 'qw', '2025-12-10 12:17:39', '2025-12-10 12:17:39'),
(3, 'Test Project', 'Testing Assign and Complete', '2025-12-10 12:28:11', '2025-12-10 12:28:11'),
(4, 'Deep Learning Final', 'Deep Learning Final aaa', '2025-12-10 12:45:02', '2025-12-10 12:45:02'),
(5, 'Test Project2', 'Final test before submission', '2025-12-11 17:07:42', '2025-12-11 17:07:42'),
(6, 'Website Redesign', 'Redesign company website with modern UI', '2025-12-11 17:15:45', '2025-12-11 17:15:45'),
(7, 'Mobile App', 'Develop iOS and Android mobile application', '2025-12-11 17:15:45', '2025-12-11 17:15:45'),
(8, 'Marketing Campaign', 'Q1 2024 marketing campaign planning', '2025-12-11 17:15:45', '2025-12-11 17:15:45');

-- --------------------------------------------------------

--
-- بنية الجدول `tasks`
--

CREATE TABLE `tasks` (
  `id` int(11) NOT NULL,
  `title` varchar(200) NOT NULL,
  `description` text DEFAULT NULL,
  `priority` enum('High','Medium','Low') DEFAULT NULL,
  `deadline` date DEFAULT NULL,
  `estimated_hours` int(11) DEFAULT 0,
  `completed` tinyint(1) DEFAULT 0,
  `project_id` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- إرجاع أو استيراد بيانات الجدول `tasks`
--

INSERT INTO `tasks` (`id`, `title`, `description`, `priority`, `deadline`, `estimated_hours`, `completed`, `project_id`, `created_at`, `updated_at`) VALUES
(1, 'Doküman Hazırlama', 'PDF ve raporun yazılması', 'High', '2025-05-05', 0, 1, 1, '2025-12-10 12:14:42', '2025-12-10 12:32:06'),
(2, 'qw', 'qw', 'High', '2025-12-07', 0, 0, NULL, '2025-12-10 12:18:19', '2025-12-10 12:18:19'),
(3, 'Clean Dataset', 'Remove duplicates', 'High', '2025-01-12', 0, 1, 3, '2025-12-10 12:28:44', '2025-12-10 12:31:52'),
(4, 'Train Model', 'Using RandomForest', 'Medium', '2025-01-15', 3, 1, NULL, '2025-12-10 12:29:18', '2025-12-10 12:31:01'),
(5, 'Deep Learning Final', 'Deep Learning Finalqqq', 'Medium', '2025-12-15', 3, 1, 4, '2025-12-10 12:45:41', '2025-12-10 12:46:34'),
(6, 'Final Testing Task', 'Checking everything', 'Medium', '2025-12-13', 2, 1, 5, '2025-12-11 17:08:44', '2025-12-11 17:09:31'),
(7, 'Design Homepage', 'Create mockups for new homepage design', 'High', '2025-12-16', 8, 1, 6, '2025-12-11 17:15:45', '2025-12-11 17:16:15'),
(8, 'Write Documentation', 'Document API endpoints and usage', 'Medium', '2025-12-21', 0, 0, NULL, '2025-12-11 17:15:45', '2025-12-11 17:15:45'),
(9, 'Implement Login System', 'Build secure authentication system', 'High', '2025-12-14', 16, 0, 6, '2025-12-11 17:15:45', '2025-12-11 17:15:45'),
(10, 'Database Migration', 'Migrate from MySQL to PostgreSQL', 'Low', '2025-12-31', 0, 1, NULL, '2025-12-11 17:15:45', '2025-12-11 17:16:20'),
(11, 'Create Landing Page', 'Design and implement marketing landing page', 'Medium', '2025-12-18', 12, 0, 8, '2025-12-11 17:15:45', '2025-12-11 17:15:45');

-- --------------------------------------------------------

--
-- بنية الجدول `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- إرجاع أو استيراد بيانات الجدول `users`
--

INSERT INTO `users` (`id`, `username`, `email`, `password`, `created_at`, `updated_at`) VALUES
(1, 'amer', 'amer', '123', '2025-12-10 12:11:13', '2025-12-10 12:11:13'),
(2, 'admin', 'admin@taskmanager.com', 'admin123', '2025-12-11 17:15:45', '2025-12-11 17:15:45'),
(3, 'john', 'john@example.com', 'password', '2025-12-11 17:15:45', '2025-12-11 17:15:45');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `projects`
--
ALTER TABLE `projects`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tasks`
--
ALTER TABLE `tasks`
  ADD PRIMARY KEY (`id`),
  ADD KEY `project_id` (`project_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `projects`
--
ALTER TABLE `projects`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `tasks`
--
ALTER TABLE `tasks`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- قيود الجداول المُلقاة.
--

--
-- قيود الجداول `tasks`
--
ALTER TABLE `tasks`
  ADD CONSTRAINT `tasks_ibfk_1` FOREIGN KEY (`project_id`) REFERENCES `projects` (`id`) ON DELETE SET NULL;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
