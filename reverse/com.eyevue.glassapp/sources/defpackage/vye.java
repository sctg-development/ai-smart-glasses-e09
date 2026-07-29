package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class vye<T> extends pxe<T> {
    public final o2f<T> a;
    public final j8 b;

    public static final class a<T> extends AtomicInteger implements m1f<T>, p84 {
        private static final long serialVersionUID = 4109457741734051389L;
        public final m1f<? super T> a;
        public final j8 b;
        public p84 c;

        public a(m1f<? super T> m1fVar, j8 j8Var) {
            this.a = m1fVar;
            this.b = j8Var;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
            a();
        }
    }

    public vye(o2f<T> o2fVar, j8 j8Var) {
        this.a = o2fVar;
        this.b = j8Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
