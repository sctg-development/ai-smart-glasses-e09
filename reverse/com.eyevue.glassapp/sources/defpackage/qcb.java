package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qcb<T> extends qr2<T> implements t47<T> {
    public static final b e = new n();
    public final deb<T> a;
    public final AtomicReference<i<T>> b;
    public final b<T> c;
    public final deb<T> d;

    public static abstract class a<T> extends AtomicReference<f> implements g<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        public f a;
        public int b;
        public final boolean c;

        public a(boolean eagerTruncate) {
            this.c = eagerTruncate;
            f fVar = new f(null);
            this.a = fVar;
            set(fVar);
        }

        public final void a(f n) {
            this.a.set(n);
            this.a = n;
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
                if (k0b.isComplete(objG) || k0b.isError(objG)) {
                    return;
                } else {
                    collection.add((Object) k0b.getValue(objG));
                }
            }
        }

        public Object c(Object value) {
            return value;
        }

        @Override // qcb.g
        public final void complete() {
            a(new f(c(k0b.complete())));
            m();
        }

        public f d() {
            return get();
        }

        public boolean e() {
            Object obj = this.a.a;
            return obj != null && k0b.isComplete(g(obj));
        }

        @Override // qcb.g
        public final void error(Throwable e) {
            a(new f(c(k0b.error(e))));
            m();
        }

        public boolean f() {
            Object obj = this.a.a;
            return obj != null && k0b.isError(g(obj));
        }

        public Object g(Object value) {
            return value;
        }

        public final void h() {
            f fVar = get().get();
            this.b--;
            j(fVar);
        }

        public final void i(int n) {
            f fVar = get();
            while (n > 0) {
                fVar = fVar.get();
                n--;
                this.b--;
            }
            j(fVar);
            f fVar2 = get();
            if (fVar2.get() == null) {
                this.a = fVar2;
            }
        }

        public final void j(f n) {
            if (this.c) {
                f fVar = new f(null);
                fVar.lazySet(n.get());
                n = fVar;
            }
            set(n);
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

        @Override // qcb.g
        public final void next(T value) {
            a(new f(c(k0b.next(value))));
            l();
        }

        @Override // qcb.g
        public final void replay(d<T> output) {
            if (output.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarD = (f) output.a();
                if (fVarD == null) {
                    fVarD = d();
                    output.c = fVarD;
                }
                while (true) {
                    if (output.isDisposed()) {
                        output.c = null;
                        return;
                    }
                    f fVar = fVarD.get();
                    if (fVar != null) {
                        if (k0b.accept(g(fVar.a), output.b)) {
                            output.c = null;
                            return;
                        }
                        fVarD = fVar;
                    }
                }
                output.c = fVarD;
                iAddAndGet = output.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public interface b<T> {
        g<T> call();
    }

    public static final class c<R> implements tu2<o84> {
        public final chb<R> a;

        public c(chb<R> srw) {
            this.a = srw;
        }

        @Override // defpackage.tu2
        public void accept(o84 r) {
            this.a.setResource(r);
        }
    }

    public static final class d<T> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = 2728361546769921047L;
        public final i<T> a;
        public final wgb<? super T> b;
        public Object c;
        public volatile boolean d;

        public d(i<T> parent, wgb<? super T> child) {
            this.a = parent;
            this.b = child;
        }

        public <U> U a() {
            return (U) this.c;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.b(this);
            this.c = null;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }
    }

    public static final class e<R, U> extends c4b<R> {
        public final sqf<? extends qr2<U>> a;
        public final im6<? super c4b<U>, ? extends deb<R>> b;

        public e(sqf<? extends qr2<U>> connectableFactory, im6<? super c4b<U>, ? extends deb<R>> selector) {
            this.a = connectableFactory;
            this.b = selector;
        }

        @Override // defpackage.c4b
        public void subscribeActual(wgb<? super R> wgbVar) {
            try {
                qr2<U> qr2Var = this.a.get();
                Objects.requireNonNull(qr2Var, "The connectableFactory returned a null ConnectableObservable");
                qr2<U> qr2Var2 = qr2Var;
                deb<R> debVarApply = this.b.apply(qr2Var2);
                Objects.requireNonNull(debVarApply, "The selector returned a null ObservableSource");
                deb<R> debVar = debVarApply;
                chb chbVar = new chb(wgbVar);
                debVar.subscribe(chbVar);
                qr2Var2.connect(new c(chbVar));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, wgbVar);
            }
        }
    }

    public static final class f extends AtomicReference<f> {
        private static final long serialVersionUID = 245354315435971818L;
        public final Object a;

        public f(Object value) {
            this.a = value;
        }
    }

    public interface g<T> {
        void complete();

        void error(Throwable e);

        void next(T value);

        void replay(d<T> output);
    }

    public static final class h<T> implements b<T> {
        public final int a;
        public final boolean b;

        public h(int bufferSize, boolean eagerTruncate) {
            this.a = bufferSize;
            this.b = eagerTruncate;
        }

        @Override // qcb.b
        public g<T> call() {
            return new m(this.a, this.b);
        }
    }

    public static final class i<T> extends AtomicReference<o84> implements wgb<T>, o84 {
        public static final d[] f = new d[0];
        public static final d[] m = new d[0];
        private static final long serialVersionUID = -533785617179540163L;
        public final g<T> a;
        public boolean b;
        public final AtomicReference<d[]> c = new AtomicReference<>(f);
        public final AtomicBoolean d = new AtomicBoolean();
        public final AtomicReference<i<T>> e;

        public i(g<T> buffer, AtomicReference<i<T>> current) {
            this.a = buffer;
            this.e = current;
        }

        public boolean a(d<T> producer) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.c.get();
                if (dVarArr == m) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = producer;
            } while (!fra.a(this.c, dVarArr, dVarArr2));
            return true;
        }

        public void b(d<T> producer) {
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
                    } else if (dVarArr[i].equals(producer)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr2 = f;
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
            for (d<T> dVar : this.c.getAndSet(m)) {
                this.a.replay(dVar);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.set(m);
            fra.a(this.e, this, null);
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get() == m;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.complete();
            d();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.b) {
                dxd.onError(e);
                return;
            }
            this.b = true;
            this.a.error(e);
            d();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.b) {
                return;
            }
            this.a.next(t);
            c();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 p) {
            if (c94.setOnce(this, p)) {
                c();
            }
        }
    }

    public static final class j<T> implements deb<T> {
        public final AtomicReference<i<T>> a;
        public final b<T> b;

        public j(AtomicReference<i<T>> curr, b<T> bufferFactory) {
            this.a = curr;
            this.b = bufferFactory;
        }

        @Override // defpackage.deb
        public void subscribe(wgb<? super T> child) {
            i<T> iVar;
            while (true) {
                iVar = this.a.get();
                if (iVar != null) {
                    break;
                }
                i<T> iVar2 = new i<>(this.b.call(), this.a);
                if (fra.a(this.a, null, iVar2)) {
                    iVar = iVar2;
                    break;
                }
            }
            d<T> dVar = new d<>(iVar, child);
            child.onSubscribe(dVar);
            iVar.a(dVar);
            if (dVar.isDisposed()) {
                iVar.b(dVar);
            } else {
                iVar.a.replay(dVar);
            }
        }
    }

    public static final class k<T> implements b<T> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;

        public k(int bufferSize, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = bufferSize;
            this.b = maxAge;
            this.c = unit;
            this.d = scheduler;
            this.e = eagerTruncate;
        }

        @Override // qcb.b
        public g<T> call() {
            return new l(this.a, this.b, this.c, this.d, this.e);
        }
    }

    public static final class l<T> extends a<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        public final e6e d;
        public final long e;
        public final TimeUnit f;
        public final int m;

        public l(int limit, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            super(eagerTruncate);
            this.d = scheduler;
            this.m = limit;
            this.e = maxAge;
            this.f = unit;
        }

        @Override // qcb.a
        public Object c(Object value) {
            return new bcg(value, this.d.now(this.f), this.f);
        }

        @Override // qcb.a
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
                bcg bcgVar = (bcg) fVar2.a;
                if (k0b.isComplete(bcgVar.value()) || k0b.isError(bcgVar.value()) || bcgVar.time() > jNow) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // qcb.a
        public Object g(Object value) {
            return ((bcg) value).value();
        }

        @Override // qcb.a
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
                int i2 = this.b;
                if (i2 > 1) {
                    if (i2 <= this.m) {
                        if (((bcg) fVar2.a).time() > jNow) {
                            break;
                        }
                        i++;
                        this.b--;
                        fVar3 = fVar2.get();
                    } else {
                        i++;
                        this.b = i2 - 1;
                        fVar3 = fVar2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                j(fVar);
            }
        }

        @Override // qcb.a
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
                if (this.b <= 1 || ((bcg) fVar2.a).time() > jNow) {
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

        public m(int limit, boolean eagerTruncate) {
            super(eagerTruncate);
            this.d = limit;
        }

        @Override // qcb.a
        public void l() {
            if (this.b > this.d) {
                h();
            }
        }
    }

    public static final class n implements b<Object> {
        @Override // qcb.b
        public g<Object> call() {
            return new o(16);
        }
    }

    public static final class o<T> extends ArrayList<Object> implements g<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        public volatile int a;

        public o(int capacityHint) {
            super(capacityHint);
        }

        @Override // qcb.g
        public void complete() {
            add(k0b.complete());
            this.a++;
        }

        @Override // qcb.g
        public void error(Throwable e) {
            add(k0b.error(e));
            this.a++;
        }

        @Override // qcb.g
        public void next(T value) {
            add(k0b.next(value));
            this.a++;
        }

        @Override // qcb.g
        public void replay(d<T> output) {
            if (output.getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = output.b;
            int iAddAndGet = 1;
            while (!output.isDisposed()) {
                int i = this.a;
                Integer num = (Integer) output.a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i) {
                    if (k0b.accept(get(iIntValue), wgbVar) || output.isDisposed()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                output.c = Integer.valueOf(iIntValue);
                iAddAndGet = output.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    private qcb(deb<T> onSubscribe, deb<T> source, final AtomicReference<i<T>> current, final b<T> bufferFactory) {
        this.d = onSubscribe;
        this.a = source;
        this.b = current;
        this.c = bufferFactory;
    }

    public static <T> qr2<T> a(deb<T> source, final b<T> bufferFactory) {
        AtomicReference atomicReference = new AtomicReference();
        return dxd.onAssembly((qr2) new qcb(new j(atomicReference, bufferFactory), source, atomicReference, bufferFactory));
    }

    public static <T> qr2<T> create(deb<T> source, final int bufferSize, boolean eagerTruncate) {
        return bufferSize == Integer.MAX_VALUE ? createFrom(source) : a(source, new h(bufferSize, eagerTruncate));
    }

    public static <T> qr2<T> createFrom(deb<? extends T> source) {
        return a(source, e);
    }

    public static <U, R> c4b<R> multicastSelector(final sqf<? extends qr2<U>> connectableFactory, final im6<? super c4b<U>, ? extends deb<R>> selector) {
        return dxd.onAssembly(new e(connectableFactory, selector));
    }

    @Override // defpackage.qr2
    public void connect(tu2<? super o84> connection) {
        i<T> iVar;
        while (true) {
            iVar = this.b.get();
            if (iVar != null && !iVar.isDisposed()) {
                break;
            }
            i<T> iVar2 = new i<>(this.c.call(), this.b);
            if (fra.a(this.b, iVar, iVar2)) {
                iVar = iVar2;
                break;
            }
        }
        boolean z = !iVar.d.get() && iVar.d.compareAndSet(false, true);
        try {
            connection.accept(iVar);
            if (z) {
                this.a.subscribe(iVar);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (z) {
                iVar.d.compareAndSet(true, false);
            }
            fz4.throwIfFatal(th);
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.qr2
    public void reset() {
        i<T> iVar = this.b.get();
        if (iVar == null || !iVar.isDisposed()) {
            return;
        }
        fra.a(this.b, iVar, null);
    }

    @Override // defpackage.t47
    public deb<T> source() {
        return this.a;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.d.subscribe(observer);
    }

    public static <T> qr2<T> create(deb<T> source, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
        return create(source, maxAge, unit, scheduler, Integer.MAX_VALUE, eagerTruncate);
    }

    public static <T> qr2<T> create(deb<T> source, final long maxAge, final TimeUnit unit, final e6e scheduler, final int bufferSize, boolean eagerTruncate) {
        return a(source, new k(bufferSize, maxAge, unit, scheduler, eagerTruncate));
    }
}
