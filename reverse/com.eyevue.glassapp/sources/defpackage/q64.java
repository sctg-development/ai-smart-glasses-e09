package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class q64<N, E> extends c1<N, E> {

    @tv1
    @jm8
    public transient Reference<nna<N>> d;

    @tv1
    @jm8
    public transient Reference<nna<N>> e;

    public class a extends sla<E> {
        public final /* synthetic */ Object c;
        public final /* synthetic */ q64 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final q64 this$0, Map outEdgeToNode, Object targetNode, final Object val$node) {
            super(outEdgeToNode, targetNode);
            this.c = val$node;
            this.d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.d.successorsMultiset().count(this.c);
        }
    }

    private q64(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        super(inEdges, outEdges, selfLoopCount);
    }

    public static <N, E> q64<N, E> c() {
        return new q64<>(new HashMap(2, 1.0f), new HashMap(2, 1.0f), 0);
    }

    public static <N, E> q64<N, E> d(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        return new q64<>(uk7.copyOf((Map) inEdges), uk7.copyOf((Map) outEdges), selfLoopCount);
    }

    @tv1
    private static <T> T getReference(@tv1 Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    private nna<N> predecessorsMultiset() {
        nna<N> nnaVar = (nna) getReference(this.d);
        if (nnaVar != null) {
            return nnaVar;
        }
        k57 k57VarCreate = k57.create(this.a.values());
        this.d = new SoftReference(k57VarCreate);
        return k57VarCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nna<N> successorsMultiset() {
        nna<N> nnaVar = (nna) getReference(this.e);
        if (nnaVar != null) {
            return nnaVar;
        }
        k57 k57VarCreate = k57.create(this.b.values());
        this.e = new SoftReference(k57VarCreate);
        return k57VarCreate;
    }

    @Override // defpackage.c1, defpackage.oua
    public void addInEdge(E edge, N node, boolean isSelfLoop) {
        super.addInEdge(edge, node, isSelfLoop);
        nna nnaVar = (nna) getReference(this.d);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.add(node));
        }
    }

    @Override // defpackage.c1, defpackage.oua
    public void addOutEdge(E edge, N node) {
        super.addOutEdge(edge, node);
        nna nnaVar = (nna) getReference(this.e);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.add(node));
        }
    }

    @Override // defpackage.oua
    public Set<E> edgesConnecting(N node) {
        return new a(this, this.b, node, node);
    }

    @Override // defpackage.oua
    public Set<N> predecessors() {
        return Collections.unmodifiableSet(predecessorsMultiset().elementSet());
    }

    @Override // defpackage.c1, defpackage.oua
    public N removeInEdge(E e, boolean z) {
        N n = (N) super.removeInEdge(e, z);
        nna nnaVar = (nna) getReference(this.d);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.remove(n));
        }
        return n;
    }

    @Override // defpackage.c1, defpackage.oua
    public N removeOutEdge(E e) {
        N n = (N) super.removeOutEdge(e);
        nna nnaVar = (nna) getReference(this.e);
        if (nnaVar != null) {
            bqc.checkState(nnaVar.remove(n));
        }
        return n;
    }

    @Override // defpackage.oua
    public Set<N> successors() {
        return Collections.unmodifiableSet(successorsMultiset().elementSet());
    }
}
