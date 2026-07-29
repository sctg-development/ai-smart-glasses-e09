package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vab<T> extends w3<T, T> {
    public final zh2 b;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = -4592979584110982903L;
        public final wgb<? super T> a;
        public final AtomicReference<o84> b = new AtomicReference<>();
        public final C0734a c = new C0734a(this);
        public final mb0 d = new mb0();
        public volatile boolean e;
        public volatile boolean f;

        /* JADX INFO: renamed from: vab$a$a, reason: collision with other inner class name */
        public static final class C0734a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<?> a;

            public C0734a(a<?> parent) {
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

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            this.f = true;
            if (this.e) {
                q17.onComplete(this.a, this, this.d);
            }
        }

        public void b(Throwable ex) {
            c94.dispose(this.b);
            q17.onError(this.a, ex, this, this.d);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.b);
            c94.dispose(this.c);
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.b.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.e = true;
            if (this.f) {
                q17.onComplete(this.a, this, this.d);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable ex) {
            c94.dispose(this.c);
            q17.onError(this.a, ex, this, this.d);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            q17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.b, d);
        }
    }

    public vab(c4b<T> source, zh2 other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
        this.b.subscribe(aVar.c);
    }
}
