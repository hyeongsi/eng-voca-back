package com.example.demo.com.dao;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CommonDAOTest {

    @Autowired
    CommonDAO commonDAO;

    @Test
    void returnOne_whenSelectOne() {
        int one = (int) commonDAO.select("test.select1fromDual");
        Assertions.assertThat(one).isEqualTo(1);
    }
}