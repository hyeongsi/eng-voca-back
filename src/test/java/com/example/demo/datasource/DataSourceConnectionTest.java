package com.example.demo.datasource;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class DataSourceConnectionTest {

    @Autowired
    private DataSource dataSource;

    @Test
    @DisplayName("Oracle DB 연결 테스트")
    void dataSourceConnectionTest() throws SQLException {
        Connection connection = dataSource.getConnection();
        assertThat(connection).isNotNull();
        connection.close();
    }

}
