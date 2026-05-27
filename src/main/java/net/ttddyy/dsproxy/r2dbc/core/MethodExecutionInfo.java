package net.ttddyy.dsproxy.r2dbc.core;

import java.lang.reflect.Method;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Hold method execution related information.
 *
 * @author Tadaya Tsuyukubo
 */
public class MethodExecutionInfo {

    private Object target;

    private Method method;

    private Object[] methodArgs;

    private Object result;

    private Throwable thrown;

    private ConnectionInfo connectionInfo;

    private Duration executeDuration = Duration.ZERO;

    private String threadName;

    private long threadId;

    private ProxyEventType proxyEventType;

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

    public Object getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTarget(Object target) {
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

    public Object getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResult(Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Throwable getThrown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThrown(Throwable thrown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionInfo getConnectionInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectionInfo(ConnectionInfo connectionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
}
