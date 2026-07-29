package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class u0h<N, E> extends o5<N, E> {

    @tv1
    @jm8
    public transient Reference<nna<N>> b;

    public class a extends sla<E> {
        public final /* synthetic */ Object c;
        public final /* synthetic */ u0h d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final u0h this$0, Map outEdgeToNode, Object targetNode, final Object val$node) {
            super(outEdgeToNode, targetNode);
            this.c = val$node;
            this.d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.d.adjacentNodesMultiset().count(this.c);
        }
    }

    private u0h(Map<E, N> incidentEdges) {
        super(incidentEdges);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nna<N> adjacentNodesMultiset() {
        nna<N> nnaVar = (nna) getReference(this.b);
        if (nnaVar != null) {
            return nnaVar;
        }
        k57 k57VarCreate = k57.create(this.a.values());
        this.b = new SoftReference(k57VarCreate);
        return k57VarCreate;
    }

    public static <N, E> u0h<N, E> b() {
        return new u0h<>(new HashMap(2, 1.0f));
    }

    public static <N, E> u0h<N, E> c(Map<E, N> incidentEdges) {
        return new u0h<>(uk7.copyOf((Map) incidentEdges));
    }

    @tv1
    private static <T> T getReference(@tv1 Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    @Override // defpackage.o5, defpackage.oua
    public void addInEdge(E edge, N node, boolean isSelfLoop) {
        if (isSelfLoop) {
            return;
        }
        addOutEdge(edge, node);
    }

    @Override // defpackage.o5, defpackage.oua
    public void addOutEdge(E edge, N node) {
        super.addOutEdge(edge, node);
        nna nnaVar = (nna) getReference(this.b);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.add(node));
        }
    }

    @Override // defpackage.oua
    public Set<N> adjacentNodes() {
        return Collections.unmodifiableSet(adjacentNodesMultiset().elementSet());
    }

    @Override // defpackage.oua
    public Set<E> edgesConnecting(N node) {
        return new a(this, this.a, node, node);
    }

    @Override // defpackage.o5, defpackage.oua
    @tv1
    public N removeInEdge(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            return null;
        }
        return removeOutEdge(edge);
    }

    @Override // defpackage.o5, defpackage.oua
    public N removeOutEdge(E e) {
        N n = (N) super.removeOutEdge(e);
        nna nnaVar = (nna) getReference(this.b);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.remove(n));
        }
        return n;
    }
}
