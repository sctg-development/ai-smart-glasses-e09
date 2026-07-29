package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public interface oua<N, E> {
    void addInEdge(E edge, N node, boolean isSelfLoop);

    void addOutEdge(E edge, N node);

    N adjacentNode(E edge);

    Set<N> adjacentNodes();

    Set<E> edgesConnecting(N node);

    Set<E> inEdges();

    Set<E> incidentEdges();

    Set<E> outEdges();

    Set<N> predecessors();

    @vn1
    @tv1
    N removeInEdge(E edge, boolean isSelfLoop);

    @vn1
    N removeOutEdge(E edge);

    Set<N> successors();
}
