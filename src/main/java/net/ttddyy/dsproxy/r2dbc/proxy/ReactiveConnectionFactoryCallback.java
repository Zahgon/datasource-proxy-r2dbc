package net.ttddyy.dsproxy.r2dbc.proxy;

import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionFactory;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionInfo;
import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import java.lang.reflect.Method;
import java.util.function.BiFunction;

/**
 * Proxy callback for {@link ConnectionFactory}.
 *
 * @author Tadaya Tsuyukubo
 */
public class ReactiveConnectionFactoryCallback extends CallbackSupport {

    private ConnectionFactory connectionFactory;

    public ReactiveConnectionFactoryCallback(ConnectionFactory connectionFactory, ProxyConfig proxyConfig) {
        super(proxyConfig);
        this.connectionFactory = connectionFactory;
    }

    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
