package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class pgb<T, R> extends x3<T, R> {

    @g1b
    public final eeb<?>[] b;

    @g1b
    public final Iterable<? extends eeb<?>> c;

    @hya
    public final fm6<? super Object[], R> d;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(pgb.this.d.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }

    public static final class b<T, R> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 1577321883966341961L;
        public final vgb<? super R> a;
        public final fm6<? super Object[], R> b;
        public final c[] c;
        public final AtomicReferenceArray<Object> d;
        public final AtomicReference<p84> e;
        public final nb0 f;
        public volatile boolean m;

        public b(vgb<? super R> vgbVar, fm6<? super Object[], R> fm6Var, int i) {
            this.a = vgbVar;
            this.b = fm6Var;
            c[] cVarArr = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                cVarArr[i2] = new c(this, i2);
            }
            this.c = cVarArr;
            this.d = new AtomicReferenceArray<>(i);
            this.e = new AtomicReference<>();
            this.f = new nb0();
        }

        public void a(int i) {
            c[] cVarArr = this.c;
            for (int i2 = 0; i2 < cVarArr.length; i2++) {
                if (i2 != i) {
                    cVarArr[i2].dispose();
                }
            }
        }

        public void b(int i, boolean z) {
            if (z) {
                return;
            }
            this.m = true;
            a(i);
            r17.onComplete(this.a, this, this.f);
        }

        public void c(int i, Throwable th) {
            this.m = true;
            d94.dispose(this.e);
            a(i);
            r17.onError(this.a, th, this, this.f);
        }

        public void d(int i, Object obj) {
            this.d.set(i, obj);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.e);
            for (c cVar : this.c) {
                cVar.dispose();
            }
        }

        public void e(eeb<?>[] eebVarArr, int i) {
            c[] cVarArr = this.c;
            AtomicReference<p84> atomicReference = this.e;
            for (int i2 = 0; i2 < i && !d94.isDisposed(atomicReference.get()) && !this.m; i2++) {
                eebVarArr[i2].subscribe(cVarArr[i2]);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.e.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            a(-1);
            r17.onComplete(this.a, this, this.f);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
                return;
            }
            this.m = true;
            a(-1);
            r17.onError(this.a, th, this, this.f);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i = 0;
            objArr[0] = t;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                r17.onNext(this.a, d3b.requireNonNull(this.b.apply(objArr), "combiner returned a null value"), this, this.f);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.e, p84Var);
        }
    }

    public static final class c extends AtomicReference<p84> implements vgb<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        public final b<?, ?> a;
        public final int b;
        public boolean c;

        public c(b<?, ?> bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.b(this.b, this.c);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.c(this.b, th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            if (!this.c) {
                this.c = true;
            }
            this.a.d(this.b, obj);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public pgb(@hya eeb<T> eebVar, @hya eeb<?>[] eebVarArr, @hya fm6<? super Object[], R> fm6Var) {
        super(eebVar);
        this.b = eebVarArr;
        this.c = null;
        this.d = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        int length;
        eeb<?>[] eebVarArr = this.b;
        if (eebVarArr == null) {
            eebVarArr = new eeb[8];
            try {
                length = 0;
                for (eeb<?> eebVar : this.c) {
                    if (length == eebVarArr.length) {
                        eebVarArr = (eeb[]) Arrays.copyOf(eebVarArr, (length >> 1) + length);
                    }
                    int i = length + 1;
                    eebVarArr[length] = eebVar;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, vgbVar);
                return;
            }
        } else {
            length = eebVarArr.length;
        }
        if (length == 0) {
            new nab(this.a, new a()).subscribeActual(vgbVar);
            return;
        }
        b bVar = new b(vgbVar, this.d, length);
        vgbVar.onSubscribe(bVar);
        bVar.e(eebVarArr, length);
        this.a.subscribe(bVar);
    }

    public pgb(@hya eeb<T> eebVar, @hya Iterable<? extends eeb<?>> iterable, @hya fm6<? super Object[], R> fm6Var) {
        super(eebVar);
        this.b = null;
        this.c = iterable;
        this.d = fm6Var;
    }
}
