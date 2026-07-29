package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public interface nah<N, V> extends ip0<N> {
    @Override // defpackage.ip0, defpackage.vw6
    Set<N> adjacentNodes(N node);

    @Override // defpackage.ip0, defpackage.vw6
    boolean allowsSelfLoops();

    vw6<N> asGraph();

    @Override // defpackage.ip0, defpackage.vw6
    int degree(N node);

    @tv1
    V edgeValueOrDefault(N nodeU, N nodeV, @tv1 V defaultValue);

    @tv1
    V edgeValueOrDefault(wt4<N> endpoints, @tv1 V defaultValue);

    @Override // defpackage.ip0
    Set<wt4<N>> edges();

    boolean equals(@tv1 Object object);

    @Override // defpackage.ip0, defpackage.vw6
    boolean hasEdgeConnecting(N nodeU, N nodeV);

    @Override // defpackage.ip0, defpackage.vw6
    boolean hasEdgeConnecting(wt4<N> endpoints);

    int hashCode();

    @Override // defpackage.ip0, defpackage.vw6
    int inDegree(N node);

    gp4<N> incidentEdgeOrder();

    @Override // defpackage.ip0, defpackage.vw6
    Set<wt4<N>> incidentEdges(N node);

    @Override // defpackage.ip0, defpackage.vw6
    boolean isDirected();

    @Override // defpackage.ip0, defpackage.vw6
    gp4<N> nodeOrder();

    @Override // defpackage.ip0, defpackage.vw6
    Set<N> nodes();

    @Override // defpackage.ip0, defpackage.vw6
    int outDegree(N node);

    @Override // defpackage.ip0, defpackage.lqc
    Set<N> predecessors(N node);

    @Override // defpackage.ip0, defpackage.gqf
    Set<N> successors(N node);
}
