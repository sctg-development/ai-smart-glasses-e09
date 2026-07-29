package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@zj7(containerOf = {"N"})
@qp4
public class nk7<N> extends cg6<N> {
    public final ip0<N> a;

    public static class a<N> {
        public final moa<N> a;

        public a(ww6<N> graphBuilder) {
            this.a = graphBuilder.a().incidentEdgeOrder(gp4.stable()).build();
        }

        @vn1
        public a<N> addNode(N node) {
            this.a.addNode(node);
            return this;
        }

        public nk7<N> build() {
            return nk7.copyOf(this.a);
        }

        @vn1
        public a<N> putEdge(N nodeU, N nodeV) {
            this.a.putEdge(nodeU, nodeV);
            return this;
        }

        @vn1
        public a<N> putEdge(wt4<N> endpoints) {
            this.a.putEdge(endpoints);
            return this;
        }
    }

    public nk7(ip0<N> backingGraph) {
        this.a = backingGraph;
    }

    private static <N> xw6<N, yw6.a> connectionsOf(vw6<N> graph, N node) {
        bn6 bn6VarConstant = go6.constant(yw6.a.EDGE_EXISTS);
        return graph.isDirected() ? p64.k(node, graph.incidentEdges(node), bn6VarConstant) : t0h.c(lg9.asMap(graph.adjacentNodes(node), bn6VarConstant));
    }

    public static <N> nk7<N> copyOf(vw6<N> graph) {
        return graph instanceof nk7 ? (nk7) graph : new nk7<>(new hef(ww6.from(graph), getNodeConnections(graph), graph.edges().size()));
    }

    private static <N> uk7<N, xw6<N, yw6.a>> getNodeConnections(vw6<N> graph) {
        uk7.d dVarBuilder = uk7.builder();
        for (N n : graph.nodes()) {
            dVarBuilder.put(n, connectionsOf(graph, n));
        }
        return dVarBuilder.buildOrThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object node) {
        return super.adjacentNodes(node);
    }

    @Override // defpackage.cg6, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int degree(Object node) {
        return super.degree(node);
    }

    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(wt4 endpoints) {
        return super.hasEdgeConnecting(endpoints);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int inDegree(Object node) {
        return super.inDegree(node);
    }

    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return gp4.stable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set incidentEdges(Object node) {
        return super.incidentEdges(node);
    }

    @Override // defpackage.cg6, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // defpackage.cg6
    public ip0<N> j() {
        return this.a;
    }

    @Override // defpackage.cg6, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ gp4 nodeOrder() {
        return super.nodeOrder();
    }

    @Override // defpackage.cg6, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int outDegree(Object node) {
        return super.outDegree(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.ip0, defpackage.lqc
    public /* bridge */ /* synthetic */ Set predecessors(Object node) {
        return super.predecessors(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.ip0, defpackage.gqf
    public /* bridge */ /* synthetic */ Set successors(Object node) {
        return super.successors(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object nodeU, Object nodeV) {
        return super.hasEdgeConnecting(nodeU, nodeV);
    }

    @Deprecated
    public static <N> nk7<N> copyOf(nk7<N> graph) {
        return (nk7) bqc.checkNotNull(graph);
    }
}
