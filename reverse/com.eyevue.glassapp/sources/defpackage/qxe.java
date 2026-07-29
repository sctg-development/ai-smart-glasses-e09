package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class qxe<T> extends pxe<T> {
    public final o2f<? extends T>[] a;
    public final Iterable<? extends o2f<? extends T>> b;

    public static final class a<T> implements m1f<T> {
        public final xm2 a;
        public final m1f<? super T> b;
        public final AtomicBoolean c;
        public p84 d;

        public a(m1f<? super T> m1fVar, xm2 xm2Var, AtomicBoolean atomicBoolean) {
            this.b = m1fVar;
            this.a = xm2Var;
            this.c = atomicBoolean;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.c.compareAndSet(false, true)) {
                exd.onError(th);
                return;
            }
            this.a.delete(this.d);
            this.a.dispose();
            this.b.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d = p84Var;
            this.a.add(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            if (this.c.compareAndSet(false, true)) {
                this.a.delete(this.d);
                this.a.dispose();
                this.b.onSuccess(t);
            }
        }
    }

    public qxe(o2f<? extends T>[] o2fVarArr, Iterable<? extends o2f<? extends T>> iterable) {
        this.a = o2fVarArr;
        this.b = iterable;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        int length;
        o2f<? extends T>[] o2fVarArr = this.a;
        if (o2fVarArr == null) {
            o2fVarArr = new o2f[8];
            try {
                length = 0;
                for (o2f<? extends T> o2fVar : this.b) {
                    if (o2fVar == null) {
                        vr4.error(new NullPointerException("One of the sources is null"), m1fVar);
                        return;
                    }
                    if (length == o2fVarArr.length) {
                        o2f<? extends T>[] o2fVarArr2 = new o2f[(length >> 2) + length];
                        System.arraycopy(o2fVarArr, 0, o2fVarArr2, 0, length);
                        o2fVarArr = o2fVarArr2;
                    }
                    int i = length + 1;
                    o2fVarArr[length] = o2fVar;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, m1fVar);
                return;
            }
        } else {
            length = o2fVarArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        xm2 xm2Var = new xm2();
        m1fVar.onSubscribe(xm2Var);
        for (int i2 = 0; i2 < length; i2++) {
            o2f<? extends T> o2fVar2 = o2fVarArr[i2];
            if (xm2Var.isDisposed()) {
                return;
            }
            if (o2fVar2 == null) {
                xm2Var.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    m1fVar.onError(nullPointerException);
                    return;
                } else {
                    exd.onError(nullPointerException);
                    return;
                }
            }
            o2fVar2.subscribe(new a(m1fVar, xm2Var, atomicBoolean));
        }
    }
}
