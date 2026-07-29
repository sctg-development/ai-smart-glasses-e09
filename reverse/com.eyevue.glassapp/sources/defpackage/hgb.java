package defpackage;

import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hgb<T, B, V> extends x3<T, Observable<T>> {
    public final eeb<B> b;
    public final fm6<? super B, ? extends eeb<V>> c;
    public final int d;

    public static final class a<T, V> extends j94<V> {
        public final c<T, ?, V> b;
        public final i1h<T> c;
        public boolean d;

        public a(c<T, ?, V> cVar, i1h<T> i1hVar) {
            this.b = cVar;
            this.c = i1hVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.c(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.b.f(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(V v) {
            dispose();
            onComplete();
        }
    }

    public static final class b<T, B> extends j94<B> {
        public final c<T, B, ?> b;

        public b(c<T, B, ?> cVar) {
            this.b = cVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.f(th);
        }

        @Override // defpackage.vgb
        public void onNext(B b) {
            this.b.g(b);
        }
    }

    public static final class c<T, B, V> extends q4d<T, Object, Observable<T>> implements p84 {
        public final fm6<? super B, ? extends eeb<V>> A1;
        public final int B1;
        public final xm2 C1;
        public p84 D1;
        public final AtomicReference<p84> E1;
        public final List<i1h<T>> F1;
        public final AtomicLong G1;
        public final AtomicBoolean H1;
        public final eeb<B> z1;

        public c(vgb<? super Observable<T>> vgbVar, eeb<B> eebVar, fm6<? super B, ? extends eeb<V>> fm6Var, int i) {
            super(vgbVar, new cla());
            this.E1 = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.G1 = atomicLong;
            this.H1 = new AtomicBoolean();
            this.z1 = eebVar;
            this.A1 = fm6Var;
            this.B1 = i;
            this.C1 = new xm2();
            this.F1 = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // defpackage.q4d, defpackage.vbb
        public void accept(vgb<? super Observable<T>> vgbVar, Object obj) {
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void c(a<T, V> aVar) {
            this.C1.delete(aVar);
            this.v1.offer((U) new d(aVar.c, null));
            if (enter()) {
                e();
            }
        }

        public void d() {
            this.C1.dispose();
            d94.dispose(this.E1);
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.H1.compareAndSet(false, true)) {
                d94.dispose(this.E1);
                if (this.G1.decrementAndGet() == 0) {
                    this.D1.dispose();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void e() {
            cla claVar = (cla) this.v1;
            vgb<? super V> vgbVar = this.u1;
            List<i1h<T>> list = this.F1;
            int iLeave = 1;
            while (true) {
                boolean z = this.x1;
                Object objPoll = claVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    d();
                    Throwable th = this.y1;
                    if (th != null) {
                        Iterator<i1h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<i1h<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z2) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    i1h<T> i1hVar = dVar.a;
                    if (i1hVar != null) {
                        if (list.remove(i1hVar)) {
                            dVar.a.onComplete();
                            if (this.G1.decrementAndGet() == 0) {
                                d();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.H1.get()) {
                        i1h<T> i1hVarCreate = i1h.create(this.B1);
                        list.add(i1hVarCreate);
                        vgbVar.onNext(i1hVarCreate);
                        try {
                            eeb eebVar = (eeb) d3b.requireNonNull(this.A1.apply(dVar.b), "The ObservableSource supplied is null");
                            a aVar = new a(this, i1hVarCreate);
                            if (this.C1.add(aVar)) {
                                this.G1.getAndIncrement();
                                eebVar.subscribe(aVar);
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            this.H1.set(true);
                            vgbVar.onError(th2);
                        }
                    }
                } else {
                    Iterator<i1h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(j0b.getValue(objPoll));
                    }
                }
            }
        }

        public void f(Throwable th) {
            this.D1.dispose();
            this.C1.dispose();
            onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void g(B b) {
            this.v1.offer((U) new d(null, b));
            if (enter()) {
                e();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.H1.get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.x1) {
                return;
            }
            this.x1 = true;
            if (enter()) {
                e();
            }
            if (this.G1.decrementAndGet() == 0) {
                this.C1.dispose();
            }
            this.u1.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.x1) {
                exd.onError(th);
                return;
            }
            this.y1 = th;
            this.x1 = true;
            if (enter()) {
                e();
            }
            if (this.G1.decrementAndGet() == 0) {
                this.C1.dispose();
            }
            this.u1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (fastEnter()) {
                Iterator<i1h<T>> it = this.F1.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.v1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            e();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.D1, p84Var)) {
                this.D1 = p84Var;
                this.u1.onSubscribe(this);
                if (this.H1.get()) {
                    return;
                }
                b bVar = new b(this);
                if (fra.a(this.E1, null, bVar)) {
                    this.z1.subscribe(bVar);
                }
            }
        }
    }

    public static final class d<T, B> {
        public final i1h<T> a;
        public final B b;

        public d(i1h<T> i1hVar, B b) {
            this.a = i1hVar;
            this.b = b;
        }
    }

    public hgb(eeb<T> eebVar, eeb<B> eebVar2, fm6<? super B, ? extends eeb<V>> fm6Var, int i) {
        super(eebVar);
        this.b = eebVar2;
        this.c = fm6Var;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Observable<T>> vgbVar) {
        this.a.subscribe(new c(new pie(vgbVar), this.b, this.c, this.d));
    }
}
