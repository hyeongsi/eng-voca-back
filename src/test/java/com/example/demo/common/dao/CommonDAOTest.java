package com.example.demo.common.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CommonDAOTest {

    @Autowired
    CommonDAO commonDAO;

    @Test
    void returnOne_whenSelectOne() {
        int one = (int) commonDAO.select("test.select1fromDual");
        assertThat(one).isEqualTo(1);
    }

    @Test
    void returnDetailCode_whenSelectList() {
        Map<String, Object> params = new HashMap<>();
        params.put("GROUP_CODE", "USER_STATE");

        List<Map<String, Object>> result = commonDAO.selectList("test.selectCodeDetail", params);
        assertThat(result).hasSize(4);

        String groupCode = result.stream()
            .map(m -> (String) m.get("GROUP_CODE"))
            .findFirst()
            .orElse(null);

        assertThat(groupCode).isEqualTo("USER_STATE");

        List<String> code = result.stream()
            .map(m -> (String) m.get("CODE"))
            .collect(Collectors.toList());

        assertThat(code).contains("ACTIVE", "INACTIVE", "LOCKED", "WITHDRAWN");
    }

    @Test
    void returnActiveState_whenSelectListPaging() {
        Map<String, Object> params = new HashMap<>();
        params.put("GROUP_CODE", "USER_STATE");
        params.put("curPage", 1);
        params.put("pageSize", 1);

        List<Map<String, Object>> result = commonDAO.selectList("test.selectCodeDetail", params);
        assertThat(result).hasSize(1);

        String groupCode = result.stream()
            .map(m -> (String) m.get("GROUP_CODE"))
            .findFirst()
            .orElse(null);

        assertThat(groupCode).isEqualTo("USER_STATE");

        List<String> code = result.stream()
            .map(m -> (String) m.get("CODE"))
            .collect(Collectors.toList());

        assertThat(code).contains("ACTIVE");
    }
}