package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class ha6<T, R> extends n1<T, R> {

    @g1b
    public final p1d<?>[] c;

    @g1b
    public final Iterable<? extends p1d<?>> d;
    public final fm6<? super Object[], R> e;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(ha6.this.e.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }

    public static final class b<T, R> extends AtomicInteger implements dq2<T>, vof {
        private static final long serialVersionUID = 1577321883966341961L;
        public volatile boolean C;
        public final oof<? super R> a;
        public final fm6<? super Object[], R> b;
        public final c[] c;
        public final AtomicReferenceArray<Object> d;
        public final AtomicReference<vof> e;
        public final AtomicLong f;
        public final nb0 m;

        public b(oof<? super R> oofVar, fm6<? super Object[], R> fm6Var, int i) {
            this.a = oofVar;
            this.b = fm6Var;
            c[] cVarArr = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                cVarArr[i2] = new c(this, i2);
            }
            this.c = cVarArr;
            this.d = new AtomicReferenceArray<>(i);
            this.e = new AtomicReference<>();
            this.f = new AtomicLong();
            this.m = new nb0();
        }

        public void a(int i) {
            c[] cVarArr = this.c;
            for (int i2 = 0; i2 < cVarArr.length; i2++) {
                if (i2 != i) {
                    cVarArr[i2].a();
                }
            }
        }

        public void b(int i, boolean z) {
            if (z) {
                return;
            }
            this.C = true;
            cpf.cancel(this.e);
            a(i);
            r17.onComplete(this.a, this, this.m);
        }

        public void c(int i, Throwable th) {
            this.C = true;
            cpf.cancel(this.e);
            a(i);
            r17.onError(this.a, th, this, this.m);
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.e);
            for (c cVar : this.c) {
                cVar.a();
            }
        }

        public void d(int i, Object obj) {
            this.d.set(i, obj);
        }

        public void e(p1d<?>[] p1dVarArr, int i) {
            c[] cVarArr = this.c;
            AtomicReference<vof> atomicReference = this.e;
            for (int i2 = 0; i2 < i && atomicReference.get() != cpf.CANCELLED; i2++) {
                p1dVarArr[i2].subscribe(cVarArr[i2]);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            a(-1);
            r17.onComplete(this.a, this, this.m);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.C = true;
            a(-1);
            r17.onError(this.a, th, this, this.m);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.C) {
                return;
            }
            this.e.get().request(1L);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.e, this.f, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.e, this.f, j);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (this.C) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t;
            int i = 0;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return false;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                r17.onNext(this.a, d3b.requireNonNull(this.b.apply(objArr), "The combiner returned a null value"), this, this.m);
                return true;
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    public static final class c extends AtomicReference<vof> implements v76<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        public final b<?, ?> a;
        public final int b;
        public boolean c;

        public c(b<?, ?> bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public void a() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.b(this.b, this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.c(this.b, th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            if (!this.c) {
                this.c = true;
            }
            this.a.d(this.b, obj);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public ha6(@hya ww5<T> ww5Var, @hya p1d<?>[] p1dVarArr, fm6<? super Object[], R> fm6Var) {
        super(ww5Var);
        this.c = p1dVarArr;
        this.d = null;
        this.e = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        int length;
        p1d<?>[] p1dVarArr = this.c;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                length = 0;
                for (p1d<?> p1dVar : this.d) {
                    if (length == p1dVarArr.length) {
                        p1dVarArr = (p1d[]) Arrays.copyOf(p1dVarArr, (length >> 1) + length);
                    }
                    int i = length + 1;
                    p1dVarArr[length] = p1dVar;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                ps4.error(th, oofVar);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        if (length == 0) {
            new m36(this.b, new a()).subscribeActual(oofVar);
            return;
        }
        b bVar = new b(oofVar, this.e, length);
        oofVar.onSubscribe(bVar);
        bVar.e(p1dVarArr, length);
        this.b.subscribe((v76) bVar);
    }

    public ha6(@hya ww5<T> ww5Var, @hya Iterable<? extends p1d<?>> iterable, @hya fm6<? super Object[], R> fm6Var) {
        super(ww5Var);
        this.c = null;
        this.d = iterable;
        this.e = fm6Var;
    }
}
