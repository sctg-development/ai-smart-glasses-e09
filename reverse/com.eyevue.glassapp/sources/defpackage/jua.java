package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@ma4("Use NetworkBuilder to create a real instance")
@qp4
public interface jua<N, E> extends gqf<N>, lqc<N> {
    Set<E> adjacentEdges(E edge);

    Set<N> adjacentNodes(N node);

    boolean allowsParallelEdges();

    boolean allowsSelfLoops();

    vw6<N> asGraph();

    int degree(N node);

    @tv1
    E edgeConnectingOrNull(N nodeU, N nodeV);

    @tv1
    E edgeConnectingOrNull(wt4<N> endpoints);

    gp4<E> edgeOrder();

    Set<E> edges();

    Set<E> edgesConnecting(N nodeU, N nodeV);

    Set<E> edgesConnecting(wt4<N> endpoints);

    boolean equals(@tv1 Object object);

    boolean hasEdgeConnecting(N nodeU, N nodeV);

    boolean hasEdgeConnecting(wt4<N> endpoints);

    int hashCode();

    int inDegree(N node);

    Set<E> inEdges(N node);

    Set<E> incidentEdges(N node);

    wt4<N> incidentNodes(E edge);

    boolean isDirected();

    gp4<N> nodeOrder();

    Set<N> nodes();

    int outDegree(N node);

    Set<E> outEdges(N node);

    @Override // defpackage.lqc
    Set<N> predecessors(N node);

    @Override // defpackage.gqf
    Set<N> successors(N node);
}
