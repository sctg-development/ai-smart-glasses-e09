package defpackage;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class p64<N, V> implements xw6<N, V> {
    public static final Object e = new Object();
    public final Map<N, Object> a;

    @tv1
    public final List<f<N>> b;
    public int c;
    public int d;

    public class a extends AbstractSet<N> {

        /* JADX INFO: renamed from: p64$a$a, reason: collision with other inner class name */
        public class C0593a extends d2<N> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ Set d;
            public final /* synthetic */ a e;

            public C0593a(final a this$1, final Iterator val$nodeConnections, final Set val$seenNodes) {
                this.c = val$nodeConnections;
                this.d = val$seenNodes;
                this.e = this$1;
            }

            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (this.c.hasNext()) {
                    f fVar = (f) this.c.next();
                    if (this.d.add(fVar.a)) {
                        return fVar.a;
                    }
                }
                return a();
            }
        }

        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            return p64.this.a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p64.this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<N> iterator() {
            return new C0593a(this, p64.this.b.iterator(), new HashSet());
        }
    }

    public class b extends AbstractSet<N> {

        public class a extends d2<N> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ b d;

            public a(final b this$1, final Iterator val$entries) {
                this.c = val$entries;
                this.d = this$1;
            }

            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (this.c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.c.next();
                    if (p64.isPredecessor(entry.getValue())) {
                        return (N) entry.getKey();
                    }
                }
                return a();
            }
        }

        /* JADX INFO: renamed from: p64$b$b, reason: collision with other inner class name */
        public class C0594b extends d2<N> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ b d;

            public C0594b(final b this$1, final Iterator val$nodeConnections) {
                this.c = val$nodeConnections;
                this.d = this$1;
            }

            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (this.c.hasNext()) {
                    f fVar = (f) this.c.next();
                    if (fVar instanceof f.a) {
                        return fVar.a;
                    }
                }
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            return p64.isPredecessor(p64.this.a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p64.this.c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<N> iterator() {
            return p64.this.b == null ? new a(this, p64.this.a.entrySet().iterator()) : new C0594b(this, p64.this.b.iterator());
        }
    }

    public class c extends AbstractSet<N> {

        public class a extends d2<N> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ c d;

            public a(final c this$1, final Iterator val$entries) {
                this.c = val$entries;
                this.d = this$1;
            }

            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (this.c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.c.next();
                    if (p64.isSuccessor(entry.getValue())) {
                        return (N) entry.getKey();
                    }
                }
                return a();
            }
        }

        public class b extends d2<N> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ c d;

            public b(final c this$1, final Iterator val$nodeConnections) {
                this.c = val$nodeConnections;
                this.d = this$1;
            }

            @Override // defpackage.d2
            @tv1
            public N computeNext() {
                while (this.c.hasNext()) {
                    f fVar = (f) this.c.next();
                    if (fVar instanceof f.b) {
                        return fVar.a;
                    }
                }
                return a();
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            return p64.isSuccessor(p64.this.a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p64.this.d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<N> iterator() {
            return p64.this.b == null ? new a(this, p64.this.a.entrySet().iterator()) : new b(this, p64.this.b.iterator());
        }
    }

    public class d extends d2<wt4<N>> {
        public final /* synthetic */ Iterator c;
        public final /* synthetic */ AtomicBoolean d;
        public final /* synthetic */ p64 e;

        public d(final p64 this$0, final Iterator val$resultWithDoubleSelfLoop, final AtomicBoolean val$alreadySeenSelfLoop) {
            this.c = val$resultWithDoubleSelfLoop;
            this.d = val$alreadySeenSelfLoop;
            this.e = this$0;
        }

        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public wt4<N> computeNext() {
            while (this.c.hasNext()) {
                wt4<N> wt4Var = (wt4) this.c.next();
                if (!wt4Var.nodeU().equals(wt4Var.nodeV()) || !this.d.getAndSet(true)) {
                    return wt4Var;
                }
            }
            return a();
        }
    }

    public static /* synthetic */ class e {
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

    public static abstract class f<N> {
        public final N a;

        public static final class a<N> extends f<N> {
            public a(N node) {
                super(node);
            }

            public boolean equals(@tv1 Object that) {
                if (that instanceof a) {
                    return this.a.equals(((a) that).a);
                }
                return false;
            }

            public int hashCode() {
                return a.class.hashCode() + this.a.hashCode();
            }
        }

        public static final class b<N> extends f<N> {
            public b(N node) {
                super(node);
            }

            public boolean equals(@tv1 Object that) {
                if (that instanceof b) {
                    return this.a.equals(((b) that).a);
                }
                return false;
            }

            public int hashCode() {
                return b.class.hashCode() + this.a.hashCode();
            }
        }

        public f(N n) {
            this.a = (N) bqc.checkNotNull(n);
        }
    }

    public static final class g {
        public final Object a;

        public g(Object successorValue) {
            this.a = successorValue;
        }
    }

    private p64(Map<N, Object> adjacentNodeValues, @tv1 List<f<N>> orderedNodeConnections, int predecessorCount, int successorCount) {
        this.a = (Map) bqc.checkNotNull(adjacentNodeValues);
        this.b = orderedNodeConnections;
        this.c = my6.a(predecessorCount);
        this.d = my6.a(successorCount);
        bqc.checkState(predecessorCount <= adjacentNodeValues.size() && successorCount <= adjacentNodeValues.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPredecessor(@tv1 Object value) {
        return value == e || (value instanceof g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSuccessor(@tv1 Object value) {
        return (value == e || value == null) ? false : true;
    }

    public static <N, V> p64<N, V> j(gp4<N> incidentEdgeOrder) {
        ArrayList arrayList;
        int i = e.a[incidentEdgeOrder.type().ordinal()];
        if (i == 1) {
            arrayList = null;
        } else {
            if (i != 2) {
                throw new AssertionError(incidentEdgeOrder.type());
            }
            arrayList = new ArrayList();
        }
        return new p64<>(new HashMap(4, 1.0f), arrayList, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <N, V> p64<N, V> k(N thisNode, Iterable<wt4<N>> incidentEdges, bn6<N, V> successorNodeToValueFn) {
        bqc.checkNotNull(thisNode);
        bqc.checkNotNull(successorNodeToValueFn);
        HashMap map = new HashMap();
        qk7.a aVarBuilder = qk7.builder();
        int i = 0;
        int i2 = 0;
        for (wt4<N> wt4Var : incidentEdges) {
            if (wt4Var.nodeU().equals(thisNode) && wt4Var.nodeV().equals(thisNode)) {
                map.put(thisNode, new g(successorNodeToValueFn.apply(thisNode)));
                aVarBuilder.add(new f.a(thisNode));
                aVarBuilder.add(new f.b(thisNode));
                i++;
            } else if (wt4Var.nodeV().equals(thisNode)) {
                N nNodeU = wt4Var.nodeU();
                Object objPut = map.put(nNodeU, e);
                if (objPut != null) {
                    map.put(nNodeU, new g(objPut));
                }
                aVarBuilder.add(new f.a(nNodeU));
                i++;
            } else {
                bqc.checkArgument(wt4Var.nodeU().equals(thisNode));
                N nNodeV = wt4Var.nodeV();
                V vApply = successorNodeToValueFn.apply(nNodeV);
                Object objPut2 = map.put(nNodeV, vApply);
                if (objPut2 != null) {
                    bqc.checkArgument(objPut2 == e);
                    map.put(nNodeV, new g(vApply));
                }
                aVarBuilder.add(new f.b(nNodeV));
            }
            i2++;
        }
        return new p64<>(map, aVarBuilder.build(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ wt4 lambda$incidentEdgeIterator$0(Object obj, Object obj2) {
        return wt4.ordered(obj2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ wt4 lambda$incidentEdgeIterator$2(Object obj, f fVar) {
        return fVar instanceof f.b ? wt4.ordered(obj, fVar.a) : wt4.ordered(fVar.a, obj);
    }

    @Override // defpackage.xw6
    public void addPredecessor(N node, V unused) {
        Map<N, Object> map = this.a;
        Object obj = e;
        Object objPut = map.put(node, obj);
        if (objPut != null) {
            if (objPut instanceof g) {
                this.a.put(node, objPut);
                return;
            } else if (objPut == obj) {
                return;
            } else {
                this.a.put(node, new g(objPut));
            }
        }
        int i = this.c + 1;
        this.c = i;
        my6.c(i);
        List<f<N>> list = this.b;
        if (list != null) {
            list.add(new f.a(node));
        }
    }

    @Override // defpackage.xw6
    @tv1
    public V addSuccessor(N n, V v) {
        Object objPut = this.a.put(n, v);
        if (objPut == null) {
            objPut = null;
        } else if (objPut instanceof g) {
            this.a.put(n, new g(v));
            objPut = ((g) objPut).a;
        } else if (objPut == e) {
            this.a.put(n, new g(v));
            objPut = null;
        }
        if (objPut == null) {
            int i = this.d + 1;
            this.d = i;
            my6.c(i);
            List<f<N>> list = this.b;
            if (list != null) {
                list.add(new f.b(n));
            }
        }
        if (objPut == null) {
            return null;
        }
        return (V) objPut;
    }

    @Override // defpackage.xw6
    public Set<N> adjacentNodes() {
        return this.b == null ? Collections.unmodifiableSet(this.a.keySet()) : new a();
    }

    @Override // defpackage.xw6
    public Iterator<wt4<N>> incidentEdgeIterator(final N thisNode) {
        bqc.checkNotNull(thisNode);
        List<f<N>> list = this.b;
        return new d(this, list == null ? f48.concat(f48.transform(predecessors().iterator(), new bn6() { // from class: m64
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return p64.lambda$incidentEdgeIterator$0(thisNode, obj);
            }
        }), f48.transform(successors().iterator(), new bn6() { // from class: n64
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return wt4.ordered(thisNode, obj);
            }
        })) : f48.transform(list.iterator(), new bn6() { // from class: o64
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return p64.lambda$incidentEdgeIterator$2(thisNode, (p64.f) obj);
            }
        }), new AtomicBoolean(false));
    }

    @Override // defpackage.xw6
    public Set<N> predecessors() {
        return new b();
    }

    @Override // defpackage.xw6
    public void removePredecessor(N node) {
        bqc.checkNotNull(node);
        Object obj = this.a.get(node);
        if (obj == e) {
            this.a.remove(node);
        } else if (!(obj instanceof g)) {
            return;
        } else {
            this.a.put(node, ((g) obj).a);
        }
        int i = this.c - 1;
        this.c = i;
        my6.a(i);
        List<f<N>> list = this.b;
        if (list != null) {
            list.remove(new f.a(node));
        }
    }

    @Override // defpackage.xw6
    @tv1
    public V removeSuccessor(Object obj) {
        Object obj2;
        bqc.checkNotNull(obj);
        Object obj3 = this.a.get(obj);
        if (obj3 == null || obj3 == (obj2 = e)) {
            obj3 = null;
        } else if (obj3 instanceof g) {
            this.a.put(obj, obj2);
            obj3 = ((g) obj3).a;
        } else {
            this.a.remove(obj);
        }
        if (obj3 != null) {
            int i = this.d - 1;
            this.d = i;
            my6.a(i);
            List<f<N>> list = this.b;
            if (list != null) {
                list.remove(new f.b(obj));
            }
        }
        if (obj3 == null) {
            return null;
        }
        return (V) obj3;
    }

    @Override // defpackage.xw6
    public Set<N> successors() {
        return new c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xw6
    @tv1
    public V value(N n) {
        bqc.checkNotNull(n);
        V v = (V) this.a.get(n);
        if (v == e) {
            return null;
        }
        return v instanceof g ? (V) ((g) v).a : v;
    }
}
