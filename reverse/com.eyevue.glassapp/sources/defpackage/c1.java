package defpackage;

import java.util.AbstractSet;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class c1<N, E> implements oua<N, E> {
    public final Map<E, N> a;
    public final Map<E, N> b;
    public int c;

    public class a extends AbstractSet<E> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            return c1.this.a.containsKey(obj) || c1.this.b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return cu7.saturatedAdd(c1.this.a.size(), c1.this.b.size() - c1.this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<E> iterator() {
            return f48.unmodifiableIterator((c1.this.c == 0 ? e48.concat(c1.this.a.keySet(), c1.this.b.keySet()) : sne.union(c1.this.a.keySet(), c1.this.b.keySet())).iterator());
        }
    }

    public c1(Map<E, N> inEdgeMap, Map<E, N> outEdgeMap, int selfLoopCount) {
        this.a = (Map) bqc.checkNotNull(inEdgeMap);
        this.b = (Map) bqc.checkNotNull(outEdgeMap);
        this.c = my6.a(selfLoopCount);
        bqc.checkState(selfLoopCount <= inEdgeMap.size() && selfLoopCount <= outEdgeMap.size());
    }

    @Override // defpackage.oua
    public void addInEdge(E edge, N node, boolean isSelfLoop) {
        bqc.checkNotNull(edge);
        bqc.checkNotNull(node);
        if (isSelfLoop) {
            int i = this.c + 1;
            this.c = i;
            my6.c(i);
        }
        bqc.checkState(this.a.put(edge, node) == null);
    }

    @Override // defpackage.oua
    public void addOutEdge(E edge, N node) {
        bqc.checkNotNull(edge);
        bqc.checkNotNull(node);
        bqc.checkState(this.b.put(edge, node) == null);
    }

    @Override // defpackage.oua
    public N adjacentNode(E edge) {
        N n = this.b.get(edge);
        Objects.requireNonNull(n);
        return n;
    }

    @Override // defpackage.oua
    public Set<N> adjacentNodes() {
        return sne.union(predecessors(), successors());
    }

    @Override // defpackage.oua
    public Set<E> inEdges() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // defpackage.oua
    public Set<E> incidentEdges() {
        return new a();
    }

    @Override // defpackage.oua
    public Set<E> outEdges() {
        return Collections.unmodifiableSet(this.b.keySet());
    }

    @Override // defpackage.oua
    public N removeInEdge(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            int i = this.c - 1;
            this.c = i;
            my6.a(i);
        }
        N nRemove = this.a.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }

    @Override // defpackage.oua
    public N removeOutEdge(E edge) {
        N nRemove = this.b.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }
}
