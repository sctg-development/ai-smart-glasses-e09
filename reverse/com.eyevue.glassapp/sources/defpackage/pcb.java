package defpackage;

import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pcb<T> extends rr2<T> implements u47<T>, dnd {
    public static final b e = new o();
    public final eeb<T> a;
    public final AtomicReference<j<T>> b;
    public final b<T> c;
    public final eeb<T> d;

    public static abstract class a<T> extends AtomicReference<f> implements h<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        public f a;
        public int b;

        public a() {
            f fVar = new f(null);
            this.a = fVar;
            set(fVar);
        }

        public final void a(f fVar) {
            this.a.set(fVar);
            this.a = fVar;
            this.b++;
        }

        public final void b(Collection<? super T> collection) {
            f fVarD = d();
            while (true) {
                fVarD = fVarD.get();
                if (fVarD == null) {
                    return;
                }
                Object objG = g(fVarD.a);
                if (j0b.isComplete(objG) || j0b.isError(objG)) {
                    return;
                } else {
                    collection.add((Object) j0b.getValue(objG));
                }
            }
        }

        public Object c(Object obj) {
            return obj;
        }

        @Override // pcb.h
        public final void complete() {
            a(new f(c(j0b.complete())));
            m();
        }

        public f d() {
            return get();
        }

        public boolean e() {
            Object obj = this.a.a;
            return obj != null && j0b.isComplete(g(obj));
        }

        @Override // pcb.h
        public final void error(Throwable th) {
            a(new f(c(j0b.error(th))));
            m();
        }

        public boolean f() {
            Object obj = this.a.a;
            return obj != null && j0b.isError(g(obj));
        }

        public Object g(Object obj) {
            return obj;
        }

        public final void h() {
            f fVar = get().get();
            this.b--;
            j(fVar);
        }

        public final void i(int i) {
            f fVar = get();
            while (i > 0) {
                fVar = fVar.get();
                i--;
                this.b--;
            }
            j(fVar);
            f fVar2 = get();
            if (fVar2.get() == null) {
                this.a = fVar2;
            }
        }

        public final void j(f fVar) {
            set(fVar);
        }

        public final void k() {
            f fVar = get();
            if (fVar.a != null) {
                f fVar2 = new f(null);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }

        public abstract void l();

        public void m() {
            k();
        }

        @Override // pcb.h
        public final void next(T t) {
            a(new f(c(j0b.next(t))));
            l();
        }

        @Override // pcb.h
        public final void replay(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarD = (f) dVar.a();
                if (fVarD == null) {
                    fVarD = d();
                    dVar.c = fVarD;
                }
                while (true) {
                    if (dVar.isDisposed()) {
                        dVar.c = null;
                        return;
                    }
                    f fVar = fVarD.get();
                    if (fVar != null) {
                        if (j0b.accept(g(fVar.a), dVar.b)) {
                            dVar.c = null;
                            return;
                        }
                        fVarD = fVar;
                    }
                }
                dVar.c = fVarD;
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public interface b<T> {
        h<T> call();
    }

    public static final class c<R> implements su2<p84> {
        public final dhb<R> a;

        public c(dhb<R> dhbVar) {
            this.a = dhbVar;
        }

        @Override // defpackage.su2
        public void accept(p84 p84Var) {
            this.a.setResource(p84Var);
        }
    }

    public static final class d<T> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = 2728361546769921047L;
        public final j<T> a;
        public final vgb<? super T> b;
        public Object c;
        public volatile boolean d;

        public d(j<T> jVar, vgb<? super T> vgbVar) {
            this.a = jVar;
            this.b = vgbVar;
        }

        public <U> U a() {
            return (U) this.c;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.b(this);
            this.c = null;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d;
        }
    }

    public static final class e<R, U> extends Observable<R> {
        public final Callable<? extends rr2<U>> a;
        public final fm6<? super Observable<U>, ? extends eeb<R>> b;

        public e(Callable<? extends rr2<U>> callable, fm6<? super Observable<U>, ? extends eeb<R>> fm6Var) {
            this.a = callable;
            this.b = fm6Var;
        }

        @Override // io.reactivex.Observable
        public void subscribeActual(vgb<? super R> vgbVar) {
            try {
                rr2 rr2Var = (rr2) d3b.requireNonNull(this.a.call(), "The connectableFactory returned a null ConnectableObservable");
                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(rr2Var), "The selector returned a null ObservableSource");
                dhb dhbVar = new dhb(vgbVar);
                eebVar.subscribe(dhbVar);
                rr2Var.connect(new c(dhbVar));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, vgbVar);
            }
        }
    }

    public static final class f extends AtomicReference<f> {
        private static final long serialVersionUID = 245354315435971818L;
        public final Object a;

        public f(Object obj) {
            this.a = obj;
        }
    }

    public static final class g<T> extends rr2<T> {
        public final rr2<T> a;
        public final Observable<T> b;

        public g(rr2<T> rr2Var, Observable<T> observable) {
            this.a = rr2Var;
            this.b = observable;
        }

        @Override // defpackage.rr2
        public void connect(su2<? super p84> su2Var) {
            this.a.connect(su2Var);
        }

        @Override // io.reactivex.Observable
        public void subscribeActual(vgb<? super T> vgbVar) {
            this.b.subscribe(vgbVar);
        }
    }

    public interface h<T> {
        void complete();

        void error(Throwable th);

        void next(T t);

        void replay(d<T> dVar);
    }

    public static final class i<T> implements b<T> {
        public final int a;

        public i(int i) {
            this.a = i;
        }

        @Override // pcb.b
        public h<T> call() {
            return new n(this.a);
        }
    }

    public static final class j<T> extends AtomicReference<p84> implements vgb<T>, p84 {
        public static final d[] e = new d[0];
        public static final d[] f = new d[0];
        private static final long serialVersionUID = -533785617179540163L;
        public final h<T> a;
        public boolean b;
        public final AtomicReference<d[]> c = new AtomicReference<>(e);
        public final AtomicBoolean d = new AtomicBoolean();

        public j(h<T> hVar) {
            this.a = hVar;
        }

        public boolean a(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.c.get();
                if (dVarArr == f) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!fra.a(this.c, dVarArr, dVarArr2));
            return true;
        }

        public void b(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.c.get();
                int length = dVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (dVarArr[i].equals(dVar)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr2 = e;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i);
                    System.arraycopy(dVarArr, i + 1, dVarArr3, i, (length - i) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!fra.a(this.c, dVarArr, dVarArr2));
        }

        public void c() {
            for (d<T> dVar : this.c.get()) {
                this.a.replay(dVar);
            }
        }

        public void d() {
            for (d<T> dVar : this.c.getAndSet(f)) {
                this.a.replay(dVar);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.set(f);
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == f;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.complete();
            d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.b) {
                exd.onError(th);
                return;
            }
            this.b = true;
            this.a.error(th);
            d();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.b) {
                return;
            }
            this.a.next(t);
            c();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                c();
            }
        }
    }

    public static final class k<T> implements eeb<T> {
        public final AtomicReference<j<T>> a;
        public final b<T> b;

        public k(AtomicReference<j<T>> atomicReference, b<T> bVar) {
            this.a = atomicReference;
            this.b = bVar;
        }

        @Override // defpackage.eeb
        public void subscribe(vgb<? super T> vgbVar) {
            j<T> jVar;
            while (true) {
                jVar = this.a.get();
                if (jVar != null) {
                    break;
                }
                j<T> jVar2 = new j<>(this.b.call());
                if (fra.a(this.a, null, jVar2)) {
                    jVar = jVar2;
                    break;
                }
            }
            d<T> dVar = new d<>(jVar, vgbVar);
            vgbVar.onSubscribe(dVar);
            jVar.a(dVar);
            if (dVar.isDisposed()) {
                jVar.b(dVar);
            } else {
                jVar.a.replay(dVar);
            }
        }
    }

    public static final class l<T> implements b<T> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;

        public l(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = i;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        @Override // pcb.b
        public h<T> call() {
            return new m(this.a, this.b, this.c, this.d);
        }
    }

    public static final class m<T> extends a<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        public final d6e c;
        public final long d;
        public final TimeUnit e;
        public final int f;

        public m(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.c = d6eVar;
            this.f = i;
            this.d = j;
            this.e = timeUnit;
        }

        @Override // pcb.a
        public Object c(Object obj) {
            return new acg(obj, this.c.now(this.e), this.e);
        }

        @Override // pcb.a
        public f d() {
            f fVar;
            long jNow = this.c.now(this.e) - this.d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                acg acgVar = (acg) fVar2.a;
                if (j0b.isComplete(acgVar.value()) || j0b.isError(acgVar.value()) || acgVar.time() > jNow) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // pcb.a
        public Object g(Object obj) {
            return ((acg) obj).value();
        }

        @Override // pcb.a
        public void l() {
            f fVar;
            long jNow = this.c.now(this.e) - this.d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                int i2 = this.b;
                if (i2 > this.f && i2 > 1) {
                    i++;
                    this.b = i2 - 1;
                    fVar3 = fVar2.get();
                } else {
                    if (((acg) fVar2.a).time() > jNow) {
                        break;
                    }
                    i++;
                    this.b--;
                    fVar3 = fVar2.get();
                }
            }
            if (i != 0) {
                j(fVar);
            }
        }

        @Override // pcb.a
        public void m() {
            f fVar;
            long jNow = this.c.now(this.e) - this.d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || this.b <= 1 || ((acg) fVar2.a).time() > jNow) {
                    break;
                }
                i++;
                this.b--;
                fVar3 = fVar2.get();
            }
            if (i != 0) {
                j(fVar);
            }
        }
    }

    public static final class n<T> extends a<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        public final int c;

        public n(int i) {
            this.c = i;
        }

        @Override // pcb.a
        public void l() {
            if (this.b > this.c) {
                h();
            }
        }
    }

    public static final class o implements b<Object> {
        @Override // pcb.b
        public h<Object> call() {
            return new p(16);
        }
    }

    public static final class p<T> extends ArrayList<Object> implements h<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        public volatile int a;

        public p(int i) {
            super(i);
        }

        @Override // pcb.h
        public void complete() {
            add(j0b.complete());
            this.a++;
        }

        @Override // pcb.h
        public void error(Throwable th) {
            add(j0b.error(th));
            this.a++;
        }

        @Override // pcb.h
        public void next(T t) {
            add(j0b.next(t));
            this.a++;
        }

        @Override // pcb.h
        public void replay(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            vgb<? super T> vgbVar = dVar.b;
            int iAddAndGet = 1;
            while (!dVar.isDisposed()) {
                int i = this.a;
                Integer num = (Integer) dVar.a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i) {
                    if (j0b.accept(get(iIntValue), vgbVar) || dVar.isDisposed()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                dVar.c = Integer.valueOf(iIntValue);
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    private pcb(eeb<T> eebVar, eeb<T> eebVar2, AtomicReference<j<T>> atomicReference, b<T> bVar) {
        this.d = eebVar;
        this.a = eebVar2;
        this.b = atomicReference;
        this.c = bVar;
    }

    public static <T> rr2<T> a(eeb<T> eebVar, b<T> bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return exd.onAssembly((rr2) new pcb(new k(atomicReference, bVar), eebVar, atomicReference, bVar));
    }

    public static <T> rr2<T> create(eeb<T> eebVar, int i2) {
        return i2 == Integer.MAX_VALUE ? createFrom(eebVar) : a(eebVar, new i(i2));
    }

    public static <T> rr2<T> createFrom(eeb<? extends T> eebVar) {
        return a(eebVar, e);
    }

    public static <U, R> Observable<R> multicastSelector(Callable<? extends rr2<U>> callable, fm6<? super Observable<U>, ? extends eeb<R>> fm6Var) {
        return exd.onAssembly(new e(callable, fm6Var));
    }

    public static <T> rr2<T> observeOn(rr2<T> rr2Var, d6e d6eVar) {
        return exd.onAssembly((rr2) new g(rr2Var, rr2Var.observeOn(d6eVar)));
    }

    @Override // defpackage.rr2
    public void connect(su2<? super p84> su2Var) {
        j<T> jVar;
        while (true) {
            jVar = this.b.get();
            if (jVar != null && !jVar.isDisposed()) {
                break;
            }
            j<T> jVar2 = new j<>(this.c.call());
            if (fra.a(this.b, jVar, jVar2)) {
                jVar = jVar2;
                break;
            }
        }
        boolean z = !jVar.d.get() && jVar.d.compareAndSet(false, true);
        try {
            su2Var.accept(jVar);
            if (z) {
                this.a.subscribe(jVar);
            }
        } catch (Throwable th) {
            if (z) {
                jVar.d.compareAndSet(true, false);
            }
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.dnd
    public void resetIf(p84 p84Var) {
        fra.a(this.b, (j) p84Var, null);
    }

    @Override // defpackage.u47
    public eeb<T> source() {
        return this.a;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.d.subscribe(vgbVar);
    }

    public static <T> rr2<T> create(eeb<T> eebVar, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return create(eebVar, j2, timeUnit, d6eVar, Integer.MAX_VALUE);
    }

    public static <T> rr2<T> create(eeb<T> eebVar, long j2, TimeUnit timeUnit, d6e d6eVar, int i2) {
        return a(eebVar, new l(i2, j2, timeUnit, d6eVar));
    }
}
