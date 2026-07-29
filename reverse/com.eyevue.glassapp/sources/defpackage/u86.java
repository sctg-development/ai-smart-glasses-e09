package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class u86<T, U> extends m1<T, T> {
    public final p1d<? extends U> c;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -4945480365982832967L;
        public final oof<? super T> a;
        public final AtomicLong b = new AtomicLong();
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final a<T>.C0707a e = new C0707a();
        public final mb0 d = new mb0();

        /* JADX INFO: renamed from: u86$a$a, reason: collision with other inner class name */
        public final class C0707a extends AtomicReference<vof> implements u76<Object> {
            private static final long serialVersionUID = -3592821756711087922L;

            public C0707a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                bpf.cancel(a.this.c);
                a aVar = a.this;
                q17.onComplete(aVar.a, aVar, aVar.d);
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                bpf.cancel(a.this.c);
                a aVar = a.this;
                q17.onError(aVar.a, t, aVar, aVar.d);
            }

            @Override // defpackage.oof
            public void onNext(Object t) {
                bpf.cancel(this);
                onComplete();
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
            bpf.cancel(this.c);
            bpf.cancel(this.e);
        }

        @Override // defpackage.oof
        public void onComplete() {
            bpf.cancel(this.e);
            q17.onComplete(this.a, this, this.d);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            bpf.cancel(this.e);
            q17.onError(this.a, t, this, this.d);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            q17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.c, this.b, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.c, this.b, n);
        }
    }

    public u86(vw5<T> source, p1d<? extends U> other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> child) {
        a aVar = new a(child);
        child.onSubscribe(aVar);
        this.c.subscribe(aVar.e);
        this.b.subscribe((u76) aVar);
    }
}
