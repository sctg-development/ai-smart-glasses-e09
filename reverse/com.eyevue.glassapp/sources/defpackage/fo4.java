package defpackage;

import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class fo4<E> extends AbstractSet<E> {
    public final Map<?, E> a;
    public final Object b;

    public fo4(Map<?, E> nodeToEdgeMap, Object targetNode) {
        this.a = (Map) bqc.checkNotNull(nodeToEdgeMap);
        this.b = bqc.checkNotNull(targetNode);
    }

    @tv1
    private E getConnectingEdge() {
        return this.a.get(this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tv1 Object edge) {
        E connectingEdge = getConnectingEdge();
        return connectingEdge != null && connectingEdge.equals(edge);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return getConnectingEdge() == null ? 0 : 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public i3h<E> iterator() {
        E connectingEdge = getConnectingEdge();
        return connectingEdge == null ? ml7.of().iterator() : f48.singletonIterator(connectingEdge);
    }
}
