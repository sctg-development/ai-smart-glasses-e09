package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class aef<N, E> extends cef<N, E> implements mpa<N, E> {
    public aef(kua<? super N, ? super E> builder) {
        super(builder);
    }

    @vn1
    private oua<N, E> addNodeInternal(N node) {
        oua<N, E> ouaVarNewConnections = newConnections();
        bqc.checkState(this.f.i(node, ouaVarNewConnections) == null);
        return ouaVarNewConnections;
    }

    private oua<N, E> newConnections() {
        if (isDirected()) {
            return allowsParallelEdges() ? q64.c() : r64.b();
        }
        return allowsParallelEdges() ? u0h.b() : v0h.a();
    }

    @Override // defpackage.mpa
    @vn1
    public boolean addEdge(N nodeU, N nodeV, E edge) {
        bqc.checkNotNull(nodeU, "nodeU");
        bqc.checkNotNull(nodeV, "nodeV");
        bqc.checkNotNull(edge, "edge");
        if (n(edge)) {
            wt4<N> wt4VarIncidentNodes = incidentNodes(edge);
            wt4 wt4VarB = wt4.b(this, nodeU, nodeV);
            bqc.checkArgument(wt4VarIncidentNodes.equals(wt4VarB), yw6.k, edge, wt4VarIncidentNodes, wt4VarB);
            return false;
        }
        oua<N, E> ouaVarF = this.f.f(nodeU);
        if (!allowsParallelEdges()) {
            bqc.checkArgument(ouaVarF == null || !ouaVarF.successors().contains(nodeV), yw6.m, nodeU, nodeV);
        }
        boolean zEquals = nodeU.equals(nodeV);
        if (!allowsSelfLoops()) {
            bqc.checkArgument(!zEquals, yw6.n, nodeU);
        }
        if (ouaVarF == null) {
            ouaVarF = addNodeInternal(nodeU);
        }
        ouaVarF.addOutEdge(edge, nodeV);
        oua<N, E> ouaVarF2 = this.f.f(nodeV);
        if (ouaVarF2 == null) {
            ouaVarF2 = addNodeInternal(nodeV);
        }
        ouaVarF2.addInEdge(edge, nodeU, zEquals);
        this.g.i(edge, nodeU);
        return true;
    }

    @Override // defpackage.mpa
    @vn1
    public boolean addNode(N node) {
        bqc.checkNotNull(node, "node");
        if (o(node)) {
            return false;
        }
        addNodeInternal(node);
        return true;
    }

    @Override // defpackage.mpa
    @vn1
    public boolean removeEdge(E edge) {
        bqc.checkNotNull(edge, "edge");
        N nF = this.g.f(edge);
        boolean z = false;
        if (nF == null) {
            return false;
        }
        oua<N, E> ouaVarF = this.f.f(nF);
        Objects.requireNonNull(ouaVarF);
        oua<N, E> ouaVar = ouaVarF;
        N nAdjacentNode = ouaVar.adjacentNode(edge);
        oua<N, E> ouaVarF2 = this.f.f(nAdjacentNode);
        Objects.requireNonNull(ouaVarF2);
        oua<N, E> ouaVar2 = ouaVarF2;
        ouaVar.removeOutEdge(edge);
        if (allowsSelfLoops() && nF.equals(nAdjacentNode)) {
            z = true;
        }
        ouaVar2.removeInEdge(edge, z);
        this.g.j(edge);
        return true;
    }

    @Override // defpackage.mpa
    @vn1
    public boolean removeNode(N node) {
        bqc.checkNotNull(node, "node");
        oua<N, E> ouaVarF = this.f.f(node);
        if (ouaVarF == null) {
            return false;
        }
        i3h<E> it = qk7.copyOf((Collection) ouaVarF.incidentEdges()).iterator();
        while (it.hasNext()) {
            removeEdge(it.next());
        }
        this.f.j(node);
        return true;
    }

    @Override // defpackage.mpa
    @vn1
    public boolean addEdge(wt4<N> endpoints, E edge) {
        k(endpoints);
        return addEdge(endpoints.nodeU(), endpoints.nodeV(), edge);
    }
}
