package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class bh6<N, E> extends u3<N, E> {
    @Override // defpackage.u3, defpackage.jua
    public Set<E> adjacentEdges(E edge) {
        return l().adjacentEdges(edge);
    }

    @Override // defpackage.jua
    public Set<N> adjacentNodes(N node) {
        return l().adjacentNodes(node);
    }

    @Override // defpackage.jua
    public boolean allowsParallelEdges() {
        return l().allowsParallelEdges();
    }

    @Override // defpackage.jua
    public boolean allowsSelfLoops() {
        return l().allowsSelfLoops();
    }

    @Override // defpackage.u3, defpackage.jua
    public int degree(N node) {
        return l().degree(node);
    }

    @Override // defpackage.u3, defpackage.jua
    @tv1
    public E edgeConnectingOrNull(N nodeU, N nodeV) {
        return l().edgeConnectingOrNull(nodeU, nodeV);
    }

    @Override // defpackage.jua
    public gp4<E> edgeOrder() {
        return l().edgeOrder();
    }

    @Override // defpackage.jua
    public Set<E> edges() {
        return l().edges();
    }

    @Override // defpackage.u3, defpackage.jua
    public Set<E> edgesConnecting(N nodeU, N nodeV) {
        return l().edgesConnecting(nodeU, nodeV);
    }

    @Override // defpackage.u3, defpackage.jua
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        return l().hasEdgeConnecting(nodeU, nodeV);
    }

    @Override // defpackage.u3, defpackage.jua
    public int inDegree(N node) {
        return l().inDegree(node);
    }

    @Override // defpackage.jua
    public Set<E> inEdges(N node) {
        return l().inEdges(node);
    }

    @Override // defpackage.jua
    public Set<E> incidentEdges(N node) {
        return l().incidentEdges(node);
    }

    @Override // defpackage.jua
    public wt4<N> incidentNodes(E edge) {
        return l().incidentNodes(edge);
    }

    @Override // defpackage.jua
    public boolean isDirected() {
        return l().isDirected();
    }

    public abstract jua<N, E> l();

    @Override // defpackage.jua
    public gp4<N> nodeOrder() {
        return l().nodeOrder();
    }

    @Override // defpackage.jua
    public Set<N> nodes() {
        return l().nodes();
    }

    @Override // defpackage.u3, defpackage.jua
    public int outDegree(N node) {
        return l().outDegree(node);
    }

    @Override // defpackage.jua
    public Set<E> outEdges(N node) {
        return l().outEdges(node);
    }

    @Override // defpackage.u3, defpackage.jua
    @tv1
    public E edgeConnectingOrNull(wt4<N> endpoints) {
        return l().edgeConnectingOrNull(endpoints);
    }

    @Override // defpackage.u3, defpackage.jua
    public Set<E> edgesConnecting(wt4<N> endpoints) {
        return l().edgesConnecting(endpoints);
    }

    @Override // defpackage.u3, defpackage.jua
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        return l().hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.jua, defpackage.lqc
    public Set<N> predecessors(N node) {
        return l().predecessors((Object) node);
    }

    @Override // defpackage.jua, defpackage.gqf
    public Set<N> successors(N node) {
        return l().successors((Object) node);
    }
}
