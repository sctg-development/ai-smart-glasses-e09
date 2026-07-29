package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tz5<T, U> extends vw5<T> {
    public final p1d<? extends T> b;
    public final p1d<U> c;

    public static final class a<T> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = 2259811067697317255L;
        public final oof<? super T> a;
        public final p1d<? extends T> b;
        public final a<T>.C0702a c = new C0702a();
        public final AtomicReference<vof> d = new AtomicReference<>();

        /* JADX INFO: renamed from: tz5$a$a, reason: collision with other inner class name */
        public final class C0702a extends AtomicReference<vof> implements u76<Object> {
            private static final long serialVersionUID = -3892798459447644106L;

            public C0702a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                if (get() != bpf.CANCELLED) {
                    a.this.a();
                }
            }

            @Override // defpackage.oof
            public void onError(Throwable t) {
                if (get() != bpf.CANCELLED) {
                    a.this.a.onError(t);
                } else {
                    dxd.onError(t);
                }
            }

            @Override // defpackage.oof
            public void onNext(Object t) {
                vof vofVar = get();
                bpf bpfVar = bpf.CANCELLED;
                if (vofVar != bpfVar) {
                    lazySet(bpfVar);
                    vofVar.cancel();
                    a.this.a();
                }
            }

            @Override // defpackage.u76, defpackage.oof
            public void onSubscribe(vof s) {
                if (bpf.setOnce(this, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }
        }

        public a(oof<? super T> downstream, p1d<? extends T> main) {
            this.a = downstream;
            this.b = main;
        }

        public void a() {
            this.b.subscribe(this);
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.c);
            bpf.cancel(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.d, this, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                bpf.deferredRequest(this.d, this, n);
            }
        }
    }

    public tz5(p1d<? extends T> main, p1d<U> other) {
        this.b = main;
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(final oof<? super T> child) {
        a aVar = new a(child, this.b);
        child.onSubscribe(aVar);
        this.c.subscribe(aVar.c);
    }
}
