package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public interface mpa<N, E> extends jua<N, E> {
    @vn1
    boolean addEdge(N nodeU, N nodeV, E edge);

    @vn1
    boolean addEdge(wt4<N> endpoints, E edge);

    @vn1
    boolean addNode(N node);

    @vn1
    boolean removeEdge(E edge);

    @vn1
    boolean removeNode(N node);
}
