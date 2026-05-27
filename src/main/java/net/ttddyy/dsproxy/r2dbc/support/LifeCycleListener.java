package net.ttddyy.dsproxy.r2dbc.support;

import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import net.ttddyy.dsproxy.r2dbc.core.QueryExecutionInfo;

/**
 * Provides callback for each SPI.
 *
 * @author Tadaya Tsuyukubo
 * @see LifeCycleExecutionListener
 */
public interface LifeCycleListener {

    //
    // for ConnectionFactory
    //
    default void beforeCreateOnConnectionFactory(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCreateOnConnectionFactory(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeGetMetadataOnConnectionFactory(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterGetMetadataOnConnectionFactory(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // for Connection
    //
    default void beforeBeginTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterBeginTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeCloseOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCloseOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeCommitTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCommitTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeCreateBatchOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCreateBatchOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeCreateSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCreateSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeCreateStatementOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCreateStatementOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeReleaseSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterReleaseSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeRollbackTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterRollbackTransactionOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeRollbackTransactionToSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterRollbackTransactionToSavepointOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeSetTransactionIsolationLevelOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterSetTransactionIsolationLevelOnConnection(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // for Batch
    //
    default void beforeAddOnBatch(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterAddOnBatch(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeExecuteOnBatch(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterExecuteOnBatch(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // for Statement
    //
    default void beforeAddOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterAddOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeBindOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterBindOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeBindNullOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterBindNullOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeExecuteOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterExecuteOnStatement(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // For Result
    //
    default void beforeGetRowsUpdatedOnResult(MethodExecutionInfo methodExecutioninfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterGetRowsUpdatedOnResult(MethodExecutionInfo methodExecutioninfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeMapOnResult(MethodExecutionInfo methodExecutioninfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterMapOnResult(MethodExecutionInfo methodExecutioninfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // For query execution
    //
    default void beforeExecuteOnBatch(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterExecuteOnBatch(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeExecuteOnStatement(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterExecuteOnStatement(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // processing query result
    //
    default void onEachQueryResult(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // For every method
    //
    /**
     * Called at every method invocation.
     *
     * When any methods on proxied classes are called, this callback is called first. Then, corresponding
     * beforeXxxOnYyy callback will be called.
     *
     * Analogous to {@link net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener#beforeMethod(MethodExecutionInfo)}
     *
     * @param methodExecutionInfo method execution info
     */
    default void beforeMethod(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called at every method invocation.
     *
     * When any methods on proxied classes are called and after actual method is invoked, corresponding
     * afterXxxOnYyy callback is called, then this callback method will be invoked.
     *
     * Analogous to {@link net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener#afterMethod(MethodExecutionInfo)}
     *
     * @param methodExecutionInfo method execution info
     */
    default void afterMethod(MethodExecutionInfo methodExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // For every query
    //
    /**
     * Called before execution of query.
     *
     * When query is executed, this callback method is called first, then {@link #beforeExecuteOnStatement(QueryExecutionInfo)}
     * or {@link #beforeExecuteOnBatch(QueryExecutionInfo)} will be called.
     *
     * Analogous to {@link net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener#beforeQuery(QueryExecutionInfo)}
     *
     * @param queryExecutionInfo query execution info
     */
    default void beforeQuery(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called after execution of query.
     *
     * When query is executed, after original method is called, then {@link #afterExecuteOnStatement(QueryExecutionInfo)}
     * or {@link #afterExecuteOnBatch(QueryExecutionInfo)}, then this method is invoked.
     *
     * Analogous to {@link net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener#afterQuery(QueryExecutionInfo)}
     *
     * @param queryExecutionInfo query execution info
     */
    default void afterQuery(QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
