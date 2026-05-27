package net.ttddyy.dsproxy.r2dbc.support;

import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener;
import net.ttddyy.dsproxy.r2dbc.core.QueryExecutionInfo;

/**
 * Keep the last invoked execution.
 *
 * Used for validating last execution.
 *
 * @author Tadaya Tsuyukubo
 */
public class LastExecutionAwareListener implements ProxyExecutionListener {

    private QueryExecutionInfo beforeQueryExecutionInfo;

    private QueryExecutionInfo afterQueryExecutionInfo;

    private QueryExecutionInfo eachQueryResultExecutionInfo;

    private MethodExecutionInfo beforeMethodExecutionInfo;

    private MethodExecutionInfo afterMethodExecutionInfo;

    @Override
    public void beforeQuery(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterQuery(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eachQueryResult(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeMethod(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterMethod(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfo getBeforeQueryExecutionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfo getAfterQueryExecutionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfo getEachQueryResultExecutionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodExecutionInfo getBeforeMethodExecutionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodExecutionInfo getAfterMethodExecutionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
