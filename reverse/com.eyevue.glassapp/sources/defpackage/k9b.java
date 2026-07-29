package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k9b<T, K, V> extends w3<T, hz6<K, V>> {
    public final im6<? super T, ? extends K> b;
    public final im6<? super T, ? extends V> c;
    public final int d;
    public final boolean e;

    public static final class a<T, K, V> extends AtomicInteger implements wgb<T>, o84 {
        public static final Object F = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        public final wgb<? super hz6<K, V>> a;
        public final im6<? super T, ? extends K> b;
        public final im6<? super T, ? extends V> c;
        public final int d;
        public final boolean e;
        public o84 m;
        public final AtomicBoolean C = new AtomicBoolean();
        public final Map<Object, b<K, V>> f = new ConcurrentHashMap();

        public a(wgb<? super hz6<K, V>> actual, im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = keySelector;
            this.c = valueSelector;
            this.d = bufferSize;
            this.e = delayError;
            lazySet(1);
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) F;
            }
            this.f.remove(k);
            if (decrementAndGet() == 0) {
                this.m.dispose();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.C.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.m.dispose();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.C.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f.values());
            this.f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            ArrayList arrayList = new ArrayList(this.f.values());
            this.f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onError(t);
            }
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            boolean z;
            try {
                K kApply = this.b.apply(t);
                Object obj = kApply != null ? kApply : F;
                b<K, V> bVarCreateWith = this.f.get(obj);
                if (bVarCreateWith != null) {
                    z = false;
                } else {
                    if (this.C.get()) {
                        return;
                    }
                    bVarCreateWith = b.createWith(kApply, this.d, this, this.e);
                    this.f.put(obj, bVarCreateWith);
                    getAndIncrement();
                    z = true;
                }
                try {
                    V vApply = this.c.apply(t);
                    Objects.requireNonNull(vApply, "The value supplied is null");
                    bVarCreateWith.onNext(vApply);
                    if (z) {
                        this.a.onNext(bVarCreateWith);
                        if (bVarCreateWith.b.d()) {
                            cancel(kApply);
                            bVarCreateWith.onComplete();
                        }
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.m.dispose();
                    if (z) {
                        this.a.onNext(bVarCreateWith);
                    }
                    onError(th);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.m.dispose();
                onError(th2);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.m, d)) {
                this.m = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<K, T> extends hz6<K, T> {
        public final c<T, K> b;

        public b(K key, c<T, K> state) {
            super(key);
            this.b = state;
        }

        public static <T, K> b<K, T> createWith(K key, int bufferSize, a<?, K, T> parent, boolean delayError) {
            return new b<>(key, new c(bufferSize, parent, key, delayError));
        }

        public void onComplete() {
            this.b.onComplete();
        }

        public void onError(Throwable e) {
            this.b.onError(e);
        }

        public void onNext(T t) {
            this.b.onNext(t);
        }

        @Override // defpackage.c4b
        public void subscribeActual(wgb<? super T> observer) {
            this.b.subscribe(observer);
        }
    }

    public static final class c<T, K> extends AtomicInteger implements o84, deb<T> {
        public static final int H = 0;
        public static final int L = 1;
        public static final int M = 2;
        public static final int N = 3;
        private static final long serialVersionUID = -3852313036005250360L;
        public final K a;
        public final tcf<T> b;
        public final a<?, K, T> c;
        public final boolean d;
        public volatile boolean e;
        public Throwable f;
        public final AtomicBoolean m = new AtomicBoolean();
        public final AtomicReference<wgb<? super T>> C = new AtomicReference<>();
        public final AtomicInteger F = new AtomicInteger();

        public c(int bufferSize, a<?, K, T> parent, K key, boolean delayError) {
            this.b = new tcf<>(bufferSize);
            this.c = parent;
            this.a = key;
            this.d = delayError;
        }

        public void a() {
            if ((this.F.get() & 2) == 0) {
                this.c.cancel(this.a);
            }
        }

        public boolean b(boolean d, boolean empty, wgb<? super T> a, boolean delayError) {
            if (this.m.get()) {
                this.b.clear();
                this.C.lazySet(null);
                a();
                return true;
            }
            if (!d) {
                return false;
            }
            if (delayError) {
                if (!empty) {
                    return false;
                }
                Throwable th = this.f;
                this.C.lazySet(null);
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f;
            if (th2 != null) {
                this.b.clear();
                this.C.lazySet(null);
                a.onError(th2);
                return true;
            }
            if (!empty) {
                return false;
            }
            this.C.lazySet(null);
            a.onComplete();
            return true;
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            tcf<T> tcfVar = this.b;
            boolean z = this.d;
            wgb<? super T> wgbVar = this.C.get();
            int iAddAndGet = 1;
            while (true) {
                if (wgbVar != null) {
                    while (true) {
                        boolean z2 = this.e;
                        T tPoll = tcfVar.poll();
                        boolean z3 = tPoll == null;
                        if (b(z2, z3, wgbVar, z)) {
                            return;
                        }
                        if (z3) {
                            break;
                        } else {
                            wgbVar.onNext(tPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (wgbVar == null) {
                    wgbVar = this.C.get();
                }
            }
        }

        public boolean d() {
            return this.F.get() == 0 && this.F.compareAndSet(0, 2);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.m.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.C.lazySet(null);
                a();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m.get();
        }

        public void onComplete() {
            this.e = true;
            c();
        }

        public void onError(Throwable e) {
            this.f = e;
            this.e = true;
            c();
        }

        public void onNext(T t) {
            this.b.offer(t);
            c();
        }

        @Override // defpackage.deb
        public void subscribe(wgb<? super T> observer) {
            int i;
            do {
                i = this.F.get();
                if ((i & 1) != 0) {
                    ur4.error(new IllegalStateException("Only one Observer allowed!"), observer);
                    return;
                }
            } while (!this.F.compareAndSet(i, i | 1));
            observer.onSubscribe(this);
            this.C.lazySet(observer);
            if (this.m.get()) {
                this.C.lazySet(null);
            } else {
                c();
            }
        }
    }

    public k9b(deb<T> source, im6<? super T, ? extends K> keySelector, im6<? super T, ? extends V> valueSelector, int bufferSize, boolean delayError) {
        super(source);
        this.b = keySelector;
        this.c = valueSelector;
        this.d = bufferSize;
        this.e = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super hz6<K, V>> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d, this.e));
    }
}
