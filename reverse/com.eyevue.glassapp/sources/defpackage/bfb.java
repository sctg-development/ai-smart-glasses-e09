package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bfb<T, U> extends w3<T, T> {
    public final deb<? extends U> b;

    public static final class a<T, U> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 1418547743690811973L;
        public final wgb<? super T> a;
        public final AtomicReference<o84> b = new AtomicReference<>();
        public final a<T, U>.C0203a c = new C0203a();
        public final mb0 d = new mb0();

        /* JADX INFO: renamed from: bfb$a$a, reason: collision with other inner class name */
        public final class C0203a extends AtomicReference<o84> implements wgb<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            public C0203a() {
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                a.this.a();
            }

            @Override // defpackage.wgb
            public void onError(Throwable e) {
                a.this.b(e);
            }

            @Override // defpackage.wgb
            public void onNext(U t) {
                c94.dispose(this);
                a.this.a();
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            c94.dispose(this.b);
            q17.onComplete(this.a, this, this.d);
        }

        public void b(Throwable e) {
            c94.dispose(this.b);
            q17.onError(this.a, e, this, this.d);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.b);
            c94.dispose(this.c);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.b.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            c94.dispose(this.c);
            q17.onComplete(this.a, this, this.d);
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            c94.dispose(this.c);
            q17.onError(this.a, e, this, this.d);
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

    public bfb(deb<T> source, deb<? extends U> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> child) {
        a aVar = new a(child);
        child.onSubscribe(aVar);
        this.b.subscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
