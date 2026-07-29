package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class a96<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;

    public static final class a<T> extends AtomicLong implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = -9102637559663639004L;
        public boolean C;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public vof e;
        public final che f = new che();
        public volatile boolean m;

        public a(oof<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.e.cancel();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.C = true;
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C || this.m) {
                return;
            }
            this.m = true;
            if (get() == 0) {
                this.C = true;
                cancel();
                this.a.onError(new qfa("Could not deliver value due to lack of requests"));
            } else {
                this.a.onNext(t);
                wm0.produced(this, 1L);
                o84 o84Var = this.f.get();
                if (o84Var != null) {
                    o84Var.dispose();
                }
                this.f.replace(this.d.schedule(this, this.b, this.c));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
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

        @Override // java.lang.Runnable
        public void run() {
            this.m = false;
        }
    }

    public a96(vw5<T> source, long timeout, TimeUnit unit, e6e scheduler) {
        super(source);
        this.c = timeout;
        this.d = unit;
        this.e = scheduler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(new wie(s), this.c, this.d, this.e.createWorker()));
    }
}
