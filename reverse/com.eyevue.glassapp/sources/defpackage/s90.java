package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class s90<T> extends b56<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public final AtomicReference<a<T>[]> b = new AtomicReference<>(e);
    public Throwable c;
    public T d;

    public static final class a<T> extends lw3<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        public final s90<T> L;

        public a(oof<? super T> oofVar, s90<T> s90Var) {
            super(oofVar);
            this.L = s90Var;
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            if (super.tryCancel()) {
                this.L.c(this);
            }
        }

        public void onComplete() {
            if (isCancelled()) {
                return;
            }
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (isCancelled()) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }
    }

    @yv1
    @hya
    public static <T> s90<T> create() {
        return new s90<>();
    }

    public boolean b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void c(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == aVar) {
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

    @Override // defpackage.b56
    @g1b
    public Throwable getThrowable() {
        if (this.b.get() == f) {
            return this.c;
        }
        return null;
    }

    @g1b
    public T getValue() {
        if (this.b.get() == f) {
            return this.d;
        }
        return null;
    }

    @Deprecated
    public Object[] getValues() {
        T value = getValue();
        return value != null ? new Object[]{value} : new Object[0];
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        return this.b.get() == f && this.c == null;
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.b56
    public boolean hasThrowable() {
        return this.b.get() == f && this.c != null;
    }

    public boolean hasValue() {
        return this.b.get() == f && this.d != null;
    }

    @Override // defpackage.oof
    public void onComplete() {
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = f;
        if (aVarArr == aVarArr2) {
            return;
        }
        T t = this.d;
        a<T>[] andSet = this.b.getAndSet(aVarArr2);
        int i = 0;
        if (t == null) {
            int length = andSet.length;
            while (i < length) {
                andSet[i].onComplete();
                i++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i < length2) {
            andSet[i].complete(t);
            i++;
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = f;
        if (aVarArr == aVarArr2) {
            exd.onError(th);
            return;
        }
        this.d = null;
        this.c = th;
        for (a<T> aVar : this.b.getAndSet(aVarArr2)) {
            aVar.onError(th);
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.b.get() == f) {
            return;
        }
        this.d = t;
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (this.b.get() == f) {
            vofVar.cancel();
        } else {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a<T> aVar = new a<>(oofVar, this);
        oofVar.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.isCancelled()) {
                c(aVar);
                return;
            }
            return;
        }
        Throwable th = this.c;
        if (th != null) {
            oofVar.onError(th);
            return;
        }
        T t = this.d;
        if (t != null) {
            aVar.complete(t);
        } else {
            aVar.onComplete();
        }
    }

    @Deprecated
    public T[] getValues(T[] tArr) {
        T value = getValue();
        if (value == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = value;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }
}
