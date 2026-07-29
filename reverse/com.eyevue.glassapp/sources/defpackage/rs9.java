package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class rs9<T> extends c3<T, T> {
    public final j8 b;

    public static final class a<T> extends AtomicInteger implements zv9<T>, p84 {
        private static final long serialVersionUID = 4109457741734051389L;
        public final zv9<? super T> a;
        public final j8 b;
        public p84 c;

        public a(zv9<? super T> zv9Var, j8 j8Var) {
            this.a = zv9Var;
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

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
            a();
        }
    }

    public rs9(ow9<T> ow9Var, j8 j8Var) {
        super(ow9Var);
        this.b = j8Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
