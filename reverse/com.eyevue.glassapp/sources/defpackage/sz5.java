package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sz5<T, U> extends ww5<T> {
    public final p1d<? extends T> b;
    public final p1d<U> c;

    public static final class a<T> extends AtomicLong implements v76<T>, vof {
        private static final long serialVersionUID = 2259811067697317255L;
        public final oof<? super T> a;
        public final p1d<? extends T> b;
        public final a<T>.C0660a c = new C0660a();
        public final AtomicReference<vof> d = new AtomicReference<>();

        /* JADX INFO: renamed from: sz5$a$a, reason: collision with other inner class name */
        public final class C0660a extends AtomicReference<vof> implements v76<Object> {
            private static final long serialVersionUID = -3892798459447644106L;

            public C0660a() {
            }

            @Override // defpackage.oof
            public void onComplete() {
                if (get() != cpf.CANCELLED) {
                    a.this.a();
                }
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                if (get() != cpf.CANCELLED) {
                    a.this.a.onError(th);
                } else {
                    exd.onError(th);
                }
            }

            @Override // defpackage.oof
            public void onNext(Object obj) {
                vof vofVar = get();
                cpf cpfVar = cpf.CANCELLED;
                if (vofVar != cpfVar) {
                    lazySet(cpfVar);
                    vofVar.cancel();
                    a.this.a();
                }
            }

            @Override // defpackage.v76, defpackage.oof
            public void onSubscribe(vof vofVar) {
                if (cpf.setOnce(this, vofVar)) {
                    vofVar.request(Long.MAX_VALUE);
                }
            }
        }

        public a(oof<? super T> oofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = p1dVar;
        }

        public void a() {
            this.b.subscribe(this);
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.c);
            cpf.cancel(this.d);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.d, this, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                cpf.deferredRequest(this.d, this, j);
            }
        }
    }

    public sz5(p1d<? extends T> p1dVar, p1d<U> p1dVar2) {
        this.b = p1dVar;
        this.c = p1dVar2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar, this.b);
        oofVar.onSubscribe(aVar);
        this.c.subscribe(aVar.c);
    }
}
