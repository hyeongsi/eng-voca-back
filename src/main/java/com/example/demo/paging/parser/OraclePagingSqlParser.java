package com.example.demo.paging.parser;

import com.example.demo.paging.dto.Page;
import org.springframework.stereotype.Component;

@Component(value="OraclePagingSqlParser")
public class OraclePagingSqlParser implements PagingSqlParser {

    @Override
    public String parsePagingSql(String boundSql, Page page) {

        StringBuilder sb = new StringBuilder();
        sb
            .append("SELECT * \n")
            .append("FROM ( \n")
            .append("\t     SELECT A.*, ROWNUM RN \n")
            .append("\t     FROM ( \n\n")
            .append(boundSql + "\n\n")
            .append("\t     ) A")
            .append("\t     WHERE ROWNUM <= " + page.getLimit() + "\n")
            .append(") \n")
            .append("WHERE RN > " + page.getOffset() + "\n");

        return sb.toString();
    }
}
