package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class jr9<T> extends fr9<T> {
    public final nw9<? extends T>[] a;
    public final Iterable<? extends nw9<? extends T>> b;

    public static final class a<T> implements yv9<T> {
        public final yv9<? super T> a;
        public final AtomicBoolean b;
        public final wm2 c;
        public o84 d;

        public a(yv9<? super T> downstream, wm2 set, AtomicBoolean winner) {
            this.a = downstream;
            this.c = set;
            this.b = winner;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            if (this.b.compareAndSet(false, true)) {
                this.c.delete(this.d);
                this.c.dispose();
                this.a.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            if (!this.b.compareAndSet(false, true)) {
                dxd.onError(e);
                return;
            }
            this.c.delete(this.d);
            this.c.dispose();
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            this.d = d;
            this.c.add(d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            if (this.b.compareAndSet(false, true)) {
                this.c.delete(this.d);
                this.c.dispose();
                this.a.onSuccess(value);
            }
        }
    }

    public jr9(nw9<? extends T>[] sources, Iterable<? extends nw9<? extends T>> sourcesIterable) {
        this.a = sources;
        this.b = sourcesIterable;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        int length;
        nw9<? extends T>[] nw9VarArr = this.a;
        if (nw9VarArr == null) {
            nw9VarArr = new nw9[8];
            try {
                length = 0;
                for (nw9<? extends T> nw9Var : this.b) {
                    if (nw9Var == null) {
                        ur4.error(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == nw9VarArr.length) {
                        nw9<? extends T>[] nw9VarArr2 = new nw9[(length >> 2) + length];
                        System.arraycopy(nw9VarArr, 0, nw9VarArr2, 0, length);
                        nw9VarArr = nw9VarArr2;
                    }
                    int i = length + 1;
                    nw9VarArr[length] = nw9Var;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = nw9VarArr.length;
        }
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < length; i2++) {
            nw9<? extends T> nw9Var2 = nw9VarArr[i2];
            if (wm2Var.isDisposed()) {
                return;
            }
            if (nw9Var2 == null) {
                wm2Var.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    observer.onError(nullPointerException);
                    return;
                } else {
                    dxd.onError(nullPointerException);
                    return;
                }
            }
            nw9Var2.subscribe(new a(observer, wm2Var, atomicBoolean));
        }
        if (length == 0) {
            observer.onComplete();
        }
    }
}
