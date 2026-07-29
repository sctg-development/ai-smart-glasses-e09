package defpackage;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@zj7(containerOf = {"N", b15.X4})
@qp4
public final class hm7<N, V> extends hef<N, V> {

    public static class a<N, V> {
        public final oqa<N, V> a;

        public a(oah<N, V> graphBuilder) {
            this.a = graphBuilder.a().incidentEdgeOrder(gp4.stable()).build();
        }

        @vn1
        public a<N, V> addNode(N node) {
            this.a.addNode(node);
            return this;
        }

        public hm7<N, V> build() {
            return hm7.copyOf(this.a);
        }

        @vn1
        public a<N, V> putEdgeValue(N nodeU, N nodeV, V value) {
            this.a.putEdgeValue(nodeU, nodeV, value);
            return this;
        }

        @vn1
        public a<N, V> putEdgeValue(wt4<N> endpoints, V value) {
            this.a.putEdgeValue(endpoints, value);
            return this;
        }
    }

    private hm7(nah<N, V> graph) {
        super(oah.from(graph), getNodeConnections(graph), graph.edges().size());
    }

    private static <N, V> xw6<N, V> connectionsOf(final nah<N, V> graph, final N node) {
        bn6 bn6Var = new bn6() { // from class: gm7
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return hm7.lambda$connectionsOf$0(graph, node, obj);
            }
        };
        return graph.isDirected() ? p64.k(node, graph.incidentEdges(node), bn6Var) : t0h.c(lg9.asMap(graph.adjacentNodes(node), bn6Var));
    }

    public static <N, V> hm7<N, V> copyOf(nah<N, V> graph) {
        return graph instanceof hm7 ? (hm7) graph : new hm7<>(graph);
    }

    private static <N, V> uk7<N, xw6<N, V>> getNodeConnections(nah<N, V> graph) {
        uk7.d dVarBuilder = uk7.builder();
        for (N n : graph.nodes()) {
            dVarBuilder.put(n, connectionsOf(graph, n));
        }
        return dVarBuilder.buildOrThrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$connectionsOf$0(nah nahVar, Object obj, Object obj2) {
        Object objEdgeValueOrDefault = nahVar.edgeValueOrDefault(obj, obj2, null);
        Objects.requireNonNull(objEdgeValueOrDefault);
        return objEdgeValueOrDefault;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object node) {
        return super.adjacentNodes(node);
    }

    @Override // defpackage.hef, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.nah
    @tv1
    public /* bridge */ /* synthetic */ Object edgeValueOrDefault(wt4 endpoints, @tv1 Object defaultValue) {
        return super.edgeValueOrDefault(endpoints, defaultValue);
    }

    @Override // defpackage.hef, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(wt4 endpoints) {
        return super.hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return gp4.stable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set incidentEdges(Object node) {
        return super.incidentEdges(node);
    }

    @Override // defpackage.hef, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // defpackage.hef, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ gp4 nodeOrder() {
        return super.nodeOrder();
    }

    @Override // defpackage.hef, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.ip0, defpackage.lqc
    public /* bridge */ /* synthetic */ Set predecessors(Object node) {
        return super.predecessors(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.ip0, defpackage.gqf
    public /* bridge */ /* synthetic */ Set successors(Object node) {
        return super.successors(node);
    }

    @Override // defpackage.q5, defpackage.nah
    public nk7<N> asGraph() {
        return new nk7<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.nah
    @tv1
    public /* bridge */ /* synthetic */ Object edgeValueOrDefault(Object nodeU, Object nodeV, @tv1 Object defaultValue) {
        return super.edgeValueOrDefault(nodeU, nodeV, defaultValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hef, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object nodeU, Object nodeV) {
        return super.hasEdgeConnecting(nodeU, nodeV);
    }

    @Deprecated
    public static <N, V> hm7<N, V> copyOf(hm7<N, V> graph) {
        return (hm7) bqc.checkNotNull(graph);
    }
}
