package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class t76<T> extends m1<T, T> {
    public final e6e c;
    public final boolean d;

    public static final class a<T> extends AtomicReference<Thread> implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        public final oof<? super T> a;
        public final e6e.c b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final AtomicLong d = new AtomicLong();
        public final boolean e;
        public p1d<T> f;

        /* JADX INFO: renamed from: t76$a$a, reason: collision with other inner class name */
        public static final class RunnableC0687a implements Runnable {
            public final vof a;
            public final long b;

            public RunnableC0687a(vof s, long n) {
                this.a = s;
                this.b = n;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.request(this.b);
            }
        }

        public a(oof<? super T> actual, e6e.c worker, p1d<T> source, boolean requestOn) {
            this.a = actual;
            this.b = worker;
            this.f = source;
            this.e = !requestOn;
        }

        public void a(final long n, final vof s) {
            if (this.e || Thread.currentThread() == get()) {
                s.request(n);
            } else {
                this.b.schedule(new RunnableC0687a(s, n));
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.c);
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.c, s)) {
                long andSet = this.d.getAndSet(0L);
                if (andSet != 0) {
                    a(andSet, s);
                }
            }
        }

        @Override // defpackage.vof
        public void request(final long n) {
            if (bpf.validate(n)) {
                vof vofVar = this.c.get();
                if (vofVar != null) {
                    a(n, vofVar);
                    return;
                }
                wm0.add(this.d, n);
                vof vofVar2 = this.c.get();
                if (vofVar2 != null) {
                    long andSet = this.d.getAndSet(0L);
                    if (andSet != 0) {
                        a(andSet, vofVar2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            p1d<T> p1dVar = this.f;
            this.f = null;
            p1dVar.subscribe(this);
        }
    }

    public t76(vw5<T> source, e6e scheduler, boolean nonScheduledRequests) {
        super(source);
        this.c = scheduler;
        this.d = nonScheduledRequests;
    }

    @Override // defpackage.vw5
    public void subscribeActual(final oof<? super T> s) {
        e6e.c cVarCreateWorker = this.c.createWorker();
        a aVar = new a(s, cVarCreateWorker, this.b, this.d);
        s.onSubscribe(aVar);
        cVarCreateWorker.schedule(aVar);
    }
}
