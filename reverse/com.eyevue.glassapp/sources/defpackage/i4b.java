package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i4b<T> extends c4b<T> {
    public final deb<? extends T>[] a;
    public final Iterable<? extends deb<? extends T>> b;

    public static final class a<T> implements o84 {
        public final wgb<? super T> a;
        public final b<T>[] b;
        public final AtomicInteger c = new AtomicInteger();

        public a(wgb<? super T> actual, int count) {
            this.a = actual;
            this.b = new b[count];
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.c.get() != -1) {
                this.c.lazySet(-1);
                for (b<T> bVar : this.b) {
                    bVar.dispose();
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get() == -1;
        }

        public void subscribe(deb<? extends T>[] sources) {
            b<T>[] bVarArr = this.b;
            int length = bVarArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                bVarArr[i] = new b<>(this, i2, this.a);
                i = i2;
            }
            this.c.lazySet(0);
            this.a.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.c.get() == 0; i3++) {
                sources[i3].subscribe(bVarArr[i3]);
            }
        }

        public boolean win(int index) {
            int i = 0;
            if (this.c.get() != 0 || !this.c.compareAndSet(0, index)) {
                return false;
            }
            b<T>[] bVarArr = this.b;
            int length = bVarArr.length;
            while (i < length) {
                int i2 = i + 1;
                if (i2 != index) {
                    bVarArr[i].dispose();
                }
                i = i2;
            }
            return true;
        }
    }

    public static final class b<T> extends AtomicReference<o84> implements wgb<T> {
        private static final long serialVersionUID = -1185974347409665484L;
        public final a<T> a;
        public final int b;
        public final wgb<? super T> c;
        public boolean d;

        public b(a<T> parent, int index, wgb<? super T> downstream) {
            this.a = parent;
            this.b = index;
            this.c = downstream;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.d) {
                this.c.onComplete();
            } else if (this.a.win(this.b)) {
                this.d = true;
                this.c.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d) {
                this.c.onError(t);
            } else if (!this.a.win(this.b)) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.c.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.d) {
                this.c.onNext(t);
            } else if (!this.a.win(this.b)) {
                get().dispose();
            } else {
                this.d = true;
                this.c.onNext(t);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public i4b(deb<? extends T>[] sources, Iterable<? extends deb<? extends T>> sourcesIterable) {
        this.a = sources;
        this.b = sourcesIterable;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        int length;
        deb<? extends T>[] debVarArr = this.a;
        if (debVarArr == null) {
            debVarArr = new deb[8];
            try {
                length = 0;
                for (deb<? extends T> debVar : this.b) {
                    if (debVar == null) {
                        ur4.error(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == debVarArr.length) {
                        deb<? extends T>[] debVarArr2 = new deb[(length >> 2) + length];
                        System.arraycopy(debVarArr, 0, debVarArr2, 0, length);
                        debVarArr = debVarArr2;
                    }
                    int i = length + 1;
                    debVarArr[length] = debVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = debVarArr.length;
        }
        if (length == 0) {
            ur4.complete(observer);
        } else if (length == 1) {
            debVarArr[0].subscribe(observer);
        } else {
            new a(observer, length).subscribe(debVarArr);
        }
    }
}
