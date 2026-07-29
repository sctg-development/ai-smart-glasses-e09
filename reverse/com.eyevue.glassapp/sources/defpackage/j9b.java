package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j9b<T, K, V> extends x3<T, iz6<K, V>> {
    public final fm6<? super T, ? extends K> b;
    public final fm6<? super T, ? extends V> c;
    public final int d;
    public final boolean e;

    public static final class a<T, K, V> extends AtomicInteger implements vgb<T>, p84 {
        public static final Object F = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        public final vgb<? super iz6<K, V>> a;
        public final fm6<? super T, ? extends K> b;
        public final fm6<? super T, ? extends V> c;
        public final int d;
        public final boolean e;
        public p84 m;
        public final AtomicBoolean C = new AtomicBoolean();
        public final Map<Object, b<K, V>> f = new ConcurrentHashMap();

        public a(vgb<? super iz6<K, V>> vgbVar, fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, int i, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = fm6Var2;
            this.d = i;
            this.e = z;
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

        @Override // defpackage.p84
        public void dispose() {
            if (this.C.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.m.dispose();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.C.get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f.values());
            this.f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f.values());
            this.f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onError(th);
            }
            this.a.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vgb
        public void onNext(T t) {
            try {
                K kApply = this.b.apply(t);
                Object obj = kApply != null ? kApply : F;
                b<K, V> bVar = this.f.get(obj);
                b bVar2 = bVar;
                if (bVar == false) {
                    if (this.C.get()) {
                        return;
                    }
                    b<K, V> bVarCreateWith = b.createWith(kApply, this.d, this, this.e);
                    this.f.put(obj, bVarCreateWith);
                    getAndIncrement();
                    this.a.onNext(bVarCreateWith);
                    bVar2 = bVarCreateWith;
                }
                try {
                    bVar2.onNext(d3b.requireNonNull(this.c.apply(t), "The value supplied is null"));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.m.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.m.dispose();
                onError(th2);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.m, p84Var)) {
                this.m = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<K, T> extends iz6<K, T> {
        public final c<T, K> b;

        public b(K k, c<T, K> cVar) {
            super(k);
            this.b = cVar;
        }

        public static <T, K> b<K, T> createWith(K k, int i, a<?, K, T> aVar, boolean z) {
            return new b<>(k, new c(i, aVar, k, z));
        }

        public void onComplete() {
            this.b.onComplete();
        }

        public void onError(Throwable th) {
            this.b.onError(th);
        }

        public void onNext(T t) {
            this.b.onNext(t);
        }

        @Override // io.reactivex.Observable
        public void subscribeActual(vgb<? super T> vgbVar) {
            this.b.subscribe(vgbVar);
        }
    }

    public static final class c<T, K> extends AtomicInteger implements p84, eeb<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        public final K a;
        public final ucf<T> b;
        public final a<?, K, T> c;
        public final boolean d;
        public volatile boolean e;
        public Throwable f;
        public final AtomicBoolean m = new AtomicBoolean();
        public final AtomicBoolean C = new AtomicBoolean();
        public final AtomicReference<vgb<? super T>> F = new AtomicReference<>();

        public c(int i, a<?, K, T> aVar, K k, boolean z) {
            this.b = new ucf<>(i);
            this.c = aVar;
            this.a = k;
            this.d = z;
        }

        public boolean a(boolean z, boolean z2, vgb<? super T> vgbVar, boolean z3) {
            if (this.m.get()) {
                this.b.clear();
                this.c.cancel(this.a);
                this.F.lazySet(null);
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.f;
                this.F.lazySet(null);
                if (th != null) {
                    vgbVar.onError(th);
                } else {
                    vgbVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f;
            if (th2 != null) {
                this.b.clear();
                this.F.lazySet(null);
                vgbVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.F.lazySet(null);
            vgbVar.onComplete();
            return true;
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            ucf<T> ucfVar = this.b;
            boolean z = this.d;
            vgb<? super T> vgbVar = this.F.get();
            int iAddAndGet = 1;
            while (true) {
                if (vgbVar != null) {
                    while (true) {
                        boolean z2 = this.e;
                        T tPoll = ucfVar.poll();
                        boolean z3 = tPoll == null;
                        if (a(z2, z3, vgbVar, z)) {
                            return;
                        }
                        if (z3) {
                            break;
                        } else {
                            vgbVar.onNext(tPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (vgbVar == null) {
                    vgbVar = this.F.get();
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.m.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.F.lazySet(null);
                this.c.cancel(this.a);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m.get();
        }

        public void onComplete() {
            this.e = true;
            b();
        }

        public void onError(Throwable th) {
            this.f = th;
            this.e = true;
            b();
        }

        public void onNext(T t) {
            this.b.offer(t);
            b();
        }

        @Override // defpackage.eeb
        public void subscribe(vgb<? super T> vgbVar) {
            if (!this.C.compareAndSet(false, true)) {
                vr4.error(new IllegalStateException("Only one Observer allowed!"), vgbVar);
                return;
            }
            vgbVar.onSubscribe(this);
            this.F.lazySet(vgbVar);
            if (this.m.get()) {
                this.F.lazySet(null);
            } else {
                b();
            }
        }
    }

    public j9b(eeb<T> eebVar, fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, int i, boolean z) {
        super(eebVar);
        this.b = fm6Var;
        this.c = fm6Var2;
        this.d = i;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super iz6<K, V>> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d, this.e));
    }
}
