package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public abstract class s1<N> extends e0<N> implements vw6<N> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ int degree(Object node) {
        return super.degree(node);
    }

    @Override // defpackage.e0, defpackage.ip0
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    @Override // defpackage.vw6
    public final boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vw6)) {
            return false;
        }
        vw6 vw6Var = (vw6) obj;
        return isDirected() == vw6Var.isDirected() && nodes().equals(vw6Var.nodes()) && edges().equals(vw6Var.edges());
    }

    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(wt4 endpoints) {
        return super.hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.vw6
    public final int hashCode() {
        return edges().hashCode();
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
        return "isDirected: " + isDirected() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + edges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e0, defpackage.ip0, defpackage.vw6
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object nodeU, Object nodeV) {
        return super.hasEdgeConnecting(nodeU, nodeV);
    }
}
