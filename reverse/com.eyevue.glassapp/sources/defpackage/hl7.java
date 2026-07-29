package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@zj7(containerOf = {"N", b15.S4})
@qp4
public final class hl7<N, E> extends cef<N, E> {

    public static class a<N, E> {
        public final mpa<N, E> a;

        public a(kua<N, E> kuaVar) {
            this.a = (mpa<N, E>) kuaVar.build();
        }

        @vn1
        public a<N, E> addEdge(N nodeU, N nodeV, E edge) {
            this.a.addEdge(nodeU, nodeV, edge);
            return this;
        }

        @vn1
        public a<N, E> addNode(N node) {
            this.a.addNode(node);
            return this;
        }

        public hl7<N, E> build() {
            return hl7.copyOf(this.a);
        }

        @vn1
        public a<N, E> addEdge(wt4<N> endpoints, E edge) {
            this.a.addEdge(endpoints, edge);
            return this;
        }
    }

    private hl7(jua<N, E> network) {
        super(kua.from(network), getNodeConnections(network), getEdgeToReferenceNode(network));
    }

    private static <N, E> bn6<E, N> adjacentNodeFn(final jua<N, E> network, final N node) {
        return new bn6() { // from class: fl7
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return hl7.lambda$adjacentNodeFn$2(network, node, obj);
            }
        };
    }

    private static <N, E> oua<N, E> connectionsOf(jua<N, E> network, N node) {
        if (!network.isDirected()) {
            Map mapAsMap = lg9.asMap(network.incidentEdges(node), adjacentNodeFn(network, node));
            return network.allowsParallelEdges() ? u0h.c(mapAsMap) : v0h.b(mapAsMap);
        }
        Map mapAsMap2 = lg9.asMap(network.inEdges(node), sourceNodeFn(network));
        Map mapAsMap3 = lg9.asMap(network.outEdges(node), targetNodeFn(network));
        int size = network.edgesConnecting(node, node).size();
        return network.allowsParallelEdges() ? q64.d(mapAsMap2, mapAsMap3, size) : r64.c(mapAsMap2, mapAsMap3, size);
    }

    public static <N, E> hl7<N, E> copyOf(jua<N, E> network) {
        return network instanceof hl7 ? (hl7) network : new hl7<>(network);
    }

    private static <N, E> Map<E, N> getEdgeToReferenceNode(jua<N, E> network) {
        uk7.d dVarBuilder = uk7.builder();
        for (E e : network.edges()) {
            dVarBuilder.put(e, network.incidentNodes(e).nodeU());
        }
        return dVarBuilder.buildOrThrow();
    }

    private static <N, E> Map<N, oua<N, E>> getNodeConnections(jua<N, E> network) {
        uk7.d dVarBuilder = uk7.builder();
        for (N n : network.nodes()) {
            dVarBuilder.put(n, connectionsOf(network, n));
        }
        return dVarBuilder.buildOrThrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object lambda$adjacentNodeFn$2(jua juaVar, Object obj, Object obj2) {
        return juaVar.incidentNodes(obj2).adjacentNode(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$sourceNodeFn$0(jua juaVar, Object obj) {
        return juaVar.incidentNodes(obj).source();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$targetNodeFn$1(jua juaVar, Object obj) {
        return juaVar.incidentNodes(obj).target();
    }

    private static <N, E> bn6<E, N> sourceNodeFn(final jua<N, E> network) {
        return new bn6() { // from class: el7
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return hl7.lambda$sourceNodeFn$0(network, obj);
            }
        };
    }

    private static <N, E> bn6<E, N> targetNodeFn(final jua<N, E> network) {
        return new bn6() { // from class: gl7
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return hl7.lambda$targetNodeFn$1(network, obj);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object node) {
        return super.adjacentNodes(node);
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ boolean allowsParallelEdges() {
        return super.allowsParallelEdges();
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ gp4 edgeOrder() {
        return super.edgeOrder();
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.u3, defpackage.jua
    public /* bridge */ /* synthetic */ Set edgesConnecting(Object nodeU, Object nodeV) {
        return super.edgesConnecting(nodeU, nodeV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set inEdges(Object node) {
        return super.inEdges(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set incidentEdges(Object node) {
        return super.incidentEdges(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ wt4 incidentNodes(Object edge) {
        return super.incidentNodes(edge);
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ gp4 nodeOrder() {
        return super.nodeOrder();
    }

    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua
    public /* bridge */ /* synthetic */ Set outEdges(Object node) {
        return super.outEdges(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua, defpackage.lqc
    public /* bridge */ /* synthetic */ Set predecessors(Object node) {
        return super.predecessors(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cef, defpackage.jua, defpackage.gqf
    public /* bridge */ /* synthetic */ Set successors(Object node) {
        return super.successors(node);
    }

    @Override // defpackage.u3, defpackage.jua
    public nk7<N> asGraph() {
        return new nk7<>(super.asGraph());
    }

    @Deprecated
    public static <N, E> hl7<N, E> copyOf(hl7<N, E> network) {
        return (hl7) bqc.checkNotNull(network);
    }
}
