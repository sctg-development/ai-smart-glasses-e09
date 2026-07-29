package defpackage;

import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public abstract class u3<N, E> implements jua<N, E> {

    public class a extends s1<N> {

        /* JADX INFO: renamed from: u3$a$a, reason: collision with other inner class name */
        public class C0704a extends AbstractSet<wt4<N>> {
            public C0704a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ wt4 lambda$iterator$0(Object obj) {
                return u3.this.incidentNodes(obj);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object obj) {
                if (!(obj instanceof wt4)) {
                    return false;
                }
                wt4<?> wt4Var = (wt4) obj;
                return a.this.f(wt4Var) && a.this.nodes().contains(wt4Var.nodeU()) && a.this.successors(wt4Var.nodeU()).contains(wt4Var.nodeV());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<wt4<N>> iterator() {
                return f48.transform(u3.this.edges().iterator(), new bn6() { // from class: t3
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return this.a.lambda$iterator$0(obj);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return u3.this.edges().size();
            }
        }

        public a() {
        }

        @Override // defpackage.ip0, defpackage.vw6
        public Set<N> adjacentNodes(N node) {
            return u3.this.adjacentNodes(node);
        }

        @Override // defpackage.ip0, defpackage.vw6
        public boolean allowsSelfLoops() {
            return u3.this.allowsSelfLoops();
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0
        public Set<wt4<N>> edges() {
            return u3.this.allowsParallelEdges() ? super.edges() : new C0704a();
        }

        @Override // defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.nah
        public gp4<N> incidentEdgeOrder() {
            return gp4.unordered();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public boolean isDirected() {
            return u3.this.isDirected();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public gp4<N> nodeOrder() {
            return u3.this.nodeOrder();
        }

        @Override // defpackage.ip0, defpackage.vw6
        public Set<N> nodes() {
            return u3.this.nodes();
        }

        @Override // defpackage.ip0, defpackage.lqc
        public Set<N> predecessors(N node) {
            return u3.this.predecessors((Object) node);
        }

        @Override // defpackage.ip0, defpackage.gqf
        public Set<N> successors(N node) {
            return u3.this.successors((Object) node);
        }
    }

    public class b implements rqc<E> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ u3 c;

        public b(final u3 this$0, final Object val$nodePresent, final Object val$nodeToCheck) {
            this.a = val$nodePresent;
            this.b = val$nodeToCheck;
            this.c = this$0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.rqc
        public boolean apply(E e) {
            return this.c.incidentNodes(e).adjacentNode(this.a).equals(this.b);
        }
    }

    private rqc<E> connectedPredicate(final N nodePresent, final N nodeToCheck) {
        return new b(this, nodePresent, nodeToCheck);
    }

    private static <N, E> Map<E, wt4<N>> edgeIncidentNodesMap(final jua<N, E> network) {
        return lg9.asMap(network.edges(), new bn6() { // from class: s3
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return network.incidentNodes(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$edgeInvalidatableSet$0(Object obj) {
        return Boolean.valueOf(edges().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$edgeInvalidatableSet$1(Object obj) {
        return String.format(yw6.j, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodeInvalidatableSet$2(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodeInvalidatableSet$3(Object obj) {
        return String.format(yw6.h, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodePairInvalidatableSet$4(Object obj, Object obj2) {
        return Boolean.valueOf(nodes().contains(obj) && nodes().contains(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodePairInvalidatableSet$5(Object obj, Object obj2) {
        return String.format(yw6.i, obj, obj2);
    }

    @Override // defpackage.jua
    public Set<E> adjacentEdges(E e) {
        wt4<N> wt4VarIncidentNodes = incidentNodes(e);
        return (Set<E>) g(sne.difference(sne.union(incidentEdges(wt4VarIncidentNodes.nodeU()), incidentEdges(wt4VarIncidentNodes.nodeV())), ml7.of((Object) e)), e);
    }

    @Override // defpackage.jua
    public vw6<N> asGraph() {
        return new a();
    }

    @Override // defpackage.jua
    public int degree(N node) {
        return isDirected() ? cu7.saturatedAdd(inEdges(node).size(), outEdges(node).size()) : cu7.saturatedAdd(incidentEdges(node).size(), edgesConnecting(node, node).size());
    }

    @Override // defpackage.jua
    @tv1
    public E edgeConnectingOrNull(N nodeU, N nodeV) {
        Set<E> setEdgesConnecting = edgesConnecting(nodeU, nodeV);
        int size = setEdgesConnecting.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return setEdgesConnecting.iterator().next();
        }
        throw new IllegalArgumentException(String.format(yw6.l, nodeU, nodeV));
    }

    @Override // defpackage.jua
    public Set<E> edgesConnecting(N n, N n2) {
        Set<E> setOutEdges = outEdges(n);
        Set<E> setInEdges = inEdges(n2);
        return (Set<E>) j(setOutEdges.size() <= setInEdges.size() ? Collections.unmodifiableSet(sne.filter(setOutEdges, connectedPredicate(n, n2))) : Collections.unmodifiableSet(sne.filter(setInEdges, connectedPredicate(n2, n))), n, n2);
    }

    @Override // defpackage.jua
    public final boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jua)) {
            return false;
        }
        jua juaVar = (jua) obj;
        return isDirected() == juaVar.isDirected() && nodes().equals(juaVar.nodes()) && edgeIncidentNodesMap(this).equals(edgeIncidentNodesMap(juaVar));
    }

    public final <T> Set<T> g(Set<T> set, final E edge) {
        return m18.of((Set) set, (qqf<Boolean>) new qqf() { // from class: q3
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$edgeInvalidatableSet$0(edge);
            }
        }, (qqf<String>) new qqf() { // from class: r3
            @Override // defpackage.qqf
            public final Object get() {
                return u3.lambda$edgeInvalidatableSet$1(edge);
            }
        });
    }

    public final boolean h(wt4<?> endpoints) {
        return endpoints.isOrdered() == isDirected();
    }

    @Override // defpackage.jua
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        bqc.checkNotNull(nodeU);
        bqc.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors((Object) nodeU).contains(nodeV);
    }

    @Override // defpackage.jua
    public final int hashCode() {
        return edgeIncidentNodesMap(this).hashCode();
    }

    public final <T> Set<T> i(Set<T> set, final N node) {
        return m18.of((Set) set, (qqf<Boolean>) new qqf() { // from class: m3
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$nodeInvalidatableSet$2(node);
            }
        }, (qqf<String>) new qqf() { // from class: n3
            @Override // defpackage.qqf
            public final Object get() {
                return u3.lambda$nodeInvalidatableSet$3(node);
            }
        });
    }

    @Override // defpackage.jua
    public int inDegree(N node) {
        return isDirected() ? inEdges(node).size() : degree(node);
    }

    public final <T> Set<T> j(Set<T> set, final N nodeU, final N nodeV) {
        return m18.of((Set) set, (qqf<Boolean>) new qqf() { // from class: o3
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$nodePairInvalidatableSet$4(nodeU, nodeV);
            }
        }, (qqf<String>) new qqf() { // from class: p3
            @Override // defpackage.qqf
            public final Object get() {
                return u3.lambda$nodePairInvalidatableSet$5(nodeU, nodeV);
            }
        });
    }

    public final void k(wt4<?> endpoints) {
        bqc.checkNotNull(endpoints);
        bqc.checkArgument(h(endpoints), yw6.q);
    }

    @Override // defpackage.jua
    public int outDegree(N node) {
        return isDirected() ? outEdges(node).size() : degree(node);
    }

    public String toString() {
        return "isDirected: " + isDirected() + ", allowsParallelEdges: " + allowsParallelEdges() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + edgeIncidentNodesMap(this);
    }

    @Override // defpackage.jua
    public boolean hasEdgeConnecting(wt4<N> endpoints) {
        bqc.checkNotNull(endpoints);
        if (h(endpoints)) {
            return hasEdgeConnecting(endpoints.nodeU(), endpoints.nodeV());
        }
        return false;
    }

    @Override // defpackage.jua
    @tv1
    public E edgeConnectingOrNull(wt4<N> endpoints) {
        k(endpoints);
        return edgeConnectingOrNull(endpoints.nodeU(), endpoints.nodeV());
    }

    @Override // defpackage.jua
    public Set<E> edgesConnecting(wt4<N> endpoints) {
        k(endpoints);
        return edgesConnecting(endpoints.nodeU(), endpoints.nodeV());
    }
}
