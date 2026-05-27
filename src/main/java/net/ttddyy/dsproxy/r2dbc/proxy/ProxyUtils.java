package net.ttddyy.dsproxy.r2dbc.proxy;

import io.r2dbc.spi.Batch;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.Result;
import io.r2dbc.spi.Statement;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionHolder;

/**
 * @author Tadaya Tsuyukubo
 */
public class ProxyUtils {

    private ProxyUtils() {
    }

    public static Connection getOriginalConnection(Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Connection getOriginalConnection(Batch<?> batch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Connection getOriginalConnection(Statement<?> statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Connection getOriginalConnection(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
