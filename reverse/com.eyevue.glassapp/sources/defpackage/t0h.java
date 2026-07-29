package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class t0h<N, V> implements xw6<N, V> {
    public final Map<N, V> a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gp4.a.values().length];
            a = iArr;
            try {
                iArr[gp4.a.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gp4.a.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private t0h(Map<N, V> adjacentNodeValues) {
        this.a = (Map) bqc.checkNotNull(adjacentNodeValues);
    }

    public static <N, V> t0h<N, V> b(gp4<N> incidentEdgeOrder) {
        int i = a.a[incidentEdgeOrder.type().ordinal()];
        if (i == 1) {
            return new t0h<>(new HashMap(2, 1.0f));
        }
        if (i == 2) {
            return new t0h<>(new LinkedHashMap(2, 1.0f));
        }
        throw new AssertionError(incidentEdgeOrder.type());
    }

    public static <N, V> t0h<N, V> c(Map<N, V> adjacentNodeValues) {
        return new t0h<>(uk7.copyOf((Map) adjacentNodeValues));
    }

    @Override // defpackage.xw6
    public void addPredecessor(N node, V value) {
        addSuccessor(node, value);
    }

    @Override // defpackage.xw6
    @tv1
    public V addSuccessor(N node, V value) {
        return this.a.put(node, value);
    }

    @Override // defpackage.xw6
    public Set<N> adjacentNodes() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // defpackage.xw6
    public Iterator<wt4<N>> incidentEdgeIterator(final N thisNode) {
        return f48.transform(this.a.keySet().iterator(), new bn6() { // from class: s0h
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return wt4.unordered(thisNode, obj);
            }
        });
    }

    @Override // defpackage.xw6
    public Set<N> predecessors() {
        return adjacentNodes();
    }

    @Override // defpackage.xw6
    public void removePredecessor(N node) {
        removeSuccessor(node);
    }

    @Override // defpackage.xw6
    @tv1
    public V removeSuccessor(N node) {
        return this.a.remove(node);
    }

    @Override // defpackage.xw6
    public Set<N> successors() {
        return adjacentNodes();
    }

    @Override // defpackage.xw6
    @tv1
    public V value(N node) {
        return this.a.get(node);
    }
}
