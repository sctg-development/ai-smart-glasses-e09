package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class ir9<T> extends gr9<T> {
    public final ow9<? extends T>[] a;
    public final Iterable<? extends ow9<? extends T>> b;

    public static final class a<T> implements zv9<T> {
        public final zv9<? super T> a;
        public final AtomicBoolean b;
        public final xm2 c;
        public p84 d;

        public a(zv9<? super T> zv9Var, xm2 xm2Var, AtomicBoolean atomicBoolean) {
            this.a = zv9Var;
            this.c = xm2Var;
            this.b = atomicBoolean;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.b.compareAndSet(false, true)) {
                this.c.delete(this.d);
                this.c.dispose();
                this.a.onComplete();
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.b.compareAndSet(false, true)) {
                exd.onError(th);
                return;
            }
            this.c.delete(this.d);
            this.c.dispose();
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d = p84Var;
            this.c.add(p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            if (this.b.compareAndSet(false, true)) {
                this.c.delete(this.d);
                this.c.dispose();
                this.a.onSuccess(t);
            }
        }
    }

    public ir9(ow9<? extends T>[] ow9VarArr, Iterable<? extends ow9<? extends T>> iterable) {
        this.a = ow9VarArr;
        this.b = iterable;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        int length;
        ow9<? extends T>[] ow9VarArr = this.a;
        if (ow9VarArr == null) {
            ow9VarArr = new ow9[8];
            try {
                length = 0;
                for (ow9<? extends T> ow9Var : this.b) {
                    if (ow9Var == null) {
                        vr4.error(new NullPointerException("One of the sources is null"), zv9Var);
                        return;
                    }
                    if (length == ow9VarArr.length) {
                        ow9<? extends T>[] ow9VarArr2 = new ow9[(length >> 2) + length];
                        System.arraycopy(ow9VarArr, 0, ow9VarArr2, 0, length);
                        ow9VarArr = ow9VarArr2;
                    }
                    int i = length + 1;
                    ow9VarArr[length] = ow9Var;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, zv9Var);
                return;
            }
        } else {
            length = ow9VarArr.length;
        }
        xm2 xm2Var = new xm2();
        zv9Var.onSubscribe(xm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < length; i2++) {
            ow9<? extends T> ow9Var2 = ow9VarArr[i2];
            if (xm2Var.isDisposed()) {
                return;
            }
            if (ow9Var2 == null) {
                xm2Var.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    zv9Var.onError(nullPointerException);
                    return;
                } else {
                    exd.onError(nullPointerException);
                    return;
                }
            }
            ow9Var2.subscribe(new a(zv9Var, xm2Var, atomicBoolean));
        }
        if (length == 0) {
            zv9Var.onComplete();
        }
    }
}
