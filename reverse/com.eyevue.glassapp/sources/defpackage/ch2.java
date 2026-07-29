package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ch2 extends he2 {
    public final zh2[] a;

    public static final class a implements mh2 {
        public final mh2 a;
        public final wm2 b;
        public final mb0 c;
        public final AtomicInteger d;

        public a(mh2 observer, wm2 set, mb0 error, AtomicInteger wip) {
            this.a = observer;
            this.b = set;
            this.c = error;
            this.d = wip;
        }

        public void a() {
            if (this.d.decrementAndGet() == 0) {
                this.c.tryTerminateConsumer(this.a);
            }
        }

        @Override // defpackage.mh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (this.c.tryAddThrowableOrReport(e)) {
                a();
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.b.add(d);
        }
    }

    public static final class b implements o84 {
        public final mb0 a;

        public b(mb0 errors) {
            this.a = errors;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.a.isTerminated();
        }
    }

    public ch2(zh2[] sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        wm2 wm2Var = new wm2();
        AtomicInteger atomicInteger = new AtomicInteger(this.a.length + 1);
        mb0 mb0Var = new mb0();
        wm2Var.add(new b(mb0Var));
        observer.onSubscribe(wm2Var);
        for (zh2 zh2Var : this.a) {
            if (wm2Var.isDisposed()) {
                return;
            }
            if (zh2Var == null) {
                mb0Var.tryAddThrowableOrReport(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                zh2Var.subscribe(new a(observer, wm2Var, mb0Var, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            mb0Var.tryTerminateConsumer(observer);
        }
    }
}
