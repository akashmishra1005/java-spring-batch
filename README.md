ETL Data Pipeline — Spring Boot | Spring Batch | MySQL

An Extract-Transform-Load (ETL) application built using Spring Boot, Spring Batch, and MySQL, designed to automate the ingestion of data from CSV files into a relational database with transformation and 
validation logic.

Overview

This project demonstrates a complete ETL workflow implemented using Spring Batch.
It reads input CSV files, transforms the data into Java entities, and loads them efficiently into a MySQL database using batch processing.

Features

Extract: Reads structured CSV data using FlatFileItemReader
Transform: Cleanses, validates, and maps data via ItemProcessor
Load: Persists data into MySQL using JPA/Hibernate and JpaItemWriter
Batch Orchestration: Configurable job and step execution with transaction management
Chunk Processing: Improves performance by processing data in configurable chunks
Job Repository: Stores job metadata (runs, executions, statuses) in MySQL
Configurable via application.yml — easy to adapt to any dataset or database



          +----------------+
          |     CSV File   |
          +--------+-------+
                   |
                   v
          +----------------+
          | FlatFileReader |
          +--------+-------+
                   |
                   v
          +----------------+
          | ItemProcessor  |
          | (Transform)    |
          +--------+-------+
                   |
                   v
          +----------------+
          | ItemWriter     |
          | (Persist to DB)|
          +--------+-------+
                   |
                   v
          +----------------+
          |   MySQL DB     |
          +----------------+


Tech Stack
	      
Language	    Java
Framework	    Spring Boot, Spring Batch
ORM	          Hibernate / JPA
Database	    MySQL 
Build Tool	  Maven
Connection Pool	HikariCP
Logging	SLF4J / Logback
