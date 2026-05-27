package net.ttddyy.dsproxy.r2dbc.core;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Tadaya Tsuyukubo
 */
public class QueryInfo {

    private String query;

    private List<Bindings> bindingsList = new ArrayList<>();

    public QueryInfo() {
    }

    public QueryInfo(String query) {
        this.query = query;
    }

    public String getQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQuery(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: improve
    public List<Bindings> getBindingsList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
