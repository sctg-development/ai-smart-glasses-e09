package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class ci6<N, V> extends q5<N, V> {
    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> adjacentNodes(N node) {
        return k().adjacentNodes(node);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean allowsSelfLoops() {
        return k().allowsSelfLoops();
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int degree(N node) {
        return k().degree(node);
    }

    @Override // defpackage.e0
    public long e() {
        return k().edges().size();
    }

    @Override // defpackage.nah
    @tv1
    public V edgeValueOrDefault(N nodeU, N nodeV, @tv1 V defaultValue) {
        return k().edgeValueOrDefault(nodeU, nodeV, defaultValue);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        return k().hasEdgeConnecting(nodeU, nodeV);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int inDegree(N node) {
        return k().inDegree(node);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return k().incidentEdgeOrder();
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean isDirected() {
        return k().isDirected();
    }

    public abstract nah<N, V> k();

    @Override // defpackage.ip0, defpackage.vw6
    public gp4<N> nodeOrder() {
        return k().nodeOrder();
    }

    @Override // defpackage.ip0, defpackage.vw6
    public Set<N> nodes() {
        return k().nodes();
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public int outDegree(N node) {
        return k().outDegree(node);
    }

    @Override // defpackage.nah
    @tv1
    public V edgeValueOrDefault(wt4<N> endpoints, @tv1 V defaultValue) {
        return k().edgeValueOrDefault(endpoints, defaultValue);
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        return k().hasEdgeConnecting(endpoints);
    }

    @Override // defpackage.ip0, defpackage.lqc
    public Set<N> predecessors(N node) {
        return k().predecessors((Object) node);
    }

    @Override // defpackage.ip0, defpackage.gqf
    public Set<N> successors(N node) {
        return k().successors((Object) node);
    }
}
