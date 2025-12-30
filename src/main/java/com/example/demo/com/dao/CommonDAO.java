package com.example.demo.com.dao;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class CommonDAO extends SqlSessionDaoSupport {

    @Resource(name = "sqlSessionTemplate")
    @Override
    public void setSqlSessionTemplate(SqlSessionTemplate sqlSessionTemplate) {
        super.setSqlSessionTemplate(sqlSessionTemplate);
    }

    public int insert (String queryId, Object params) {
//        printQueryId(queryId);
        return getSqlSession().insert(queryId, params);
    }

    public int update(String queryId, Object params) {
//        printQueryId(queryId);
        return getSqlSession().update(queryId, params);
    }

    public int delete(String queryId, Object params) {
//        printQueryId(queryId);
        return getSqlSession().delete(queryId, params);
    }

    public Object select(String queryId) {
//        printQueryId(queryId);
        return getSqlSession().selectOne(queryId);
    }

    public Object select(String queryId, Object params) {
//        printQueryId(queryId);
        return getSqlSession().selectOne(queryId, params);
    }

    public Object selectList(String queryId) {
//        printQueryId(queryId);
        return getSqlSession().selectList(queryId);
    }

    public Object selectList(String queryId, Object params) {
//        printQueryId(queryId);
        return getSqlSession().selectList(queryId, params);
    }

    private void printQueryId(String queryId) {
        if (log.isDebugEnabled()) {
            log.debug("\t   QueryId   \t:   " + queryId );
        }
    }

}
