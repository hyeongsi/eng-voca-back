package com.example.demo.paging.interceptor;

import com.example.demo.common.enums.Constant;
import com.example.demo.paging.dto.Page;
import com.example.demo.paging.parser.PagingSqlParser;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.util.Map;

@Intercepts({
    @Signature(
        type = StatementHandler.class,
        method = "prepare",
        args = { Connection.class, Integer.class }
    )
})
@Component
@Order(1)
public class PagingInterceptor implements Interceptor {

    @Autowired
    private final PagingSqlParser pagingSqlParser;

    public PagingInterceptor(PagingSqlParser pagingSqlParser) {
        this.pagingSqlParser = pagingSqlParser;
    }

    @Override
    public Object intercept(Invocation invocation) throws Throwable {

        StatementHandler handler = (StatementHandler) invocation.getTarget();
        MetaObject metaObject = SystemMetaObject.forObject(handler);
        BoundSql boundSql = (BoundSql) metaObject.getValue(Constant.DELEGATE_BOUNDSQL.getCode());
        Object paramObj = boundSql.getParameterObject();

        if (!(paramObj instanceof Map<?,?>)) {
            return invocation.proceed();
        }

        Map<String, Object> paramMap = (Map<String, Object>) paramObj;
        if (!paramMap.containsKey(Constant.CURRENT_PAGE.getCode()) ||
            !paramMap.containsKey(Constant.PAGE_SIZE.getCode())) {
            return invocation.proceed();
        }

        int curPage = (int) paramMap.get(Constant.CURRENT_PAGE.getCode());
        int size = (int) paramMap.get(Constant.PAGE_SIZE.getCode());
        Page page = new Page(curPage, size);

        String sql = boundSql.getSql();
        String pagingSql = pagingSqlParser.parsePagingSql(sql, page);
        metaObject.setValue(Constant.DELEGATE_BOUNDSQL_SQL.getCode(), pagingSql);

        return invocation.proceed();
    }
}
