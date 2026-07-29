package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class zdf<N> extends cg6<N> implements moa<N> {
    public final oqa<N, yw6.a> a;

    public zdf(t1<? super N> builder) {
        this.a = new bef(builder);
    }

    @Override // defpackage.moa
    public boolean addNode(N node) {
        return this.a.addNode(node);
    }

    @Override // defpackage.cg6
    public ip0<N> j() {
        return this.a;
    }

    @Override // defpackage.moa
    public boolean putEdge(N nodeU, N nodeV) {
        return this.a.putEdgeValue(nodeU, nodeV, yw6.a.EDGE_EXISTS) == null;
    }

    @Override // defpackage.moa
    public boolean removeEdge(N nodeU, N nodeV) {
        return this.a.removeEdge(nodeU, nodeV) != null;
    }

    @Override // defpackage.moa
    public boolean removeNode(N node) {
        return this.a.removeNode(node);
    }

    @Override // defpackage.moa
    public boolean putEdge(wt4<N> endpoints) {
        i(endpoints);
        return putEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    @Override // defpackage.moa
    public boolean removeEdge(wt4<N> endpoints) {
        i(endpoints);
        return removeEdge(endpoints.nodeU(), endpoints.nodeV());
    }
}
