package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class cg6<N> extends s1<N> {
    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> adjacentNodes(N node) {
        return j().adjacentNodes(node);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean allowsSelfLoops() {
        return j().allowsSelfLoops();
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int degree(N node) {
        return j().degree(node);
    }

    @Override // defpackage.e0
    public long e() {
        return j().edges().size();
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        return j().hasEdgeConnecting(nodeU, nodeV);
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int inDegree(N node) {
        return j().inDegree(node);
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return j().incidentEdgeOrder();
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public Set<wt4<N>> incidentEdges(N node) {
        return j().incidentEdges(node);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean isDirected() {
        return j().isDirected();
    }

    public abstract ip0<N> j();

    @Override // defpackage.ip0, defpackage.vw6
    public gp4<N> nodeOrder() {
        return j().nodeOrder();
    }

    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> nodes() {
        return j().nodes();
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int outDegree(N node) {
        return j().outDegree(node);
    }

    @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        return j().hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.ip0, defpackage.lqc
    public Set<N> predecessors(N node) {
        return j().predecessors((Object) node);
    }

    @Override // defpackage.ip0, defpackage.gqf
    public Set<N> successors(N node) {
        return j().successors((Object) node);
    }
}
