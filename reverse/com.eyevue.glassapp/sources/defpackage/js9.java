package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class js9<T, U> extends b3<T, T> {
    public final p1d<U> b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T> {
        private static final long serialVersionUID = 706635022205076709L;
        public final yv9<? super T> a;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public static final class b<T> implements u76<Object>, o84 {
        public final a<T> a;
        public nw9<T> b;
        public vof c;

        public b(yv9<? super T> actual, nw9<T> source) {
            this.a = new a<>(actual);
            this.b = source;
        }

        public void a() {
            nw9<T> nw9Var = this.b;
            this.b = null;
            nw9Var.subscribe(this.a);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.cancel();
            this.c = bpf.CANCELLED;
            c94.dispose(this.a);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.a.get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = this.c;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                this.c = bpfVar;
                a();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            vof vofVar = this.c;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar == bpfVar) {
                dxd.onError(t);
            } else {
                this.c = bpfVar;
                this.a.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            vof vofVar = this.c;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                vofVar.cancel();
                this.c = bpfVar;
                a();
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public js9(nw9<T> source, p1d<U> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.b.subscribe(new b(observer, this.a));
    }
}
