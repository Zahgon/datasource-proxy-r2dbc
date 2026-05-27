package net.ttddyy.dsproxy.r2dbc.proxy;

import io.r2dbc.spi.Batch;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.Result;
import io.r2dbc.spi.Statement;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionHolder;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionInfo;
import net.ttddyy.dsproxy.r2dbc.core.QueryExecutionInfo;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * ProxyFactory using JDK dynamic proxy.
 *
 * @author Tadaya Tsuyukubo
 */
public class JdkProxyFactory implements ProxyFactory {

    private ProxyConfig proxyConfig;

    @Override
    public void setProxyConfig(ProxyConfig proxyConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConnectionFactory createConnectionFactory(ConnectionFactory connectionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection createConnection(Connection connection, ConnectionInfo connectionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Batch<?> createBatch(Batch<?> batch, ConnectionInfo connectionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Statement<?> createStatement(Statement<?> statement, String query, ConnectionInfo connectionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result createResult(Result result, QueryExecutionInfo queryExecutionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ConnectionFactoryInvocationHandler implements InvocationHandler {

        private ReactiveConnectionFactoryCallback delegate;

        public ConnectionFactoryInvocationHandler(ConnectionFactory connectionFactory, ProxyConfig proxyConfig) {
            this.delegate = new ReactiveConnectionFactoryCallback(connectionFactory, proxyConfig);
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ConnectionInvocationHandler implements InvocationHandler {

        private ReactiveConnectionCallback delegate;

        public ConnectionInvocationHandler(Connection connection, ConnectionInfo connectionInfo, ProxyConfig proxyConfig) {
            this.delegate = new ReactiveConnectionCallback(connection, connectionInfo, proxyConfig);
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class BatchInvocationHandler implements InvocationHandler {

        private ReactiveBatchCallback delegate;

        public BatchInvocationHandler(Batch<?> batch, ConnectionInfo connectionInfo, ProxyConfig proxyConfig) {
            this.delegate = new ReactiveBatchCallback(batch, connectionInfo, proxyConfig);
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementInvocationHandler implements InvocationHandler {

        private ReactiveStatementCallback delegate;

        public StatementInvocationHandler(Statement<?> statement, String query, ConnectionInfo connectionInfo, ProxyConfig proxyConfig) {
            this.delegate = new ReactiveStatementCallback(statement, query, connectionInfo, proxyConfig);
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ResultInvocationHandler implements InvocationHandler {

        private ReactiveResultCallback delegate;

        public ResultInvocationHandler(Result result, QueryExecutionInfo queryExecutionInfo, ProxyConfig proxyConfig) {
            this.delegate = new ReactiveResultCallback(result, queryExecutionInfo, proxyConfig);
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
