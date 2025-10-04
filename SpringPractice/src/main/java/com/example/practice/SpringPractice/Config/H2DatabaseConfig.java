package com.example.practice.SpringPractice.Config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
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
@EnableJpaRepositories(basePackages = "com.example.practice.SpringPractice.Repository.h2",
entityManagerFactoryRef = "h2EntityManagerFactory",
transactionManagerRef = "h2TransactionalManager")
public class H2DatabaseConfig {


    @Bean(name="h2Datasource")
    //@ConfigurationProperties(prefix = "spring.datasource.secondary")
    public DataSource dataSource()
    {
        return DataSourceBuilder.create().driverClassName("org.h2.Driver")
                .url("jdbc:h2:mem:testdb;")
                .username("sa")
                .password("")
                .build();
    }

    @Bean(name="h2EntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean h2EntityManagerFactory(EntityManagerFactoryBuilder builder,
                                                                         @Qualifier("h2Datasource") DataSource dataSource)
    {
          return builder.dataSource(dataSource)
                  .packages("com.example.practice.SpringPractice.Entity")
                  .persistenceUnit("h2")
                  .properties(Map.of(
                          "hibernate.dialect", "org.hibernate.dialect.H2Dialect",
                          "hibernate.hbm2ddl.auto", "update"
                  ))
                  .build();
    }

    @Bean(name = "h2TransactionalManager")
    public PlatformTransactionManager h2TransactionalManager(@Qualifier("h2EntityManagerFactory") EntityManagerFactory emf)
    {
        return new JpaTransactionManager(emf);
    }

}
