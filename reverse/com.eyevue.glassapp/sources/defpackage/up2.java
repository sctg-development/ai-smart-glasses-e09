package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
public final class up2<K, V> extends j3<K, V> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(up2.class, "_size$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(up2.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;

    @k1b
    public final ReferenceQueue<K> a;
    private volatile /* synthetic */ Object core$volatile;

    public final class a {
        public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load$volatile");
        public final int a;
        public final int b;
        public final int c;
        public final /* synthetic */ AtomicReferenceArray d;
        public final /* synthetic */ AtomicReferenceArray e;
        private volatile /* synthetic */ int load$volatile;

        /* JADX INFO: renamed from: up2$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
        public final class C0718a<E> implements Iterator<E>, fc8 {

            @dza
            public final wm6<K, V, E> a;
            public int b = -1;
            public K c;
            public V d;

            /* JADX WARN: Multi-variable type inference failed */
            public C0718a(wm6<? super K, ? super V, ? extends E> wm6Var) {
                this.a = wm6Var;
                findNext();
            }

            private final void findNext() {
                K k;
                while (true) {
                    int i = this.b + 1;
                    this.b = i;
                    if (i >= a.this.a) {
                        return;
                    }
                    n57 n57Var = (n57) a.this.getKeys().get(this.b);
                    if (n57Var != null && (k = (K) n57Var.get()) != null) {
                        this.c = k;
                        Object obj = (V) a.this.getValues().get(this.b);
                        if (obj instanceof ug9) {
                            obj = (V) ((ug9) obj).a;
                        }
                        if (obj != null) {
                            this.d = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b < a.this.a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.Iterator
            public E next() {
                if (this.b >= a.this.a) {
                    throw new NoSuchElementException();
                }
                wm6<K, V, E> wm6Var = this.a;
                K k = this.c;
                if (k == false) {
                    t08.throwUninitializedPropertyAccessException("key");
                    k = (K) u1h.a;
                }
                V v = this.d;
                if (v == false) {
                    t08.throwUninitializedPropertyAccessException("value");
                    v = (V) u1h.a;
                }
                E e = (E) wm6Var.invoke(k, v);
                findNext();
                return e;
            }

            @Override // java.util.Iterator
            @dza
            public Void remove() {
                vp2.noImpl();
                throw new bg8();
            }
        }

        public a(int i) {
            this.a = i;
            this.b = Integer.numberOfLeadingZeros(i) + 1;
            this.c = (i * 2) / 3;
            this.d = new AtomicReferenceArray(i);
            this.e = new AtomicReferenceArray(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final /* synthetic */ AtomicReferenceArray getKeys() {
            return this.d;
        }

        private final /* synthetic */ int getLoad$volatile() {
            return this.load$volatile;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final /* synthetic */ AtomicReferenceArray getValues() {
            return this.e;
        }

        private final int index(int i) {
            return (i * (-1640531527)) >>> this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object putImpl$default(a aVar, Object obj, Object obj2, n57 n57Var, int i, Object obj3) {
            if ((i & 4) != 0) {
                n57Var = null;
            }
            return aVar.putImpl(obj, obj2, n57Var);
        }

        private final void removeCleanedAt(int i) {
            Object obj;
            do {
                obj = getValues().get(i);
                if (obj == null || (obj instanceof ug9)) {
                    return;
                }
            } while (!omf.a(getValues(), i, obj, null));
            up2.this.decrementSize();
        }

        private final /* synthetic */ void setLoad$volatile(int i) {
            this.load$volatile = i;
        }

        private final /* synthetic */ void update$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, gm6<? super Integer, Integer> gm6Var) {
            int i;
            do {
                i = atomicIntegerFieldUpdater.get(obj);
            } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i, gm6Var.invoke(Integer.valueOf(i)).intValue()));
        }

        public final void cleanWeakRef(@dza n57<?> n57Var) {
            int iIndex = index(n57Var.a);
            while (true) {
                n57<?> n57Var2 = (n57) getKeys().get(iIndex);
                if (n57Var2 == null) {
                    return;
                }
                if (n57Var2 == n57Var) {
                    removeCleanedAt(iIndex);
                    return;
                } else {
                    if (iIndex == 0) {
                        iIndex = this.a;
                    }
                    iIndex--;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @k1b
        public final V getImpl(@dza K k) {
            int iIndex = index(k.hashCode());
            while (true) {
                n57 n57Var = (n57) getKeys().get(iIndex);
                if (n57Var == null) {
                    return null;
                }
                T t = n57Var.get();
                if (t08.areEqual(k, t)) {
                    V v = (V) getValues().get(iIndex);
                    return v instanceof ug9 ? (V) ((ug9) v).a : v;
                }
                if (t == 0) {
                    removeCleanedAt(iIndex);
                }
                if (iIndex == 0) {
                    iIndex = this.a;
                }
                iIndex--;
            }
        }

        @dza
        public final <E> Iterator<E> keyValueIterator(@dza wm6<? super K, ? super V, ? extends E> wm6Var) {
            return new C0718a(wm6Var);
        }

        @k1b
        public final Object putImpl(@dza K k, @k1b V v, @k1b n57<K> n57Var) {
            int i;
            Object obj;
            int iIndex = index(k.hashCode());
            boolean z = false;
            while (true) {
                n57 n57Var2 = (n57) getKeys().get(iIndex);
                if (n57Var2 != null) {
                    T t = n57Var2.get();
                    if (t08.areEqual(k, t)) {
                        if (!z) {
                            break;
                        }
                        g.decrementAndGet(this);
                        break;
                    }
                    if (t == 0) {
                        removeCleanedAt(iIndex);
                    }
                    if (iIndex == 0) {
                        iIndex = this.a;
                    }
                    iIndex--;
                } else if (v != null) {
                    if (!z) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.c) {
                                return vp2.c;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    if (n57Var == null) {
                        n57Var = new n57<>(k, up2.this.a);
                    }
                    if (omf.a(getKeys(), iIndex, null, n57Var)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = getValues().get(iIndex);
                if (obj instanceof ug9) {
                    return vp2.c;
                }
            } while (!omf.a(getValues(), iIndex, obj, v));
            return obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @dza
        public final up2<K, V>.a rehash() {
            Object obj;
            while (true) {
                up2<K, V>.a aVar = (up2<K, V>.a) up2.this.new a(Integer.highestOneBit(y6d.coerceAtLeast(up2.this.size(), 4)) * 4);
                int i = this.a;
                for (int i2 = 0; i2 < i; i2++) {
                    n57 n57Var = (n57) getKeys().get(i2);
                    Object obj2 = n57Var != null ? n57Var.get() : null;
                    if (n57Var != null && obj2 == null) {
                        removeCleanedAt(i2);
                    }
                    do {
                        obj = getValues().get(i2);
                        if (obj instanceof ug9) {
                            obj = ((ug9) obj).a;
                            break;
                        }
                    } while (!omf.a(getValues(), i2, obj, vp2.mark(obj)));
                    if (obj2 == null || obj == null || aVar.putImpl(obj2, obj, n57Var) != vp2.c) {
                    }
                }
                return aVar;
            }
        }
    }

    public static final class b<K, V> implements Map.Entry<K, V>, ic8.a {
        public final K a;
        public final V b;

        public b(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            vp2.noImpl();
            throw new bg8();
        }
    }

    public final class c<E> extends k3<E> {

        @dza
        public final wm6<K, V, E> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(wm6<? super K, ? super V, ? extends E> wm6Var) {
            this.a = wm6Var;
        }

        @Override // defpackage.k3, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E e) {
            vp2.noImpl();
            throw new bg8();
        }

        @Override // defpackage.k3
        public int getSize() {
            return up2.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @dza
        public Iterator<E> iterator() {
            return ((a) up2.getCore$volatile$FU().get(up2.this)).keyValueIterator(this.a);
        }
    }

    public up2() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry _get_entries_$lambda$1(Object obj, Object obj2) {
        return new b(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object _get_keys_$lambda$0(Object obj, Object obj2) {
        return obj;
    }

    private final void cleanWeakRef(n57<?> n57Var) {
        ((a) c.get(this)).cleanWeakRef(n57Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decrementSize() {
        b.decrementAndGet(this);
    }

    private final /* synthetic */ Object getCore$volatile() {
        return this.core$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater getCore$volatile$FU() {
        return c;
    }

    private final /* synthetic */ int get_size$volatile() {
        return this._size$volatile;
    }

    private final synchronized V putSynchronized(K k, V v) {
        V v2;
        a aVarRehash = (a) c.get(this);
        while (true) {
            v2 = (V) a.putImpl$default(aVarRehash, k, v, null, 4, null);
            if (v2 == vp2.c) {
                aVarRehash = aVarRehash.rehash();
                c.set(this, aVarRehash);
            }
        }
        return v2;
    }

    private final /* synthetic */ void setCore$volatile(Object obj) {
        this.core$volatile = obj;
    }

    private final /* synthetic */ void set_size$volatile(int i) {
        this._size$volatile = i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V get(@k1b Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((a) c.get(this)).getImpl(obj);
    }

    @Override // defpackage.j3
    @dza
    public Set<Map.Entry<K, V>> getEntries() {
        return new c(new wm6() { // from class: tp2
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return up2._get_entries_$lambda$1(obj, obj2);
            }
        });
    }

    @Override // defpackage.j3
    @dza
    public Set<K> getKeys() {
        return new c(new wm6() { // from class: sp2
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return up2._get_keys_$lambda$0(obj, obj2);
            }
        });
    }

    @Override // defpackage.j3
    public int getSize() {
        return b.get(this);
    }

    @Override // defpackage.j3, java.util.AbstractMap, java.util.Map
    @k1b
    public V put(@dza K k, @dza V v) {
        V vPutSynchronized = (V) a.putImpl$default((a) c.get(this), k, v, null, 4, null);
        if (vPutSynchronized == vp2.c) {
            vPutSynchronized = putSynchronized(k, v);
        }
        if (vPutSynchronized == null) {
            b.incrementAndGet(this);
        }
        return vPutSynchronized;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V remove(@k1b Object obj) {
        if (obj == 0) {
            return null;
        }
        V vPutSynchronized = (V) a.putImpl$default((a) c.get(this), obj, null, null, 4, null);
        if (vPutSynchronized == vp2.c) {
            vPutSynchronized = putSynchronized(obj, null);
        }
        if (vPutSynchronized != null) {
            b.decrementAndGet(this);
        }
        return vPutSynchronized;
    }

    public final void runWeakRefQueueCleaningLoopUntilInterrupted() {
        if (this.a == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true");
        }
        while (true) {
            try {
                Reference<? extends K> referenceRemove = this.a.remove();
                t08.checkNotNull(referenceRemove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                cleanWeakRef((n57) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public /* synthetic */ up2(boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z);
    }

    public up2(boolean z) {
        this.core$volatile = new a(16);
        this.a = z ? new ReferenceQueue<>() : null;
    }
}
