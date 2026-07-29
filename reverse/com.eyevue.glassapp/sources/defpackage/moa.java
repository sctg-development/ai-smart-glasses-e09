package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public interface moa<N> extends vw6<N> {
    @vn1
    boolean addNode(N node);

    @vn1
    boolean putEdge(N nodeU, N nodeV);

    @vn1
    boolean putEdge(wt4<N> endpoints);

    @vn1
    boolean removeEdge(N nodeU, N nodeV);

    @vn1
    boolean removeEdge(wt4<N> endpoints);

    @vn1
    boolean removeNode(N node);
}
