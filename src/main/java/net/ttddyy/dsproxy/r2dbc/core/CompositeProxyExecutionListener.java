package net.ttddyy.dsproxy.r2dbc.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * Delegate to multiple of {@link ProxyExecutionListener ProxyExecutionListeners}.
 *
 * @author Tadaya Tsuyukubo
 */
public class CompositeProxyExecutionListener implements ProxyExecutionListener {

    private List<ProxyExecutionListener> listeners = new ArrayList<>();

    public CompositeProxyExecutionListener(ProxyExecutionListener... listeners) {
        this.listeners.addAll(Arrays.asList(listeners));
    }

    @Override
    public void onMethodExecution(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onQueryExecution(QueryExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeMethod(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterMethod(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeQuery(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterQuery(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eachQueryResult(QueryExecutionInfo execInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(ProxyExecutionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addAll(Collection<ProxyExecutionListener> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProxyExecutionListener> getListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //    public void setListeners(List<ProxyExecutionListener> listeners) {
    //        this.listeners = listeners;
    //    }
}
