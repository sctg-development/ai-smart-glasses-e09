package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class l1d<T> extends vfd<T> {
    public static final a[] b = new a[0];
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(b);

    public static final class a<T> extends AtomicBoolean implements o84 {
        private static final long serialVersionUID = 3562861878281475070L;
        public final wgb<? super T> a;
        public final l1d<T> b;

        public a(wgb<? super T> wgbVar, l1d<T> l1dVar) {
            this.a = wgbVar;
            this.b = l1dVar;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.b.b(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get();
        }

        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }
    }

    @iya
    @zv1
    public static <T> l1d<T> create() {
        return new l1d<>();
    }

    public void a(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.a, aVarArr, aVarArr2));
    }

    @Override // defpackage.vfd, defpackage.tu2
    public void accept(@iya T t) {
        if (t == null) {
            throw new NullPointerException("value == null");
        }
        for (a<T> aVar : this.a.get()) {
            aVar.onNext(t);
        }
    }

    public void b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == b) {
                return;
            }
            int length = aVarArr.length;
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
                aVarArr2 = b;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.a, aVarArr, aVarArr2));
    }

    @Override // defpackage.vfd
    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> wgbVar) {
        a<T> aVar = new a<>(wgbVar, this);
        wgbVar.onSubscribe(aVar);
        a(aVar);
        if (aVar.isDisposed()) {
            b(aVar);
        }
    }
}
