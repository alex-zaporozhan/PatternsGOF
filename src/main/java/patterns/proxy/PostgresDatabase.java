package patterns.proxy;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class PostgresDatabase implements Database {
    private final HikariDataSource dataSource; // ← пул вместо одного connection

    public PostgresDatabase() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/sa");
        config.setUsername("sa");
        config.setPassword("sa");
        config.setMaximumPoolSize(20);     // до 20 одновременных соединений
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);

        this.dataSource = new HikariDataSource(config);
        System.out.println("HikariCP пул создан — готов к нагрузке!");
    }

    @Override
    public String query(String sql) {
        try (Connection conn = dataSource.getConnection();  // ← берём из пула
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(sql)) {

            return rs.next() ? rs.getString(1) : "empty";
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}