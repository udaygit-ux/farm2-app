package in.udayfarm.farm2.config;

import com.zaxxer.hikari.HikariDataSource;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfig {
    @Bean
    @ConfigurationProperties("spring.datasource.hikari")
    HikariDataSource dataSource(
            @Value("${SPRING_DATASOURCE_URL:${DATABASE_URL:jdbc:postgresql://localhost:5432/farm2}}") String databaseUrl,
            @Value("${DB_USER:farmapp}") String localUsername,
            @Value("${DB_PASSWORD:}") String localPassword) {
        HikariDataSource dataSource = new HikariDataSource();
        if (databaseUrl.startsWith("postgres://") || databaseUrl.startsWith("postgresql://")) {
            URI uri = URI.create(databaseUrl);
            String userInfo = uri.getRawUserInfo();
            if (userInfo == null || !userInfo.contains(":")) {
                throw new IllegalArgumentException("The PostgreSQL connection URL must include credentials.");
            }
            String[] credentials = userInfo.split(":", 2);
            String authority = uri.getRawAuthority();
            String hostAndPort = authority.substring(authority.lastIndexOf('@') + 1);
            String query = uri.getRawQuery() == null ? "" : "?" + uri.getRawQuery();
            String path = uri.getRawPath() == null ? "" : uri.getRawPath();
            dataSource.setJdbcUrl("jdbc:postgresql://" + hostAndPort + path + query);
            dataSource.setUsername(decode(credentials[0]));
            dataSource.setPassword(decode(credentials[1]));
        } else {
            dataSource.setJdbcUrl(databaseUrl);
            dataSource.setUsername(localUsername);
            dataSource.setPassword(localPassword);
        }
        dataSource.setDriverClassName("org.postgresql.Driver");
        return dataSource;
    }

    private static String decode(String value) {
        return URLDecoder.decode(value.replace("+", "%2B"), StandardCharsets.UTF_8);
    }
}