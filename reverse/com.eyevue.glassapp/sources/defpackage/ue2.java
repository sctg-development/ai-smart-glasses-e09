package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ue2 extends he2 {
    public final p1d<? extends zh2> a;
    public final int b;

    public static final class a extends AtomicInteger implements u76<zh2>, o84 {
        private static final long serialVersionUID = 9032184911934499404L;
        public exe<zh2> C;
        public vof F;
        public volatile boolean H;
        public volatile boolean L;
        public final mh2 a;
        public final int b;
        public final int c;
        public final C0713a d = new C0713a(this);
        public final AtomicBoolean e = new AtomicBoolean();
        public int f;
        public int m;

        /* JADX INFO: renamed from: ue2$a$a, reason: collision with other inner class name */
        public static final class C0713a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = -5454794857847146511L;
            public final a a;

            public C0713a(a parent) {
                this.a = parent;
            }

            @Override // defpackage.mh2
            public void onComplete() {
                this.a.b();
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                this.a.c(e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }
        }

        public a(mh2 actual, int prefetch) {
            this.a = actual;
            this.b = prefetch;
            this.c = prefetch - (prefetch >> 2);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!isDisposed()) {
                if (!this.L) {
                    boolean z = this.H;
                    try {
                        zh2 zh2VarPoll = this.C.poll();
                        boolean z2 = zh2VarPoll == null;
                        if (z && z2) {
                            this.a.onComplete();
                            return;
                        } else if (!z2) {
                            this.L = true;
                            zh2VarPoll.subscribe(this.d);
                            d();
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        c(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        public void b() {
            this.L = false;
            a();
        }

        public void c(Throwable e) {
            if (!this.e.compareAndSet(false, true)) {
                dxd.onError(e);
            } else {
                this.F.cancel();
                this.a.onError(e);
            }
        }

        public void d() {
            if (this.f != 1) {
                int i = this.m + 1;
                if (i != this.c) {
                    this.m = i;
                } else {
                    this.m = 0;
                    this.F.request(i);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.F.cancel();
            c94.dispose(this.d);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.d.get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (!this.e.compareAndSet(false, true)) {
                dxd.onError(t);
            } else {
                c94.dispose(this.d);
                this.a.onError(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.F, s)) {
                this.F = s;
                int i = this.b;
                long j = i == Integer.MAX_VALUE ? Long.MAX_VALUE : i;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f = iRequestFusion;
                        this.C = r5dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f = iRequestFusion;
                        this.C = r5dVar;
                        this.a.onSubscribe(this);
                        s.request(j);
                        return;
                    }
                }
                if (this.b == Integer.MAX_VALUE) {
                    this.C = new tcf(vw5.bufferSize());
                } else {
                    this.C = new rcf(this.b);
                }
                this.a.onSubscribe(this);
                s.request(j);
            }
        }

        @Override // defpackage.oof
        public void onNext(zh2 t) {
            if (this.f != 0 || this.C.offer(t)) {
                a();
            } else {
                onError(new qfa());
            }
        }
    }

    public ue2(p1d<? extends zh2> sources, int prefetch) {
        this.a = sources;
        this.b = prefetch;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
