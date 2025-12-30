package com.example.demo.common.enums;

public enum Constant {

    CURRENT_PAGE("curPage"),
    PAGE_SIZE("pageSize"),

    DELEGATE_BOUNDSQL("delegate.boundSql"),
    DELEGATE_BOUNDSQL_SQL("delegate.boundSql.sql")
    ;

    private String code;
    Constant(String code) {
        this.code = code;
    }
    public String getCode() {
        return code;
    }
}
