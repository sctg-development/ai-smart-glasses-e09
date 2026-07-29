package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class w36<T> extends m1<T, T> {
    public final zh2 c;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -4592979584110982903L;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final C0755a c = new C0755a(this);
        public final mb0 d = new mb0();
        public final AtomicLong e = new AtomicLong();
        public volatile boolean f;
        public volatile boolean m;

        /* JADX INFO: renamed from: w36$a$a, reason: collision with other inner class name */
        public static final class C0755a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<?> a;

            public C0755a(a<?> parent) {
                this.a = parent;
            }

            @Override // defpackage.mh2
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                this.a.b(e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            this.m = true;
            if (this.f) {
                q17.onComplete(this.a, this, this.d);
            }
        }

        public void b(Throwable ex) {
            bpf.cancel(this.b);
            q17.onError(this.a, ex, this, this.d);
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.b);
            c94.dispose(this.c);
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            if (this.m) {
                q17.onComplete(this.a, this, this.d);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable ex) {
            c94.dispose(this.c);
            q17.onError(this.a, ex, this, this.d);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            q17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.b, this.e, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.b, this.e, n);
        }
    }

    public w36(vw5<T> source, zh2 other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> subscriber) {
        a aVar = new a(subscriber);
        subscriber.onSubscribe(aVar);
        this.b.subscribe((u76) aVar);
        this.c.subscribe(aVar.c);
    }
}
