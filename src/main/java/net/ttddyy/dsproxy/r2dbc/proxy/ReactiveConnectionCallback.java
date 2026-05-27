package net.ttddyy.dsproxy.r2dbc.proxy;

import io.r2dbc.spi.Batch;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.Statement;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionInfo;
import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/**
 * Proxy callback for {@link Connection}.
 *
 * @author Tadaya Tsuyukubo
 */
public class ReactiveConnectionCallback extends CallbackSupport {

    private Connection connection;

    private ConnectionInfo connectionInfo;

    public ReactiveConnectionCallback(Connection connection, ConnectionInfo connectionInfo, ProxyConfig proxyConfig) {
        super(proxyConfig);
        this.connection = connection;
        this.connectionInfo = connectionInfo;
    }

    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
