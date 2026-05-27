package net.ttddyy.dsproxy.r2dbc.support;

import net.ttddyy.dsproxy.r2dbc.core.Binding;
import net.ttddyy.dsproxy.r2dbc.core.BindingValue;
import net.ttddyy.dsproxy.r2dbc.core.BindingValue.NullBindingValue;
import net.ttddyy.dsproxy.r2dbc.core.ConnectionInfo;
import net.ttddyy.dsproxy.r2dbc.core.ExecutionType;
import net.ttddyy.dsproxy.r2dbc.core.QueryExecutionInfo;
import net.ttddyy.dsproxy.r2dbc.core.QueryInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.function.BiConsumer;
import java.util.function.Function;
import static java.util.stream.Collectors.joining;

/**
 * Convert {@link QueryExecutionInfo} to {@code String}.
 *
 * @author Tadaya Tsuyukubo
 */
public class QueryExecutionInfoFormatter implements Function<QueryExecutionInfo, String> {

    private static final String DEFAULT_DELIMITER = " ";

    /**
     * Default implementation for formatting thread info.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onThread = (executionInfo, sb) -> {
        sb.append("Thread:");
        sb.append(executionInfo.getThreadName());
        sb.append("(");
        sb.append(executionInfo.getThreadId());
        sb.append(")");
    };

    /**
     * Default implementation for formatting connection.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onConnection = (executionInfo, sb) -> {
        sb.append("Connection:");
        sb.append(executionInfo.getConnectionInfo().getConnectionId());
    };

    /**
     * Default implementation for formatting transaction releated info.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onTransactionInfo = (executionInfo, sb) -> {
        sb.append("Transaction:");
        ConnectionInfo connectionInfo = executionInfo.getConnectionInfo();
        sb.append("{Create:");
        sb.append(connectionInfo.getTransactionCount());
        sb.append(" Rollback:");
        sb.append(connectionInfo.getRollbackCount());
        sb.append(" Commit:");
        sb.append(connectionInfo.getCommitCount());
        sb.append("}");
    };

    /**
     * Default implementation for formatting success.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onSuccess = (executionInfo, sb) -> {
        sb.append("Success:");
        sb.append(executionInfo.isSuccess() ? "True" : "False");
    };

    /**
     * Default implementation for formatting execution time.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onTime = (executionInfo, sb) -> {
        sb.append("Time:");
        sb.append(executionInfo.getExecuteDuration().toMillis());
    };

    /**
     * Default implementation for formatting execution type.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onType = (executionInfo, sb) -> {
        sb.append("Type:");
        sb.append(executionInfo.getType() == ExecutionType.BATCH ? "Batch" : "Statement");
    };

    /**
     * Default implementation for formatting batch size.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onBatchSize = (executionInfo, sb) -> {
        sb.append("BatchSize:");
        sb.append(executionInfo.getBatchSize());
    };

    /**
     * Default implementation for formatting size of bindings.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onBindingsSize = (executionInfo, sb) -> {
        sb.append("BindingsSize:");
        sb.append(executionInfo.getBindingsSize());
    };

    /**
     * Default implementation for formatting queries.
     */
    private BiConsumer<QueryExecutionInfo, StringBuilder> onQuery = (executionInfo, sb) -> {
        sb.append("Query:[");
        List<QueryInfo> queries = executionInfo.getQueries();
        if (!queries.isEmpty()) {
            String s = queries.stream().map(QueryInfo::getQuery).collect(joining("\",\"", "\"", "\""));
            sb.append(s);
        }
        sb.append("]");
    };

    /**
     * Default implementation for formatting binding value.
     */
    public BiConsumer<BindingValue, StringBuilder> onBindingValue = (bindingValue, sb) -> {
        if (bindingValue instanceof NullBindingValue) {
            Class<?> type = ((NullBindingValue) bindingValue).getType();
            sb.append("null(");
            sb.append(type.getSimpleName());
            sb.append(")");
        } else {
            sb.append(bindingValue.getValue());
        }
    };

