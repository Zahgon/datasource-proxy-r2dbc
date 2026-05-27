package net.ttddyy.dsproxy.r2dbc;

import io.r2dbc.spi.ConnectionFactory;
import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener;
import net.ttddyy.dsproxy.r2dbc.core.QueryExecutionInfo;
import net.ttddyy.dsproxy.r2dbc.proxy.ProxyConfig;
import net.ttddyy.dsproxy.r2dbc.support.LifeCycleExecutionListener;
import net.ttddyy.dsproxy.r2dbc.support.LifeCycleListener;
import reactor.core.publisher.Mono;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * @author Tadaya Tsuyukubo
 */
public class ProxyConnectionFactoryBuilder {

    private ConnectionFactory delegate;

    // default
    private ProxyConfig proxyConfig = new ProxyConfig();

    public ProxyConnectionFactoryBuilder(ConnectionFactory delegate) {
        this.delegate = delegate;
    }

    public static ProxyConnectionFactoryBuilder create(ConnectionFactory delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProxyConnectionFactoryBuilder create(ConnectionFactory delegate, ProxyConfig proxyConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionFactory build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder proxyConfig(ProxyConfig proxyConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onMethodExecution(Consumer<Mono<MethodExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onQueryExecution(Consumer<Mono<QueryExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onBeforeMethod(Consumer<Mono<MethodExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onAfterMethod(Consumer<Mono<MethodExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onBeforeQuery(Consumer<Mono<QueryExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onAfterQuery(Consumer<Mono<QueryExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder onEachQueryResult(Consumer<Mono<QueryExecutionInfo>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder listener(ProxyExecutionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProxyConnectionFactoryBuilder listener(LifeCycleListener lifeCycleListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
