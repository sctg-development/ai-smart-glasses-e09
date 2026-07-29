package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class q8b<T> extends Observable<T> {
    public final T[] a;

    public static final class a<T> extends yt0<T> {
        public final vgb<? super T> a;
        public final T[] b;
        public int c;
        public boolean d;
        public volatile boolean e;

        public a(vgb<? super T> vgbVar, T[] tArr) {
            this.a = vgbVar;
            this.b = tArr;
        }

        public void a() {
            T[] tArr = this.b;
            int length = tArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                T t = tArr[i];
                if (t == null) {
                    this.a.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                this.a.onNext(t);
            }
            if (isDisposed()) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.fxe
        public void clear() {
            this.c = this.b.length;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.c == this.b.length;
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            this.c = i + 1;
            return (T) d3b.requireNonNull(tArr[i], "The array element is null");
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }
    }

    public q8b(T[] tArr) {
        this.a = tArr;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar, this.a);
        vgbVar.onSubscribe(aVar);
        if (aVar.d) {
            return;
        }
        aVar.a();
    }
}