    /**
     * Default implementation for formatting bindings by index.
     *
     * generate comma separated values. "val1,val2,val3"
     */
    public BiConsumer<SortedSet<Binding>, StringBuilder> onIndexBindings = (indexBindings, sb) -> {
        String s = indexBindings.stream().map(Binding::getBindingValue).map(bindingValue -> {
            StringBuilder sbuilder = new StringBuilder();
            this.onBindingValue.accept(bindingValue, sbuilder);
            return sbuilder.toString();
        }).collect(joining(","));
        sb.append(s);
    };

    /**
     * Default implementation for formatting bindings by identifier.
     *
     * Generate comma separated key-values pair string. "key1=val1,key2=val2,key3=val3"
     */
    public BiConsumer<SortedSet<Binding>, StringBuilder> onIdentifierBindings = (identifierBindings, sb) -> {
        String s = identifierBindings.stream().map(binding -> {
            StringBuilder sbuilder = new StringBuilder();
            sbuilder.append(binding.getKey());
            sbuilder.append("=");
            this.onBindingValue.accept(binding.getBindingValue(), sbuilder);
            return sbuilder.toString();
        }).collect(joining(","));
        sb.append(s);
    };

    /**
     * Default implementation for formatting bindings.
     */
    public BiConsumer<QueryExecutionInfo, StringBuilder> onBindings = (executionInfo, sb) -> {
        sb.append("Bindings:[");
        List<QueryInfo> queries = executionInfo.getQueries();
        if (!queries.isEmpty()) {
            String s = queries.stream().map(QueryInfo::getBindingsList).filter(bindings -> !bindings.isEmpty()).map(bindings -> bindings.stream().map(binds -> {
                StringBuilder sbForBindings = new StringBuilder();
                SortedSet<Binding> indexBindings = binds.getIndexBindings();
                if (!indexBindings.isEmpty()) {
                    this.onIndexBindings.accept(indexBindings, sbForBindings);
                }
                SortedSet<Binding> identifierBindings = binds.getIdentifierBindings();
                if (!identifierBindings.isEmpty()) {
                    this.onIdentifierBindings.accept(identifierBindings, sbForBindings);
                }
                return sbForBindings.toString();
            }).collect(joining("),(", "(", ")"))).collect(joining(","));
            sb.append(s);
        }
        sb.append("]");
    };

    private BiConsumer<QueryExecutionInfo, StringBuilder> newLine = (executionInfo, sb) -> {
        sb.append(System.lineSeparator());
    };

    private String delimiter = DEFAULT_DELIMITER;

    private List<BiConsumer<QueryExecutionInfo, StringBuilder>> consumers = new ArrayList<>();

    public static QueryExecutionInfoFormatter showAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter addConsumer(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String format(QueryExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String apply(QueryExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void chompIfEndWith(StringBuilder sb, String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter delimiter(String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showThread(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showConnection(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showTransaction(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showSuccess(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showTime(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showType(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBatchSize(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBindingsSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBindingsSize(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showQuery(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryExecutionInfoFormatter showBindings(BiConsumer<QueryExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Change the line
     */
    public QueryExecutionInfoFormatter newLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set a consumer for converting {@link BindingValue}.
     */
    public QueryExecutionInfoFormatter bindingValue(BiConsumer<BindingValue, StringBuilder> onBindingValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set a consumer for converting {@link SortedSet} of {@link Binding} constructed by bind-by-index.
     */
    public QueryExecutionInfoFormatter indexBindings(BiConsumer<SortedSet<Binding>, StringBuilder> onIndexBindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set a consumer for converting {@link SortedSet} of {@link Binding} constructed by bind-by-identifier.
     */
    public QueryExecutionInfoFormatter identifierBindings(BiConsumer<SortedSet<Binding>, StringBuilder> onIdentifierBindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
