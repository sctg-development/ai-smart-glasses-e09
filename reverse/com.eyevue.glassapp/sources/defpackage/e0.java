package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public abstract class e0<N> implements ip0<N> {

    public class a extends AbstractSet<wt4<N>> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            if (!(obj instanceof wt4)) {
                return false;
            }
            wt4<?> wt4Var = (wt4) obj;
            return e0.this.f(wt4Var) && e0.this.nodes().contains(wt4Var.nodeU()) && e0.this.successors(wt4Var.nodeU()).contains(wt4Var.nodeV());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return y08.saturatedCast(e0.this.e());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<wt4<N>> iterator() {
            return xt4.c(e0.this);
        }
    }

    public class b extends pm7<N> {
        public b(ip0 graph, Object node) {
            super(graph, node);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ wt4 lambda$iterator$0(Object obj) {
            return wt4.ordered(obj, this.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ wt4 lambda$iterator$1(Object obj) {
            return wt4.ordered(this.a, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ wt4 lambda$iterator$2(Object obj) {
            return wt4.unordered(this.a, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<wt4<N>> iterator() {
            return this.b.isDirected() ? f48.unmodifiableIterator(f48.concat(f48.transform(this.b.predecessors((Object) this.a).iterator(), new bn6() { // from class: f0
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return this.a.lambda$iterator$0(obj);
                }
            }), f48.transform(sne.difference(this.b.successors((Object) this.a), ml7.of(this.a)).iterator(), new bn6() { // from class: g0
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return this.a.lambda$iterator$1(obj);
                }
            }))) : f48.unmodifiableIterator(f48.transform(this.b.adjacentNodes(this.a).iterator(), new bn6() { // from class: h0
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return this.a.lambda$iterator$2(obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodeInvalidatableSet$0(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodeInvalidatableSet$1(Object obj) {
        return String.format(yw6.h, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodePairInvalidatableSet$2(Object obj, Object obj2) {
        return Boolean.valueOf(nodes().contains(obj) && nodes().contains(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodePairInvalidatableSet$3(Object obj, Object obj2) {
        return String.format(yw6.i, obj, obj2);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public int degree(N node) {
        if (isDirected()) {
            return cu7.saturatedAdd(predecessors((Object) node).size(), successors((Object) node).size());
        }
        Set<N> setAdjacentNodes = adjacentNodes(node);
        return cu7.saturatedAdd(setAdjacentNodes.size(), (allowsSelfLoops() && setAdjacentNodes.contains(node)) ? 1 : 0);
    }

    public long e() {
        Iterator<N> it = nodes().iterator();
        long jDegree = 0;
        while (it.hasNext()) {
            jDegree += (long) degree(it.next());
        }
        bqc.checkState((1 & jDegree) == 0);
        return jDegree >>> 1;
    }

    @Override // defpackage.ip0
    public Set<wt4<N>> edges() {
        return new a();
    }

    public final boolean f(wt4<?> endpoints) {
        return endpoints.isOrdered() == isDirected();
    }

    public final <T> Set<T> g(Set<T> set, final N node) {
        return m18.of((Set) set, (qqf<Boolean>) new qqf() { // from class: c0
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$nodeInvalidatableSet$0(node);
            }
        }, (qqf<String>) new qqf() { // from class: d0
            @Override // defpackage.qqf
            public final Object get() {
                return e0.lambda$nodeInvalidatableSet$1(node);
            }
        });
    }

    public final <T> Set<T> h(Set<T> set, final N nodeU, final N nodeV) {
        return m18.of((Set) set, (qqf<Boolean>) new qqf() { // from class: a0
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$nodePairInvalidatableSet$2(nodeU, nodeV);
            }
        }, (qqf<String>) new qqf() { // from class: b0
            @Override // defpackage.qqf
            public final Object get() {
                return e0.lambda$nodePairInvalidatableSet$3(nodeU, nodeV);
            }
        });
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        bqc.checkNotNull(nodeU);
        bqc.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors((Object) nodeU).contains(nodeV);
    }

    public final void i(wt4<?> endpoints) {
        bqc.checkNotNull(endpoints);
        bqc.checkArgument(f(endpoints), yw6.q);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public int inDegree(N node) {
        return isDirected() ? predecessors((Object) node).size() : degree(node);
    }

    @Override // defpackage.ip0, defpackage.nah
    public gp4<N> incidentEdgeOrder() {
        return gp4.unordered();
    }

    @Override // defpackage.ip0, defpackage.vw6
    public Set<wt4<N>> incidentEdges(N n) {
        bqc.checkNotNull(n);
        bqc.checkArgument(nodes().contains(n), yw6.f, n);
        return (Set<wt4<N>>) g(new b(this, n), n);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public int outDegree(N node) {
        return isDirected() ? successors((Object) node).size() : degree(node);
    }

    @Override // defpackage.ip0, defpackage.vw6
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        bqc.checkNotNull(endpoints);
        if (!f(endpoints)) {
            return false;
        }
        N nNodeU = endpoints.nodeU();
        return nodes().contains(nNodeU) && successors((Object) nNodeU).contains(endpoints.nodeV());
    }
}
