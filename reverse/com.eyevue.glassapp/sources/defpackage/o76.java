package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class o76<T, U> extends m1<T, T> {
    public final p1d<U> c;

    public static final class a<T> extends AtomicInteger implements cq2<T>, vof {
        private static final long serialVersionUID = -6270983465606289181L;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final AtomicLong c = new AtomicLong();
        public final a<T>.C0573a d = new C0573a();
        public final mb0 e = new mb0();
        public volatile boolean f;

        /* JADX INFO: renamed from: o76$a$a, reason: collision with other inner class name */
        public final class C0573a extends AtomicReference<vof> implements u76<Object> {
            private static final long serialVersionUID = -5592042965931999169L;

            public C0573a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                a.this.f = true;
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                bpf.cancel(a.this.b);
                a aVar = a.this;
                q17.onError(aVar.a, t, aVar, aVar.e);
            }

            @Override // defpackage.oof
            public void onNext(Object t) {
                a.this.f = true;
                get().cancel();
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                bpf.setOnce(this, s, Long.MAX_VALUE);
            }
        }

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.b);
            bpf.cancel(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            bpf.cancel(this.d);
            q17.onComplete(this.a, this, this.e);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            bpf.cancel(this.d);
            q17.onError(this.a, t, this, this.e);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.get().request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.b, this.c, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.b, this.c, n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (!this.f) {
                return false;
            }
            q17.onNext(this.a, t, this, this.e);
            return true;
        }
    }

    public o76(vw5<T> source, p1d<U> other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> child) {
        a aVar = new a(child);
        child.onSubscribe(aVar);
        this.c.subscribe(aVar.d);
        this.b.subscribe((u76) aVar);
    }
}
