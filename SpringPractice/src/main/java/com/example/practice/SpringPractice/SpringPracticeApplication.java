package com.example.practice.SpringPractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootApplication
//@EnableConfigurationProperties
//@EnableJpaRepositories
public class SpringPracticeApplication {

	public static void main(String[] args) throws SQLException {
		SpringApplication.run(SpringPracticeApplication.class, args);
//		String url="jdbc:mysql://localhost:3306/dummydb";
//		Connection connection = DriverManager.getConnection(url, "root", "root");
//		System.out.println("connection : " + connection);
//		connection.close();
	}

}
