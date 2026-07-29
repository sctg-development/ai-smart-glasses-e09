package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@ma4("Use GraphBuilder to create a real instance")
@qp4
public interface vw6<N> extends ip0<N> {
    Set<N> adjacentNodes(N node);

    boolean allowsSelfLoops();

    int degree(N node);

    @Override // defpackage.ip0
    Set<wt4<N>> edges();

    boolean equals(@tv1 Object object);

    boolean hasEdgeConnecting(N nodeU, N nodeV);

    boolean hasEdgeConnecting(wt4<N> endpoints);

    int hashCode();

    int inDegree(N node);

    @Override // defpackage.ip0, defpackage.nah
    gp4<N> incidentEdgeOrder();

    Set<wt4<N>> incidentEdges(N node);

    boolean isDirected();

    gp4<N> nodeOrder();

    Set<N> nodes();

    int outDegree(N node);

    @Override // defpackage.ip0, defpackage.lqc
    Set<N> predecessors(N node);

    @Override // defpackage.ip0, defpackage.gqf
    Set<N> successors(N node);
}
