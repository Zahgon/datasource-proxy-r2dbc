package net.ttddyy.dsproxy.r2dbc.core;

import reactor.util.annotation.NonNull;
import java.util.Objects;
import java.util.SortedSet;
import java.util.TreeSet;
import static java.util.Comparator.naturalOrder;

/**
 * @author Tadaya Tsuyukubo
 */
public class Bindings {

    private SortedSet<Binding> indexBindings = new TreeSet<>();

    private SortedSet<Binding> identifierBindings = new TreeSet<>();

    public void addIndexBinding(int index, BindingValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIdentifierBinding(Object identifier, BindingValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortedSet<Binding> getIndexBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortedSet<Binding> getIdentifierBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class IndexBinding implements Binding, Comparable<IndexBinding> {

        private int index;

        private BindingValue value;

        public IndexBinding(int index, BindingValue value) {
            this.index = index;
            this.value = value;
        }

        @Override
        public int compareTo(@NonNull IndexBinding o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BindingValue getBindingValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class IdentifierBinding implements Binding, Comparable<IdentifierBinding> {

        private Object identifier;

        private BindingValue value;

        public IdentifierBinding(Object identifier, BindingValue value) {
            this.identifier = identifier;
            this.value = value;
        }

        @Override
        public int compareTo(@NonNull IdentifierBinding o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BindingValue getBindingValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
