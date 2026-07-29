package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@d17(emulated = true)
public class zz8<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final int l1 = 1073741824;
    public static final int m1 = 65536;
    public static final int n1 = 3;
    public static final int o1 = 63;
    public static final int p1 = 16;
    public static final Logger q1 = Logger.getLogger(zz8.class.getName());
    public static final a0<Object, Object> r1 = new a();
    public static final Queue<?> s1 = new b();
    public final t C;
    public final long F;
    public final arh<K, V> H;
    public final long L;
    public final long M;
    public final long N;
    public final Queue<chd<K, V>> Q;
    public final ygd<K, V> X;
    public final jag Y;
    public final f Z;
    public final int a;
    public final int b;
    public final r<K, V>[] c;
    public final int d;
    public final mw4<Object> e;
    public final mw4<Object> f;
    public final n0.b g1;

    @tv1
    public final yk1<? super K, V> h1;

    @tv1
    @zpd
    @jm8
    public Set<K> i1;

    @tv1
    @zpd
    @jm8
    public Collection<V> j1;

    @tv1
    @zpd
    @jm8
    public Set<Map.Entry<K, V>> k1;
    public final t m;

    public class a implements a0<Object, Object> {
        @Override // zz8.a0
        public a0<Object, Object> copyFor(ReferenceQueue<Object> queue, @tv1 Object value, ndd<Object, Object> entry) {
            return this;
        }

        @Override // zz8.a0
        @tv1
        public Object get() {
            return null;
        }

        @Override // zz8.a0
        @tv1
        public ndd<Object, Object> getEntry() {
            return null;
        }

        @Override // zz8.a0
        public int getWeight() {
            return 0;
        }

        @Override // zz8.a0
        public boolean isActive() {
            return false;
        }

        @Override // zz8.a0
        public boolean isLoading() {
            return false;
        }

        @Override // zz8.a0
        public void notifyNewValue(Object newValue) {
        }

        @Override // zz8.a0
        @tv1
        public Object waitForValue() {
            return null;
        }
    }

    public interface a0<K, V> {
        a0<K, V> copyFor(ReferenceQueue<V> queue, @tv1 V value, ndd<K, V> entry);

        @tv1
        V get();

        @tv1
        ndd<K, V> getEntry();

        int getWeight();

        boolean isActive();

        boolean isLoading();

        void notifyNewValue(@tv1 V newValue);

        V waitForValue() throws ExecutionException;
    }

    public class b extends AbstractQueue<Object> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ml7.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object o) {
            return true;
        }

        @Override // java.util.Queue
        @tv1
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        @tv1
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    public final class b0 extends AbstractCollection<V> {
        public b0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            zz8.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return zz8.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return zz8.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return zz8.this.size();
        }
    }

    public abstract class c<T> extends AbstractSet<T> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            zz8.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return zz8.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return zz8.this.size();
        }
    }

    public static final class c0<K, V> extends e0<K, V> {
        public volatile long d;

        @zoh
        public ndd<K, V> e;

        @zoh
        public ndd<K, V> f;

        public c0(ReferenceQueue<K> queue, K key, int hash, @tv1 ndd<K, V> next) {
            super(queue, key, hash, next);
            this.d = Long.MAX_VALUE;
            this.e = zz8.z();
            this.f = zz8.z();
        }

        @Override // zz8.e0, defpackage.ndd
        public long getAccessTime() {
            return this.d;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setAccessTime(long time) {
            this.d = time;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setNextInAccessQueue(ndd<K, V> next) {
            this.e = next;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            this.f = previous;
        }
    }

    public static abstract class d<K, V> implements ndd<K, V> {
        @Override // defpackage.ndd
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public a0<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setAccessTime(long time) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setNextInAccessQueue(ndd<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setNextInWriteQueue(ndd<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setValueReference(a0<K, V> valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setWriteTime(long time) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class d0<K, V> extends e0<K, V> {

        @zoh
        public ndd<K, V> C;

        @zoh
        public ndd<K, V> F;
        public volatile long d;

        @zoh
        public ndd<K, V> e;

        @zoh
        public ndd<K, V> f;
        public volatile long m;

        public d0(ReferenceQueue<K> queue, K key, int hash, @tv1 ndd<K, V> next) {
            super(queue, key, hash, next);
            this.d = Long.MAX_VALUE;
            this.e = zz8.z();
            this.f = zz8.z();
            this.m = Long.MAX_VALUE;
            this.C = zz8.z();
            this.F = zz8.z();
        }

        @Override // zz8.e0, defpackage.ndd
        public long getAccessTime() {
            return this.d;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getNextInWriteQueue() {
            return this.C;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getPreviousInWriteQueue() {
            return this.F;
        }

        @Override // zz8.e0, defpackage.ndd
        public long getWriteTime() {
            return this.m;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setAccessTime(long time) {
            this.d = time;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setNextInAccessQueue(ndd<K, V> next) {
            this.e = next;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setNextInWriteQueue(ndd<K, V> next) {
            this.C = next;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            this.f = previous;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            this.F = previous;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setWriteTime(long time) {
            this.m = time;
        }
    }

    public static final class e<K, V> extends AbstractQueue<ndd<K, V>> {
        public final ndd<K, V> a = new a();

        public class a extends d<K, V> {

            @zoh
            public ndd<K, V> a = this;

            @zoh
            public ndd<K, V> b = this;

            public a() {
            }

            @Override // zz8.d, defpackage.ndd
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // zz8.d, defpackage.ndd
            public ndd<K, V> getNextInAccessQueue() {
                return this.a;
            }

            @Override // zz8.d, defpackage.ndd
            public ndd<K, V> getPreviousInAccessQueue() {
                return this.b;
            }

            @Override // zz8.d, defpackage.ndd
            public void setAccessTime(long time) {
            }

            @Override // zz8.d, defpackage.ndd
            public void setNextInAccessQueue(ndd<K, V> next) {
                this.a = next;
            }

            @Override // zz8.d, defpackage.ndd
            public void setPreviousInAccessQueue(ndd<K, V> previous) {
                this.b = previous;
            }
        }

        public class b extends o4<ndd<K, V>> {
            public b(ndd firstOrNull) {
                super(firstOrNull);
            }

            @Override // defpackage.o4
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ndd<K, V> a(ndd<K, V> previous) {
                ndd<K, V> nextInAccessQueue = previous.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ndd<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            while (true) {
                ndd<K, V> nddVar = this.a;
                if (nextInAccessQueue == nddVar) {
                    nddVar.setNextInAccessQueue(nddVar);
                    ndd<K, V> nddVar2 = this.a;
                    nddVar2.setPreviousInAccessQueue(nddVar2);
                    return;
                } else {
                    ndd<K, V> nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    zz8.A(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return ((ndd) o).getNextInAccessQueue() != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.getNextInAccessQueue() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<ndd<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        @vn1
        public boolean remove(Object o) {
            ndd nddVar = (ndd) o;
            ndd<K, V> previousInAccessQueue = nddVar.getPreviousInAccessQueue();
            ndd<K, V> nextInAccessQueue = nddVar.getNextInAccessQueue();
            zz8.a(previousInAccessQueue, nextInAccessQueue);
            zz8.A(nddVar);
            return nextInAccessQueue != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ndd<K, V> nextInAccessQueue = this.a.getNextInAccessQueue(); nextInAccessQueue != this.a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        public boolean offer(ndd<K, V> entry) {
            zz8.a(entry.getPreviousInAccessQueue(), entry.getNextInAccessQueue());
            zz8.a(this.a.getPreviousInAccessQueue(), entry);
            zz8.a(entry, this.a);
            return true;
        }

        @Override // java.util.Queue
        @tv1
        public ndd<K, V> peek() {
            ndd<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            if (nextInAccessQueue == this.a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        @tv1
        public ndd<K, V> poll() {
            ndd<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            if (nextInAccessQueue == this.a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }
    }

    public static class e0<K, V> extends WeakReference<K> implements ndd<K, V> {
        public final int a;

        @tv1
        public final ndd<K, V> b;
        public volatile a0<K, V> c;

        public e0(ReferenceQueue<K> queue, K key, int hash, @tv1 ndd<K, V> next) {
            super(key, queue);
            this.c = zz8.M();
            this.a = hash;
            this.b = next;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public int getHash() {
            return this.a;
        }

        @Override // defpackage.ndd
        public K getKey() {
            return get();
        }

        @Override // defpackage.ndd
        public ndd<K, V> getNext() {
            return this.b;
        }

        public ndd<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public ndd<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public ndd<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public ndd<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public a0<K, V> getValueReference() {
            return this.c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long time) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(ndd<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(ndd<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ndd
        public void setValueReference(a0<K, V> valueReference) {
            this.c = valueReference;
        }

        public void setWriteTime(long time) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class f {
        public static final f C;
        public static final int F = 1;
        public static final int H = 2;
        public static final int L = 4;
        public static final f[] M;
        public static final /* synthetic */ f[] N;
        public static final f a;
        public static final f b;
        public static final f c;
        public static final f d;
        public static final f e;
        public static final f f;
        public static final f m;

        public final enum a extends f {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new w(key, hash, next);
            }
        }

        public final enum b extends f {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                a(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new u(key, hash, next);
            }
        }

        public final enum c extends f {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                c(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new y(key, hash, next);
            }
        }

        public final enum d extends f {
            public d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                a(original, nddVarB);
                c(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new v(key, hash, next);
            }
        }

        public final enum e extends f {
            public e(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new e0(segment.C, key, hash, next);
            }
        }

        /* JADX INFO: renamed from: zz8$f$f, reason: collision with other inner class name */
        public final enum C0828f extends f {
            public C0828f(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                a(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new c0(segment.C, key, hash, next);
            }
        }

        public final enum g extends f {
            public g(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                c(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new g0(segment.C, key, hash, next);
            }
        }

        public final enum h extends f {
            public h(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
                ndd<K, V> nddVarB = super.b(segment, original, newNext, key);
                a(original, nddVarB);
                c(original, nddVarB);
                return nddVarB;
            }

            @Override // zz8.f
            public <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next) {
                return new d0(segment.C, key, hash, next);
            }
        }

        private static /* synthetic */ f[] $values() {
            return new f[]{a, b, c, d, e, f, m, C};
        }

        static {
            a aVar = new a("STRONG", 0);
            a = aVar;
            b bVar = new b("STRONG_ACCESS", 1);
            b = bVar;
            c cVar = new c("STRONG_WRITE", 2);
            c = cVar;
            d dVar = new d("STRONG_ACCESS_WRITE", 3);
            d = dVar;
            e eVar = new e("WEAK", 4);
            e = eVar;
            C0828f c0828f = new C0828f("WEAK_ACCESS", 5);
            f = c0828f;
            g gVar = new g("WEAK_WRITE", 6);
            m = gVar;
            h hVar = new h("WEAK_ACCESS_WRITE", 7);
            C = hVar;
            N = $values();
            M = new f[]{aVar, bVar, cVar, dVar, eVar, c0828f, gVar, hVar};
        }

        private f(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static f d(t tVar, boolean z, boolean z2) {
            return M[((tVar == t.c ? (char) 4 : (char) 0) | (z ? 1 : 0) ? 1 : 0) | (z2 ? 2 : 0)];
        }

        public static f valueOf(String name) {
            return (f) Enum.valueOf(f.class, name);
        }

        public static f[] values() {
            return (f[]) N.clone();
        }

        public <K, V> void a(ndd<K, V> original, ndd<K, V> newEntry) {
            newEntry.setAccessTime(original.getAccessTime());
            zz8.a(original.getPreviousInAccessQueue(), newEntry);
            zz8.a(newEntry, original.getNextInAccessQueue());
            zz8.A(original);
        }

        public <K, V> ndd<K, V> b(r<K, V> segment, ndd<K, V> original, ndd<K, V> newNext, K key) {
            return e(segment, key, original.getHash(), newNext);
        }

        public <K, V> void c(ndd<K, V> original, ndd<K, V> newEntry) {
            newEntry.setWriteTime(original.getWriteTime());
            zz8.b(original.getPreviousInWriteQueue(), newEntry);
            zz8.b(newEntry, original.getNextInWriteQueue());
            zz8.B(original);
        }

        public abstract <K, V> ndd<K, V> e(r<K, V> segment, K key, int hash, @tv1 ndd<K, V> next);

        public /* synthetic */ f(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static class f0<K, V> extends WeakReference<V> implements a0<K, V> {
        public final ndd<K, V> a;

        public f0(ReferenceQueue<V> queue, V referent, ndd<K, V> entry) {
            super(referent, queue);
            this.a = entry;
        }

        @Override // zz8.a0
        public a0<K, V> copyFor(ReferenceQueue<V> queue, V value, ndd<K, V> entry) {
            return new f0(queue, value, entry);
        }

        @Override // zz8.a0
        public ndd<K, V> getEntry() {
            return this.a;
        }

        @Override // zz8.a0
        public int getWeight() {
            return 1;
        }

        @Override // zz8.a0
        public boolean isActive() {
            return true;
        }

        @Override // zz8.a0
        public boolean isLoading() {
            return false;
        }

        @Override // zz8.a0
        public void notifyNewValue(V newValue) {
        }

        @Override // zz8.a0
        public V waitForValue() {
            return get();
        }
    }

    public final class g extends zz8<K, V>.i<Map.Entry<K, V>> {
        public g() {
            super();
        }

        @Override // zz8.i, java.util.Iterator
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    public static final class g0<K, V> extends e0<K, V> {
        public volatile long d;

        @zoh
        public ndd<K, V> e;

        @zoh
        public ndd<K, V> f;

        public g0(ReferenceQueue<K> queue, K key, int hash, @tv1 ndd<K, V> next) {
            super(queue, key, hash, next);
            this.d = Long.MAX_VALUE;
            this.e = zz8.z();
            this.f = zz8.z();
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getNextInWriteQueue() {
            return this.e;
        }

        @Override // zz8.e0, defpackage.ndd
        public ndd<K, V> getPreviousInWriteQueue() {
            return this.f;
        }

        @Override // zz8.e0, defpackage.ndd
        public long getWriteTime() {
            return this.d;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setNextInWriteQueue(ndd<K, V> next) {
            this.e = next;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            this.f = previous;
        }

        @Override // zz8.e0, defpackage.ndd
        public void setWriteTime(long time) {
            this.d = time;
        }
    }

    public final class h extends zz8<K, V>.c<Map.Entry<K, V>> {
        public h() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Map.Entry entry;
            Object key;
            Object obj;
            return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && (obj = zz8.this.get(key)) != null && zz8.this.f.equivalent(entry.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            Map.Entry entry;
            Object key;
            return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && zz8.this.remove(key, entry.getValue());
        }
    }

    public static final class h0<K, V> extends s<K, V> {
        public final int b;

        public h0(ReferenceQueue<V> queue, V referent, ndd<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.b = weight;
        }

        @Override // zz8.s, zz8.a0
        public a0<K, V> copyFor(ReferenceQueue<V> queue, V value, ndd<K, V> entry) {
            return new h0(queue, value, entry, this.b);
        }

        @Override // zz8.s, zz8.a0
        public int getWeight() {
            return this.b;
        }
    }

    public abstract class i<T> implements Iterator<T> {
        public int a;
        public int b = -1;

        @tv1
        public r<K, V> c;

        @tv1
        public AtomicReferenceArray<ndd<K, V>> d;

        @tv1
        public ndd<K, V> e;

        @tv1
        public zz8<K, V>.l0 f;

        @tv1
        public zz8<K, V>.l0 m;

        public i() {
            this.a = zz8.this.c.length - 1;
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
                r<K, V>[] rVarArr = zz8.this.c;
                this.a = i - 1;
                r<K, V> rVar = rVarArr[i];
                this.c = rVar;
                if (rVar.b != 0) {
                    AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.c.f;
                    this.d = atomicReferenceArray;
                    this.b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        public boolean b(ndd<K, V> entry) {
            r<K, V> rVar;
            try {
                long j = zz8.this.Y.read();
                K key = entry.getKey();
                Object objO = zz8.this.o(entry, j);
                if (objO == null) {
                    return false;
                }
                this.f = new l0(key, objO);
                return true;
            } finally {
                this.c.G();
            }
        }

        public zz8<K, V>.l0 c() {
            zz8<K, V>.l0 l0Var = this.f;
            if (l0Var == null) {
                throw new NoSuchElementException();
            }
            this.m = l0Var;
            a();
            return this.m;
        }

        public boolean d() {
            ndd<K, V> nddVar = this.e;
            if (nddVar == null) {
                return false;
            }
            while (true) {
                this.e = nddVar.getNext();
                ndd<K, V> nddVar2 = this.e;
                if (nddVar2 == null) {
                    return false;
                }
                if (b(nddVar2)) {
                    return true;
                }
                nddVar = this.e;
            }
        }

        public boolean e() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.d;
                this.b = i - 1;
                ndd<K, V> nddVar = atomicReferenceArray.get(i);
                this.e = nddVar;
                if (nddVar != null && (b(nddVar) || d())) {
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
            bqc.checkState(this.m != null);
            zz8.this.remove(this.m.getKey());
            this.m = null;
        }
    }

    public static final class i0<K, V> extends x<K, V> {
        public final int b;

        public i0(V referent, int weight) {
            super(referent);
            this.b = weight;
        }

        @Override // zz8.x, zz8.a0
        public int getWeight() {
            return this.b;
        }
    }

    public final class j extends zz8<K, V>.i<K> {
        public j() {
            super();
        }

        @Override // zz8.i, java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    public static final class j0<K, V> extends f0<K, V> {
        public final int b;

        public j0(ReferenceQueue<V> queue, V referent, ndd<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.b = weight;
        }

        @Override // zz8.f0, zz8.a0
        public a0<K, V> copyFor(ReferenceQueue<V> queue, V value, ndd<K, V> entry) {
            return new j0(queue, value, entry, this.b);
        }

        @Override // zz8.f0, zz8.a0
        public int getWeight() {
            return this.b;
        }
    }

    public final class k extends zz8<K, V>.c<K> {
        public k() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return zz8.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            return zz8.this.remove(o) != null;
        }
    }

    public static final class k0<K, V> extends AbstractQueue<ndd<K, V>> {
        public final ndd<K, V> a = new a();

        public class a extends d<K, V> {

            @zoh
            public ndd<K, V> a = this;

            @zoh
            public ndd<K, V> b = this;

            public a() {
            }

            @Override // zz8.d, defpackage.ndd
            public ndd<K, V> getNextInWriteQueue() {
                return this.a;
            }

            @Override // zz8.d, defpackage.ndd
            public ndd<K, V> getPreviousInWriteQueue() {
                return this.b;
            }

            @Override // zz8.d, defpackage.ndd
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // zz8.d, defpackage.ndd
            public void setNextInWriteQueue(ndd<K, V> next) {
                this.a = next;
            }

            @Override // zz8.d, defpackage.ndd
            public void setPreviousInWriteQueue(ndd<K, V> previous) {
                this.b = previous;
            }

            @Override // zz8.d, defpackage.ndd
            public void setWriteTime(long time) {
            }
        }

        public class b extends o4<ndd<K, V>> {
            public b(ndd firstOrNull) {
                super(firstOrNull);
            }

            @Override // defpackage.o4
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ndd<K, V> a(ndd<K, V> previous) {
                ndd<K, V> nextInWriteQueue = previous.getNextInWriteQueue();
                if (nextInWriteQueue == k0.this.a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ndd<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            while (true) {
                ndd<K, V> nddVar = this.a;
                if (nextInWriteQueue == nddVar) {
                    nddVar.setNextInWriteQueue(nddVar);
                    ndd<K, V> nddVar2 = this.a;
                    nddVar2.setPreviousInWriteQueue(nddVar2);
                    return;
                } else {
                    ndd<K, V> nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    zz8.B(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o) {
            return ((ndd) o).getNextInWriteQueue() != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.getNextInWriteQueue() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<ndd<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        @vn1
        public boolean remove(Object o) {
            ndd nddVar = (ndd) o;
            ndd<K, V> previousInWriteQueue = nddVar.getPreviousInWriteQueue();
            ndd<K, V> nextInWriteQueue = nddVar.getNextInWriteQueue();
            zz8.b(previousInWriteQueue, nextInWriteQueue);
            zz8.B(nddVar);
            return nextInWriteQueue != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ndd<K, V> nextInWriteQueue = this.a.getNextInWriteQueue(); nextInWriteQueue != this.a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        public boolean offer(ndd<K, V> entry) {
            zz8.b(entry.getPreviousInWriteQueue(), entry.getNextInWriteQueue());
            zz8.b(this.a.getPreviousInWriteQueue(), entry);
            zz8.b(entry, this.a);
            return true;
        }

        @Override // java.util.Queue
        @tv1
        public ndd<K, V> peek() {
            ndd<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            if (nextInWriteQueue == this.a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        @tv1
        public ndd<K, V> poll() {
            ndd<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            if (nextInWriteQueue == this.a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }
    }

    public static final class l<K, V> extends p<K, V> implements tz8<K, V>, Serializable {
        private static final long serialVersionUID = 1;

        @tv1
        public transient tz8<K, V> Q;

        public l(zz8<K, V> cache) {
            super(cache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.Q = (tz8<K, V>) b().build(this.M);
        }

        private Object readResolve() {
            return this.Q;
        }

        @Override // defpackage.tz8, defpackage.bn6
        public V apply(K key) {
            return this.Q.apply(key);
        }

        @Override // defpackage.tz8
        public V get(K key) throws ExecutionException {
            return this.Q.get(key);
        }

        @Override // defpackage.tz8
        public uk7<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
            return this.Q.getAll(keys);
        }

        @Override // defpackage.tz8
        public V getUnchecked(K key) {
            return this.Q.getUnchecked(key);
        }

        @Override // defpackage.tz8
        public void refresh(K key) {
            this.Q.refresh(key);
        }
    }

    public final class l0 implements Map.Entry<K, V> {
        public final K a;
        public V b;

        public l0(K key, V value) {
            this.a = key;
            this.b = value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.a.equals(entry.getKey()) && this.b.equals(entry.getValue());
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
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) zz8.this.put(this.a, v);
            this.b = v;
            return v2;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public static class m<K, V> implements a0<K, V> {
        public volatile a0<K, V> a;
        public final xne<V> b;
        public final vhf c;

        public m() {
            this(zz8.M());
        }

        private lx8<V> fullyFailedFuture(Throwable t) {
            return np6.immediateFailedFuture(t);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object lambda$loadFuture$0(Object obj) {
            set(obj);
            return obj;
        }

        @Override // zz8.a0
        public a0<K, V> copyFor(ReferenceQueue<V> queue, @tv1 V value, ndd<K, V> entry) {
            return this;
        }

        public long elapsedNanos() {
            return this.c.elapsed(TimeUnit.NANOSECONDS);
        }

        @Override // zz8.a0
        public V get() {
            return this.a.get();
        }

        @Override // zz8.a0
        public ndd<K, V> getEntry() {
            return null;
        }

        public a0<K, V> getOldValue() {
            return this.a;
        }

        @Override // zz8.a0
        public int getWeight() {
            return this.a.getWeight();
        }

        @Override // zz8.a0
        public boolean isActive() {
            return this.a.isActive();
        }

        @Override // zz8.a0
        public boolean isLoading() {
            return true;
        }

        public lx8<V> loadFuture(K key, yk1<? super K, V> loader) {
            try {
                this.c.start();
                V v = this.a.get();
                if (v == null) {
                    V vLoad = loader.load(key);
                    return set(vLoad) ? this.b : np6.immediateFuture(vLoad);
                }
                lx8<V> lx8VarReload = loader.reload(key, v);
                return lx8VarReload == null ? np6.immediateFuture(null) : np6.transform(lx8VarReload, new bn6() { // from class: a09
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return this.a.lambda$loadFuture$0(obj);
                    }
                }, sia.directExecutor());
            } catch (Throwable th) {
                lx8<V> lx8VarFullyFailedFuture = setException(th) ? this.b : fullyFailedFuture(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return lx8VarFullyFailedFuture;
            }
        }

        @Override // zz8.a0
        public void notifyNewValue(@tv1 V newValue) {
            if (newValue != null) {
                set(newValue);
            } else {
                this.a = zz8.M();
            }
        }

        @vn1
        public boolean set(@tv1 V newValue) {
            return this.b.set(newValue);
        }

        @vn1
        public boolean setException(Throwable t) {
            return this.b.setException(t);
        }

        @Override // zz8.a0
        public V waitForValue() throws ExecutionException {
            return (V) o1h.getUninterruptibly(this.b);
        }

        public m(a0<K, V> oldValue) {
            this.b = xne.create();
            this.c = vhf.createUnstarted();
            this.a = oldValue;
        }
    }

    public static class n<K, V> extends o<K, V> implements tz8<K, V> {
        private static final long serialVersionUID = 1;

        public n(ck1<? super K, ? super V> builder, yk1<? super K, V> loader) {
            super(new zz8(builder, (yk1) bqc.checkNotNull(loader)), null);
        }

        private void readObject(ObjectInputStream in) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // defpackage.tz8, defpackage.bn6
        public final V apply(K key) {
            return getUnchecked(key);
        }

        @Override // defpackage.tz8
        public V get(K key) throws ExecutionException {
            return this.a.p(key);
        }

        @Override // defpackage.tz8
        public uk7<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
            return this.a.l(keys);
        }

        @Override // defpackage.tz8
        @vn1
        public V getUnchecked(K key) {
            try {
                return get(key);
            } catch (ExecutionException e) {
                throw new h0h(e.getCause());
            }
        }

        @Override // defpackage.tz8
        public void refresh(K key) {
            this.a.I(key);
        }

        @Override // zz8.o
        public Object writeReplace() {
            return new l(this.a);
        }
    }

    public static class o<K, V> implements ak1<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        public final zz8<K, V> a;

        public class a extends yk1<Object, V> {
            public final /* synthetic */ Callable a;
            public final /* synthetic */ o b;

            public a(final o this$0, final Callable val$valueLoader) {
                this.a = val$valueLoader;
                this.b = this$0;
            }

            @Override // defpackage.yk1
            public V load(Object obj) throws Exception {
                return (V) this.a.call();
            }
        }

        public /* synthetic */ o(zz8 zz8Var, a aVar) {
            this(zz8Var);
        }

        private void readObject(ObjectInputStream in) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // defpackage.ak1
        public ConcurrentMap<K, V> asMap() {
            return this.a;
        }

        @Override // defpackage.ak1
        public void cleanUp() {
            this.a.cleanUp();
        }

        @Override // defpackage.ak1
        public V get(K key, final Callable<? extends V> valueLoader) throws ExecutionException {
            bqc.checkNotNull(valueLoader);
            return this.a.k(key, new a(this, valueLoader));
        }

        @Override // defpackage.ak1
        public uk7<K, V> getAllPresent(Iterable<?> keys) {
            return this.a.m(keys);
        }

        @Override // defpackage.ak1
        @tv1
        public V getIfPresent(Object key) {
            return this.a.getIfPresent(key);
        }

        @Override // defpackage.ak1
        public void invalidate(Object key) {
            bqc.checkNotNull(key);
            this.a.remove(key);
        }

        @Override // defpackage.ak1
        public void invalidateAll(Iterable<?> keys) {
            this.a.r(keys);
        }

        @Override // defpackage.ak1
        public void put(K key, V value) {
            this.a.put(key, value);
        }

        @Override // defpackage.ak1
        public void putAll(Map<? extends K, ? extends V> m) {
            this.a.putAll(m);
        }

        @Override // defpackage.ak1
        public long size() {
            return this.a.v();
        }

        @Override // defpackage.ak1
        public cl1 stats() {
            n0.a aVar = new n0.a();
            aVar.incrementBy(this.a.g1);
            for (r<K, V> rVar : this.a.c) {
                aVar.incrementBy(rVar.Q);
            }
            return aVar.snapshot();
        }

        public Object writeReplace() {
            return new p(this.a);
        }

        public o(ck1<? super K, ? super V> builder) {
            this(new zz8(builder, null));
        }

        @Override // defpackage.ak1
        public void invalidateAll() {
            this.a.clear();
        }

        private o(zz8<K, V> localCache) {
            this.a = localCache;
        }
    }

    public static class p<K, V> extends gf6<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        public final arh<K, V> C;
        public final int F;
        public final ygd<? super K, ? super V> H;

        @tv1
        public final jag L;
        public final yk1<? super K, V> M;

        @tv1
        public transient ak1<K, V> N;
        public final t a;
        public final t b;
        public final mw4<Object> c;
        public final mw4<Object> d;
        public final long e;
        public final long f;
        public final long m;

        public p(zz8<K, V> cache) {
            this(cache.m, cache.C, cache.e, cache.f, cache.M, cache.L, cache.F, cache.H, cache.d, cache.X, cache.Y, cache.h1);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.N = (ak1<K, V>) b().build();
        }

        private Object readResolve() {
            return this.N;
        }

        @Override // defpackage.gf6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public ak1<K, V> m() {
            return this.N;
        }

        public ck1<K, V> b() {
            ck1<K, V> ck1Var = (ck1<K, V>) ck1.newBuilder().r(this.a).s(this.b).p(this.c).t(this.d).concurrencyLevel(this.F).removalListener(this.H);
            ck1Var.a = false;
            long j = this.e;
            if (j > 0) {
                ck1Var.expireAfterWrite(j, TimeUnit.NANOSECONDS);
            }
            long j2 = this.f;
            if (j2 > 0) {
                ck1Var.expireAfterAccess(j2, TimeUnit.NANOSECONDS);
            }
            arh arhVar = this.C;
            if (arhVar != ck1.f.INSTANCE) {
                ck1Var.weigher(arhVar);
                long j3 = this.m;
                if (j3 != -1) {
                    ck1Var.maximumWeight(j3);
                }
            } else {
                long j4 = this.m;
                if (j4 != -1) {
                    ck1Var.maximumSize(j4);
                }
            }
            jag jagVar = this.L;
            if (jagVar != null) {
                ck1Var.ticker(jagVar);
            }
            return ck1Var;
        }

        private p(t keyStrength, t valueStrength, mw4<Object> keyEquivalence, mw4<Object> valueEquivalence, long expireAfterWriteNanos, long expireAfterAccessNanos, long maxWeight, arh<K, V> weigher, int concurrencyLevel, ygd<? super K, ? super V> removalListener, jag ticker, yk1<? super K, V> loader) {
            this.a = keyStrength;
            this.b = valueStrength;
            this.c = keyEquivalence;
            this.d = valueEquivalence;
            this.e = expireAfterWriteNanos;
            this.f = expireAfterAccessNanos;
            this.m = maxWeight;
            this.C = weigher;
            this.F = concurrencyLevel;
            this.H = removalListener;
            this.L = (ticker == jag.systemTicker() || ticker == ck1.x) ? null : ticker;
            this.M = loader;
        }
    }

    public enum q implements ndd<Object, Object> {
        INSTANCE;

        @Override // defpackage.ndd
        public long getAccessTime() {
            return 0L;
        }

        @Override // defpackage.ndd
        public int getHash() {
            return 0;
        }

        @Override // defpackage.ndd
        @tv1
        public Object getKey() {
            return null;
        }

        @Override // defpackage.ndd
        @tv1
        public ndd<Object, Object> getNext() {
            return null;
        }

        @Override // defpackage.ndd
        public ndd<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // defpackage.ndd
        public ndd<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // defpackage.ndd
        public ndd<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // defpackage.ndd
        public ndd<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // defpackage.ndd
        @tv1
        public a0<Object, Object> getValueReference() {
            return null;
        }

        @Override // defpackage.ndd
        public long getWriteTime() {
            return 0L;
        }

        @Override // defpackage.ndd
        public void setAccessTime(long time) {
        }

        @Override // defpackage.ndd
        public void setNextInAccessQueue(ndd<Object, Object> next) {
        }

        @Override // defpackage.ndd
        public void setNextInWriteQueue(ndd<Object, Object> next) {
        }

        @Override // defpackage.ndd
        public void setPreviousInAccessQueue(ndd<Object, Object> previous) {
        }

        @Override // defpackage.ndd
        public void setPreviousInWriteQueue(ndd<Object, Object> previous) {
        }

        @Override // defpackage.ndd
        public void setValueReference(a0<Object, Object> valueReference) {
        }

        @Override // defpackage.ndd
        public void setWriteTime(long time) {
        }
    }

    public static class r<K, V> extends ReentrantLock {

        @tv1
        public final ReferenceQueue<K> C;

        @tv1
        public final ReferenceQueue<V> F;
        public final Queue<ndd<K, V>> H;
        public final AtomicInteger L = new AtomicInteger();

        @h07("this")
        public final Queue<ndd<K, V>> M;

        @h07("this")
        public final Queue<ndd<K, V>> N;
        public final n0.b Q;

        @zoh
        public final zz8<K, V> a;
        public volatile int b;

        @h07("this")
        public long c;
        public int d;
        public int e;

        @tv1
        public volatile AtomicReferenceArray<ndd<K, V>> f;
        public final long m;

        public r(zz8<K, V> map, int initialCapacity, long maxSegmentWeight, n0.b statsCounter) {
            this.a = map;
            this.m = maxSegmentWeight;
            this.Q = (n0.b) bqc.checkNotNull(statsCounter);
            z(F(initialCapacity));
            this.C = map.P() ? new ReferenceQueue<>() : null;
            this.F = map.Q() ? new ReferenceQueue<>() : null;
            this.H = map.O() ? new ConcurrentLinkedQueue<>() : zz8.f();
            this.M = map.S() ? new k0<>() : zz8.f();
            this.N = map.O() ? new e<>() : zz8.f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ void lambda$loadAsync$0(Object obj, int i, m mVar, lx8 lx8Var) {
            try {
                t(obj, i, mVar, lx8Var);
            } catch (Throwable th) {
                zz8.q1.log(Level.WARNING, "Exception thrown during refresh", th);
                mVar.setException(th);
            }
        }

        @tv1
        public m<K, V> A(K k, int i, boolean z) {
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ndd<K, V> nddVar = (ndd) atomicReferenceArray.get(length);
                for (ndd next = nddVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.equivalent(k, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        if (!valueReference.isLoading() && (!z || j - next.getWriteTime() >= this.a.N)) {
                            this.d++;
                            m<K, V> mVar = new m<>(valueReference);
                            next.setValueReference(mVar);
                            return mVar;
                        }
                        return null;
                    }
                }
                this.d++;
                m<K, V> mVar2 = new m<>();
                ndd<K, V> nddVarE = E(k, i, nddVar);
                nddVarE.setValueReference(mVar2);
                atomicReferenceArray.set(length, nddVarE);
                return mVar2;
            } finally {
                unlock();
                H();
            }
        }

        public lx8<V> B(final K key, final int hash, final m<K, V> loadingValueReference, yk1<? super K, V> loader) {
            final lx8<V> lx8VarLoadFuture = loadingValueReference.loadFuture(key, loader);
            lx8VarLoadFuture.addListener(new Runnable() { // from class: b09
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$loadAsync$0(key, hash, loadingValueReference, lx8VarLoadFuture);
                }
            }, sia.directExecutor());
            return lx8VarLoadFuture;
        }

        public V C(K key, int hash, m<K, V> loadingValueReference, yk1<? super K, V> loader) throws ExecutionException {
            return t(key, hash, loadingValueReference, loadingValueReference.loadFuture(key, loader));
        }

        public V D(K key, int hash, yk1<? super K, V> loader) throws ExecutionException {
            m<K, V> mVar;
            boolean z;
            a0<K, V> a0Var;
            V vC;
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                int i = this.b - 1;
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = hash & (atomicReferenceArray.length() - 1);
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                ndd<K, V> nddVarE = nddVar;
                while (true) {
                    mVar = null;
                    if (nddVarE == null) {
                        z = true;
                        a0Var = null;
                        break;
                    }
                    K key2 = nddVarE.getKey();
                    if (nddVarE.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        a0<K, V> valueReference = nddVarE.getValueReference();
                        if (valueReference.isLoading()) {
                            z = false;
                        } else {
                            V v = valueReference.get();
                            if (v == null) {
                                n(key2, hash, v, valueReference.getWeight(), xgd.c);
                            } else {
                                if (!this.a.s(nddVarE, j)) {
                                    M(nddVarE, j);
                                    this.Q.recordHits(1);
                                    unlock();
                                    H();
                                    return v;
                                }
                                n(key2, hash, v, valueReference.getWeight(), xgd.d);
                            }
                            this.M.remove(nddVarE);
                            this.N.remove(nddVarE);
                            this.b = i;
                            z = true;
                        }
                        a0Var = valueReference;
                        break;
                    }
                    nddVarE = nddVarE.getNext();
                }
                if (z) {
                    mVar = new m<>();
                    if (nddVarE == null) {
                        nddVarE = E(key, hash, nddVar);
                        nddVarE.setValueReference(mVar);
                        atomicReferenceArray.set(length, nddVarE);
                    } else {
                        nddVarE.setValueReference(mVar);
                    }
                }
                unlock();
                H();
                if (!z) {
                    return g0(nddVarE, key, a0Var);
                }
                try {
                    synchronized (nddVarE) {
                        vC = C(key, hash, mVar, loader);
                    }
                    this.Q.recordMisses(1);
                    return vC;
                } catch (Throwable th) {
                    this.Q.recordMisses(1);
                    throw th;
                }
            } catch (Throwable th2) {
                unlock();
                H();
                throw th2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @h07("this")
        public ndd<K, V> E(K key, int hash, @tv1 ndd<K, V> next) {
            return this.a.Z.e(this, bqc.checkNotNull(key), hash, next);
        }

        public AtomicReferenceArray<ndd<K, V>> F(int size) {
            return new AtomicReferenceArray<>(size);
        }

        public void G() {
            if ((this.L.incrementAndGet() & 63) == 0) {
                b();
            }
        }

        public void H() {
            a0();
        }

        @h07("this")
        public void I(long now) {
            Z(now);
        }

        @vn1
        @tv1
        public V J(K key, int hash, V value, boolean onlyIfAbsent) {
            int i;
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                if (this.b + 1 > this.e) {
                    p();
                }
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = hash & (atomicReferenceArray.length() - 1);
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (v != null) {
                            if (onlyIfAbsent) {
                                M(next, j);
                            } else {
                                this.d++;
                                n(key, hash, v, valueReference.getWeight(), xgd.b);
                                c0(next, key, value, j);
                                o(next);
                            }
                            return v;
                        }
                        this.d++;
                        if (valueReference.isActive()) {
                            n(key, hash, v, valueReference.getWeight(), xgd.c);
                            c0(next, key, value, j);
                            i = this.b;
                        } else {
                            c0(next, key, value, j);
                            i = this.b + 1;
                        }
                        this.b = i;
                        o(next);
                        return null;
                    }
                }
                this.d++;
                ndd<K, V> nddVarE = E(key, hash, nddVar);
                c0(nddVarE, key, value, j);
                atomicReferenceArray.set(length, nddVarE);
                this.b++;
                o(nddVarE);
                return null;
            } finally {
                unlock();
                H();
            }
        }

        @vn1
        public boolean K(ndd<K, V> entry, int hash) {
            lock();
            try {
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    if (next == entry) {
                        this.d++;
                        ndd<K, V> nddVarW = W(nddVar, next, next.getKey(), hash, next.getValueReference().get(), next.getValueReference(), xgd.c);
                        int i = this.b - 1;
                        atomicReferenceArray.set(length, nddVarW);
                        this.b = i;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                H();
            }
        }

        @vn1
        public boolean L(K key, int hash, a0<K, V> valueReference) {
            lock();
            try {
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        if (next.getValueReference() != valueReference) {
                            return false;
                        }
                        this.d++;
                        ndd<K, V> nddVarW = W(nddVar, next, key2, hash, valueReference.get(), valueReference, xgd.c);
                        int i = this.b - 1;
                        atomicReferenceArray.set(length, nddVarW);
                        this.b = i;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    H();
                }
            }
        }

        @h07("this")
        public void M(ndd<K, V> entry, long now) {
            if (this.a.F()) {
                entry.setAccessTime(now);
            }
            this.N.add(entry);
        }

        public void N(ndd<K, V> entry, long now) {
            if (this.a.F()) {
                entry.setAccessTime(now);
            }
            this.H.add(entry);
        }

        @h07("this")
        public void O(ndd<K, V> entry, int weight, long now) {
            k();
            this.c += (long) weight;
            if (this.a.F()) {
                entry.setAccessTime(now);
            }
            if (this.a.H()) {
                entry.setWriteTime(now);
            }
            this.N.add(entry);
            this.M.add(entry);
        }

        @vn1
        @tv1
        public V P(K k, int i, yk1<? super K, V> yk1Var, boolean z) {
            m<K, V> mVarA = A(k, i, z);
            if (mVarA == null) {
                return null;
            }
            lx8<V> lx8VarB = B(k, i, mVarA, yk1Var);
            if (lx8VarB.isDone()) {
                try {
                    return (V) o1h.getUninterruptibly(lx8VarB);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        @tv1
        public V Q(Object key, int hash) {
            xgd xgdVar;
            lock();
            try {
                I(this.a.Y.read());
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (v == null) {
                            if (!valueReference.isActive()) {
                                break;
                            }
                            xgdVar = xgd.c;
                        } else {
                            xgdVar = xgd.a;
                        }
                        xgd xgdVar2 = xgdVar;
                        this.d++;
                        ndd<K, V> nddVarW = W(nddVar, next, key2, hash, v, valueReference, xgdVar2);
                        int i = this.b - 1;
                        atomicReferenceArray.set(length, nddVarW);
                        this.b = i;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
                H();
            }
        }

        public boolean R(Object key, int hash, Object value) {
            xgd xgdVar;
            lock();
            try {
                I(this.a.Y.read());
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (!this.a.f.equivalent(value, v)) {
                            if (v != null || !valueReference.isActive()) {
                                break;
                                break;
                            }
                            xgdVar = xgd.c;
                        } else {
                            xgdVar = xgd.a;
                        }
                        this.d++;
                        ndd<K, V> nddVarW = W(nddVar, next, key2, hash, v, valueReference, xgdVar);
                        int i = this.b - 1;
                        atomicReferenceArray.set(length, nddVarW);
                        this.b = i;
                        return xgdVar == xgd.a;
                    }
                }
                return false;
            } finally {
                unlock();
                H();
            }
        }

        @h07("this")
        public void S(ndd<K, V> entry) {
            n(entry.getKey(), entry.getHash(), entry.getValueReference().get(), entry.getValueReference().getWeight(), xgd.c);
            this.M.remove(entry);
            this.N.remove(entry);
        }

        @vn1
        @h07("this")
        @nkh
        public boolean T(ndd<K, V> entry, int hash, xgd cause) {
            AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
            int length = (atomicReferenceArray.length() - 1) & hash;
            ndd<K, V> nddVar = atomicReferenceArray.get(length);
            for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                if (next == entry) {
                    this.d++;
                    ndd<K, V> nddVarW = W(nddVar, next, next.getKey(), hash, next.getValueReference().get(), next.getValueReference(), cause);
                    int i = this.b - 1;
                    atomicReferenceArray.set(length, nddVarW);
                    this.b = i;
                    return true;
                }
            }
            return false;
        }

        @tv1
        @h07("this")
        public ndd<K, V> U(ndd<K, V> first, ndd<K, V> entry) {
            int i = this.b;
            ndd<K, V> next = entry.getNext();
            while (first != entry) {
                ndd<K, V> nddVarI = i(first, next);
                if (nddVarI != null) {
                    next = nddVarI;
                } else {
                    S(first);
                    i--;
                }
                first = first.getNext();
            }
            this.b = i;
            return next;
        }

        @vn1
        public boolean V(K key, int hash, m<K, V> valueReference) {
            lock();
            try {
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & hash;
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        if (next.getValueReference() != valueReference) {
                            break;
                        }
                        if (valueReference.isActive()) {
                            next.setValueReference(valueReference.getOldValue());
                        } else {
                            atomicReferenceArray.set(length, U(nddVar, next));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                H();
            }
        }

        @tv1
        @h07("this")
        public ndd<K, V> W(ndd<K, V> first, ndd<K, V> entry, @tv1 K key, int hash, V value, a0<K, V> valueReference, xgd cause) {
            n(key, hash, value, valueReference.getWeight(), cause);
            this.M.remove(entry);
            this.N.remove(entry);
            if (!valueReference.isLoading()) {
                return U(first, entry);
            }
            valueReference.notifyNewValue(null);
            return first;
        }

        @tv1
        public V X(K key, int hash, V newValue) {
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = hash & (atomicReferenceArray.length() - 1);
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null) {
                        if (this.a.e.equivalent(key, key2)) {
                            a0<K, V> valueReference = next.getValueReference();
                            V v = valueReference.get();
                            if (v != null) {
                                this.d++;
                                n(key, hash, v, valueReference.getWeight(), xgd.b);
                                c0(next, key, newValue, j);
                                o(next);
                                return v;
                            }
                            if (!valueReference.isActive()) {
                                break;
                            }
                            this.d++;
                            ndd<K, V> nddVarW = W(nddVar, next, key2, hash, v, valueReference, xgd.c);
                            int i = this.b - 1;
                            atomicReferenceArray.set(length, nddVarW);
                            this.b = i;
                            break;
                        }
                    }
                }
                return null;
            } finally {
                unlock();
                H();
            }
        }

        public boolean Y(K key, int hash, V oldValue, V newValue) {
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = hash & (atomicReferenceArray.length() - 1);
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null) {
                        if (this.a.e.equivalent(key, key2)) {
                            a0<K, V> valueReference = next.getValueReference();
                            V v = valueReference.get();
                            if (v != null) {
                                if (!this.a.f.equivalent(oldValue, v)) {
                                    M(next, j);
                                    break;
                                }
                                this.d++;
                                n(key, hash, v, valueReference.getWeight(), xgd.b);
                                c0(next, key, newValue, j);
                                o(next);
                                return true;
                            }
                            if (!valueReference.isActive()) {
                                break;
                            }
                            this.d++;
                            ndd<K, V> nddVarW = W(nddVar, next, key2, hash, v, valueReference, xgd.c);
                            int i = this.b - 1;
                            atomicReferenceArray.set(length, nddVarW);
                            this.b = i;
                            break;
                        }
                    }
                }
                return false;
            } finally {
                unlock();
                H();
            }
        }

        public void Z(long now) {
            if (tryLock()) {
                try {
                    l();
                    q(now);
                    this.L.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void a0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.a.C();
        }

        public void b() {
            Z(this.a.Y.read());
            a0();
        }

        public V b0(ndd<K, V> entry, K key, int hash, V oldValue, long now, yk1<? super K, V> loader) {
            V vP;
            return (!this.a.J() || now - entry.getWriteTime() <= this.a.N || entry.getValueReference().isLoading() || (vP = P(key, hash, loader, true)) == null) ? oldValue : vP;
        }

        public void c() {
            if (this.b != 0) {
                lock();
                try {
                    I(this.a.Y.read());
                    AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (ndd<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                K key = next.getKey();
                                V v = next.getValueReference().get();
                                n(key, next.getHash(), v, next.getValueReference().getWeight(), (key == null || v == null) ? xgd.c : xgd.a);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    e();
                    this.M.clear();
                    this.N.clear();
                    this.L.set(0);
                    this.d++;
                    this.b = 0;
                } finally {
                    unlock();
                    H();
                }
            }
        }

        @h07("this")
        public void c0(ndd<K, V> entry, K key, V value, long now) {
            a0<K, V> valueReference = entry.getValueReference();
            int iWeigh = this.a.H.weigh(key, value);
            bqc.checkState(iWeigh >= 0, "Weights must be non-negative");
            entry.setValueReference(this.a.C.b(this, entry, value, iWeigh));
            O(entry, iWeigh, now);
            valueReference.notifyNewValue(value);
        }

        public void d() {
            while (this.C.poll() != null) {
            }
        }

        @vn1
        public boolean d0(K key, int hash, m<K, V> oldValueReference, V newValue) {
            lock();
            try {
                long j = this.a.Y.read();
                I(j);
                int i = this.b + 1;
                if (i > this.e) {
                    p();
                    i = this.b + 1;
                }
                int i2 = i;
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                int length = hash & (atomicReferenceArray.length() - 1);
                ndd<K, V> nddVar = atomicReferenceArray.get(length);
                for (ndd<K, V> next = nddVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.a.e.equivalent(key, key2)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (oldValueReference != valueReference && (v != null || valueReference == zz8.r1)) {
                            n(key, hash, newValue, 0, xgd.b);
                            return false;
                        }
                        this.d++;
                        if (oldValueReference.isActive()) {
                            n(key, hash, v, oldValueReference.getWeight(), v == null ? xgd.c : xgd.b);
                            i2--;
                        }
                        c0(next, key, newValue, j);
                        this.b = i2;
                        o(next);
                        return true;
                    }
                }
                this.d++;
                ndd<K, V> nddVarE = E(key, hash, nddVar);
                c0(nddVarE, key, newValue, j);
                atomicReferenceArray.set(length, nddVarE);
                this.b = i2;
                o(nddVarE);
                return true;
            } finally {
                unlock();
                H();
            }
        }

        public void e() {
            if (this.a.P()) {
                d();
            }
            if (this.a.Q()) {
                f();
            }
        }

        public void e0() {
            if (tryLock()) {
                try {
                    l();
                } finally {
                    unlock();
                }
            }
        }

        public void f() {
            while (this.F.poll() != null) {
            }
        }

        public void f0(long now) {
            if (tryLock()) {
                try {
                    q(now);
                } finally {
                    unlock();
                }
            }
        }

        public boolean g(Object key, int hash) {
            try {
                if (this.b == 0) {
                    return false;
                }
                ndd<K, V> nddVarW = w(key, hash, this.a.Y.read());
                if (nddVarW == null) {
                    return false;
                }
                return nddVarW.getValueReference().get() != null;
            } finally {
                G();
            }
        }

        public V g0(ndd<K, V> e, K key, a0<K, V> valueReference) throws ExecutionException {
            if (!valueReference.isLoading()) {
                throw new AssertionError();
            }
            bqc.checkState(!Thread.holdsLock(e), "Recursive load of: %s", key);
            try {
                V vWaitForValue = valueReference.waitForValue();
                if (vWaitForValue != null) {
                    N(e, this.a.Y.read());
                    this.Q.recordMisses(1);
                    return vWaitForValue;
                }
                throw new yk1.c("CacheLoader returned null for key " + key + ".");
            } catch (Throwable th) {
                this.Q.recordMisses(1);
                throw th;
            }
        }

        @nkh
        public boolean h(Object value) {
            try {
                if (this.b != 0) {
                    long j = this.a.Y.read();
                    AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (ndd<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V vX = x(next, j);
                            if (vX != null && this.a.f.equivalent(value, vX)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                G();
            }
        }

        @tv1
        @h07("this")
        public ndd<K, V> i(ndd<K, V> original, ndd<K, V> newNext) {
            K key = original.getKey();
            if (key == null) {
                return null;
            }
            a0<K, V> valueReference = original.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            ndd<K, V> nddVarB = this.a.Z.b(this, original, newNext, key);
            nddVarB.setValueReference(valueReference.copyFor(this.F, v, nddVarB));
            return nddVarB;
        }

        @h07("this")
        public void j() {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.C.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.D((ndd) referencePoll);
                i++;
            } while (i != 16);
        }

        @h07("this")
        public void k() {
            while (true) {
                ndd<K, V> nddVarPoll = this.H.poll();
                if (nddVarPoll == null) {
                    return;
                }
                if (this.N.contains(nddVarPoll)) {
                    this.N.add(nddVarPoll);
                }
            }
        }

        @h07("this")
        public void l() {
            if (this.a.P()) {
                j();
            }
            if (this.a.Q()) {
                m();
            }
        }

        @h07("this")
        public void m() {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.F.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.E((a0) referencePoll);
                i++;
            } while (i != 16);
        }

        @h07("this")
        public void n(@tv1 K key, int hash, @tv1 V value, int weight, xgd cause) {
            this.c -= (long) weight;
            if (cause.a()) {
                this.Q.recordEviction();
            }
            if (this.a.Q != zz8.s1) {
                this.a.Q.offer(chd.create(key, value, cause));
            }
        }

        @h07("this")
        public void o(ndd<K, V> newest) {
            if (this.a.g()) {
                k();
                if (newest.getValueReference().getWeight() > this.m && !T(newest, newest.getHash(), xgd.e)) {
                    throw new AssertionError();
                }
                while (this.c > this.m) {
                    ndd<K, V> nddVarY = y();
                    if (!T(nddVarY, nddVarY.getHash(), xgd.e)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        @h07("this")
        public void p() {
            AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            AtomicReferenceArray<ndd<K, V>> atomicReferenceArrayF = F(length << 1);
            this.e = (atomicReferenceArrayF.length() * 3) / 4;
            int length2 = atomicReferenceArrayF.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                ndd<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    ndd<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayF.set(hash, next);
                    } else {
                        ndd<K, V> nddVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                nddVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayF.set(hash, nddVar);
                        while (next != nddVar) {
                            int hash3 = next.getHash() & length2;
                            ndd<K, V> nddVarI = i(next, atomicReferenceArrayF.get(hash3));
                            if (nddVarI != null) {
                                atomicReferenceArrayF.set(hash3, nddVarI);
                            } else {
                                S(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.f = atomicReferenceArrayF;
            this.b = i;
        }

        @h07("this")
        public void q(long now) {
            ndd<K, V> nddVarPeek;
            ndd<K, V> nddVarPeek2;
            k();
            do {
                nddVarPeek = this.M.peek();
                if (nddVarPeek == null || !this.a.s(nddVarPeek, now)) {
                    do {
                        nddVarPeek2 = this.N.peek();
                        if (nddVarPeek2 == null || !this.a.s(nddVarPeek2, now)) {
                            return;
                        }
                    } while (T(nddVarPeek2, nddVarPeek2.getHash(), xgd.d));
                    throw new AssertionError();
                }
            } while (T(nddVarPeek, nddVarPeek.getHash(), xgd.d));
            throw new AssertionError();
        }

        @tv1
        public V r(Object key, int hash) {
            try {
                if (this.b != 0) {
                    long j = this.a.Y.read();
                    ndd<K, V> nddVarW = w(key, hash, j);
                    if (nddVarW == null) {
                        return null;
                    }
                    V v = nddVarW.getValueReference().get();
                    if (v != null) {
                        N(nddVarW, j);
                        return b0(nddVarW, nddVarW.getKey(), hash, v, j, this.a.h1);
                    }
                    e0();
                }
                return null;
            } finally {
                G();
            }
        }

        @vn1
        public V s(K key, int hash, yk1<? super K, V> loader) throws ExecutionException {
            ndd<K, V> nddVarU;
            bqc.checkNotNull(key);
            bqc.checkNotNull(loader);
            try {
                try {
                    if (this.b != 0 && (nddVarU = u(key, hash)) != null) {
                        long j = this.a.Y.read();
                        V vX = x(nddVarU, j);
                        if (vX != null) {
                            N(nddVarU, j);
                            this.Q.recordHits(1);
                            V vB0 = b0(nddVarU, key, hash, vX, j, loader);
                            G();
                            return vB0;
                        }
                        a0<K, V> valueReference = nddVarU.getValueReference();
                        if (valueReference.isLoading()) {
                            V vG0 = g0(nddVarU, key, valueReference);
                            G();
                            return vG0;
                        }
                    }
                    V vD = D(key, hash, loader);
                    G();
                    return vD;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Error) {
                        throw new b05((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new h0h(cause);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                G();
                throw th;
            }
        }

        @vn1
        public V t(K k, int i, m<K, V> mVar, lx8<V> lx8Var) throws Throwable {
            V v;
            try {
                v = (V) o1h.getUninterruptibly(lx8Var);
                try {
                    if (v != null) {
                        this.Q.recordLoadSuccess(mVar.elapsedNanos());
                        d0(k, i, mVar, v);
                        return v;
                    }
                    throw new yk1.c("CacheLoader returned null for key " + k + ".");
                } catch (Throwable th) {
                    th = th;
                    if (v == null) {
                        this.Q.recordLoadException(mVar.elapsedNanos());
                        V(k, i, mVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v = null;
            }
        }

        @tv1
        public ndd<K, V> u(Object key, int hash) {
            for (ndd<K, V> nddVarV = v(hash); nddVarV != null; nddVarV = nddVarV.getNext()) {
                if (nddVarV.getHash() == hash) {
                    K key2 = nddVarV.getKey();
                    if (key2 == null) {
                        e0();
                    } else if (this.a.e.equivalent(key, key2)) {
                        return nddVarV;
                    }
                }
            }
            return null;
        }

        public ndd<K, V> v(int hash) {
            AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = this.f;
            return atomicReferenceArray.get(hash & (atomicReferenceArray.length() - 1));
        }

        @tv1
        public ndd<K, V> w(Object key, int hash, long now) {
            ndd<K, V> nddVarU = u(key, hash);
            if (nddVarU == null) {
                return null;
            }
            if (!this.a.s(nddVarU, now)) {
                return nddVarU;
            }
            f0(now);
            return null;
        }

        public V x(ndd<K, V> entry, long now) {
            if (entry.getKey() == null) {
                e0();
                return null;
            }
            V v = entry.getValueReference().get();
            if (v == null) {
                e0();
                return null;
            }
            if (!this.a.s(entry, now)) {
                return v;
            }
            f0(now);
            return null;
        }

        @h07("this")
        public ndd<K, V> y() {
            for (ndd<K, V> nddVar : this.N) {
                if (nddVar.getValueReference().getWeight() > 0) {
                    return nddVar;
                }
            }
            throw new AssertionError();
        }

        public void z(AtomicReferenceArray<ndd<K, V>> newTable) {
            this.e = (newTable.length() * 3) / 4;
            if (!this.a.e()) {
                int i = this.e;
                if (i == this.m) {
                    this.e = i + 1;
                }
            }
            this.f = newTable;
        }
    }

    public static class s<K, V> extends SoftReference<V> implements a0<K, V> {
        public final ndd<K, V> a;

        public s(ReferenceQueue<V> queue, V referent, ndd<K, V> entry) {
            super(referent, queue);
            this.a = entry;
        }

        public a0<K, V> copyFor(ReferenceQueue<V> queue, V value, ndd<K, V> entry) {
            return new s(queue, value, entry);
        }

        @Override // zz8.a0
        public ndd<K, V> getEntry() {
            return this.a;
        }

        public int getWeight() {
            return 1;
        }

        @Override // zz8.a0
        public boolean isActive() {
            return true;
        }

        @Override // zz8.a0
        public boolean isLoading() {
            return false;
        }

        @Override // zz8.a0
        public void notifyNewValue(V newValue) {
        }

        @Override // zz8.a0
        public V waitForValue() {
            return get();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class t {
        public static final t a = new a("STRONG", 0);
        public static final t b = new b("SOFT", 1);
        public static final t c = new c("WEAK", 2);
        public static final /* synthetic */ t[] d = $values();

        public final enum a extends t {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.t
            public mw4<Object> a() {
                return mw4.equals();
            }

            @Override // zz8.t
            public <K, V> a0<K, V> b(r<K, V> segment, ndd<K, V> entry, V value, int weight) {
                return weight == 1 ? new x(value) : new i0(value, weight);
            }
        }

        public final enum b extends t {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.t
            public mw4<Object> a() {
                return mw4.identity();
            }

            @Override // zz8.t
            public <K, V> a0<K, V> b(r<K, V> segment, ndd<K, V> entry, V value, int weight) {
                return weight == 1 ? new s(segment.F, value, entry) : new h0(segment.F, value, entry, weight);
            }
        }

        public final enum c extends t {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // zz8.t
            public mw4<Object> a() {
                return mw4.identity();
            }

            @Override // zz8.t
            public <K, V> a0<K, V> b(r<K, V> segment, ndd<K, V> entry, V value, int weight) {
                return weight == 1 ? new f0(segment.F, value, entry) : new j0(segment.F, value, entry, weight);
            }
        }

        private static /* synthetic */ t[] $values() {
            return new t[]{a, b, c};
        }

        private t(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static t valueOf(String name) {
            return (t) Enum.valueOf(t.class, name);
        }

        public static t[] values() {
            return (t[]) d.clone();
        }

        public abstract mw4<Object> a();

        public abstract <K, V> a0<K, V> b(r<K, V> segment, ndd<K, V> entry, V value, int weight);

        public /* synthetic */ t(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static final class u<K, V> extends w<K, V> {
        public volatile long e;

        @zoh
        public ndd<K, V> f;

        @zoh
        public ndd<K, V> m;

        public u(K key, int hash, @tv1 ndd<K, V> next) {
            super(key, hash, next);
            this.e = Long.MAX_VALUE;
            this.f = zz8.z();
            this.m = zz8.z();
        }

        @Override // zz8.d, defpackage.ndd
        public long getAccessTime() {
            return this.e;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getPreviousInAccessQueue() {
            return this.m;
        }

        @Override // zz8.d, defpackage.ndd
        public void setAccessTime(long time) {
            this.e = time;
        }

        @Override // zz8.d, defpackage.ndd
        public void setNextInAccessQueue(ndd<K, V> next) {
            this.f = next;
        }

        @Override // zz8.d, defpackage.ndd
        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            this.m = previous;
        }
    }

    public static final class v<K, V> extends w<K, V> {
        public volatile long C;

        @zoh
        public ndd<K, V> F;

        @zoh
        public ndd<K, V> H;
        public volatile long e;

        @zoh
        public ndd<K, V> f;

        @zoh
        public ndd<K, V> m;

        public v(K key, int hash, @tv1 ndd<K, V> next) {
            super(key, hash, next);
            this.e = Long.MAX_VALUE;
            this.f = zz8.z();
            this.m = zz8.z();
            this.C = Long.MAX_VALUE;
            this.F = zz8.z();
            this.H = zz8.z();
        }

        @Override // zz8.d, defpackage.ndd
        public long getAccessTime() {
            return this.e;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getNextInWriteQueue() {
            return this.F;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getPreviousInAccessQueue() {
            return this.m;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getPreviousInWriteQueue() {
            return this.H;
        }

        @Override // zz8.d, defpackage.ndd
        public long getWriteTime() {
            return this.C;
        }

        @Override // zz8.d, defpackage.ndd
        public void setAccessTime(long time) {
            this.e = time;
        }

        @Override // zz8.d, defpackage.ndd
        public void setNextInAccessQueue(ndd<K, V> next) {
            this.f = next;
        }

        @Override // zz8.d, defpackage.ndd
        public void setNextInWriteQueue(ndd<K, V> next) {
            this.F = next;
        }

        @Override // zz8.d, defpackage.ndd
        public void setPreviousInAccessQueue(ndd<K, V> previous) {
            this.m = previous;
        }

        @Override // zz8.d, defpackage.ndd
        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            this.H = previous;
        }

        @Override // zz8.d, defpackage.ndd
        public void setWriteTime(long time) {
            this.C = time;
        }
    }

    public static class w<K, V> extends d<K, V> {
        public final K a;
        public final int b;

        @tv1
        public final ndd<K, V> c;
        public volatile a0<K, V> d = zz8.M();

        public w(K key, int hash, @tv1 ndd<K, V> next) {
            this.a = key;
            this.b = hash;
            this.c = next;
        }

        @Override // zz8.d, defpackage.ndd
        public int getHash() {
            return this.b;
        }

        @Override // zz8.d, defpackage.ndd
        public K getKey() {
            return this.a;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getNext() {
            return this.c;
        }

        @Override // zz8.d, defpackage.ndd
        public a0<K, V> getValueReference() {
            return this.d;
        }

        @Override // zz8.d, defpackage.ndd
        public void setValueReference(a0<K, V> valueReference) {
            this.d = valueReference;
        }
    }

    public static class x<K, V> implements a0<K, V> {
        public final V a;

        public x(V referent) {
            this.a = referent;
        }

        @Override // zz8.a0
        public a0<K, V> copyFor(ReferenceQueue<V> queue, V value, ndd<K, V> entry) {
            return this;
        }

        @Override // zz8.a0
        public V get() {
            return this.a;
        }

        @Override // zz8.a0
        public ndd<K, V> getEntry() {
            return null;
        }

        @Override // zz8.a0
        public int getWeight() {
            return 1;
        }

        @Override // zz8.a0
        public boolean isActive() {
            return true;
        }

        @Override // zz8.a0
        public boolean isLoading() {
            return false;
        }

        @Override // zz8.a0
        public void notifyNewValue(V newValue) {
        }

        @Override // zz8.a0
        public V waitForValue() {
            return get();
        }
    }

    public static final class y<K, V> extends w<K, V> {
        public volatile long e;

        @zoh
        public ndd<K, V> f;

        @zoh
        public ndd<K, V> m;

        public y(K key, int hash, @tv1 ndd<K, V> next) {
            super(key, hash, next);
            this.e = Long.MAX_VALUE;
            this.f = zz8.z();
            this.m = zz8.z();
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getNextInWriteQueue() {
            return this.f;
        }

        @Override // zz8.d, defpackage.ndd
        public ndd<K, V> getPreviousInWriteQueue() {
            return this.m;
        }

        @Override // zz8.d, defpackage.ndd
        public long getWriteTime() {
            return this.e;
        }

        @Override // zz8.d, defpackage.ndd
        public void setNextInWriteQueue(ndd<K, V> next) {
            this.f = next;
        }

        @Override // zz8.d, defpackage.ndd
        public void setPreviousInWriteQueue(ndd<K, V> previous) {
            this.m = previous;
        }

        @Override // zz8.d, defpackage.ndd
        public void setWriteTime(long time) {
            this.e = time;
        }
    }

    public final class z extends zz8<K, V>.i<V> {
        public z() {
            super();
        }

        @Override // zz8.i, java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    public zz8(ck1<? super K, ? super V> ck1Var, @tv1 yk1<? super K, V> yk1Var) {
        this.d = Math.min(ck1Var.a(), 65536);
        t tVarF = ck1Var.f();
        this.m = tVarF;
        this.C = ck1Var.m();
        this.e = ck1Var.e();
        this.f = ck1Var.l();
        long jG = ck1Var.g();
        this.F = jG;
        this.H = (arh<K, V>) ck1Var.n();
        this.L = ck1Var.b();
        this.M = ck1Var.c();
        this.N = ck1Var.h();
        ck1.e eVar = (ygd<K, V>) ck1Var.i();
        this.X = eVar;
        this.Q = eVar == ck1.e.INSTANCE ? f() : new ConcurrentLinkedQueue<>();
        this.Y = ck1Var.k(G());
        this.Z = f.d(tVarF, N(), R());
        this.g1 = ck1Var.j().get();
        this.h1 = yk1Var;
        int iMin = Math.min(ck1Var.d(), 1073741824);
        if (g() && !e()) {
            iMin = (int) Math.min(iMin, jG);
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.d && (!g() || ((long) i5) * 20 <= this.F)) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i5 - 1;
        this.c = x(i5);
        int i6 = iMin / i5;
        while (i3 < (i6 * i5 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (g()) {
            long j2 = this.F;
            long j3 = i5;
            long j4 = (j2 / j3) + 1;
            long j5 = j2 % j3;
            while (true) {
                r<K, V>[] rVarArr = this.c;
                if (i2 >= rVarArr.length) {
                    return;
                }
                if (i2 == j5) {
                    j4--;
                }
                rVarArr[i2] = d(i3, j4, ck1Var.j().get());
                i2++;
            }
        } else {
            while (true) {
                r<K, V>[] rVarArr2 = this.c;
                if (i2 >= rVarArr2.length) {
                    return;
                }
                rVarArr2[i2] = d(i3, -1L, ck1Var.j().get());
                i2++;
            }
        }
    }

    public static <K, V> void A(ndd<K, V> nulled) {
        ndd<K, V> nddVarZ = z();
        nulled.setNextInAccessQueue(nddVarZ);
        nulled.setPreviousInAccessQueue(nddVarZ);
    }

    public static <K, V> void B(ndd<K, V> nulled) {
        ndd<K, V> nddVarZ = z();
        nulled.setNextInWriteQueue(nddVarZ);
        nulled.setPreviousInWriteQueue(nddVarZ);
    }

    public static int K(int h2) {
        int i2 = h2 + ((h2 << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    public static <K, V> a0<K, V> M() {
        return (a0<K, V>) r1;
    }

    public static <K, V> void a(ndd<K, V> previous, ndd<K, V> next) {
        previous.setNextInAccessQueue(next);
        next.setPreviousInAccessQueue(previous);
    }

    public static <K, V> void b(ndd<K, V> previous, ndd<K, V> next) {
        previous.setNextInWriteQueue(next);
        next.setPreviousInWriteQueue(previous);
    }

    public static <E> Queue<E> f() {
        return (Queue<E>) s1;
    }

    public static <K, V> ndd<K, V> z() {
        return q.INSTANCE;
    }

    public void C() {
        while (true) {
            chd<K, V> chdVarPoll = this.Q.poll();
            if (chdVarPoll == null) {
                return;
            }
            try {
                this.X.onRemoval(chdVarPoll);
            } catch (Throwable th) {
                q1.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public void D(ndd<K, V> entry) {
        int hash = entry.getHash();
        L(hash).K(entry, hash);
    }

    public void E(a0<K, V> valueReference) {
        ndd<K, V> entry = valueReference.getEntry();
        int hash = entry.getHash();
        L(hash).L(entry.getKey(), hash, valueReference);
    }

    public boolean F() {
        return i();
    }

    public boolean G() {
        return H() || F();
    }

    public boolean H() {
        return j() || J();
    }

    public void I(K key) {
        int iQ = q(bqc.checkNotNull(key));
        L(iQ).P(key, iQ, this.h1, false);
    }

    public boolean J() {
        return this.N > 0;
    }

    public r<K, V> L(int hash) {
        return this.c[(hash >>> this.b) & this.a];
    }

    public boolean N() {
        return O() || F();
    }

    public boolean O() {
        return i() || g();
    }

    public boolean P() {
        return this.m != t.a;
    }

    public boolean Q() {
        return this.C != t.a;
    }

    public boolean R() {
        return S() || H();
    }

    public boolean S() {
        return j();
    }

    @nkh
    public ndd<K, V> c(ndd<K, V> original, ndd<K, V> newNext) {
        return L(original.getHash()).i(original, newNext);
    }

    public void cleanUp() {
        for (r<K, V> rVar : this.c) {
            rVar.b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (r<K, V> rVar : this.c) {
            rVar.c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tv1 Object key) {
        if (key == null) {
            return false;
        }
        int iQ = q(key);
        return L(iQ).g(key, iQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tv1 Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        long j2 = this.Y.read();
        r<K, V>[] rVarArr = this.c;
        long j3 = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = rVarArr.length;
            long j4 = 0;
            for (?? r12 = z2; r12 < length; r12++) {
                r<K, V> rVar = rVarArr[r12];
                int i3 = rVar.b;
                AtomicReferenceArray<ndd<K, V>> atomicReferenceArray = rVar.f;
                for (?? r15 = z2; r15 < atomicReferenceArray.length(); r15++) {
                    ndd<K, V> next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        r<K, V>[] rVarArr2 = rVarArr;
                        V vX = rVar.x(next, j2);
                        long j5 = j2;
                        if (vX != null && this.f.equivalent(obj, vX)) {
                            return true;
                        }
                        next = next.getNext();
                        rVarArr = rVarArr2;
                        j2 = j5;
                    }
                }
                j4 += (long) rVar.d;
                j2 = j2;
                z2 = false;
            }
            long j6 = j2;
            r<K, V>[] rVarArr3 = rVarArr;
            if (j4 == j3) {
                return false;
            }
            i2++;
            j3 = j4;
            rVarArr = rVarArr3;
            j2 = j6;
            z2 = false;
        }
        return z2;
    }

    public r<K, V> d(int initialCapacity, long maxSegmentWeight, n0.b statsCounter) {
        return new r<>(this, initialCapacity, maxSegmentWeight, statsCounter);
    }

    public boolean e() {
        return this.H != ck1.f.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @g17
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.k1;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.k1 = hVar;
        return hVar;
    }

    public boolean g() {
        return this.F >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V get(@tv1 Object key) {
        if (key == null) {
            return null;
        }
        int iQ = q(key);
        return L(iQ).r(key, iQ);
    }

    @tv1
    public V getIfPresent(Object key) {
        int iQ = q(bqc.checkNotNull(key));
        V vR = L(iQ).r(key, iQ);
        if (vR == null) {
            this.g1.recordMisses(1);
        } else {
            this.g1.recordHits(1);
        }
        return vR;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tv1
    public V getOrDefault(@tv1 Object key, @tv1 V defaultValue) {
        V v2 = get(key);
        return v2 != null ? v2 : defaultValue;
    }

    public boolean h() {
        return j() || i();
    }

    public boolean i() {
        return this.L > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        r<K, V>[] rVarArr = this.c;
        long j2 = 0;
        for (r<K, V> rVar : rVarArr) {
            if (rVar.b != 0) {
                return false;
            }
            j2 += (long) rVar.d;
        }
        if (j2 == 0) {
            return true;
        }
        for (r<K, V> rVar2 : rVarArr) {
            if (rVar2.b != 0) {
                return false;
            }
            j2 -= (long) rVar2.d;
        }
        return j2 == 0;
    }

    public boolean j() {
        return this.M > 0;
    }

    @vn1
    public V k(K key, yk1<? super K, V> loader) throws ExecutionException {
        int iQ = q(bqc.checkNotNull(key));
        return L(iQ).s(key, iQ, loader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.i1;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.i1 = kVar;
        return kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uk7<K, V> l(Iterable<? extends K> keys) throws ExecutionException {
        LinkedHashMap linkedHashMapNewLinkedHashMap = lg9.newLinkedHashMap();
        LinkedHashSet linkedHashSetNewLinkedHashSet = sne.newLinkedHashSet();
        int i2 = 0;
        int i3 = 0;
        for (K k2 : keys) {
            Object obj = get(k2);
            if (!linkedHashMapNewLinkedHashMap.containsKey(k2)) {
                linkedHashMapNewLinkedHashMap.put(k2, obj);
                if (obj == null) {
                    i3++;
                    linkedHashSetNewLinkedHashSet.add(k2);
                } else {
                    i2++;
                }
            }
        }
        try {
            if (!linkedHashSetNewLinkedHashSet.isEmpty()) {
                try {
                    Map mapU = u(Collections.unmodifiableSet(linkedHashSetNewLinkedHashSet), this.h1);
                    for (Object obj2 : linkedHashSetNewLinkedHashSet) {
                        Object obj3 = mapU.get(obj2);
                        if (obj3 == null) {
                            throw new yk1.c("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMapNewLinkedHashMap.put(obj2, obj3);
                    }
                } catch (yk1.e unused) {
                    for (Object obj4 : linkedHashSetNewLinkedHashSet) {
                        i3--;
                        linkedHashMapNewLinkedHashMap.put(obj4, k(obj4, this.h1));
                    }
                }
            }
            uk7<K, V> uk7VarCopyOf = uk7.copyOf((Map) linkedHashMapNewLinkedHashMap);
            this.g1.recordHits(i2);
            this.g1.recordMisses(i3);
            return uk7VarCopyOf;
        } catch (Throwable th) {
            this.g1.recordHits(i2);
            this.g1.recordMisses(i3);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uk7<K, V> m(Iterable<?> keys) {
        uk7.d dVarBuilder = uk7.builder();
        int i2 = 0;
        int i3 = 0;
        for (Object obj : keys) {
            V v2 = get(obj);
            if (v2 == null) {
                i3++;
            } else {
                dVarBuilder.put(obj, v2);
                i2++;
            }
        }
        this.g1.recordHits(i2);
        this.g1.recordMisses(i3);
        return dVarBuilder.buildKeepingLast();
    }

    @tv1
    public ndd<K, V> n(@tv1 Object key) {
        if (key == null) {
            return null;
        }
        int iQ = q(key);
        return L(iQ).u(key, iQ);
    }

    @tv1
    public V o(ndd<K, V> entry, long now) {
        V v2;
        if (entry.getKey() == null || (v2 = entry.getValueReference().get()) == null || s(entry, now)) {
            return null;
        }
        return v2;
    }

    public V p(K key) throws ExecutionException {
        return k(key, this.h1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V put(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iQ = q(key);
        return L(iQ).J(key, iQ, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m2) {
        for (Map.Entry<? extends K, ? extends V> entry : m2.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tv1
    public V putIfAbsent(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iQ = q(key);
        return L(iQ).J(key, iQ, value, true);
    }

    public int q(@tv1 Object key) {
        return K(this.e.hash(key));
    }

    public void r(Iterable<?> keys) {
        Iterator<?> it = keys.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V remove(@tv1 Object key) {
        if (key == null) {
            return null;
        }
        int iQ = q(key);
        return L(iQ).Q(key, iQ);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean replace(K key, @tv1 V oldValue, V newValue) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(newValue);
        if (oldValue == null) {
            return false;
        }
        int iQ = q(key);
        return L(iQ).Y(key, iQ, oldValue, newValue);
    }

    public boolean s(ndd<K, V> entry, long now) {
        bqc.checkNotNull(entry);
        if (!i() || now - entry.getAccessTime() < this.L) {
            return j() && now - entry.getWriteTime() >= this.M;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return y08.saturatedCast(v());
    }

    @nkh
    public boolean t(ndd<K, V> entry, long now) {
        return L(entry.getHash()).x(entry, now) != null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    @tv1
    public Map<K, V> u(Set<? extends K> set, yk1<? super K, V> yk1Var) throws Throwable {
        bqc.checkNotNull(yk1Var);
        bqc.checkNotNull(set);
        vhf vhfVarCreateStarted = vhf.createStarted();
        boolean z2 = true;
        boolean z3 = false;
        try {
            try {
                try {
                    Map<? super K, V> mapLoadAll = yk1Var.loadAll(set);
                    if (mapLoadAll == null) {
                        this.g1.recordLoadException(vhfVarCreateStarted.elapsed(TimeUnit.NANOSECONDS));
                        throw new yk1.c(yk1Var + " returned null map from loadAll");
                    }
                    vhfVarCreateStarted.stop();
                    for (Map.Entry<K, V> entry : mapLoadAll.entrySet()) {
                        K key = entry.getKey();
                        V value = entry.getValue();
                        if (key == null || value == null) {
                            z3 = true;
                        } else {
                            put(key, value);
                        }
                    }
                    if (!z3) {
                        this.g1.recordLoadSuccess(vhfVarCreateStarted.elapsed(TimeUnit.NANOSECONDS));
                        return mapLoadAll;
                    }
                    this.g1.recordLoadException(vhfVarCreateStarted.elapsed(TimeUnit.NANOSECONDS));
                    throw new yk1.c(yk1Var + " returned null keys or values from loadAll");
                } catch (yk1.e e2) {
                    try {
                        throw e2;
                    } catch (Throwable th) {
                        th = th;
                        if (!z2) {
                            this.g1.recordLoadException(vhfVarCreateStarted.elapsed(TimeUnit.NANOSECONDS));
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    throw new ExecutionException(e3);
                }
            } catch (Error e4) {
                throw new b05(e4);
            } catch (InterruptedException e5) {
                Thread.currentThread().interrupt();
                throw new ExecutionException(e5);
            } catch (RuntimeException e6) {
                throw new h0h(e6);
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = false;
            if (!z2) {
                this.g1.recordLoadException(vhfVarCreateStarted.elapsed(TimeUnit.NANOSECONDS));
            }
            throw th;
        }
    }

    public long v() {
        long jMax = 0;
        for (r<K, V> rVar : this.c) {
            jMax += (long) Math.max(0, rVar.b);
        }
        return jMax;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.j1;
        if (collection != null) {
            return collection;
        }
        b0 b0Var = new b0();
        this.j1 = b0Var;
        return b0Var;
    }

    @nkh
    public ndd<K, V> w(K key, int hash, @tv1 ndd<K, V> next) {
        r<K, V> rVarL = L(hash);
        rVarL.lock();
        try {
            return rVarL.E(key, hash, next);
        } finally {
            rVarL.unlock();
        }
    }

    public final r<K, V>[] x(int ssize) {
        return new r[ssize];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @nkh
    public a0<K, V> y(ndd<K, V> entry, V value, int weight) {
        return this.C.b(L(entry.getHash()), entry, bqc.checkNotNull(value), weight);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean remove(@tv1 Object key, @tv1 Object value) {
        if (key == null || value == null) {
            return false;
        }
        int iQ = q(key);
        return L(iQ).R(key, iQ, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    @tv1
    public V replace(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        int iQ = q(key);
        return L(iQ).X(key, iQ, value);
    }
}
