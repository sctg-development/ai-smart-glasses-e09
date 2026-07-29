package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import zf9.j;
import zf9.n;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
public class zf9<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    public static final int H = 1073741824;
    public static final int L = 65536;
    public static final int M = 3;
    public static final int N = 63;
    public static final int Q = 16;
    public static final g0<Object, Object, f> X = new a();
    private static final long serialVersionUID = 5;

    @tv1
    @jm8
    public transient Collection<V> C;

    @tv1
    @jm8
    public transient Set<Map.Entry<K, V>> F;
    public final transient int a;
    public final transient int b;
    public final transient n<K, V, E, S>[] c;
    public final int d;
    public final mw4<Object> e;
    public final transient k<K, V, E, S> f;

    @tv1
    @jm8
    public transient Set<K> m;

    public class a implements g0<Object, Object, f> {
        @Override // zf9.g0
        public void clear() {
        }

        @Override // zf9.g0
        @tv1
        public Object get() {
            return null;
        }

        @Override // zf9.g0
        public g0<Object, Object, f> copyFor(ReferenceQueue<Object> queue, f entry) {
            return this;
        }

        @Override // zf9.g0
        @tv1
        public f getEntry() {
            return null;
        }
    }

    public static final class a0<K> extends n<K, yf9.a, z<K>, a0<K>> {
        public final ReferenceQueue<K> m;

        public a0(zf9<K, yf9.a, z<K>, a0<K>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.m = new ReferenceQueue<>();
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public a0<K> N() {
            return this;
        }

        @Override // zf9.n
        public ReferenceQueue<K> n() {
            return this.m;
        }

        @Override // zf9.n
        public void u() {
            b(this.m);
        }

        @Override // zf9.n
        public void v() {
            h(this.m);
        }

        @Override // zf9.n
        public z<K> castForTesting(j<K, yf9.a, ?> entry) {
            return (z) entry;
        }
    }

    public static abstract class b<K, V> extends qf6<K, V> implements Serializable {
        private static final long serialVersionUID = 3;
        public final p a;
        public final p b;
        public final mw4<Object> c;
        public final mw4<Object> d;
        public final int e;
        public transient ConcurrentMap<K, V> f;

        public b(p keyStrength, p valueStrength, mw4<Object> keyEquivalence, mw4<Object> valueEquivalence, int concurrencyLevel, ConcurrentMap<K, V> delegate) {
            this.a = keyStrength;
            this.b = valueStrength;
            this.c = keyEquivalence;
            this.d = valueEquivalence;
            this.e = concurrencyLevel;
            this.f = delegate;
        }

        @Override // defpackage.qf6, defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: k */
        public ConcurrentMap<K, V> m() {
            return this.f;
        }

        @i48
        public void l(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f.put((K) object, (V) objectInputStream.readObject());
            }
        }

        @i48
        public yf9 m(ObjectInputStream in) throws IOException {
            return new yf9().initialCapacity(in.readInt()).g(this.a).h(this.b).f(this.c).concurrencyLevel(this.e);
        }

        public void n(ObjectOutputStream out) throws IOException {
            out.writeInt(this.f.size());
            for (Map.Entry<K, V> entry : this.f.entrySet()) {
                out.writeObject(entry.getKey());
                out.writeObject(entry.getValue());
            }
            out.writeObject(null);
        }
    }

    public static class b0<K, V> extends d<K, V, b0<K, V>> implements w<K, V, b0<K, V>> {

        @tv1
        public volatile V b;

        public static final class a<K, V> implements k<K, V, b0<K, V>, c0<K, V>> {
            public static final a<?, ?> a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.b;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.a;
            }

            @Override // zf9.k
            @tv1
            public b0<K, V> copy(c0<K, V> segment, b0<K, V> entry, @tv1 b0<K, V> newNext) {
                K key = entry.getKey();
                if (key == null) {
                    return null;
                }
                b0<K, V> b0VarNewEntry = newEntry((c0) segment, (Object) key, entry.a, (b0) newNext);
                b0VarNewEntry.b = entry.b;
                return b0VarNewEntry;
            }

            @Override // zf9.k
            public b0<K, V> newEntry(c0<K, V> segment, K key, int hash, @tv1 b0<K, V> next) {
                return next == null ? new b0<>(segment.m, key, hash, null) : new b(segment.m, key, hash, next, null);
            }

            @Override // zf9.k
            public c0<K, V> newSegment(zf9<K, V, b0<K, V>, c0<K, V>> map, int initialCapacity) {
                return new c0<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(c0<K, V> segment, b0<K, V> entry, V value) {
                entry.b = value;
            }
        }

        public static final class b<K, V> extends b0<K, V> {
            public final b0<K, V> c;

            public /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i, b0 b0Var, a aVar) {
                this(referenceQueue, obj, i, b0Var);
            }

            private b(ReferenceQueue<K> queue, K key, int hash, b0<K, V> next) {
                super(queue, key, hash, null);
                this.c = next;
            }

            @Override // zf9.d, zf9.j
            public b0<K, V> getNext() {
                return this.c;
            }
        }

        public /* synthetic */ b0(ReferenceQueue referenceQueue, Object obj, int i, a aVar) {
            this(referenceQueue, obj, i);
        }

        @Override // zf9.j
        @tv1
        public final V getValue() {
            return this.b;
        }

        private b0(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
            this.b = null;
        }
    }

    public static abstract class c<K, V, E extends j<K, V, E>> implements j<K, V, E> {
        public final K a;
        public final int b;

        public c(K key, int hash) {
            this.a = key;
            this.b = hash;
        }

        @Override // zf9.j
        public final int getHash() {
            return this.b;
        }

        @Override // zf9.j
        public final K getKey() {
            return this.a;
        }

        @Override // zf9.j
        @tv1
        public E getNext() {
            return null;
        }
    }

    public static final class c0<K, V> extends n<K, V, b0<K, V>, c0<K, V>> {
        public final ReferenceQueue<K> m;

        public c0(zf9<K, V, b0<K, V>, c0<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.m = new ReferenceQueue<>();
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c0<K, V> N() {
            return this;
        }

        @Override // zf9.n
        public ReferenceQueue<K> n() {
            return this.m;
        }

        @Override // zf9.n
        public void u() {
            b(this.m);
        }

        @Override // zf9.n
        public void v() {
            h(this.m);
        }

        @Override // zf9.n
        public b0<K, V> castForTesting(j<K, V, ?> entry) {
            return (b0) entry;
        }
    }

    public static abstract class d<K, V, E extends j<K, V, E>> extends WeakReference<K> implements j<K, V, E> {
        public final int a;

        public d(ReferenceQueue<K> queue, K key, int hash) {
            super(key, queue);
            this.a = hash;
        }

        @Override // zf9.j
        public final int getHash() {
            return this.a;
        }

        @Override // zf9.j
        public final K getKey() {
            return get();
        }

        @tv1
        public E getNext() {
            return null;
        }
    }

    public static class d0<K, V> extends d<K, V, d0<K, V>> implements f0<K, V, d0<K, V>> {
        public volatile g0<K, V, d0<K, V>> b;

        public static final class a<K, V> implements k<K, V, d0<K, V>, e0<K, V>> {
            public static final a<?, ?> a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.b;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.b;
            }

            @Override // zf9.k
            @tv1
            public d0<K, V> copy(e0<K, V> segment, d0<K, V> entry, @tv1 d0<K, V> newNext) {
                K key = entry.getKey();
                if (key == null || n.t(entry)) {
                    return null;
                }
                d0<K, V> d0VarNewEntry = newEntry((e0) segment, (Object) key, entry.a, (d0) newNext);
                d0VarNewEntry.b = entry.b.copyFor(segment.C, d0VarNewEntry);
                return d0VarNewEntry;
            }

            @Override // zf9.k
            public d0<K, V> newEntry(e0<K, V> segment, K key, int hash, @tv1 d0<K, V> next) {
                return next == null ? new d0<>(segment.m, key, hash) : new b(segment.m, key, hash, next);
            }

            @Override // zf9.k
            public e0<K, V> newSegment(zf9<K, V, d0<K, V>, e0<K, V>> map, int initialCapacity) {
                return new e0<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(e0<K, V> segment, d0<K, V> entry, V value) {
                g0 g0Var = entry.b;
                entry.b = new h0(segment.C, value, entry);
                g0Var.clear();
            }
        }

        public static final class b<K, V> extends d0<K, V> {
            public final d0<K, V> c;

            public b(ReferenceQueue<K> queue, K key, int hash, d0<K, V> next) {
                super(queue, key, hash);
                this.c = next;
            }

            @Override // zf9.d, zf9.j
            public d0<K, V> getNext() {
                return this.c;
            }
        }

        public d0(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
            this.b = zf9.o();
        }

        @Override // zf9.j
        public final V getValue() {
            return this.b.get();
        }

        @Override // zf9.f0
        public final g0<K, V, d0<K, V>> getValueReference() {
            return this.b;
        }
    }

    public static final class e implements Runnable {
        public final WeakReference<zf9<?, ?, ?, ?>> a;

        public e(zf9<?, ?, ?, ?> map) {
            this.a = new WeakReference<>(map);
        }

        @Override // java.lang.Runnable
        public void run() {
            zf9<?, ?, ?, ?> zf9Var = this.a.get();
            if (zf9Var == null) {
                throw new CancellationException();
            }
            for (n<?, ?, E, S> nVar : zf9Var.c) {
                nVar.L();
            }
        }
    }

    public static final class e0<K, V> extends n<K, V, d0<K, V>, e0<K, V>> {
        public final ReferenceQueue<V> C;
        public final ReferenceQueue<K> m;

        public e0(zf9<K, V, d0<K, V>, e0<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.m = new ReferenceQueue<>();
            this.C = new ReferenceQueue<>();
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public e0<K, V> N() {
            return this;
        }

        @Override // zf9.n
        public g0<K, V, d0<K, V>> getWeakValueReferenceForTesting(j<K, V, ?> e) {
            return castForTesting((j) e).getValueReference();
        }

        @Override // zf9.n
        public ReferenceQueue<K> n() {
            return this.m;
        }

        @Override // zf9.n
        public g0<K, V, d0<K, V>> newWeakValueReferenceForTesting(j<K, V, ?> e, V value) {
            return new h0(this.C, value, castForTesting((j) e));
        }

        @Override // zf9.n
        public ReferenceQueue<V> r() {
            return this.C;
        }

        @Override // zf9.n
        public void setWeakValueReferenceForTesting(j<K, V, ?> e, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            d0<K, V> d0VarCastForTesting = castForTesting((j) e);
            g0 g0Var = d0VarCastForTesting.b;
            d0VarCastForTesting.b = valueReference;
            g0Var.clear();
        }

        @Override // zf9.n
        public void u() {
            b(this.m);
        }

        @Override // zf9.n
        public void v() {
            h(this.m);
            i(this.C);
        }

        @Override // zf9.n
        @tv1
        public d0<K, V> castForTesting(@tv1 j<K, V, ?> entry) {
            return (d0) entry;
        }
    }

    public static final class f implements j<Object, Object, f> {
        private f() {
            throw new AssertionError();
        }

        @Override // zf9.j
        public int getHash() {
            throw new AssertionError();
        }

        @Override // zf9.j
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // zf9.j
        public Object getValue() {
            throw new AssertionError();
        }

        @Override // zf9.j
        public f getNext() {
            throw new AssertionError();
        }
    }

    public interface f0<K, V, E extends j<K, V, E>> extends j<K, V, E> {
        g0<K, V, E> getValueReference();
    }

    public final class g extends zf9<K, V, E, S>.i<Map.Entry<K, V>> {
        public g() {
            super();
        }

        @Override // zf9.i, java.util.Iterator
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    public interface g0<K, V, E extends j<K, V, E>> {
        void clear();

        g0<K, V, E> copyFor(ReferenceQueue<V> queue, E entry);

        @tv1
        V get();

        E getEntry();
    }

    public final class h extends AbstractSet<Map.Entry<K, V>> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            zf9.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Map.Entry entry;
            Object key;
            Object obj;
            return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && (obj = zf9.this.get(key)) != null && zf9.this.p().equivalent(entry.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return zf9.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            Map.Entry entry;
            Object key;
            return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && zf9.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return zf9.this.size();
        }
    }

    public static final class h0<K, V, E extends j<K, V, E>> extends WeakReference<V> implements g0<K, V, E> {

        @zoh
        public final E a;

        public h0(ReferenceQueue<V> queue, V referent, E entry) {
            super(referent, queue);
            this.a = entry;
        }

        @Override // zf9.g0
        public g0<K, V, E> copyFor(ReferenceQueue<V> queue, E entry) {
            return new h0(queue, get(), entry);
        }

        @Override // zf9.g0
        public E getEntry() {
            return this.a;
        }
    }

    public abstract class i<T> implements Iterator<T> {
        public int a;
        public int b = -1;

        @tv1
        public n<K, V, E, S> c;

        @tv1
        public AtomicReferenceArray<E> d;

        @tv1
        public E e;

        @tv1
        public zf9<K, V, E, S>.i0 f;

        @tv1
        public zf9<K, V, E, S>.i0 m;

        public i() {
            this.a = zf9.this.c.length - 1;
            a();
        }

        public final void a() {
            this.f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i < 0) {
                    return;
                }
                n<K, V, E, S>[] nVarArr = zf9.this.c;
                this.a = i - 1;
                n<K, V, E, S> nVar = nVarArr[i];
                this.c = nVar;
                if (nVar.b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.c.e;
                    this.d = atomicReferenceArray;
                    this.b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        public boolean b(E entry) {
            n<K, V, E, S> nVar;
            try {
                Object key = entry.getKey();
                Object objF = zf9.this.f(entry);
                if (objF == null) {
                    return false;
                }
                this.f = new i0(key, objF);
                return true;
            } finally {
                this.c.y();
            }
        }

        public zf9<K, V, E, S>.i0 c() {
            zf9<K, V, E, S>.i0 i0Var = this.f;
            if (i0Var == null) {
                throw new NoSuchElementException();
            }
            this.m = i0Var;
            a();
            return this.m;
        }

        public boolean d() {
            E e = this.e;
            if (e == null) {
                return false;
            }
            while (true) {
                this.e = (E) e.getNext();
                E e2 = this.e;
                if (e2 == null) {
                    return false;
                }
                if (b(e2)) {
                    return true;
                }
                e = this.e;
            }
        }

        public boolean e() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.d;
                this.b = i - 1;
                E e = atomicReferenceArray.get(i);
                this.e = e;
                if (e != null && (b(e) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public abstract T next();

        @Override // java.util.Iterator
        public void remove() {
            a82.e(this.m != null);
            zf9.this.remove(this.m.getKey());
            this.m = null;
        }
    }

    public final class i0 extends y2<K, V> {
        public final K a;
        public V b;

        public i0(K key, V value) {
            this.a = key;
            this.b = value;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.a.equals(entry.getKey()) && this.b.equals(entry.getValue());
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) zf9.this.put(this.a, v);
            this.b = v;
            return v2;
        }
    }

    public interface j<K, V, E extends j<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    public interface k<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> {
        E copy(S segment, E entry, @tv1 E newNext);

        p keyStrength();

        E newEntry(S segment, K key, int hash, @tv1 E next);

        S newSegment(zf9<K, V, E, S> map, int initialCapacity);

        void setValue(S segment, E entry, V value);

        p valueStrength();
    }

    public final class l extends zf9<K, V, E, S>.i<K> {
        public l() {
            super();
        }

        @Override // zf9.i, java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    public final class m extends AbstractSet<K> {
        public m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            zf9.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return zf9.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return zf9.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            return zf9.this.remove(o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return zf9.this.size();
        }
    }

    public static abstract class n<K, V, E extends j<K, V, E>, S extends n<K, V, E, S>> extends ReentrantLock {

        @zoh
        public final zf9<K, V, E, S> a;
        public volatile int b;
        public int c;
        public int d;

        @tv1
        public volatile AtomicReferenceArray<E> e;
        public final AtomicInteger f = new AtomicInteger();

        public n(zf9<K, V, E, S> map, int initialCapacity) {
            this.a = map;
            s(w(initialCapacity));
        }

        public static <K, V, E extends j<K, V, E>> boolean t(E entry) {
            return entry.getValue() == null;
        }

        @tv1
        public V A(K k, int i, V v, boolean z) {
            lock();
            try {
                z();
                int i2 = this.b + 1;
                if (i2 > this.d) {
                    j();
                    i2 = this.b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 == null) {
                            this.c++;
                            P(next, v);
                            this.b = this.b;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.c++;
                        P(next, v);
                        return v2;
                    }
                }
                this.c++;
                j jVarNewEntry = this.a.f.newEntry(N(), k, i, e);
                P(jVarNewEntry, v);
                atomicReferenceArray.set(length, (E) jVarNewEntry);
                this.b = i2;
                return null;
            } finally {
                unlock();
            }
        }

        @vn1
        public boolean B(E e, int i) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = i & (atomicReferenceArray.length() - 1);
                E e2 = atomicReferenceArray.get(length);
                for (j next = e2; next != null; next = next.getNext()) {
                    if (next == e) {
                        this.c++;
                        j jVarG = G(e2, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) jVarG);
                        this.b = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @vn1
        public boolean C(K k, int i, g0<K, V, E> g0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        if (((f0) next).getValueReference() != g0Var) {
                            return false;
                        }
                        this.c++;
                        j jVarG = G(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) jVarG);
                        this.b = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @vn1
        @tv1
        public V D(Object obj, int i) {
            lock();
            try {
                z();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(obj, key)) {
                        V v = (V) next.getValue();
                        if (v == null && !t(next)) {
                            return null;
                        }
                        this.c++;
                        j jVarG = G(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) jVarG);
                        this.b = i2;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean E(Object obj, int i, Object obj2) {
            lock();
            try {
                z();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                j next = e;
                while (true) {
                    boolean z = false;
                    if (next == null) {
                        return false;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(obj, key)) {
                        if (this.a.p().equivalent(obj2, next.getValue())) {
                            z = true;
                        } else if (!t(next)) {
                            return false;
                        }
                        this.c++;
                        j jVarG = G(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) jVarG);
                        this.b = i2;
                        return z;
                    }
                    next = next.getNext();
                }
            } finally {
                unlock();
            }
        }

        @h07("this")
        public boolean F(E e) {
            int hash = e.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            int length = hash & (atomicReferenceArray.length() - 1);
            E e2 = atomicReferenceArray.get(length);
            for (j next = e2; next != null; next = next.getNext()) {
                if (next == e) {
                    this.c++;
                    j jVarG = G(e2, next);
                    int i = this.b - 1;
                    atomicReferenceArray.set(length, (E) jVarG);
                    this.b = i;
                    return true;
                }
            }
            return false;
        }

        @tv1
        @h07("this")
        public E G(E e, E e2) {
            int i = this.b;
            E e3 = (E) e2.getNext();
            while (e != e2) {
                j jVarF = f(e, e3);
                if (jVarF != null) {
                    e3 = (E) jVarF;
                } else {
                    i--;
                }
                e = (E) e.getNext();
            }
            this.b = i;
            return e3;
        }

        @tv1
        public E H(j<K, V, ?> jVar, j<K, V, ?> jVar2) {
            return (E) G(castForTesting(jVar), castForTesting(jVar2));
        }

        @vn1
        public boolean I(j<K, V, ?> entry) {
            return F(castForTesting(entry));
        }

        @tv1
        public V J(K k, int i, V v) {
            lock();
            try {
                z();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 != null) {
                            this.c++;
                            P(next, v);
                            return v2;
                        }
                        if (t(next)) {
                            this.c++;
                            j jVarG = G(e, next);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) jVarG);
                            this.b = i2;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean K(K k, int i, V v, V v2) {
            lock();
            try {
                z();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.a.p().equivalent(v, value)) {
                                return false;
                            }
                            this.c++;
                            P(next, v2);
                            return true;
                        }
                        if (t(next)) {
                            this.c++;
                            j jVarG = G(e, next);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) jVarG);
                            this.b = i2;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void L() {
            M();
        }

        public void M() {
            if (tryLock()) {
                try {
                    v();
                    this.f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S N();

        public void O(int i, j<K, V, ?> jVar) {
            this.e.set(i, (E) castForTesting(jVar));
        }

        public void P(E entry, V value) {
            this.a.f.setValue(N(), entry, value);
        }

        public void Q(j<K, V, ?> entry, V value) {
            this.a.f.setValue(N(), castForTesting(entry), value);
        }

        public void R() {
            if (tryLock()) {
                try {
                    v();
                } finally {
                    unlock();
                }
            }
        }

        public void a() {
            if (this.b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.e;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    u();
                    this.f.set(0);
                    this.c++;
                    this.b = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        @vn1
        public boolean c(K k, int i, g0<K, V, ? extends j<K, V, ?>> g0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (j next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        if (((f0) next).getValueReference() != g0Var) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) G(e, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public abstract E castForTesting(j<K, V, ?> entry);

        public boolean d(Object key, int hash) {
            try {
                boolean z = false;
                if (this.b == 0) {
                    return false;
                }
                j jVarO = o(key, hash);
                if (jVarO != null && jVarO.getValue() != null) {
                    z = true;
                }
                return z;
            } finally {
                y();
            }
        }

        @nkh
        public boolean e(Object value) {
            try {
                if (this.b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.e;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (E next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V vP = p(next);
                            if (vP != null && this.a.p().equivalent(value, vP)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                y();
            }
        }

        @tv1
        public E f(E e, E e2) {
            return (E) this.a.f.copy(N(), e, e2);
        }

        public E g(j<K, V, ?> jVar, @tv1 j<K, V, ?> jVar2) {
            return (E) this.a.f.copy(N(), castForTesting(jVar), castForTesting(jVar2));
        }

        public g0<K, V, E> getWeakValueReferenceForTesting(j<K, V, ?> entry) {
            throw new AssertionError();
        }

        @h07("this")
        public void h(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.k((j) referencePoll);
                i++;
            } while (i != 16);
        }

        @h07("this")
        public void i(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.l((g0) referencePoll);
                i++;
            } while (i != 16);
        }

        @h07("this")
        public void j() {
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            AtomicReferenceArray<E> atomicReferenceArrayW = w(length << 1);
            this.d = (atomicReferenceArrayW.length() * 3) / 4;
            int length2 = atomicReferenceArrayW.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E next = atomicReferenceArray.get(i2);
                if (next != null) {
                    j next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayW.set(hash, next);
                    } else {
                        j jVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                jVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayW.set(hash, jVar);
                        while (next != jVar) {
                            int hash3 = next.getHash() & length2;
                            j jVarF = f(next, (j) atomicReferenceArrayW.get(hash3));
                            if (jVarF != null) {
                                atomicReferenceArrayW.set(hash3, jVarF);
                            } else {
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.e = atomicReferenceArrayW;
            this.b = i;
        }

        @tv1
        public V k(Object obj, int i) {
            try {
                j jVarO = o(obj, i);
                if (jVarO == null) {
                    return null;
                }
                V v = (V) jVarO.getValue();
                if (v == null) {
                    R();
                }
                return v;
            } finally {
                y();
            }
        }

        @tv1
        public E l(Object obj, int i) {
            if (this.b == 0) {
                return null;
            }
            for (E e = (E) m(i); e != null; e = (E) e.getNext()) {
                if (e.getHash() == i) {
                    Object key = e.getKey();
                    if (key == null) {
                        R();
                    } else if (this.a.e.equivalent(obj, key)) {
                        return e;
                    }
                }
            }
            return null;
        }

        @tv1
        public E m(int hash) {
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            return atomicReferenceArray.get(hash & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> n() {
            throw new AssertionError();
        }

        public g0<K, V, E> newWeakValueReferenceForTesting(j<K, V, ?> entry, V value) {
            throw new AssertionError();
        }

        @tv1
        public E o(Object obj, int i) {
            return (E) l(obj, i);
        }

        @tv1
        public V p(E e) {
            if (e.getKey() == null) {
                R();
                return null;
            }
            V v = (V) e.getValue();
            if (v != null) {
                return v;
            }
            R();
            return null;
        }

        @tv1
        public V q(j<K, V, ?> entry) {
            return p(castForTesting(entry));
        }

        public ReferenceQueue<V> r() {
            throw new AssertionError();
        }

        public void s(AtomicReferenceArray<E> newTable) {
            this.d = (newTable.length() * 3) / 4;
            this.e = newTable;
        }

        public void setWeakValueReferenceForTesting(j<K, V, ?> entry, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            throw new AssertionError();
        }

        public void u() {
        }

        @h07("this")
        public void v() {
        }

        public AtomicReferenceArray<E> w(int size) {
            return new AtomicReferenceArray<>(size);
        }

        public E x(K k, int i, @tv1 j<K, V, ?> jVar) {
            return (E) this.a.f.newEntry(N(), k, i, castForTesting(jVar));
        }

        public void y() {
            if ((this.f.incrementAndGet() & 63) == 0) {
                L();
            }
        }

        @h07("this")
        public void z() {
            M();
        }
    }

    public static final class o<K, V> extends b<K, V> {
        private static final long serialVersionUID = 3;

        public o(p keyStrength, p valueStrength, mw4<Object> keyEquivalence, mw4<Object> valueEquivalence, int concurrencyLevel, ConcurrentMap<K, V> delegate) {
            super(keyStrength, valueStrength, keyEquivalence, valueEquivalence, concurrencyLevel, delegate);
        }

        @i48
        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.f = m(in).makeMap();
            l(in);
        }

        private Object readResolve() {
            return this.f;
        }

        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            n(out);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class p {
        public static final p a = new a("STRONG", 0);
        public static final p b = new b("WEAK", 1);
        public static final /* synthetic */ p[] c = $values();

        public final enum a extends p {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zf9.p
            public mw4<Object> a() {
                return mw4.equals();
            }
        }

        public final enum b extends p {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zf9.p
            public mw4<Object> a() {
                return mw4.identity();
            }
        }

        private static /* synthetic */ p[] $values() {
            return new p[]{a, b};
        }

        private p(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static p valueOf(String name) {
            return (p) Enum.valueOf(p.class, name);
        }

        public static p[] values() {
            return (p[]) c.clone();
        }

        public abstract mw4<Object> a();

        public /* synthetic */ p(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static class q<K> extends c<K, yf9.a, q<K>> implements w<K, yf9.a, q<K>> {

        public static final class a<K> implements k<K, yf9.a, q<K>, r<K>> {
            public static final a<?> a = new a<>();

            public static <K> a<K> a() {
                return (a<K>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.a;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.a;
            }

            @Override // zf9.k
            public q<K> copy(r<K> segment, q<K> entry, @tv1 q<K> newNext) {
                return newEntry((r) segment, (Object) entry.a, entry.b, (q) newNext);
            }

            @Override // zf9.k
            public q<K> newEntry(r<K> segment, K key, int hash, @tv1 q<K> next) {
                return next == null ? new q<>(key, hash, null) : new b(key, hash, next);
            }

            @Override // zf9.k
            public r<K> newSegment(zf9<K, yf9.a, q<K>, r<K>> map, int initialCapacity) {
                return new r<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(r<K> segment, q<K> entry, yf9.a value) {
            }
        }

        public static final class b<K> extends q<K> {
            public final q<K> c;

            public b(K key, int hash, q<K> next) {
                super(key, hash, null);
                this.c = next;
            }

            @Override // zf9.q, zf9.j
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            @Override // zf9.c, zf9.j
            public q<K> getNext() {
                return this.c;
            }
        }

        public /* synthetic */ q(Object obj, int i, a aVar) {
            this(obj, i);
        }

        private q(K key, int hash) {
            super(key, hash);
        }

        @Override // zf9.j
        public final yf9.a getValue() {
            return yf9.a.VALUE;
        }
    }

    public static final class r<K> extends n<K, yf9.a, q<K>, r<K>> {
        public r(zf9<K, yf9.a, q<K>, r<K>> map, int initialCapacity) {
            super(map, initialCapacity);
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public r<K> N() {
            return this;
        }

        @Override // zf9.n
        public q<K> castForTesting(j<K, yf9.a, ?> entry) {
            return (q) entry;
        }
    }

    public static class s<K, V> extends c<K, V, s<K, V>> implements w<K, V, s<K, V>> {

        @tv1
        public volatile V c;

        public static final class a<K, V> implements k<K, V, s<K, V>, t<K, V>> {
            public static final a<?, ?> a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.a;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.a;
            }

            @Override // zf9.k
            public s<K, V> copy(t<K, V> segment, s<K, V> entry, @tv1 s<K, V> newNext) {
                s<K, V> sVarNewEntry = newEntry((t) segment, (Object) entry.a, entry.b, (s) newNext);
                sVarNewEntry.c = entry.c;
                return sVarNewEntry;
            }

            @Override // zf9.k
            public s<K, V> newEntry(t<K, V> segment, K key, int hash, @tv1 s<K, V> next) {
                return next == null ? new s<>(key, hash, null) : new b(key, hash, next);
            }

            @Override // zf9.k
            public t<K, V> newSegment(zf9<K, V, s<K, V>, t<K, V>> map, int initialCapacity) {
                return new t<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(t<K, V> segment, s<K, V> entry, V value) {
                entry.c = value;
            }
        }

        public static final class b<K, V> extends s<K, V> {
            public final s<K, V> d;

            public b(K key, int hash, s<K, V> next) {
                super(key, hash, null);
                this.d = next;
            }

            @Override // zf9.c, zf9.j
            public s<K, V> getNext() {
                return this.d;
            }
        }

        public /* synthetic */ s(Object obj, int i, a aVar) {
            this(obj, i);
        }

        @Override // zf9.j
        @tv1
        public final V getValue() {
            return this.c;
        }

        private s(K key, int hash) {
            super(key, hash);
            this.c = null;
        }
    }

    public static final class t<K, V> extends n<K, V, s<K, V>, t<K, V>> {
        public t(zf9<K, V, s<K, V>, t<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public t<K, V> N() {
            return this;
        }

        @Override // zf9.n
        @tv1
        public s<K, V> castForTesting(@tv1 j<K, V, ?> entry) {
            return (s) entry;
        }
    }

    public static class u<K, V> extends c<K, V, u<K, V>> implements f0<K, V, u<K, V>> {
        public volatile g0<K, V, u<K, V>> c;

        public static final class a<K, V> implements k<K, V, u<K, V>, v<K, V>> {
            public static final a<?, ?> a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.a;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.b;
            }

            @Override // zf9.k
            @tv1
            public u<K, V> copy(v<K, V> segment, u<K, V> entry, @tv1 u<K, V> newNext) {
                if (n.t(entry)) {
                    return null;
                }
                u<K, V> uVarNewEntry = newEntry((v) segment, (Object) entry.a, entry.b, (u) newNext);
                uVarNewEntry.c = entry.c.copyFor(segment.m, uVarNewEntry);
                return uVarNewEntry;
            }

            @Override // zf9.k
            public u<K, V> newEntry(v<K, V> segment, K key, int hash, @tv1 u<K, V> next) {
                return next == null ? new u<>(key, hash, null) : new b(key, hash, next);
            }

            @Override // zf9.k
            public v<K, V> newSegment(zf9<K, V, u<K, V>, v<K, V>> map, int initialCapacity) {
                return new v<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(v<K, V> segment, u<K, V> entry, V value) {
                g0 g0Var = entry.c;
                entry.c = new h0(segment.m, value, entry);
                g0Var.clear();
            }
        }

        public static final class b<K, V> extends u<K, V> {
            public final u<K, V> d;

            public b(K key, int hash, u<K, V> next) {
                super(key, hash, null);
                this.d = next;
            }

            @Override // zf9.c, zf9.j
            public u<K, V> getNext() {
                return this.d;
            }
        }

        public /* synthetic */ u(Object obj, int i, a aVar) {
            this(obj, i);
        }

        @Override // zf9.j
        @tv1
        public final V getValue() {
            return this.c.get();
        }

        @Override // zf9.f0
        public final g0<K, V, u<K, V>> getValueReference() {
            return this.c;
        }

        private u(K key, int hash) {
            super(key, hash);
            this.c = zf9.o();
        }
    }

    public static final class v<K, V> extends n<K, V, u<K, V>, v<K, V>> {
        public final ReferenceQueue<V> m;

        public v(zf9<K, V, u<K, V>, v<K, V>> map, int initialCapacity) {
            super(map, initialCapacity);
            this.m = new ReferenceQueue<>();
        }

        @Override // zf9.n
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public v<K, V> N() {
            return this;
        }

        @Override // zf9.n
        public g0<K, V, u<K, V>> getWeakValueReferenceForTesting(j<K, V, ?> e) {
            return castForTesting((j) e).getValueReference();
        }

        @Override // zf9.n
        public g0<K, V, u<K, V>> newWeakValueReferenceForTesting(j<K, V, ?> e, V value) {
            return new h0(this.m, value, castForTesting((j) e));
        }

        @Override // zf9.n
        public ReferenceQueue<V> r() {
            return this.m;
        }

        @Override // zf9.n
        public void setWeakValueReferenceForTesting(j<K, V, ?> e, g0<K, V, ? extends j<K, V, ?>> valueReference) {
            u<K, V> uVarCastForTesting = castForTesting((j) e);
            g0 g0Var = uVarCastForTesting.c;
            uVarCastForTesting.c = valueReference;
            g0Var.clear();
        }

        @Override // zf9.n
        public void u() {
            b(this.m);
        }

        @Override // zf9.n
        public void v() {
            i(this.m);
        }

        @Override // zf9.n
        @tv1
        public u<K, V> castForTesting(@tv1 j<K, V, ?> entry) {
            return (u) entry;
        }
    }

    public interface w<K, V, E extends j<K, V, E>> extends j<K, V, E> {
    }

    public final class x extends zf9<K, V, E, S>.i<V> {
        public x() {
            super();
        }

        @Override // zf9.i, java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    public final class y extends AbstractCollection<V> {
        public y() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            zf9.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return zf9.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return zf9.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new x();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return zf9.this.size();
        }
    }

    public static class z<K> extends d<K, yf9.a, z<K>> implements w<K, yf9.a, z<K>> {

        public static final class a<K> implements k<K, yf9.a, z<K>, a0<K>> {
            public static final a<?> a = new a<>();

            public static <K> a<K> a() {
                return (a<K>) a;
            }

            @Override // zf9.k
            public p keyStrength() {
                return p.b;
            }

            @Override // zf9.k
            public p valueStrength() {
                return p.a;
            }

            @Override // zf9.k
            @tv1
            public z<K> copy(a0<K> segment, z<K> entry, @tv1 z<K> newNext) {
                K key = entry.getKey();
                if (key == null) {
                    return null;
                }
                return newEntry((a0) segment, (Object) key, entry.a, (z) newNext);
            }

            @Override // zf9.k
            public z<K> newEntry(a0<K> segment, K key, int hash, @tv1 z<K> next) {
                return next == null ? new z<>(segment.m, key, hash, null) : new b(segment.m, key, hash, next, null);
            }

            @Override // zf9.k
            public a0<K> newSegment(zf9<K, yf9.a, z<K>, a0<K>> map, int initialCapacity) {
                return new a0<>(map, initialCapacity);
            }

            @Override // zf9.k
            public void setValue(a0<K> segment, z<K> entry, yf9.a value) {
            }
        }

        public static final class b<K> extends z<K> {
            public final z<K> b;

            public /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i, z zVar, a aVar) {
                this(referenceQueue, obj, i, zVar);
            }

            @Override // zf9.z, zf9.j
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            private b(ReferenceQueue<K> queue, K key, int hash, z<K> next) {
                super(queue, key, hash, null);
                this.b = next;
            }

            @Override // zf9.d, zf9.j
            public z<K> getNext() {
                return this.b;
            }
        }

        public /* synthetic */ z(ReferenceQueue referenceQueue, Object obj, int i, a aVar) {
            this(referenceQueue, obj, i);
        }

        private z(ReferenceQueue<K> queue, K key, int hash) {
            super(queue, key, hash);
        }

        @Override // zf9.j
        public final yf9.a getValue() {
            return yf9.a.VALUE;
        }
    }

    private zf9(yf9 builder, k<K, V, E, S> entryHelper) {
        this.d = Math.min(builder.a(), 65536);
        this.e = builder.c();
        this.f = entryHelper;
        int iMin = Math.min(builder.b(), 1073741824);
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.d) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i5 - 1;
        this.c = j(i5);
        int i6 = iMin / i5;
        while (i3 < (i5 * i6 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        while (true) {
            n<K, V, E, S>[] nVarArr = this.c;
            if (i2 >= nVarArr.length) {
                return;
            }
            nVarArr[i2] = c(i3);
            i2++;
        }
    }

    public static <K, V> zf9<K, V, ? extends j<K, V, ?>, ?> b(yf9 builder) {
        p pVarD = builder.d();
        p pVar = p.a;
        if (pVarD == pVar && builder.e() == pVar) {
            return new zf9<>(builder, s.a.a());
        }
        if (builder.d() == pVar && builder.e() == p.b) {
            return new zf9<>(builder, u.a.a());
        }
        p pVarD2 = builder.d();
        p pVar2 = p.b;
        if (pVarD2 == pVar2 && builder.e() == pVar) {
            return new zf9<>(builder, b0.a.a());
        }
        if (builder.d() == pVar2 && builder.e() == pVar2) {
            return new zf9<>(builder, d0.a.a());
        }
        throw new AssertionError();
    }

    public static <K> zf9<K, yf9.a, ? extends j<K, yf9.a, ?>, ?> d(yf9 builder) {
        p pVarD = builder.d();
        p pVar = p.a;
        if (pVarD == pVar && builder.e() == pVar) {
            return new zf9<>(builder, q.a.a());
        }
        p pVarD2 = builder.d();
        p pVar2 = p.b;
        if (pVarD2 == pVar2 && builder.e() == pVar) {
            return new zf9<>(builder, z.a.a());
        }
        if (builder.e() == pVar2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    public static int m(int h2) {
        int i2 = h2 + ((h2 << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    public static <K, V, E extends j<K, V, E>> g0<K, V, E> o() {
        return (g0<K, V, E>) X;
    }

    @i48
    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    @nkh
    public E a(E e2, E e3) {
        return (E) n(e2.getHash()).f(e2, e3);
    }

    public n<K, V, E, S> c(int initialCapacity) {
        return this.f.newSegment(this, initialCapacity);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (n<K, V, E, S> nVar : this.c) {
            nVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tv1 Object key) {
        if (key == null) {
            return false;
        }
        int iG = g(key);
        return n(iG).d(key, iG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tv1 Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        n<K, V, E, S>[] nVarArr = this.c;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = nVarArr.length;
            long j3 = 0;
            for (?? r10 = z2; r10 < length; r10++) {
                n<K, V, E, S> nVar = nVarArr[r10];
                int i3 = nVar.b;
                AtomicReferenceArray<E> atomicReferenceArray = nVar.e;
                for (?? r13 = z2; r13 < atomicReferenceArray.length(); r13++) {
                    for (E next = atomicReferenceArray.get(r13); next != null; next = next.getNext()) {
                        V vP = nVar.p(next);
                        if (vP != null && p().equivalent(obj, vP)) {
                            return true;
                        }
                    }
                }
                j3 += (long) nVar.c;
                z2 = false;
            }
            if (j3 == j2) {
                return false;
            }
            i2++;
            j2 = j3;
            z2 = false;
        }
        return z2;
    }

    @tv1
    public E e(@tv1 Object obj) {
        if (obj == null) {
            return null;
        }
        int iG = g(obj);
        return (E) n(iG).l(obj, iG);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.F;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.F = hVar;
        return hVar;
    }

    @tv1
    public V f(E e2) {
        if (e2.getKey() == null) {
            return null;
        }
        return (V) e2.getValue();
    }

    public int g(Object key) {
        return m(this.e.hash(key));
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tv1
    public V get(@tv1 Object key) {
        if (key == null) {
            return null;
        }
        int iG = g(key);
        return n(iG).k(key, iG);
    }

    @nkh
    public boolean h(j<K, V, ?> entry) {
        return n(entry.getHash()).q(entry) != null;
    }

    @nkh
    public p i() {
        return this.f.keyStrength();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        n<K, V, E, S>[] nVarArr = this.c;
        long j2 = 0;
        for (int i2 = 0; i2 < nVarArr.length; i2++) {
            if (nVarArr[i2].b != 0) {
                return false;
            }
            j2 += (long) nVarArr[i2].c;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < nVarArr.length; i3++) {
            if (nVarArr[i3].b != 0) {
                return false;
            }
            j2 -= (long) nVarArr[i3].c;
        }
        return j2 == 0;
    }

    public final n<K, V, E, S>[] j(int ssize) {
        return new n[ssize];
    }

    public void k(E entry) {
        int hash = entry.getHash();
        n(hash).B(entry, hash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.m;
        if (set != null) {
            return set;
        }
        m mVar = new m();
        this.m = mVar;
        return mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(g0<K, V, E> g0Var) {
        j entry = g0Var.getEntry();
        int hash = entry.getHash();
        n(hash).C(entry.getKey(), hash, g0Var);
    }

    public n<K, V, E, S> n(int hash) {
        return this.c[(hash >>> this.b) & this.a];
    }

    @nkh
    public mw4<Object> p() {
        return this.f.valueStrength().a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V put(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iG = g(key);
        return n(iG).A(key, iG, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m2) {
        for (Map.Entry<? extends K, ? extends V> entry : m2.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    @tv1
    public V putIfAbsent(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iG = g(key);
        return n(iG).A(key, iG, value, true);
    }

    @nkh
    public p q() {
        return this.f.valueStrength();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V remove(@tv1 Object key) {
        if (key == null) {
            return null;
        }
        int iG = g(key);
        return n(iG).D(key, iG);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean replace(K key, @tv1 V oldValue, V newValue) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(newValue);
        if (oldValue == null) {
            return false;
        }
        int iG = g(key);
        return n(iG).K(key, iG, oldValue, newValue);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j2 = 0;
        for (n<K, V, E, S> nVar : this.c) {
            j2 += (long) nVar.b;
        }
        return y08.saturatedCast(j2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.C;
        if (collection != null) {
            return collection;
        }
        y yVar = new y();
        this.C = yVar;
        return yVar;
    }

    public Object writeReplace() {
        return new o(this.f.keyStrength(), this.f.valueStrength(), this.e, this.f.valueStrength().a(), this.d, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean remove(@tv1 Object key, @tv1 Object value) {
        if (key == null || value == null) {
            return false;
        }
        int iG = g(key);
        return n(iG).E(key, iG, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    @tv1
    public V replace(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iG = g(key);
        return n(iG).J(key, iG, value);
    }
}
