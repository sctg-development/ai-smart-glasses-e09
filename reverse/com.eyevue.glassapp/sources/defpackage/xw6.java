package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public interface xw6<N, V> {
    void addPredecessor(N node, V value);

    @vn1
    @tv1
    V addSuccessor(N node, V value);

    Set<N> adjacentNodes();

    Iterator<wt4<N>> incidentEdgeIterator(N thisNode);

    Set<N> predecessors();

    void removePredecessor(N node);

    @vn1
    @tv1
    V removeSuccessor(N node);

    Set<N> successors();

    @tv1
    V value(N node);
}
