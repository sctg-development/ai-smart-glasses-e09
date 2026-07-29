package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@zj7(containerOf = {"N"})
@qp4
public abstract class wt4<N> implements Iterable<N> {
    public final N a;
    public final N b;

    public static final class b<N> extends wt4<N> {
        @Override // defpackage.wt4
        public boolean equals(@tv1 Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof wt4)) {
                return false;
            }
            wt4 wt4Var = (wt4) obj;
            if (isOrdered() != wt4Var.isOrdered()) {
                return false;
            }
            return source().equals(wt4Var.source()) && target().equals(wt4Var.target());
        }

        @Override // defpackage.wt4
        public int hashCode() {
            return v3b.hashCode(source(), target());
        }

        @Override // defpackage.wt4
        public boolean isOrdered() {
            return true;
        }

        @Override // defpackage.wt4, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // defpackage.wt4
        public N source() {
            return nodeU();
        }

        @Override // defpackage.wt4
        public N target() {
            return nodeV();
        }

        public String toString() {
            return "<" + source() + " -> " + target() + ">";
        }

        private b(N source, N target) {
            super(source, target);
        }
    }

    public static final class c<N> extends wt4<N> {
        @Override // defpackage.wt4
        public boolean equals(@tv1 Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof wt4)) {
                return false;
            }
            wt4 wt4Var = (wt4) obj;
            if (isOrdered() != wt4Var.isOrdered()) {
                return false;
            }
            if (nodeU().equals(wt4Var.nodeU())) {
                return nodeV().equals(wt4Var.nodeV());
            }
            return nodeU().equals(wt4Var.nodeV()) && nodeV().equals(wt4Var.nodeU());
        }

        @Override // defpackage.wt4
        public int hashCode() {
            return nodeU().hashCode() + nodeV().hashCode();
        }

        @Override // defpackage.wt4
        public boolean isOrdered() {
            return false;
        }

        @Override // defpackage.wt4, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // defpackage.wt4
        public N source() {
            throw new UnsupportedOperationException(yw6.o);
        }

        @Override // defpackage.wt4
        public N target() {
            throw new UnsupportedOperationException(yw6.o);
        }

        public String toString() {
            return "[" + nodeU() + ", " + nodeV() + "]";
        }

        private c(N nodeU, N nodeV) {
            super(nodeU, nodeV);
        }
    }

    public static <N> wt4<N> a(vw6<?> graph, N nodeU, N nodeV) {
        return graph.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    public static <N> wt4<N> b(jua<?, ?> network, N nodeU, N nodeV) {
        return network.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    public static <N> wt4<N> ordered(N source, N target) {
        return new b(source, target);
    }

    public static <N> wt4<N> unordered(N nodeU, N nodeV) {
        return new c(nodeV, nodeU);
    }

    public final N adjacentNode(N node) {
        if (node.equals(this.a)) {
            return this.b;
        }
        if (node.equals(this.b)) {
            return this.a;
        }
        throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + node);
    }

    public abstract boolean equals(@tv1 Object obj);

    public abstract int hashCode();

    public abstract boolean isOrdered();

    public final N nodeU() {
        return this.a;
    }

    public final N nodeV() {
        return this.b;
    }

    public abstract N source();

    public abstract N target();

    private wt4(N n, N n2) {
        this.a = (N) bqc.checkNotNull(n);
        this.b = (N) bqc.checkNotNull(n2);
    }

    @Override // java.lang.Iterable
    public final i3h<N> iterator() {
        return f48.forArray(this.a, this.b);
    }
}
