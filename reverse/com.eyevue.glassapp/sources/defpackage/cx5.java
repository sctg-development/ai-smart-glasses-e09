package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cx5<T> extends vw5<T> {
    public final p1d<? extends T>[] b;
    public final Iterable<? extends p1d<? extends T>> c;

    public static final class a<T> implements vof {
        public final oof<? super T> a;
        public final b<T>[] b;
        public final AtomicInteger c = new AtomicInteger();

        public a(oof<? super T> actual, int count) {
            this.a = actual;
            this.b = new b[count];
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
        public void request(long n) {
            if (bpf.validate(n)) {
                int i = this.c.get();
                if (i > 0) {
                    this.b[i - 1].request(n);
                    return;
                }
                if (i == 0) {
                    for (b<T> bVar : this.b) {
                        bVar.request(n);
                    }
                }
            }
        }

        public void subscribe(p1d<? extends T>[] sources) {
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
                    bVarArr[i].cancel();
                }
                i = i2;
            }
            return true;
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements u76<T>, vof {
        private static final long serialVersionUID = -1185974347409665484L;
        public final a<T> a;
        public final int b;
        public final oof<? super T> c;
        public boolean d;
        public final AtomicLong e = new AtomicLong();

        public b(a<T> parent, int index, oof<? super T> downstream) {
            this.a = parent;
            this.b = index;
            this.c = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this);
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
        public void onError(Throwable t) {
            if (this.d) {
                this.c.onError(t);
            } else if (this.a.win(this.b)) {
                this.d = true;
                this.c.onError(t);
            } else {
                get().cancel();
                dxd.onError(t);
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this, this.e, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this, this.e, n);
        }
    }

    public cx5(p1d<? extends T>[] sources, Iterable<? extends p1d<? extends T>> sourcesIterable) {
        this.b = sources;
        this.c = sourcesIterable;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        int length;
        p1d<? extends T>[] p1dVarArr = this.b;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                length = 0;
                for (p1d<? extends T> p1dVar : this.c) {
                    if (p1dVar == null) {
                        os4.error(new NullPointerException("One of the sources is null"), s);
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
                fz4.throwIfFatal(th);
                os4.error(th, s);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        if (length == 0) {
            os4.complete(s);
        } else if (length == 1) {
            p1dVarArr[0].subscribe(s);
        } else {
            new a(s, length).subscribe(p1dVarArr);
        }
    }
}
