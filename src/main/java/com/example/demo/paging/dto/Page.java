package com.example.demo.paging.dto;

public class Page {
    private int curPage;
    private int pageSize;

    public Page(int curPage, int pageSize) {
        this.curPage = curPage;
        this.pageSize = pageSize;
    }

    public int getOffset() {
        return (curPage - 1) * pageSize;
    }
    public int getLimit() { return getOffset() + pageSize; }
}
