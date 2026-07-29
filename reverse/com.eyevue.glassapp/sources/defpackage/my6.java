package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@qp4
public final class my6 extends oy6 {

    public static final class a<N> {
        public final N a;

        @tv1
        public Queue<N> b;

        public a(N node) {
            this.a = node;
        }
    }

    public enum b {
        PENDING,
        COMPLETE
    }

    public static class c<N> extends cg6<N> {
        public final vw6<N> a;

        public class a extends pm7<N> {
            public a(ip0 graph, Object node) {
                super(graph, node);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ wt4 lambda$iterator$0(wt4 wt4Var) {
                return wt4.a(c.this.j(), wt4Var.nodeV(), wt4Var.nodeU());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<wt4<N>> iterator() {
                return f48.transform(c.this.j().incidentEdges(this.a).iterator(), new bn6() { // from class: ny6
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return this.a.lambda$iterator$0((wt4) obj);
                    }
                });
            }
        }

        public c(vw6<N> graph) {
            this.a = graph;
        }

        @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public boolean hasEdgeConnecting(N nodeU, N nodeV) {
            return j().hasEdgeConnecting(nodeV, nodeU);
        }

        @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int inDegree(N node) {
            return j().outDegree(node);
        }

        @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public Set<wt4<N>> incidentEdges(N node) {
            return new a(this, node);
        }

        @Override // defpackage.cg6
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public vw6<N> j() {
            return this.a;
        }

        @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int outDegree(N node) {
            return j().inDegree(node);
        }

        @Override // defpackage.cg6, defpackage.s1, defpackage.e0, defpackage.ip0, defpackage.vw6
        public boolean hasEdgeConnecting(wt4<N> endpoints) {
            return j().hasEdgeConnecting(my6.e(endpoints));
        }

        @Override // defpackage.cg6, defpackage.ip0, defpackage.lqc
        public Set<N> predecessors(N node) {
            return j().successors((Object) node);
        }

        @Override // defpackage.cg6, defpackage.ip0, defpackage.gqf
        public Set<N> successors(N node) {
            return j().predecessors((Object) node);
        }
    }

    public static class d<N, E> extends bh6<N, E> {
        public final jua<N, E> a;

