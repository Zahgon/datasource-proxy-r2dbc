package net.ttddyy.dsproxy.r2dbc.core;

import io.r2dbc.spi.Result;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Hold query execution related information.
 *
 * @author Tadaya Tsuyukubo
 */
public class QueryExecutionInfo {

    private ConnectionInfo connectionInfo;

    private Method method;

    private Object[] methodArgs;

    private Throwable throwable;

    private boolean isSuccess;

    // num of Batch#add
    private int batchSize;

    private ExecutionType type;

    // num of Statement#add
    private int bindingsSize;

    private Duration executeDuration = Duration.ZERO;

    private String threadName = "";

    private long threadId;

    private ProxyEventType proxyEventType;

    private int currentResultCount;

    private Object currentMappedResult;

    private List<QueryInfo> queries = new ArrayList<>();

    private Map<String, Object> customValues = new HashMap<>();

    /**
     * Store key/value pair.
     *
     * Mainly used for passing values between before and after listener callback.
     *
     * @param key   key
     * @param value value
     */
    public void addCustomValue(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getCustomValue(String key, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getMethodArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethodArgs(Object[] methodArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionInfo getConnectionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectionInfo(ConnectionInfo connectionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Throwable getThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Contains an exception thrown while query was executed.
     * Contains value only when an exception has thrown, otherwise {@code null}.
     *
     * @param throwable an error thrown while executing a query
     */
    public void setThrowable(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indicate whether the query execution was successful or not.
     * Contains valid value only after the query execution.
     *
     * @return true when query has successfully executed
     */
    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuccess(boolean isSuccess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBatchSize(int batchSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns list of {@link QueryInfo}.
     *
     * @return list of queries. This will NOT return null.
     */
    public List<QueryInfo> getQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueries(List<QueryInfo> queries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(ExecutionType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBindingsSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBindingsSize(int bindingsSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Time that took queries to execute.
     *
     * @return query execution duration
     */
    public Duration getExecuteDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecuteDuration(Duration executeDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThreadName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThreadName(String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getThreadId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThreadId(long threadId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyEventType getProxyEventType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxyEventType(ProxyEventType proxyEventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represent Nth {@link io.r2dbc.spi.Result}.
     *
     * On each query result callback({@link ProxyExecutionListener#eachQueryResult(QueryExecutionInfo)}),
     * this value indicates Nth {@link Result} starting from 1.
     * (1st query result, 2nd query result, 3rd, 4th,...).
     *
     * This returns 0 for before query execution({@link ProxyExecutionListener#beforeQuery(QueryExecutionInfo)}).
     * For after query execution({@link ProxyExecutionListener#afterQuery(QueryExecutionInfo)}), this returns
     * total number of {@link io.r2dbc.spi.Result} returned by this query execution.
     *
     * @return Nth number of query result
     */
    public int getCurrentResultCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentResultCount(int currentResultCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Mapped query result available for each-query-result-callback({@link ProxyExecutionListener#eachQueryResult(QueryExecutionInfo)}).
     *
     * For before and after query execution({@link ProxyExecutionListener#beforeQuery(QueryExecutionInfo)}
     * and {@link ProxyExecutionListener#afterQuery(QueryExecutionInfo)), this returns {@code null}.
     *
     * @return
     */
    public Object getCurrentMappedResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentMappedResult(Object currentResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
