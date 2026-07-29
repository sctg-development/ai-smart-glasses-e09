package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class k1d<T> extends a56<T> {
    public static final a[] d = new a[0];
    public static final a[] e = new a[0];
    public final AtomicReference<a<T>[]> b = new AtomicReference<>(e);
    public Throwable c;

    public static final class a<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = 3562861878281475070L;
        public final oof<? super T> a;
        public final k1d<T> b;

        public a(oof<? super T> actual, k1d<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        public boolean a() {
            return get() == 0;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.c(this);
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.a.onComplete();
            }
        }

        public void onError(Throwable t) {
            if (get() != Long.MIN_VALUE) {
                this.a.onError(t);
            } else {
                dxd.onError(t);
            }
        }

        public void onNext(T t) {
            long j = get();
            if (j == Long.MIN_VALUE) {
                return;
            }
            if (j != 0) {
                this.a.onNext(t);
                wm0.producedCancel(this, 1L);
            } else {
                cancel();
                this.a.onError(new qfa("Could not emit value due to lack of requests"));
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.addCancel(this, n);
            }
        }
    }

    @iya
    @zv1
    public static <T> k1d<T> create() {
        return new k1d<>();
    }

    public boolean b(a<T> ps) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == d) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = ps;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void c(a<T> ps) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == d || aVarArr == e) {
                return;
            }
            int length = aVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == ps) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    @Override // defpackage.a56
    @h1b
    @zv1
    public Throwable getThrowable() {
        if (this.b.get() == d) {
            return this.c;
        }
        return null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        return this.b.get() == d && this.c == null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        return this.b.get() == d && this.c != null;
    }

    @zv1
    public boolean offer(@iya T t) {
        bz4.nullCheck(t, "offer called with a null value.");
        a<T>[] aVarArr = this.b.get();
        for (a<T> aVar : aVarArr) {
            if (aVar.a()) {
                return false;
            }
        }
        for (a<T> aVar2 : aVarArr) {
            aVar2.onNext(t);
        }
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = d;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.b.getAndSet(aVarArr2)) {
            aVar.onComplete();
        }
    }

    @Override // defpackage.oof
    public void onError(@iya Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = d;
        if (aVarArr == aVarArr2) {
            dxd.onError(t);
            return;
        }
        this.c = t;
        for (a<T> aVar : this.b.getAndSet(aVarArr2)) {
            aVar.onError(t);
        }
    }

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        for (a<T> aVar : this.b.get()) {
            aVar.onNext(t);
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (this.b.get() == d) {
            s.cancel();
        } else {
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super T> t) {
        a<T> aVar = new a<>(t, this);
        t.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.isCancelled()) {
                c(aVar);
            }
        } else {
            Throwable th = this.c;
            if (th != null) {
                t.onError(th);
            } else {
                t.onComplete();
            }
        }
    }
}
