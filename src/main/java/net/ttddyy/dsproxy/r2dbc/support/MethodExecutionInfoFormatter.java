package net.ttddyy.dsproxy.r2dbc.support;

import net.ttddyy.dsproxy.r2dbc.core.ConnectionInfo;
import net.ttddyy.dsproxy.r2dbc.core.MethodExecutionInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.Function;

/**
 * Convert {@link MethodExecutionInfo} to {@link String}.
 *
 * @author Tadaya Tsuyukubo
 */
public class MethodExecutionInfoFormatter implements Function<MethodExecutionInfo, String> {

    private static final String DEFAULT_DELIMITER = " ";

    private List<BiConsumer<MethodExecutionInfo, StringBuilder>> consumers = new ArrayList<>();

    private AtomicLong sequenceNumber = new AtomicLong(1);

    // Default consumer to format the MethodExecutionInfo
    private BiConsumer<MethodExecutionInfo, StringBuilder> defaultConsumer = (executionInfo, sb) -> {
        long seq = this.sequenceNumber.getAndIncrement();
        long executionTime = executionInfo.getExecuteDuration().toMillis();
        String targetClass = executionInfo.getTarget().getClass().getSimpleName();
        String methodName = executionInfo.getMethod().getName();
        long threadId = executionInfo.getThreadId();
        ConnectionInfo connectionInfo = executionInfo.getConnectionInfo();
        String connectionId = (connectionInfo == null || connectionInfo.getConnectionId() == null) ? "n/a" : connectionInfo.getConnectionId();
        sb.append(String.format("%3d: Thread:%d Connection:%s Time:%d  %s#%s()", seq, threadId, connectionId, executionTime, targetClass, methodName));
    };

    private String delimiter = DEFAULT_DELIMITER;

    public static MethodExecutionInfoFormatter withDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String apply(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String format(MethodExecutionInfo executionInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodExecutionInfoFormatter addConsumer(BiConsumer<MethodExecutionInfo, StringBuilder> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: share this with QueryExecutionInfoFormatter
    protected void chompIfEndWith(StringBuilder sb, String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
