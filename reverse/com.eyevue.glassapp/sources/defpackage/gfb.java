package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gfb<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;

    public static final class a<T> extends AtomicReference<p84> implements vgb<T>, p84, Runnable {
        private static final long serialVersionUID = 786994795061867455L;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public p84 e;
        public volatile boolean f;
        public boolean m;

        public a(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
                return;
            }
            this.m = true;
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.f || this.m) {
                return;
            }
            this.f = true;
            this.a.onNext(t);
            p84 p84Var = get();
            if (p84Var != null) {
                p84Var.dispose();
            }
            d94.replace(this, this.d.schedule(this, this.b, this.c));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f = false;
        }
    }

    public gfb(eeb<T> eebVar, long j, TimeUnit timeUnit, d6e d6eVar) {
        super(eebVar);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(new pie(vgbVar), this.b, this.c, this.d.createWorker()));
    }
}