        public d(jua<N, E> network) {
            this.a = network;
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        @tv1
        public E edgeConnectingOrNull(N nodeU, N nodeV) {
            return l().edgeConnectingOrNull(nodeV, nodeU);
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public Set<E> edgesConnecting(N nodeU, N nodeV) {
            return l().edgesConnecting(nodeV, nodeU);
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public boolean hasEdgeConnecting(N nodeU, N nodeV) {
            return l().hasEdgeConnecting(nodeV, nodeU);
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public int inDegree(N node) {
            return l().outDegree(node);
        }

        @Override // defpackage.bh6, defpackage.jua
        public Set<E> inEdges(N node) {
            return l().outEdges(node);
        }

        @Override // defpackage.bh6, defpackage.jua
        public wt4<N> incidentNodes(E edge) {
            wt4<N> wt4VarIncidentNodes = l().incidentNodes(edge);
            return wt4.b(this.a, wt4VarIncidentNodes.nodeV(), wt4VarIncidentNodes.nodeU());
        }

        @Override // defpackage.bh6
        public jua<N, E> l() {
            return this.a;
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public int outDegree(N node) {
            return l().inDegree(node);
        }

        @Override // defpackage.bh6, defpackage.jua
        public Set<E> outEdges(N node) {
            return l().inEdges(node);
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        @tv1
        public E edgeConnectingOrNull(wt4<N> endpoints) {
            return l().edgeConnectingOrNull(my6.e(endpoints));
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public Set<E> edgesConnecting(wt4<N> endpoints) {
            return l().edgesConnecting(my6.e(endpoints));
        }

        @Override // defpackage.bh6, defpackage.u3, defpackage.jua
        public boolean hasEdgeConnecting(wt4<N> endpoints) {
            return l().hasEdgeConnecting(my6.e(endpoints));
        }

        @Override // defpackage.bh6, defpackage.jua, defpackage.lqc
        public Set<N> predecessors(N node) {
            return l().successors((Object) node);
        }

        @Override // defpackage.bh6, defpackage.jua, defpackage.gqf
        public Set<N> successors(N node) {
            return l().predecessors((Object) node);
        }
    }

    public static class e<N, V> extends ci6<N, V> {
        public final nah<N, V> a;

        public e(nah<N, V> graph) {
            this.a = graph;
        }

        @Override // defpackage.ci6, defpackage.nah
        @tv1
        public V edgeValueOrDefault(N nodeU, N nodeV, @tv1 V defaultValue) {
            return k().edgeValueOrDefault(nodeV, nodeU, defaultValue);
        }

        @Override // defpackage.ci6, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
        public boolean hasEdgeConnecting(N nodeU, N nodeV) {
            return k().hasEdgeConnecting(nodeV, nodeU);
        }

        @Override // defpackage.ci6, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int inDegree(N node) {
            return k().outDegree(node);
        }

        @Override // defpackage.ci6
        public nah<N, V> k() {
            return this.a;
        }

        @Override // defpackage.ci6, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
        public int outDegree(N node) {
            return k().inDegree(node);
        }

        @Override // defpackage.ci6, defpackage.nah
        @tv1
        public V edgeValueOrDefault(wt4<N> endpoints, @tv1 V defaultValue) {
            return k().edgeValueOrDefault(my6.e(endpoints), defaultValue);
        }

        @Override // defpackage.ci6, defpackage.q5, defpackage.e0, defpackage.ip0, defpackage.vw6
        public boolean hasEdgeConnecting(wt4<N> endpoints) {
            return k().hasEdgeConnecting(my6.e(endpoints));
        }

        @Override // defpackage.ci6, defpackage.ip0, defpackage.lqc
        public Set<N> predecessors(N node) {
            return k().successors((Object) node);
        }

        @Override // defpackage.ci6, defpackage.ip0, defpackage.gqf
        public Set<N> successors(N node) {
            return k().predecessors((Object) node);
        }
    }

    private my6() {
    }

    @vn1
    public static int a(int value) {
        bqc.checkArgument(value >= 0, "Not true that %s is non-negative.", value);
        return value;
    }

    @vn1
    public static long b(long value) {
        bqc.checkArgument(value >= 0, "Not true that %s is non-negative.", value);
        return value;
    }

    @vn1
    public static int c(int value) {
        bqc.checkArgument(value > 0, "Not true that %s is positive.", value);
        return value;
    }

    private static boolean canTraverseWithoutReusingEdge(vw6<?> graph, Object nextNode, @tv1 Object previousNode) {
        return graph.isDirected() || !v3b.equal(previousNode, nextNode);
    }

    public static <N> moa<N> copyOf(vw6<N> vw6Var) {
        moa<N> moaVar = (moa<N>) ww6.from(vw6Var).expectedNodeCount(vw6Var.nodes().size()).build();
        Iterator<N> it = vw6Var.nodes().iterator();
        while (it.hasNext()) {
            moaVar.addNode(it.next());
        }
        for (wt4<N> wt4Var : vw6Var.edges()) {
            moaVar.putEdge(wt4Var.nodeU(), wt4Var.nodeV());
        }
        return moaVar;
    }

    @vn1
    public static long d(long value) {
        bqc.checkArgument(value > 0, "Not true that %s is positive.", value);
        return value;
    }

    public static <N> wt4<N> e(wt4<N> endpoints) {
        return endpoints.isOrdered() ? wt4.ordered(endpoints.target(), endpoints.source()) : endpoints;
    }

    public static <N> boolean hasCycle(vw6<N> graph) {
        int size = graph.edges().size();
        if (size == 0) {
            return false;
        }
        if (!graph.isDirected() && size >= graph.nodes().size()) {
            return true;
        }
        HashMap mapNewHashMapWithExpectedSize = lg9.newHashMapWithExpectedSize(graph.nodes().size());
        Iterator<N> it = graph.nodes().iterator();
        while (it.hasNext()) {
            if (subgraphHasCycle(graph, mapNewHashMapWithExpectedSize, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <N> moa<N> inducedSubgraph(vw6<N> vw6Var, Iterable<? extends N> iterable) {
        zdf zdfVar = iterable instanceof Collection ? (moa<N>) ww6.from(vw6Var).expectedNodeCount(((Collection) iterable).size()).build() : (moa<N>) ww6.from(vw6Var).build();
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            zdfVar.addNode(it.next());
        }
        for (N n : zdfVar.nodes()) {
            for (N n2 : vw6Var.successors((Object) n)) {
                if (zdfVar.nodes().contains(n2)) {
                    zdfVar.putEdge(n, n2);
                }
            }
        }
        return zdfVar;
    }

    public static <N> ml7<N> reachableNodes(vw6<N> graph, N node) {
        bqc.checkArgument(graph.nodes().contains(node), yw6.f, node);
        return ml7.copyOf(frg.forGraph(graph).breadthFirst(node));
    }

    private static <N> boolean subgraphHasCycle(vw6<N> graph, Map<Object, b> visitedNodes, N startNode) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(new a(startNode));
        while (!arrayDeque.isEmpty()) {
            a aVar = (a) arrayDeque.removeLast();
            a aVar2 = (a) arrayDeque.peekLast();
            arrayDeque.addLast(aVar);
            N n = aVar.a;
            N n2 = aVar2 == null ? null : aVar2.a;
            if (aVar.b == null) {
                b bVar = visitedNodes.get(n);
                if (bVar == b.COMPLETE) {
                    arrayDeque.removeLast();
                } else {
                    b bVar2 = b.PENDING;
                    if (bVar == bVar2) {
                        return true;
                    }
                    visitedNodes.put(n, bVar2);
                    aVar.b = new ArrayDeque(graph.successors((Object) n));
                }
            }
            if (!aVar.b.isEmpty()) {
                N nRemove = aVar.b.remove();
                if (canTraverseWithoutReusingEdge(graph, nRemove, n2)) {
                    arrayDeque.addLast(new a(nRemove));
                }
            }
            arrayDeque.removeLast();
            visitedNodes.put(n, b.COMPLETE);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <N> nk7<N> transitiveClosure(vw6<N> graph) {
        nk7.a<N1> aVarImmutable = ww6.from(graph).allowsSelfLoops(true).immutable();
        if (graph.isDirected()) {
            for (N n : graph.nodes()) {
                i3h it = reachableNodes((vw6) graph, (Object) n).iterator();
                while (it.hasNext()) {
                    aVarImmutable.putEdge(n, it.next());
                }
            }
        } else {
            HashSet hashSet = new HashSet();
            for (N n2 : graph.nodes()) {
                if (!hashSet.contains(n2)) {
                    ml7 ml7VarReachableNodes = reachableNodes((vw6) graph, (Object) n2);
                    hashSet.addAll(ml7VarReachableNodes);
                    int i = 1;
                    for (Object obj : ml7VarReachableNodes) {
                        int i2 = i + 1;
                        Iterator it2 = e48.limit(ml7VarReachableNodes, i).iterator();
                        while (it2.hasNext()) {
                            aVarImmutable.putEdge(obj, it2.next());
                        }
                        i = i2;
                    }
                }
            }
        }
        return aVarImmutable.build();
    }

    public static <N> vw6<N> transpose(vw6<N> graph) {
        if (graph.isDirected()) {
            return graph instanceof c ? ((c) graph).a : new c(graph);
        }
        return graph;
    }

    public static <N, V> nah<N, V> transpose(nah<N, V> graph) {
        if (!graph.isDirected()) {
            return graph;
        }
        if (graph instanceof e) {
            return ((e) graph).a;
        }
        return new e(graph);
    }

    public static <N, V> oqa<N, V> copyOf(nah<N, V> nahVar) {
        oqa<N, V> oqaVar = (oqa<N, V>) oah.from(nahVar).expectedNodeCount(nahVar.nodes().size()).build();
        Iterator<N> it = nahVar.nodes().iterator();
        while (it.hasNext()) {
            oqaVar.addNode(it.next());
        }
        for (wt4<N> wt4Var : nahVar.edges()) {
            N nNodeU = wt4Var.nodeU();
            N nNodeV = wt4Var.nodeV();
            V vEdgeValueOrDefault = nahVar.edgeValueOrDefault(wt4Var.nodeU(), wt4Var.nodeV(), null);
            Objects.requireNonNull(vEdgeValueOrDefault);
            oqaVar.putEdgeValue(nNodeU, nNodeV, vEdgeValueOrDefault);
        }
        return oqaVar;
    }

    public static boolean hasCycle(jua<?, ?> network) {
        if (network.isDirected() || !network.allowsParallelEdges() || network.edges().size() <= network.asGraph().edges().size()) {
            return hasCycle(network.asGraph());
        }
        return true;
    }

    public static <N, E> jua<N, E> transpose(jua<N, E> network) {
        if (!network.isDirected()) {
            return network;
        }
        if (network instanceof d) {
            return ((d) network).a;
        }
        return new d(network);
    }

    public static <N, V> oqa<N, V> inducedSubgraph(nah<N, V> nahVar, Iterable<? extends N> iterable) {
        bef befVar;
        if (iterable instanceof Collection) {
            befVar = (oqa<N, V>) oah.from(nahVar).expectedNodeCount(((Collection) iterable).size()).build();
        } else {
            befVar = (oqa<N, V>) oah.from(nahVar).build();
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            befVar.addNode(it.next());
        }
        for (N n : befVar.nodes()) {
            for (N n2 : nahVar.successors((Object) n)) {
                if (befVar.nodes().contains(n2)) {
                    V vEdgeValueOrDefault = nahVar.edgeValueOrDefault(n, n2, null);
                    Objects.requireNonNull(vEdgeValueOrDefault);
                    befVar.putEdgeValue(n, n2, vEdgeValueOrDefault);
                }
            }
        }
        return befVar;
    }

    public static <N, E> mpa<N, E> copyOf(jua<N, E> juaVar) {
        mpa<N, E> mpaVar = (mpa<N, E>) kua.from(juaVar).expectedNodeCount(juaVar.nodes().size()).expectedEdgeCount(juaVar.edges().size()).build();
        Iterator<N> it = juaVar.nodes().iterator();
        while (it.hasNext()) {
            mpaVar.addNode(it.next());
        }
        for (E e2 : juaVar.edges()) {
            wt4<N> wt4VarIncidentNodes = juaVar.incidentNodes(e2);
            mpaVar.addEdge(wt4VarIncidentNodes.nodeU(), wt4VarIncidentNodes.nodeV(), e2);
        }
        return mpaVar;
    }

    public static <N, E> mpa<N, E> inducedSubgraph(jua<N, E> juaVar, Iterable<? extends N> iterable) {
        aef aefVar;
        if (iterable instanceof Collection) {
            aefVar = (mpa<N, E>) kua.from(juaVar).expectedNodeCount(((Collection) iterable).size()).build();
        } else {
            aefVar = (mpa<N, E>) kua.from(juaVar).build();
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            aefVar.addNode(it.next());
        }
        for (E e2 : aefVar.nodes()) {
            for (E e3 : juaVar.outEdges(e2)) {
                N nAdjacentNode = juaVar.incidentNodes(e3).adjacentNode(e2);
                if (aefVar.nodes().contains(nAdjacentNode)) {
                    aefVar.addEdge(e2, nAdjacentNode, e3);
                }
            }
        }
        return aefVar;
    }
}
