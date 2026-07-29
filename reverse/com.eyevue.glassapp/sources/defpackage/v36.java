package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class v36<T> extends n1<T, T> {
    public final ai2 c;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -4592979584110982903L;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final C0730a c = new C0730a(this);
        public final nb0 d = new nb0();
        public final AtomicLong e = new AtomicLong();
        public volatile boolean f;
        public volatile boolean m;

        /* JADX INFO: renamed from: v36$a$a, reason: collision with other inner class name */
        public static final class C0730a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<?> a;

            public C0730a(a<?> aVar) {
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

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        public void a() {
            this.m = true;
            if (this.f) {
                r17.onComplete(this.a, this, this.d);
            }
        }

        public void b(Throwable th) {
            cpf.cancel(this.b);
            r17.onError(this.a, th, this, this.d);
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.b);
            d94.dispose(this.c);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            if (this.m) {
                r17.onComplete(this.a, this, this.d);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            d94.dispose(this.c);
            r17.onError(this.a, th, this, this.d);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            r17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.b, this.e, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.b, this.e, j);
        }
    }

    public v36(ww5<T> ww5Var, ai2 ai2Var) {
        super(ww5Var);
        this.c = ai2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        this.b.subscribe((v76) aVar);
        this.c.subscribe(aVar.c);
    }
}
