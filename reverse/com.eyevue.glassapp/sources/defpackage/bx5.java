package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bx5<T> extends ww5<T> {
    public final p1d<? extends T>[] b;
    public final Iterable<? extends p1d<? extends T>> c;

    public static final class a<T> implements vof {
        public final oof<? super T> a;
        public final b<T>[] b;
        public final AtomicInteger c = new AtomicInteger();

        public a(oof<? super T> oofVar, int i) {
            this.a = oofVar;
            this.b = new b[i];
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.c.get() != -1) {
                this.c.lazySet(-1);
                for (b<T> bVar : this.b) {
                    bVar.cancel();
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                int i = this.c.get();
                if (i > 0) {
                    this.b[i - 1].request(j);
                    return;
                }
                if (i == 0) {
                    for (b<T> bVar : this.b) {
                        bVar.request(j);
                    }
                }
            }
        }

        public void subscribe(p1d<? extends T>[] p1dVarArr) {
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
                p1dVarArr[i3].subscribe(bVarArr[i3]);
            }
        }

        public boolean win(int i) {
            int i2 = 0;
            if (this.c.get() != 0 || !this.c.compareAndSet(0, i)) {
                return false;
            }
            b<T>[] bVarArr = this.b;
            int length = bVarArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    bVarArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements v76<T>, vof {
        private static final long serialVersionUID = -1185974347409665484L;
        public final a<T> a;
        public final int b;
        public final oof<? super T> c;
        public boolean d;
        public final AtomicLong e = new AtomicLong();

        public b(a<T> aVar, int i, oof<? super T> oofVar) {
            this.a = aVar;
            this.b = i;
            this.c = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                this.c.onComplete();
            } else if (!this.a.win(this.b)) {
                get().cancel();
            } else {
                this.d = true;
                this.c.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                this.c.onError(th);
            } else if (this.a.win(this.b)) {
                this.d = true;
                this.c.onError(th);
            } else {
                get().cancel();
                exd.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                this.c.onNext(t);
            } else if (!this.a.win(this.b)) {
                get().cancel();
            } else {
                this.d = true;
                this.c.onNext(t);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this, this.e, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this, this.e, j);
        }
    }

    public bx5(p1d<? extends T>[] p1dVarArr, Iterable<? extends p1d<? extends T>> iterable) {
        this.b = p1dVarArr;
        this.c = iterable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        int length;
        p1d<? extends T>[] p1dVarArr = this.b;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                length = 0;
                for (p1d<? extends T> p1dVar : this.c) {
                    if (p1dVar == null) {
                        ps4.error(new NullPointerException("One of the sources is null"), oofVar);
                        return;
                    }
                    if (length == p1dVarArr.length) {
                        p1d<? extends T>[] p1dVarArr2 = new p1d[(length >> 2) + length];
                        System.arraycopy(p1dVarArr, 0, p1dVarArr2, 0, length);
                        p1dVarArr = p1dVarArr2;
                    }
                    int i = length + 1;
                    p1dVarArr[length] = p1dVar;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                ps4.error(th, oofVar);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        if (length == 0) {
            ps4.complete(oofVar);
        } else if (length == 1) {
            p1dVarArr[0].subscribe(oofVar);
        } else {
            new a(oofVar, length).subscribe(p1dVarArr);
        }
    }
}
