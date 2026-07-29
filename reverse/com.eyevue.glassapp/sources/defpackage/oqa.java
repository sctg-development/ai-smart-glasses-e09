package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public interface oqa<N, V> extends nah<N, V> {
    @vn1
    boolean addNode(N node);

    @vn1
    @tv1
    V putEdgeValue(N nodeU, N nodeV, V value);

    @vn1
    @tv1
    V putEdgeValue(wt4<N> endpoints, V value);

    @vn1
    @tv1
    V removeEdge(N nodeU, N nodeV);

    @vn1
    @tv1
    V removeEdge(wt4<N> endpoints);

    @vn1
    boolean removeNode(N node);
}
