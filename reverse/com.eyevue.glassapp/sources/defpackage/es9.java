package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class es9<T> extends c3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84, Runnable {
        private static final long serialVersionUID = 5566860102500855068L;
        public final zv9<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public T e;
        public Throwable f;

        public a(zv9<? super T> zv9Var, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = zv9Var;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        public void a() {
            d94.replace(this, this.d.scheduleDirect(this, this.b, this.c));
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.f = th;
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.e = t;
            a();
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f;
            if (th != null) {
                this.a.onError(th);
                return;
            }
            T t = this.e;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }
    }

    public es9(ow9<T> ow9Var, long j, TimeUnit timeUnit, d6e d6eVar) {
        super(ow9Var);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b, this.c, this.d));
    }
}
