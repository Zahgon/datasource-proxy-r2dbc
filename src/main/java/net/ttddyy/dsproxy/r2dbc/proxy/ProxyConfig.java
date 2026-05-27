package net.ttddyy.dsproxy.r2dbc.proxy;

import net.ttddyy.dsproxy.r2dbc.core.CompositeProxyExecutionListener;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionIdManager;
import net.ttddyy.dsproxy.r2dbc.core.DefaultConnectionIdManager;
import net.ttddyy.dsproxy.r2dbc.core.ProxyExecutionListener;

/**
 * @author Tadaya Tsuyukubo
 */
public class ProxyConfig {

    private CompositeProxyExecutionListener listeners = new CompositeProxyExecutionListener();

    private ConnectionIdManager connectionIdManager = new DefaultConnectionIdManager();

    private ProxyFactory proxyFactory = new JdkProxyFactory();

    {
        this.proxyFactory.setProxyConfig(this);
    }

    //    public ProxyConfig(ProxyFactory proxyFactory) {
    //        this.proxyFactory = proxyFactory;
    //    }
    public ProxyFactory getProxyFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxyFactory(ProxyFactory proxyFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompositeProxyExecutionListener getListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addListener(ProxyExecutionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionIdManager getConnectionIdManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectionIdManager(ConnectionIdManager connectionIdManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
