package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class ii2 extends he2 {
    public final zh2 a;
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final zh2 e;

    public final class a implements Runnable {
        public final AtomicBoolean a;
        public final wm2 b;
        public final mh2 c;

        /* JADX INFO: renamed from: ii2$a$a, reason: collision with other inner class name */
        public final class C0421a implements mh2 {
            public C0421a() {
            }

            @Override // defpackage.mh2
            public void onComplete() {
                a.this.b.dispose();
                a.this.c.onComplete();
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                a.this.b.dispose();
                a.this.c.onError(e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                a.this.b.add(d);
            }
        }

        public a(AtomicBoolean once, wm2 set, mh2 observer) {
            this.a = once;
            this.b = set;
            this.c = observer;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.compareAndSet(false, true)) {
                this.b.clear();
                zh2 zh2Var = ii2.this.e;
                if (zh2Var != null) {
                    zh2Var.subscribe(new C0421a());
                    return;
                }
                mh2 mh2Var = this.c;
                ii2 ii2Var = ii2.this;
                mh2Var.onError(new TimeoutException(bz4.timeoutMessage(ii2Var.b, ii2Var.c)));
            }
        }
    }

    public static final class b implements mh2 {
        public final wm2 a;
        public final AtomicBoolean b;
        public final mh2 c;

        public b(wm2 set, AtomicBoolean once, mh2 observer) {
            this.a = set;
            this.b = once;
            this.c = observer;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.b.compareAndSet(false, true)) {
                this.a.dispose();
                this.c.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (!this.b.compareAndSet(false, true)) {
                dxd.onError(e);
            } else {
                this.a.dispose();
                this.c.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.a.add(d);
        }
    }

    public ii2(zh2 source, long timeout, TimeUnit unit, e6e scheduler, zh2 other) {
        this.a = source;
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
        this.e = other;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        wm2Var.add(this.d.scheduleDirect(new a(atomicBoolean, wm2Var, observer), this.b, this.c));
        this.a.subscribe(new b(wm2Var, atomicBoolean, observer));
    }
}
