package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n76<T, U> extends n1<T, T> {
    public final p1d<U> c;

    public static final class a<T> extends AtomicInteger implements dq2<T>, vof {
        private static final long serialVersionUID = -6270983465606289181L;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final AtomicLong c = new AtomicLong();
        public final a<T>.C0556a d = new C0556a();
        public final nb0 e = new nb0();
        public volatile boolean f;

        /* JADX INFO: renamed from: n76$a$a, reason: collision with other inner class name */
        public final class C0556a extends AtomicReference<vof> implements v76<Object> {
            private static final long serialVersionUID = -5592042965931999169L;

            public C0556a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                a.this.f = true;
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                cpf.cancel(a.this.b);
                a aVar = a.this;
                r17.onError(aVar.a, th, aVar, aVar.e);
            }

            @Override // defpackage.oof
            public void onNext(Object obj) {
                a.this.f = true;
                get().cancel();
            }

            @Override // defpackage.v76, defpackage.oof
            public void onSubscribe(vof vofVar) {
                cpf.setOnce(this, vofVar, Long.MAX_VALUE);
            }
        }

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.b);
            cpf.cancel(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            cpf.cancel(this.d);
            r17.onComplete(this.a, this, this.e);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            cpf.cancel(this.d);
            r17.onError(this.a, th, this, this.e);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.get().request(1L);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.b, this.c, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.b, this.c, j);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (!this.f) {
                return false;
            }
            r17.onNext(this.a, t, this, this.e);
            return true;
        }
    }

    public n76(ww5<T> ww5Var, p1d<U> p1dVar) {
        super(ww5Var);
        this.c = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        this.c.subscribe(aVar.d);
        this.b.subscribe((v76) aVar);
    }
}
