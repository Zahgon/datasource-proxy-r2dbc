package net.ttddyy.dsproxy.r2dbc.core;

import io.r2dbc.spi.Connection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * {@link Connection} related information.
 *
 * @author Tadaya Tsuyukubo
 */
public class ConnectionInfo {

    private Connection originalConnection;

    private String connectionId;

    private AtomicBoolean isClosed = new AtomicBoolean();

    private AtomicInteger transactionCount = new AtomicInteger();

    private AtomicInteger commitCount = new AtomicInteger();

    private AtomicInteger rollbackCount = new AtomicInteger();

    // TODO: may keep transaction isolation level
    public Connection getOriginalConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOriginalConnection(Connection originalConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConnectionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectionId(String connectionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Increment transaction count.
     */
    public void incrementTransactionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Increment commit count.
     */
    public void incrementCommitCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Increment rollback count.
     */
    public void incrementRollbackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns how many times {@link Connection#beginTransaction()} method is called.
     *
     * @return num of beginTransaction() method being called
     */
    public int getTransactionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns how many times {@link Connection#commitTransaction()} method is called.
     *
     * @return num of commitTransaction method being called
     */
    public int getCommitCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns how many times {@link Connection#rollbackTransaction()} method is called.
     *
     * @return num of rollback methods being called
     */
    public int getRollbackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     */
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     */
    public void setClosed(boolean closed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
