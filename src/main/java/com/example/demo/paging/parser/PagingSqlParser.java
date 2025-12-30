package com.example.demo.paging.parser;

import com.example.demo.paging.dto.Page;
import org.springframework.stereotype.Component;

public interface PagingSqlParser {

    public String parsePagingSql(String boundSql, Page page);
}
