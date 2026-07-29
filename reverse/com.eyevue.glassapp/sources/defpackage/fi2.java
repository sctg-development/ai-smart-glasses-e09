package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fi2 extends ie2 {
    public final ie2 a;
    public final ai2 b;

    public static final class a extends AtomicReference<p84> implements nh2, p84 {
        private static final long serialVersionUID = 3533011714830024923L;
        public final nh2 a;
        public final C0364a b = new C0364a(this);
        public final AtomicBoolean c = new AtomicBoolean();

        /* JADX INFO: renamed from: fi2$a$a, reason: collision with other inner class name */
        public static final class C0364a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = 5176264485428790318L;
            public final a a;

            public C0364a(a aVar) {
                this.a = aVar;
            }

            @Override // defpackage.nh2
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                this.a.b(th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        public void a() {
            if (this.c.compareAndSet(false, true)) {
                d94.dispose(this);
                this.a.onComplete();
            }
        }

        public void b(Throwable th) {
            if (!this.c.compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                d94.dispose(this);
                this.a.onError(th);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.c.compareAndSet(false, true)) {
                d94.dispose(this);
                d94.dispose(this.b);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get();
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.c.compareAndSet(false, true)) {
                d94.dispose(this.b);
                this.a.onComplete();
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (!this.c.compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                d94.dispose(this.b);
                this.a.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public fi2(ie2 ie2Var, ai2 ai2Var) {
        this.a = ie2Var;
        this.b = ai2Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var);
        nh2Var.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
