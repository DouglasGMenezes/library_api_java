package com.douglasgm.libraryapi.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfiguration {

    @Value("${spring.datasource.url}")
    String url;
    @Value("${spring.datasource.username}")
    String username;
    @Value("${spring.datasource.password}")
    String password;
    @Value("${spring.datasource.driver-class-name}")
    String driver;

    // Em uso:
    @Bean
    public DataSource hikariDtaSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driver);

        // Principais configuracoes para o pool:
        config.setMaximumPoolSize(10); // maximo de conexoes libradas
        config.setMinimumIdle(1); // minimo de conexoes liberadas
        config.setPoolName("library-db-pool");
        config.setMaxLifetime(600000);
        config.setConnectionTimeout(100000); // timeout para conseguir uma conexao
        config.setConnectionTestQuery("select 1"); // query de teste


        return new HikariDataSource(config);
    }

//    @Bean - teste
    public DataSource dataSource(){
        DriverManagerDataSource dataSources = new DriverManagerDataSource();
        dataSources.setUrl(url);
        dataSources.setUsername(username);
        dataSources.setPassword(password);
        dataSources.setDriverClassName(driver);
        return dataSources;
    }


}
