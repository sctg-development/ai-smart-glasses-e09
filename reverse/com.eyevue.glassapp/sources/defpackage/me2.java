package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class me2 extends he2 {
    public final zh2 a;
    public final zh2 b;

    public static final class a implements mh2 {
        public final AtomicReference<o84> a;
        public final mh2 b;

        public a(AtomicReference<o84> parent, mh2 downstream) {
            this.a = parent;
            this.b = downstream;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.b.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            c94.replace(this.a, d);
        }
    }

    public static final class b extends AtomicReference<o84> implements mh2, o84 {
        private static final long serialVersionUID = -4101678820158072998L;
        public final mh2 a;
        public final zh2 b;

        public b(mh2 actualObserver, zh2 next) {
            this.a = actualObserver;
            this.b = next;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.b.subscribe(new a(this, this.a));
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public me2(zh2 source, zh2 next) {
        this.a = source;
        this.b = next;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new b(observer, this.b));
    }
}
