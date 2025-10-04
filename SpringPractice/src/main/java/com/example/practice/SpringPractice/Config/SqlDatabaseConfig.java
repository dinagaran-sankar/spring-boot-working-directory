package com.example.practice.SpringPractice.Config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.init.PlatformPlaceholderDatabaseDriverResolver;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.example.practice.SpringPractice.Repository.mysql",
 entityManagerFactoryRef = "mySqlEntityManagerFactory",
  transactionManagerRef = "mySqlTranscationalManager")
public class SqlDatabaseConfig {

    @Primary
    @Bean(name = "mysqlDatabaseSource")
    @ConfigurationProperties(prefix = "spring.datasource.primary")
    public DataSource dataSource()
    {
        return DataSourceBuilder.create()
                .driverClassName("com.mysql.cj.jdbc.Driver")
                .username("root")
                .password("root")
                .url("jdbc:mysql://localhost:3390/rider")
                .build();
    }

    @Primary
    @Bean(name = "mySqlEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean mySqlEntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                         @Qualifier("mysqlDatabaseSource") DataSource datasource)
    {
       return builder.dataSource(datasource)
               .packages("com.example.practice.SpringPractice.Entity")
               .persistenceUnit("mysql")
               .properties(Map.of("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect",
                       "hibernate.hbm2ddl.auto", "update"))
               .build();
    }

    @Primary
    @Bean(name = "mySqlTranscationalManager")
    public PlatformTransactionManager mySqlTranscationalManager(@Qualifier("mySqlEntityManagerFactory")
                                                                                                   EntityManagerFactory emf)
    {
        return new JpaTransactionManager(emf);
    }
}
