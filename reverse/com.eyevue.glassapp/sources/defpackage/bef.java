package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class bef<N, V> extends hef<N, V> implements oqa<N, V> {
    public final gp4<N> f;

    public bef(t1<? super N> t1Var) {
        super(t1Var);
        this.f = (gp4<N>) t1Var.d.a();
    }

    @vn1
    private xw6<N, V> addNodeInternal(N node) {
        xw6<N, V> xw6VarNewConnections = newConnections();
        bqc.checkState(this.d.i(node, xw6VarNewConnections) == null);
        return xw6VarNewConnections;
    }

    private xw6<N, V> newConnections() {
        return isDirected() ? p64.j(this.f) : t0h.b(this.f);
    }

    @Override // defpackage.oqa
    @vn1
    public boolean addNode(N node) {
        bqc.checkNotNull(node, "node");
        if (k(node)) {
            return false;
        }
        addNodeInternal(node);
        return true;
    }

    @Override // defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return this.f;
    }

    @Override // defpackage.oqa
    @vn1
    @tv1
    public V putEdgeValue(N nodeU, N nodeV, V value) {
        bqc.checkNotNull(nodeU, "nodeU");
        bqc.checkNotNull(nodeV, "nodeV");
        bqc.checkNotNull(value, "value");
        if (!allowsSelfLoops()) {
            bqc.checkArgument(!nodeU.equals(nodeV), yw6.n, nodeU);
        }
        xw6<N, V> xw6VarF = this.d.f(nodeU);
        if (xw6VarF == null) {
            xw6VarF = addNodeInternal(nodeU);
        }
        V vAddSuccessor = xw6VarF.addSuccessor(nodeV, value);
        xw6<N, V> xw6VarF2 = this.d.f(nodeV);
        if (xw6VarF2 == null) {
            xw6VarF2 = addNodeInternal(nodeV);
        }
        xw6VarF2.addPredecessor(nodeU, value);
        if (vAddSuccessor == null) {
            long j = this.e + 1;
            this.e = j;
            my6.d(j);
        }
        return vAddSuccessor;
    }

    @Override // defpackage.oqa
    @vn1
    @tv1
    public V removeEdge(N nodeU, N nodeV) {
        bqc.checkNotNull(nodeU, "nodeU");
        bqc.checkNotNull(nodeV, "nodeV");
        xw6<N, V> xw6VarF = this.d.f(nodeU);
        xw6<N, V> xw6VarF2 = this.d.f(nodeV);
        if (xw6VarF == null || xw6VarF2 == null) {
            return null;
        }
        V vRemoveSuccessor = xw6VarF.removeSuccessor(nodeV);
        if (vRemoveSuccessor != null) {
            xw6VarF2.removePredecessor(nodeU);
            long j = this.e - 1;
            this.e = j;
            my6.b(j);
        }
        return vRemoveSuccessor;
    }

    @Override // defpackage.oqa
    @vn1
    public boolean removeNode(N n) {
        bqc.checkNotNull(n, "node");
        xw6 xw6Var = (xw6<N, V>) this.d.f(n);
        if (xw6Var == null) {
            return false;
        }
        if (allowsSelfLoops() && xw6Var.removeSuccessor(n) != null) {
            xw6Var.removePredecessor(n);
            this.e--;
        }
        i3h it = qk7.copyOf((Collection) xw6Var.successors()).iterator();
        while (it.hasNext()) {
            E next = it.next();
            xw6<N, V> xw6VarH = this.d.h(next);
            Objects.requireNonNull(xw6VarH);
            xw6VarH.removePredecessor(n);
            Objects.requireNonNull(xw6Var.removeSuccessor(next));
            this.e--;
        }
        if (isDirected()) {
            i3h it2 = qk7.copyOf((Collection) xw6Var.predecessors()).iterator();
            while (it2.hasNext()) {
                E next2 = it2.next();
                xw6<N, V> xw6VarH2 = this.d.h(next2);
                Objects.requireNonNull(xw6VarH2);
                bqc.checkState(xw6VarH2.removeSuccessor(n) != null);
                xw6Var.removePredecessor(next2);
                this.e--;
            }
        }
        this.d.j(n);
        my6.b(this.e);
        return true;
    }

    @Override // defpackage.oqa
    @vn1
    @tv1
    public V removeEdge(wt4<N> endpoints) {
        i(endpoints);
        return removeEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    @Override // defpackage.oqa
    @vn1
    @tv1
    public V putEdgeValue(wt4<N> endpoints, V value) {
        i(endpoints);
        return putEdgeValue(endpoints.nodeU(), endpoints.nodeV(), value);
    }
}
