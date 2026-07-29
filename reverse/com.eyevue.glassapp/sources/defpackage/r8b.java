package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class r8b<T> extends c4b<T> {
    public final T[] a;

    public static final class a<T> extends xt0<T> {
        public final wgb<? super T> a;
        public final T[] b;
        public int c;
        public boolean d;
        public volatile boolean e;

        public a(wgb<? super T> actual, T[] array) {
            this.a = actual;
            this.b = array;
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

        @Override // defpackage.exe
        public void clear() {
            this.c = this.b.length;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.c == this.b.length;
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            this.c = i + 1;
            T t = tArr[i];
            Objects.requireNonNull(t, "The array element is null");
            return t;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }
    }

    public r8b(T[] array) {
        this.a = array;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar = new a(observer, this.a);
        observer.onSubscribe(aVar);
        if (aVar.d) {
            return;
        }
        aVar.a();
    }
}
