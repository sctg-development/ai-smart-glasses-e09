package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h4b<T> extends Observable<T> {
    public final eeb<? extends T>[] a;
    public final Iterable<? extends eeb<? extends T>> b;

    public static final class a<T> implements p84 {
        public final vgb<? super T> a;
        public final b<T>[] b;
        public final AtomicInteger c = new AtomicInteger();

        public a(vgb<? super T> vgbVar, int i) {
            this.a = vgbVar;
            this.b = new b[i];
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.c.get() != -1) {
                this.c.lazySet(-1);
                for (b<T> bVar : this.b) {
                    bVar.dispose();
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == -1;
        }

        public void subscribe(eeb<? extends T>[] eebVarArr) {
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
                eebVarArr[i3].subscribe(bVarArr[i3]);
            }
        }

        public boolean win(int i) {
            int i2 = this.c.get();
            int i3 = 0;
            if (i2 != 0) {
                return i2 == i;
            }
            if (!this.c.compareAndSet(0, i)) {
                return false;
            }
            b<T>[] bVarArr = this.b;
            int length = bVarArr.length;
            while (i3 < length) {
                int i4 = i3 + 1;
                if (i4 != i) {
                    bVarArr[i3].dispose();
                }
                i3 = i4;
            }
            return true;
        }
    }

    public static final class b<T> extends AtomicReference<p84> implements vgb<T> {
        private static final long serialVersionUID = -1185974347409665484L;
        public final a<T> a;
        public final int b;
        public final vgb<? super T> c;
        public boolean d;

        public b(a<T> aVar, int i, vgb<? super T> vgbVar) {
            this.a = aVar;
            this.b = i;
            this.c = vgbVar;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d) {
                this.c.onComplete();
            } else if (this.a.win(this.b)) {
                this.d = true;
                this.c.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.d) {
                this.c.onError(th);
            } else if (!this.a.win(this.b)) {
                exd.onError(th);
            } else {
                this.d = true;
                this.c.onError(th);
            }
        }

        @Override // defpackage.vgb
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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public h4b(eeb<? extends T>[] eebVarArr, Iterable<? extends eeb<? extends T>> iterable) {
        this.a = eebVarArr;
        this.b = iterable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        int length;
        eeb<? extends T>[] eebVarArr = this.a;
        if (eebVarArr == null) {
            eebVarArr = new eeb[8];
            try {
                length = 0;
                for (eeb<? extends T> eebVar : this.b) {
                    if (eebVar == null) {
                        vr4.error(new NullPointerException("One of the sources is null"), vgbVar);
                        return;
                    }
                    if (length == eebVarArr.length) {
                        eeb<? extends T>[] eebVarArr2 = new eeb[(length >> 2) + length];
                        System.arraycopy(eebVarArr, 0, eebVarArr2, 0, length);
                        eebVarArr = eebVarArr2;
                    }
                    int i = length + 1;
                    eebVarArr[length] = eebVar;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, vgbVar);
                return;
            }
        } else {
            length = eebVarArr.length;
        }
        if (length == 0) {
            vr4.complete(vgbVar);
        } else if (length == 1) {
            eebVarArr[0].subscribe(vgbVar);
        } else {
            new a(vgbVar, length).subscribe(eebVarArr);
        }
    }
}
