package com.vikram.portfolio.config;

import javax.sql.DataSource;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URI;
import java.net.URISyntaxException;

/**
 * Configures the PostgreSQL DataSource by parsing the
 * PORTFOLIO_DATABASE_URL environment variable provided by Voroa.
 */
@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() {
        String databaseUrl = System.getenv("PORTFOLIO_DATABASE_URL");

        if (databaseUrl == null || databaseUrl.isBlank()) {
            throw new IllegalStateException(
                "PORTFOLIO_DATABASE_URL environment variable is not set. " +
                "Please set it to your Voroa PostgreSQL connection URL."
            );
        }

        try {
            URI uri = new URI(databaseUrl);

            // Diagnostic logs (password is never printed)
            System.out.println("DATABASE HOST: " + uri.getHost());
            System.out.println("DATABASE PORT: " + uri.getPort());
            System.out.println("DATABASE NAME: " + uri.getPath());

            String host = uri.getHost();
            int port = uri.getPort();
            String path = uri.getPath();
            String query = uri.getQuery();

            String jdbcUrl = "jdbc:postgresql://" + host
                    + (port > 0 ? ":" + port : "")
                    + path
                    + (query != null ? "?" + query : "");

            String userInfo = uri.getUserInfo();
            String username = "";
            String password = "";

            if (userInfo != null) {
                String[] parts = userInfo.split(":", 2);
                username = parts[0];

                if (parts.length > 1) {
                    password = parts[1];
                }
            }

            return DataSourceBuilder.create()
                    .url(jdbcUrl)
                    .username(username)
                    .password(password)
                    .driverClassName("org.postgresql.Driver")
                    .build();

        } catch (URISyntaxException e) {
            throw new IllegalStateException(
                "Invalid PORTFOLIO_DATABASE_URL format.", e
            );
        }
    }
}
