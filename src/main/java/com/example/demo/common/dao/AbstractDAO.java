package com.example.demo.common.dao;

import org.mybatis.spring.support.SqlSessionDaoSupport;

import java.util.List;

public abstract class AbstractDAO extends SqlSessionDaoSupport {

    public int insert (String queryId, Object params) {
        return getSqlSession().insert(queryId, params);
    }

    public int update(String queryId, Object params) {
        return getSqlSession().update(queryId, params);
    }

    public int delete(String queryId, Object params) {
        return getSqlSession().delete(queryId, params);
    }

    public Object select(String queryId) {
        return getSqlSession().selectOne(queryId);
    }

    public Object select(String queryId, Object params) {
        return getSqlSession().selectOne(queryId, params);
    }

    public List selectList(String queryId) {
        return getSqlSession().selectList(queryId);
    }

    public List selectList(String queryId, Object params) {
        return getSqlSession().selectList(queryId, params);
    }
}
