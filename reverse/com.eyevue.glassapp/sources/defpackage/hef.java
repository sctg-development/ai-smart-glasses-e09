package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public class hef<N, V> extends q5<N, V> {
    public final boolean a;
    public final boolean b;
    public final gp4<N> c;
    public final uf9<N, xw6<N, V>> d;
    public long e;

    public class a extends pm7<N> {
        public final /* synthetic */ xw6 c;
        public final /* synthetic */ hef d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final hef this$0, ip0 graph, Object node, final xw6 val$connections) {
            super(graph, node);
            this.c = val$connections;
            this.d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<wt4<N>> iterator() {
            return this.c.incidentEdgeIterator(this.a);
        }
    }

    public hef(t1<? super N> builder) {
        this(builder, builder.c.b(builder.e.or(10).intValue()), 0L);
    }

    private final xw6<N, V> checkedConnections(N node) {
        xw6<N, V> xw6VarF = this.d.f(node);
        if (xw6VarF != null) {
            return xw6VarF;
        }
        bqc.checkNotNull(node);
        throw new IllegalArgumentException("Node " + node + " is not an element of this graph.");
    }

    @tv1
    private final V edgeValueOrDefaultInternal(N nodeU, N nodeV, @tv1 V defaultValue) {
        xw6<N, V> xw6VarF = this.d.f(nodeU);
        V vValue = xw6VarF == null ? null : xw6VarF.value(nodeV);
        return vValue == null ? defaultValue : vValue;
    }

    private final boolean hasEdgeConnectingInternal(N nodeU, N nodeV) {
        xw6<N, V> xw6VarF = this.d.f(nodeU);
        return xw6VarF != null && xw6VarF.successors().contains(nodeV);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> adjacentNodes(N n) {
        return (Set<N>) g(checkedConnections(n).adjacentNodes(), n);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean allowsSelfLoops() {
        return this.b;
    }

    @Override // defpackage.e0
    public long e() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nah
    @tv1
    public V edgeValueOrDefault(N n, N n2, @tv1 V v) {
        return (V) edgeValueOrDefaultInternal(bqc.checkNotNull(n), bqc.checkNotNull(n2), v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        return hasEdgeConnectingInternal(bqc.checkNotNull(nodeU), bqc.checkNotNull(nodeV));
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public Set<wt4<N>> incidentEdges(N n) {
        return (Set<wt4<N>>) g(new a(this, this, n, checkedConnections(n)), n);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean isDirected() {
        return this.a;
    }

    public final boolean k(@tv1 N node) {
        return this.d.e(node);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public gp4<N> nodeOrder() {
        return this.c;
    }

    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> nodes() {
        return this.d.k();
    }

    @Override // defpackage.nah
    @tv1
    public V edgeValueOrDefault(wt4<N> endpoints, @tv1 V defaultValue) {
        i(endpoints);
        return edgeValueOrDefaultInternal(endpoints.nodeU(), endpoints.nodeV(), defaultValue);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        bqc.checkNotNull(endpoints);
        return f(endpoints) && hasEdgeConnectingInternal(endpoints.nodeU(), endpoints.nodeV());
    }

    @Override // defpackage.ip0, defpackage.lqc
    public Set<N> predecessors(N n) {
        return (Set<N>) g(checkedConnections(n).predecessors(), n);
    }

    @Override // defpackage.ip0, defpackage.gqf
    public Set<N> successors(N n) {
        return (Set<N>) g(checkedConnections(n).successors(), n);
    }

    public hef(t1<? super N> t1Var, Map<N, xw6<N, V>> map, long j) {
        uf9<N, xw6<N, V>> uf9Var;
        this.a = t1Var.a;
        this.b = t1Var.b;
        this.c = (gp4<N>) t1Var.c.a();
        if (map instanceof TreeMap) {
            uf9Var = new bg9<>(map);
        } else {
            uf9Var = new uf9<>(map);
        }
        this.d = uf9Var;
        this.e = my6.b(j);
    }
}
