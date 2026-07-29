package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hs9<T, U> extends b3<T, T> {
    public final p1d<U> b;

    public static final class a<T, U> implements yv9<T>, o84 {
        public final b<T> a;
        public final p1d<U> b;
        public o84 c;

        public a(yv9<? super T> actual, p1d<U> otherSource) {
            this.a = new b<>(actual);
            this.b = otherSource;
        }

        public void a() {
            this.b.subscribe(this.a);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.c = c94.DISPOSED;
            bpf.cancel(this.a);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.a.get() == bpf.CANCELLED;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.c = c94.DISPOSED;
            a();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.c = c94.DISPOSED;
            this.a.c = e;
            a();
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.c = c94.DISPOSED;
            this.a.b = value;
            a();
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements u76<Object> {
        private static final long serialVersionUID = -1215060610805418006L;
        public final yv9<? super T> a;
        public T b;
        public Throwable c;

        public b(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.oof
        public void onComplete() {
            Throwable th = this.c;
            if (th != null) {
                this.a.onError(th);
                return;
            }
            T t = this.b;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            Throwable th = this.c;
            if (th == null) {
                this.a.onError(t);
            } else {
                this.a.onError(new an2(th, t));
            }
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            vof vofVar = get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                lazySet(bpfVar);
                vofVar.cancel();
                onComplete();
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public hs9(nw9<T> source, p1d<U> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
