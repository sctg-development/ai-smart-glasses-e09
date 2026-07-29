package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class t86<T, U> extends n1<T, T> {
    public final p1d<? extends U> c;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -4945480365982832967L;
        public final oof<? super T> a;
        public final AtomicLong b = new AtomicLong();
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final a<T>.C0689a e = new C0689a();
        public final nb0 d = new nb0();

        /* JADX INFO: renamed from: t86$a$a, reason: collision with other inner class name */
        public final class C0689a extends AtomicReference<vof> implements v76<Object> {
            private static final long serialVersionUID = -3592821756711087922L;

            public C0689a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                cpf.cancel(a.this.c);
                a aVar = a.this;
                r17.onComplete(aVar.a, aVar, aVar.d);
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                cpf.cancel(a.this.c);
                a aVar = a.this;
                r17.onError(aVar.a, th, aVar, aVar.d);
            }

            @Override // defpackage.oof
            public void onNext(Object obj) {
                cpf.cancel(this);
                onComplete();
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
            cpf.cancel(this.c);
            cpf.cancel(this.e);
        }

        @Override // defpackage.oof
        public void onComplete() {
            cpf.cancel(this.e);
            r17.onComplete(this.a, this, this.d);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            cpf.cancel(this.e);
            r17.onError(this.a, th, this, this.d);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            r17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.c, this.b, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.c, this.b, j);
        }
    }

    public t86(ww5<T> ww5Var, p1d<? extends U> p1dVar) {
        super(ww5Var);
        this.c = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        this.c.subscribe(aVar.e);
        this.b.subscribe((v76) aVar);
    }
}
