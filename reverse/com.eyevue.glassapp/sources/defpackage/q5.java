package defpackage;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public abstract class q5<N, V> extends e0<N> implements nah<N, V> {

    public class a extends s1<N> {
        public a() {
        }

        @Override // defpackage.ip0, defpackage.vw6
        public Set<N> adjacentNodes(N node) {
            return q5.this.adjacentNodes(node);
        }

        @Override // defpackage.ip0, defpackage.vw6
        public boolean allowsSelfLoops() {
            return q5.this.allowsSelfLoops();
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int degree(N node) {
            return q5.this.degree(node);
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0
        public Set<wt4<N>> edges() {
            return q5.this.edges();
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int inDegree(N node) {
            return q5.this.inDegree(node);
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.nah
        public gp4<N> incidentEdgeOrder() {
            return q5.this.incidentEdgeOrder();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public boolean isDirected() {
            return q5.this.isDirected();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public gp4<N> nodeOrder() {
            return q5.this.nodeOrder();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public Set<N> nodes() {
            return q5.this.nodes();
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int outDegree(N node) {
            return q5.this.outDegree(node);
        }

        @Override // defpackage.ip0, defpackage.lqc
        public Set<N> predecessors(N node) {
            return q5.this.predecessors((Object) node);
        }

        @Override // defpackage.ip0, defpackage.gqf
        public Set<N> successors(N node) {
            return q5.this.successors((Object) node);
        }
    }

    private static <N, V> Map<wt4<N>, V> edgeValueMap(final nah<N, V> graph) {
        return lg9.asMap(graph.edges(), new bn6() { // from class: p5
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return q5.lambda$edgeValueMap$0(graph, (wt4) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object lambda$edgeValueMap$0(nah nahVar, wt4 wt4Var) {
        Object objEdgeValueOrDefault = nahVar.edgeValueOrDefault(wt4Var.nodeU(), wt4Var.nodeV(), null);
        Objects.requireNonNull(objEdgeValueOrDefault);
        return objEdgeValueOrDefault;
    }

    public vw6<N> asGraph() {
        return new a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int degree(Object node) {
        return super.degree(node);
    }

    @Override // defpackage.e0, defpackage.ip0
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    @Override // defpackage.nah
    public final boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nah)) {
            return false;
        }
        nah nahVar = (nah) obj;
        return isDirected() == nahVar.isDirected() && nodes().equals(nahVar.nodes()) && edgeValueMap(this).equals(edgeValueMap(nahVar));
    }

    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(wt4 endpoints) {
        return super.hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.nah
    public final int hashCode() {
        return edgeValueMap(this).hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int inDegree(Object node) {
        return super.inDegree(node);
    }

    @Override // defpackage.e0, defpackage.ip0, defpackage.nah
    public /* bridge */ /* synthetic */ gp4 incidentEdgeOrder() {
        return super.incidentEdgeOrder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ Set incidentEdges(Object node) {
        return super.incidentEdges(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int outDegree(Object node) {
        return super.outDegree(node);
    }

    public String toString() {
        return "isDirected: " + isDirected() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + edgeValueMap(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object nodeU, Object nodeV) {
        return super.hasEdgeConnecting(nodeU, nodeV);
    }
}
