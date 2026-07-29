package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class k46<T> extends m1<T, T> implements tu2<T> {
    public final tu2<? super T> c;

    public static final class a<T> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = -6246093802440953054L;
        public final oof<? super T> a;
        public final tu2<? super T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> actual, tu2<? super T> onDrop) {
            this.a = actual;
            this.b = onDrop;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (get() != 0) {
                this.a.onNext(t);
                wm0.produced(this, 1L);
                return;
            }
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }
    }

    public k46(vw5<T> source) {
        super(source);
        this.c = this;
    }

    @Override // defpackage.tu2
    public void accept(T t) {
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }

    public k46(vw5<T> source, tu2<? super T> onDrop) {
        super(source);
        this.c = onDrop;
    }
}
