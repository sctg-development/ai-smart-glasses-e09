package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class o5<N, E> implements oua<N, E> {
    public final Map<E, N> a;

    public o5(Map<E, N> incidentEdgeMap) {
        this.a = (Map) bqc.checkNotNull(incidentEdgeMap);
    }

    @Override // defpackage.oua
    public void addInEdge(E edge, N node, boolean isSelfLoop) {
        if (isSelfLoop) {
            return;
        }
        addOutEdge(edge, node);
    }

    @Override // defpackage.oua
    public void addOutEdge(E edge, N node) {
        bqc.checkState(this.a.put(edge, node) == null);
    }

    @Override // defpackage.oua
    public N adjacentNode(E edge) {
        N n = this.a.get(edge);
        Objects.requireNonNull(n);
        return n;
    }

    @Override // defpackage.oua
    public Set<E> inEdges() {
        return incidentEdges();
    }

    @Override // defpackage.oua
    public Set<E> incidentEdges() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // defpackage.oua
    public Set<E> outEdges() {
        return incidentEdges();
    }

    @Override // defpackage.oua
    public Set<N> predecessors() {
        return adjacentNodes();
    }

    @Override // defpackage.oua
    @tv1
    public N removeInEdge(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            return null;
        }
        return removeOutEdge(edge);
    }

    @Override // defpackage.oua
    public N removeOutEdge(E edge) {
        N nRemove = this.a.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }

    @Override // defpackage.oua
    public Set<N> successors() {
        return adjacentNodes();
    }
}
