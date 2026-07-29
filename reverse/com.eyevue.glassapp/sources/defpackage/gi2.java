package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gi2 extends he2 {
    public final he2 a;
    public final zh2 b;

    public static final class a extends AtomicReference<o84> implements mh2, o84 {
        private static final long serialVersionUID = 3533011714830024923L;
        public final mh2 a;
        public final C0375a b = new C0375a(this);
        public final AtomicBoolean c = new AtomicBoolean();

        /* JADX INFO: renamed from: gi2$a$a, reason: collision with other inner class name */
        public static final class C0375a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = 5176264485428790318L;
            public final a a;

            public C0375a(a parent) {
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

        public a(mh2 downstream) {
            this.a = downstream;
        }

        public void a() {
            if (this.c.compareAndSet(false, true)) {
                c94.dispose(this);
                this.a.onComplete();
            }
        }

        public void b(Throwable e) {
            if (!this.c.compareAndSet(false, true)) {
                dxd.onError(e);
            } else {
                c94.dispose(this);
                this.a.onError(e);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.c.compareAndSet(false, true)) {
                c94.dispose(this);
                c94.dispose(this.b);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.c.compareAndSet(false, true)) {
                c94.dispose(this.b);
                this.a.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (!this.c.compareAndSet(false, true)) {
                dxd.onError(e);
            } else {
                c94.dispose(this.b);
                this.a.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public gi2(he2 source, zh2 other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
