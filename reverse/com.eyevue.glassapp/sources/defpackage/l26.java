package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l26<T, K, V> extends m1<T, ez6<K, V>> {
    public final im6<? super T, ? extends K> c;
    public final im6<? super T, ? extends V> d;
    public final int e;
    public final boolean f;
    public final im6<? super tu2<Object>, ? extends Map<K, Object>> m;

    public static final class a<K, V> implements tu2<c<K, V>> {
        public final Queue<c<K, V>> a;

        public a(Queue<c<K, V>> evictedGroups) {
            this.a = evictedGroups;
        }

        @Override // defpackage.tu2
        public void accept(c<K, V> value) {
            this.a.offer(value);
        }
    }

    public static final class c<K, T> extends ez6<K, T> {
        public final d<T, K> c;

        public c(K key, d<T, K> state) {
            super(key);
            this.c = state;
        }

        public static <T, K> c<K, T> createWith(K key, int bufferSize, b<?, K, T> parent, boolean delayError) {
            return new c<>(key, new d(bufferSize, parent, key, delayError));
        }

        public void onComplete() {
            this.c.onComplete();
        }

        public void onError(Throwable e) {
            this.c.onError(e);
        }

        public void onNext(T t) {
            this.c.onNext(t);
        }

        @Override // defpackage.vw5
        public void subscribeActual(oof<? super T> s) {
            this.c.subscribe(s);
        }
    }

    public static final class d<T, K> extends pt0<T> implements p1d<T> {
        public static final int Q = 0;
        public static final int X = 1;
        public static final int Y = 2;
        public static final int Z = 3;
        private static final long serialVersionUID = -3852313036005250360L;
        public boolean H;
        public int L;
        public final K a;
        public final tcf<T> b;
        public final b<?, K, T> c;
        public final boolean d;
        public volatile boolean f;
        public Throwable m;
        public final AtomicLong e = new AtomicLong();
        public final AtomicBoolean C = new AtomicBoolean();
        public final AtomicReference<oof<? super T>> F = new AtomicReference<>();
        public final AtomicInteger M = new AtomicInteger();
        public final AtomicBoolean N = new AtomicBoolean();

        public d(int bufferSize, b<?, K, T> parent, K key, boolean delayError) {
            this.b = new tcf<>(bufferSize);
            this.c = parent;
            this.a = key;
            this.d = delayError;
        }

        public void a() {
            if ((this.M.get() & 2) == 0 && this.N.compareAndSet(false, true)) {
                this.c.cancel(this.a);
            }
        }

        public boolean b(boolean d, boolean empty, oof<? super T> a, boolean delayError, long emitted, boolean polled) {
            if (this.C.get()) {
                c(emitted, polled);
                return true;
            }
            if (!d) {
                return false;
            }
            if (delayError) {
                if (!empty) {
                    return false;
                }
                this.C.lazySet(true);
                Throwable th = this.m;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                    f(emitted, polled);
                }
                return true;
            }
            Throwable th2 = this.m;
            if (th2 != null) {
                this.b.clear();
                this.C.lazySet(true);
                a.onError(th2);
                return true;
            }
            if (!empty) {
                return false;
            }
            this.C.lazySet(true);
            a.onComplete();
            f(emitted, polled);
            return true;
        }

        public void c(long emitted, boolean polled) {
            while (this.b.poll() != null) {
                emitted++;
            }
            f(emitted, polled);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.C.compareAndSet(false, true)) {
                a();
                drain();
            }
        }

        @Override // defpackage.exe
        public void clear() {
            tcf<T> tcfVar = this.b;
            while (tcfVar.poll() != null) {
                this.L++;
            }
            j();
        }

        public void d() {
            Throwable th;
            tcf<T> tcfVar = this.b;
            oof<? super T> oofVar = this.F.get();
            int iAddAndGet = 1;
            while (true) {
                if (oofVar != null) {
                    if (this.C.get()) {
                        return;
                    }
                    boolean z = this.f;
                    if (z && !this.d && (th = this.m) != null) {
                        tcfVar.clear();
                        oofVar.onError(th);
                        return;
                    }
                    oofVar.onNext(null);
                    if (z) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            oofVar.onError(th2);
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oofVar == null) {
                    oofVar = this.F.get();
                }
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.H) {
                d();
            } else {
                e();
            }
        }

        public void e() {
            long j;
            long j2;
            long j3;
            tcf<T> tcfVar = this.b;
            boolean z = this.d;
            oof<? super T> oofVar = this.F.get();
            AtomicBoolean atomicBoolean = this.C;
            oof<? super T> oofVar2 = oofVar;
            int iAddAndGet = 1;
            while (true) {
                long j4 = 0;
                if (atomicBoolean.get()) {
                    c(0L, false);
                } else if (oofVar2 != null) {
                    long j5 = this.e.get();
                    long j6 = 0;
                    while (true) {
                        if (j6 != j5) {
                            boolean z2 = this.f;
                            T tPoll = tcfVar.poll();
                            boolean z3 = tPoll == null;
                            long j7 = j6;
                            j = j4;
                            if (b(z2, z3, oofVar2, z, j7, !z3)) {
                                continue;
                            } else if (z3) {
                                j2 = j7;
                            } else {
                                oofVar2.onNext(tPoll);
                                j6 = j7 + 1;
                                j4 = j;
                            }
                        } else {
                            j = j4;
                            j2 = j6;
                        }
                        if (j6 == j5) {
                            long j8 = j2;
                            if (b(this.f, tcfVar.isEmpty(), oofVar2, z, j2, false)) {
                                continue;
                            } else {
                                j3 = j8;
                            }
                        } else {
                            j3 = j2;
                        }
                        if (j3 != j) {
                            wm0.produced(this.e, j3);
                            g(j3);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oofVar2 == null) {
                    oofVar2 = this.F.get();
                }
            }
        }

        public void f(long emitted, boolean polled) {
            if (polled) {
                emitted++;
            }
            if (emitted != 0) {
                g(emitted);
            }
        }

        public void g(long e) {
            if ((this.M.get() & 2) == 0) {
                this.c.b(e);
            }
        }

        public boolean h() {
            return this.M.get() == 0 && this.M.compareAndSet(0, 2);
        }

        public boolean i() {
            boolean zCompareAndSet = this.N.compareAndSet(false, true);
            this.f = true;
            drain();
            return zCompareAndSet;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            if (this.b.isEmpty()) {
                j();
                return true;
            }
            j();
            return false;
        }

        public void j() {
            int i = this.L;
            if (i != 0) {
                this.L = 0;
                g(i);
            }
        }

        public void onComplete() {
            this.f = true;
            drain();
        }

        public void onError(Throwable e) {
            this.m = e;
            this.f = true;
            drain();
        }

        public void onNext(T t) {
            this.b.offer(t);
            drain();
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            T tPoll = this.b.poll();
            if (tPoll != null) {
                this.L++;
                return tPoll;
            }
            j();
            return null;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.e, n);
                drain();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return 0;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> subscriber) {
            int i;
            do {
                i = this.M.get();
                if ((i & 1) != 0) {
                    os4.error(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
                    return;
                }
            } while (!this.M.compareAndSet(i, i | 1));
            subscriber.onSubscribe(this);
            this.F.lazySet(subscriber);
            if (this.C.get()) {
                this.F.lazySet(null);
            } else {
                drain();
            }
        }
    }

    public l26(vw5<T> source, im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector, int bufferSize, boolean delayError, im6<? super tu2<Object>, ? extends Map<K, Object>> mapFactory) {
        super(source);
        this.c = keySelector;
        this.d = valueSelector;
        this.e = bufferSize;
        this.f = delayError;
        this.m = mapFactory;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super ez6<K, V>> s) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.m == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.m.apply(new a(concurrentLinkedQueue));
            }
            this.b.subscribe((u76) new b(s, this.c, this.d, this.e, this.f, mapApply, concurrentLinkedQueue));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            s.onSubscribe(qr4.INSTANCE);
            s.onError(th);
        }
    }

    public static final class b<T, K, V> extends AtomicLong implements u76<T>, vof {
        public static final Object X = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        public final Queue<c<K, V>> C;
        public vof F;
        public long L;
        public boolean Q;
        public final oof<? super ez6<K, V>> a;
        public final im6<? super T, ? extends K> b;
        public final im6<? super T, ? extends V> c;
        public final int d;
        public final int e;
        public final boolean f;
        public final Map<Object, c<K, V>> m;
        public final AtomicBoolean H = new AtomicBoolean();
        public final AtomicInteger M = new AtomicInteger(1);
        public final AtomicLong N = new AtomicLong();

        public b(oof<? super ez6<K, V>> actual, im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector, int bufferSize, boolean delayError, Map<Object, c<K, V>> groups, Queue<c<K, V>> evictedGroups) {
            this.a = actual;
            this.b = keySelector;
            this.c = valueSelector;
            this.d = bufferSize;
            this.e = bufferSize - (bufferSize >> 2);
            this.f = delayError;
            this.m = groups;
            this.C = evictedGroups;
        }

        public static String a(long n) {
            return "Unable to emit a new group (#" + n + ") due to lack of requests. Please make sure the downstream can always accept a new group as well as each group is consumed in order for the whole operator to be able to proceed.";
        }

        private void completeEvictions() {
            if (this.C != null) {
                int i = 0;
                while (true) {
                    c<K, V> cVarPoll = this.C.poll();
                    if (cVarPoll == null) {
                        break;
                    } else if (cVarPoll.c.i()) {
                        i++;
                    }
                }
                if (i != 0) {
                    this.M.addAndGet(-i);
                }
            }
        }

        public void b(long n) {
            long j;
            long jAddCap;
            AtomicLong atomicLong = this.N;
            int i = this.e;
            do {
                j = atomicLong.get();
                jAddCap = wm0.addCap(j, n);
            } while (!atomicLong.compareAndSet(j, jAddCap));
            while (true) {
                long j2 = i;
                if (jAddCap < j2) {
                    return;
                }
                if (atomicLong.compareAndSet(jAddCap, jAddCap - j2)) {
                    this.F.request(j2);
                }
                jAddCap = atomicLong.get();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H.compareAndSet(false, true)) {
                completeEvictions();
                if (this.M.decrementAndGet() == 0) {
                    this.F.cancel();
                }
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            Iterator<c<K, V>> it = this.m.values().iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.m.clear();
            completeEvictions();
            this.Q = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.Q) {
                dxd.onError(t);
                return;
            }
            this.Q = true;
            Iterator<c<K, V>> it = this.m.values().iterator();
            while (it.hasNext()) {
                it.next().onError(t);
            }
            this.m.clear();
            completeEvictions();
            this.a.onError(t);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onNext(T t) {
            boolean z;
            if (this.Q) {
                return;
            }
            try {
                K kApply = this.b.apply(t);
                Object obj = kApply != null ? kApply : X;
                c cVarCreateWith = this.m.get(obj);
                if (cVarCreateWith != null) {
                    z = false;
                } else {
                    if (this.H.get()) {
                        return;
                    }
                    cVarCreateWith = c.createWith(kApply, this.d, this, this.f);
                    this.m.put(obj, (c<K, V>) cVarCreateWith);
                    this.M.getAndIncrement();
                    z = true;
                }
                try {
                    cVarCreateWith.onNext(bz4.nullCheck(this.c.apply(t), "The valueSelector returned a null value."));
                    completeEvictions();
                    if (z) {
                        if (this.L == get()) {
                            this.F.cancel();
                            onError(new qfa(a(this.L)));
                            return;
                        }
                        this.L++;
                        this.a.onNext(cVarCreateWith);
                        if (cVarCreateWith.c.h()) {
                            cancel(kApply);
                            cVarCreateWith.onComplete();
                            b(1L);
                        }
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.F.cancel();
                    if (z) {
                        if (this.L == get()) {
                            qfa qfaVar = new qfa(a(this.L));
                            qfaVar.initCause(th);
                            onError(qfaVar);
                            return;
                        }
                        this.a.onNext(cVarCreateWith);
                    }
                    onError(th);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.F.cancel();
                onError(th2);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.F, s)) {
                this.F = s;
                this.a.onSubscribe(this);
                s.request(this.d);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) X;
            }
            if (this.m.remove(k) == null || this.M.decrementAndGet() != 0) {
                return;
            }
            this.F.cancel();
        }
    }
}
