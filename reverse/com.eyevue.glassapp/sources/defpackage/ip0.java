package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public interface ip0<N> extends gqf<N>, lqc<N> {
    Set<N> adjacentNodes(N node);

    boolean allowsSelfLoops();

    int degree(N node);

    Set<wt4<N>> edges();

    boolean hasEdgeConnecting(N nodeU, N nodeV);

    boolean hasEdgeConnecting(wt4<N> endpoints);

    int inDegree(N node);

    gp4<N> incidentEdgeOrder();

    Set<wt4<N>> incidentEdges(N node);

    boolean isDirected();

    gp4<N> nodeOrder();

    Set<N> nodes();

    int outDegree(N node);

    @Override // defpackage.lqc
    Set<N> predecessors(N node);

    @Override // defpackage.gqf
    Set<N> successors(N node);
}
