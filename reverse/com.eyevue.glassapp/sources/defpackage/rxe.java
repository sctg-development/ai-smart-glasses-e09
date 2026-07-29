package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class rxe<T> extends oxe<T> {
    public final n2f<? extends T>[] a;
    public final Iterable<? extends n2f<? extends T>> b;

    public static final class a<T> implements l1f<T> {
        public final wm2 a;
        public final l1f<? super T> b;
        public final AtomicBoolean c;
        public o84 d;

        public a(l1f<? super T> observer, wm2 set, AtomicBoolean winner) {
            this.b = observer;
            this.a = set;
            this.c = winner;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            if (!this.c.compareAndSet(false, true)) {
                dxd.onError(e);
                return;
            }
            this.a.delete(this.d);
            this.a.dispose();
            this.b.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.d = d;
            this.a.add(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            if (this.c.compareAndSet(false, true)) {
                this.a.delete(this.d);
                this.a.dispose();
                this.b.onSuccess(value);
            }
        }
    }

    public rxe(n2f<? extends T>[] sources, Iterable<? extends n2f<? extends T>> sourcesIterable) {
        this.a = sources;
        this.b = sourcesIterable;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        int length;
        n2f<? extends T>[] n2fVarArr = this.a;
        if (n2fVarArr == null) {
            n2fVarArr = new n2f[8];
            try {
                length = 0;
                for (n2f<? extends T> n2fVar : this.b) {
                    if (n2fVar == null) {
                        ur4.error(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == n2fVarArr.length) {
                        n2f<? extends T>[] n2fVarArr2 = new n2f[(length >> 2) + length];
                        System.arraycopy(n2fVarArr, 0, n2fVarArr2, 0, length);
                        n2fVarArr = n2fVarArr2;
                    }
                    int i = length + 1;
                    n2fVarArr[length] = n2fVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = n2fVarArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        for (int i2 = 0; i2 < length; i2++) {
            n2f<? extends T> n2fVar2 = n2fVarArr[i2];
            if (wm2Var.isDisposed()) {
                return;
            }
            if (n2fVar2 == null) {
                wm2Var.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    observer.onError(nullPointerException);
                    return;
                } else {
                    dxd.onError(nullPointerException);
                    return;
                }
            }
            n2fVar2.subscribe(new a(observer, wm2Var, atomicBoolean));
        }
    }
}
