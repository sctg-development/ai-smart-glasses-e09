package defpackage;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class pm7<N> extends AbstractSet<wt4<N>> {
    public final N a;
    public final ip0<N> b;

    public pm7(ip0<N> graph, N node) {
        this.b = graph;
        this.a = node;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tv1 Object obj) {
        if (!(obj instanceof wt4)) {
            return false;
        }
        wt4 wt4Var = (wt4) obj;
        if (this.b.isDirected()) {
            if (!wt4Var.isOrdered()) {
                return false;
            }
            Object objSource = wt4Var.source();
            Object objTarget = wt4Var.target();
            return (this.a.equals(objSource) && this.b.successors((Object) this.a).contains(objTarget)) || (this.a.equals(objTarget) && this.b.predecessors((Object) this.a).contains(objSource));
        }
        if (wt4Var.isOrdered()) {
            return false;
        }
        Set<N> setAdjacentNodes = this.b.adjacentNodes(this.a);
        Object objNodeU = wt4Var.nodeU();
        Object objNodeV = wt4Var.nodeV();
        return (this.a.equals(objNodeV) && setAdjacentNodes.contains(objNodeU)) || (this.a.equals(objNodeU) && setAdjacentNodes.contains(objNodeV));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(@tv1 Object o) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.b.isDirected() ? (this.b.inDegree(this.a) + this.b.outDegree(this.a)) - (this.b.successors((Object) this.a).contains(this.a) ? 1 : 0) : this.b.adjacentNodes(this.a).size();
    }
}
