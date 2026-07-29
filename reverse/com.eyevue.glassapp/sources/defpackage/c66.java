package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c66<T> extends pr2<T> implements w47<T>, dnd {
    public static final Callable f = new c();
    public final ww5<T> b;
    public final AtomicReference<j<T>> c;
    public final Callable<? extends g<T>> d;
    public final p1d<T> e;

    public static class a<T> extends AtomicReference<f> implements g<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        public f a;
        public int b;
        public long c;

        public a() {
            f fVar = new f(null, 0L);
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

        @Override // c66.g
        public final void complete() {
            Object objC = c(j0b.complete());
            long j = this.c + 1;
            this.c = j;
            a(new f(objC, j));
            m();
        }

        public f d() {
            return get();
        }

        public boolean e() {
            Object obj = this.a.a;
            return obj != null && j0b.isComplete(g(obj));
        }

        @Override // c66.g
        public final void error(Throwable th) {
            Object objC = c(j0b.error(th));
            long j = this.c + 1;
            this.c = j;
            a(new f(objC, j));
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
            if (fVar == null) {
                throw new IllegalStateException("Empty list!");
            }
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
                f fVar2 = new f(null, 0L);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }

        public void l() {
        }

        public void m() {
            k();
        }

        @Override // c66.g
        public final void next(T t) {
            Object objC = c(j0b.next(t));
            long j = this.c + 1;
            this.c = j;
            a(new f(objC, j));
            l();
        }

        @Override // c66.g
        public final void replay(d<T> dVar) {
            f fVar;
            synchronized (dVar) {
                try {
                    if (dVar.e) {
                        dVar.f = true;
                        return;
                    }
                    dVar.e = true;
                    while (!dVar.isDisposed()) {
                        long j = dVar.get();
                        boolean z = j == Long.MAX_VALUE;
                        f fVarD = (f) dVar.a();
                        if (fVarD == null) {
                            fVarD = d();
                            dVar.c = fVarD;
                            xm0.add(dVar.d, fVarD.b);
                        }
                        long j2 = 0;
                        while (j != 0 && (fVar = fVarD.get()) != null) {
                            Object objG = g(fVar.a);
                            try {
                                if (j0b.accept(objG, dVar.b)) {
                                    dVar.c = null;
                                    return;
                                }
                                j2++;
                                j--;
                                if (dVar.isDisposed()) {
                                    dVar.c = null;
                                    return;
                                }
                                fVarD = fVar;
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                dVar.c = null;
                                dVar.dispose();
                                if (j0b.isError(objG) || j0b.isComplete(objG)) {
                                    return;
                                }
                                dVar.b.onError(th);
                                return;
                            }
                        }
                        if (j2 != 0) {
                            dVar.c = fVarD;
                            if (!z) {
                                dVar.produced(j2);
                            }
                        }
                        synchronized (dVar) {
                            try {
                                if (!dVar.f) {
                                    dVar.e = false;
                                    return;
                                }
                                dVar.f = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    dVar.c = null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static final class b<T> extends pr2<T> {
        public final pr2<T> b;
        public final ww5<T> c;

        public b(pr2<T> pr2Var, ww5<T> ww5Var) {
            this.b = pr2Var;
            this.c = ww5Var;
        }

        @Override // defpackage.pr2
        public void connect(su2<? super p84> su2Var) {
            this.b.connect(su2Var);
        }

        @Override // defpackage.ww5
        public void subscribeActual(oof<? super T> oofVar) {
            this.c.subscribe(oofVar);
        }
    }

    public static final class c implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return new n(16);
        }
    }

    public static final class d<T> extends AtomicLong implements vof, p84 {
        public static final long m = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        public final j<T> a;
        public final oof<? super T> b;
        public Object c;
        public final AtomicLong d = new AtomicLong();
        public boolean e;
        public boolean f;

        public d(j<T> jVar, oof<? super T> oofVar) {
            this.a = jVar;
            this.b = oofVar;
        }

        public <U> U a() {
            return (U) this.c;
        }

        @Override // defpackage.vof
        public void cancel() {
            dispose();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.a.c(this);
                this.a.b();
                this.c = null;
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        public long produced(long j) {
            return xm0.producedCancel(this, j);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (!cpf.validate(j) || xm0.addCancel(this, j) == Long.MIN_VALUE) {
                return;
            }
            xm0.add(this.d, j);
            this.a.b();
            this.a.a.replay(this);
        }
    }

    public static final class e<R, U> extends ww5<R> {
        public final Callable<? extends pr2<U>> b;
        public final fm6<? super ww5<U>, ? extends p1d<R>> c;

        public final class a implements su2<p84> {
            public final uof<R> a;

            public a(uof<R> uofVar) {
                this.a = uofVar;
            }

            @Override // defpackage.su2
            public void accept(p84 p84Var) {
                this.a.setResource(p84Var);
            }
        }

        public e(Callable<? extends pr2<U>> callable, fm6<? super ww5<U>, ? extends p1d<R>> fm6Var) {
            this.b = callable;
            this.c = fm6Var;
        }

        @Override // defpackage.ww5
        public void subscribeActual(oof<? super R> oofVar) {
            try {
                pr2 pr2Var = (pr2) d3b.requireNonNull(this.b.call(), "The connectableFactory returned null");
                try {
                    p1d p1dVar = (p1d) d3b.requireNonNull(this.c.apply(pr2Var), "The selector returned a null Publisher");
                    uof uofVar = new uof(oofVar);
                    p1dVar.subscribe(uofVar);
                    pr2Var.connect(new a(uofVar));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    ps4.error(th, oofVar);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                ps4.error(th2, oofVar);
            }
        }
    }

    public static final class f extends AtomicReference<f> {
        private static final long serialVersionUID = 245354315435971818L;
        public final Object a;
        public final long b;

        public f(Object obj, long j) {
            this.a = obj;
            this.b = j;
        }
    }

    public interface g<T> {
        void complete();

        void error(Throwable th);

        void next(T t);

        void replay(d<T> dVar);
    }

    public static final class h<T> implements Callable<g<T>> {
        public final int a;

        public h(int i) {
            this.a = i;
        }

        @Override // java.util.concurrent.Callable
        public g<T> call() {
            return new m(this.a);
        }
    }

    public static final class i<T> implements p1d<T> {
        public final AtomicReference<j<T>> a;
        public final Callable<? extends g<T>> b;

        public i(AtomicReference<j<T>> atomicReference, Callable<? extends g<T>> callable) {
            this.a = atomicReference;
            this.b = callable;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> oofVar) {
            j<T> jVar;
            while (true) {
                jVar = this.a.get();
                if (jVar != null) {
                    break;
                }
                try {
                    j<T> jVar2 = new j<>(this.b.call());
                    if (fra.a(this.a, null, jVar2)) {
                        jVar = jVar2;
                        break;
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    ps4.error(th, oofVar);
                    return;
                }
            }
            d<T> dVar = new d<>(jVar, oofVar);
            oofVar.onSubscribe(dVar);
            jVar.a(dVar);
            if (dVar.isDisposed()) {
                jVar.c(dVar);
            } else {
                jVar.b();
                jVar.a.replay(dVar);
            }
        }
    }

    public static final class j<T> extends AtomicReference<vof> implements v76<T>, p84 {
        public static final d[] C = new d[0];
        public static final d[] F = new d[0];
        private static final long serialVersionUID = 7224554242710036740L;
        public final g<T> a;
        public boolean b;
        public long f;
        public long m;
        public final AtomicInteger e = new AtomicInteger();
        public final AtomicReference<d<T>[]> c = new AtomicReference<>(C);
        public final AtomicBoolean d = new AtomicBoolean();

        public j(g<T> gVar) {
            this.a = gVar;
        }

        public boolean a(d<T> dVar) {
            d<T>[] dVarArr;
            d[] dVarArr2;
            dVar.getClass();
            do {
                dVarArr = this.c.get();
                if (dVarArr == F) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!fra.a(this.c, dVarArr, dVarArr2));
            return true;
        }

        public void b() {
            if (this.e.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!isDisposed()) {
                d<T>[] dVarArr = this.c.get();
                long j = this.f;
                long jMax = j;
                for (d<T> dVar : dVarArr) {
                    jMax = Math.max(jMax, dVar.d.get());
                }
                long j2 = this.m;
                vof vofVar = get();
                long j3 = jMax - j;
                if (j3 != 0) {
                    this.f = jMax;
                    if (vofVar == null) {
                        long j4 = j2 + j3;
                        if (j4 < 0) {
                            j4 = Long.MAX_VALUE;
                        }
                        this.m = j4;
                    } else if (j2 != 0) {
                        this.m = 0L;
                        vofVar.request(j2 + j3);
                    } else {
                        vofVar.request(j3);
                    }
                } else if (j2 != 0 && vofVar != null) {
                    this.m = 0L;
                    vofVar.request(j2);
                }
                iAddAndGet = this.e.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void c(d<T> dVar) {
            d<T>[] dVarArr;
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
                    dVarArr2 = C;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i);
                    System.arraycopy(dVarArr, i + 1, dVarArr3, i, (length - i) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!fra.a(this.c, dVarArr, dVarArr2));
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.set(F);
            cpf.cancel(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == F;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.complete();
            for (d<T> dVar : this.c.getAndSet(F)) {
                this.a.replay(dVar);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.b) {
                exd.onError(th);
                return;
            }
            this.b = true;
            this.a.error(th);
            for (d<T> dVar : this.c.getAndSet(F)) {
                this.a.replay(dVar);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b) {
                return;
            }
            this.a.next(t);
            for (d<T> dVar : this.c.get()) {
                this.a.replay(dVar);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this, vofVar)) {
                b();
                for (d<T> dVar : this.c.get()) {
                    this.a.replay(dVar);
                }
            }
        }
    }

    public static final class k<T> implements Callable<g<T>> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;

        public k(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = i;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        @Override // java.util.concurrent.Callable
        public g<T> call() {
            return new l(this.a, this.b, this.c, this.d);
        }
    }

    public static final class l<T> extends a<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        public final d6e d;
        public final long e;
        public final TimeUnit f;
        public final int m;

        public l(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.d = d6eVar;
            this.m = i;
            this.e = j;
            this.f = timeUnit;
        }

        @Override // c66.a
        public Object c(Object obj) {
            return new acg(obj, this.d.now(this.f), this.f);
        }

        @Override // c66.a
        public f d() {
            f fVar;
            long jNow = this.d.now(this.f) - this.e;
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

        @Override // c66.a
        public Object g(Object obj) {
            return ((acg) obj).value();
        }

        @Override // c66.a
        public void l() {
            f fVar;
            long jNow = this.d.now(this.f) - this.e;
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
                if (i2 > this.m && i2 > 1) {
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

        @Override // c66.a
        public void m() {
            f fVar;
            long jNow = this.d.now(this.f) - this.e;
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

    public static final class m<T> extends a<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        public final int d;

        public m(int i) {
            this.d = i;
        }

        @Override // c66.a
        public void l() {
            if (this.b > this.d) {
                h();
            }
        }
    }

    public static final class n<T> extends ArrayList<Object> implements g<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        public volatile int a;

        public n(int i) {
            super(i);
        }

        @Override // c66.g
        public void complete() {
            add(j0b.complete());
            this.a++;
        }

        @Override // c66.g
        public void error(Throwable th) {
            add(j0b.error(th));
            this.a++;
        }

        @Override // c66.g
        public void next(T t) {
            add(j0b.next(t));
            this.a++;
        }

        @Override // c66.g
        public void replay(d<T> dVar) {
            synchronized (dVar) {
                try {
                    if (dVar.e) {
                        dVar.f = true;
                        return;
                    }
                    dVar.e = true;
                    oof<? super T> oofVar = dVar.b;
                    while (!dVar.isDisposed()) {
                        int i = this.a;
                        Integer num = (Integer) dVar.a();
                        int iIntValue = num != null ? num.intValue() : 0;
                        long j = dVar.get();
                        long j2 = j;
                        long j3 = 0;
                        while (j2 != 0 && iIntValue < i) {
                            Object obj = get(iIntValue);
                            try {
                                if (j0b.accept(obj, oofVar) || dVar.isDisposed()) {
                                    return;
                                }
                                iIntValue++;
                                j2--;
                                j3++;
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                dVar.dispose();
                                if (j0b.isError(obj) || j0b.isComplete(obj)) {
                                    return;
                                }
                                oofVar.onError(th);
                                return;
                            }
                        }
                        if (j3 != 0) {
                            dVar.c = Integer.valueOf(iIntValue);
                            if (j != Long.MAX_VALUE) {
                                dVar.produced(j3);
                            }
                        }
                        synchronized (dVar) {
                            try {
                                if (!dVar.f) {
                                    dVar.e = false;
                                    return;
                                }
                                dVar.f = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private c66(p1d<T> p1dVar, ww5<T> ww5Var, AtomicReference<j<T>> atomicReference, Callable<? extends g<T>> callable) {
        this.e = p1dVar;
        this.b = ww5Var;
        this.c = atomicReference;
        this.d = callable;
    }

    public static <T> pr2<T> b(ww5<T> ww5Var, Callable<? extends g<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return exd.onAssembly((pr2) new c66(new i(atomicReference, callable), ww5Var, atomicReference, callable));
    }

    public static <T> pr2<T> create(ww5<T> ww5Var, int i2) {
        return i2 == Integer.MAX_VALUE ? createFrom(ww5Var) : b(ww5Var, new h(i2));
    }

    public static <T> pr2<T> createFrom(ww5<? extends T> ww5Var) {
        return b(ww5Var, f);
    }

    public static <U, R> ww5<R> multicastSelector(Callable<? extends pr2<U>> callable, fm6<? super ww5<U>, ? extends p1d<R>> fm6Var) {
        return new e(callable, fm6Var);
    }

    public static <T> pr2<T> observeOn(pr2<T> pr2Var, d6e d6eVar) {
        return exd.onAssembly((pr2) new b(pr2Var, pr2Var.observeOn(d6eVar)));
    }

    @Override // defpackage.pr2
    public void connect(su2<? super p84> su2Var) {
        j<T> jVar;
        while (true) {
            jVar = this.c.get();
            if (jVar != null && !jVar.isDisposed()) {
                break;
            }
            try {
                j<T> jVar2 = new j<>(this.d.call());
                if (fra.a(this.c, jVar, jVar2)) {
                    jVar = jVar2;
                    break;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                throw az4.wrapOrThrow(th);
            }
        }
        boolean z = !jVar.d.get() && jVar.d.compareAndSet(false, true);
        try {
            su2Var.accept(jVar);
            if (z) {
                this.b.subscribe((v76) jVar);
            }
        } catch (Throwable th2) {
            if (z) {
                jVar.d.compareAndSet(true, false);
            }
            ez4.throwIfFatal(th2);
            throw az4.wrapOrThrow(th2);
        }
    }

    @Override // defpackage.dnd
    public void resetIf(p84 p84Var) {
        fra.a(this.c, (j) p84Var, null);
    }

    @Override // defpackage.w47
    public p1d<T> source() {
        return this.b;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.e.subscribe(oofVar);
    }

    public static <T> pr2<T> create(ww5<T> ww5Var, long j2, TimeUnit timeUnit, d6e d6eVar) {
        return create(ww5Var, j2, timeUnit, d6eVar, Integer.MAX_VALUE);
    }

    public static <T> pr2<T> create(ww5<T> ww5Var, long j2, TimeUnit timeUnit, d6e d6eVar, int i2) {
        return b(ww5Var, new k(i2, j2, timeUnit, d6eVar));
    }
}
