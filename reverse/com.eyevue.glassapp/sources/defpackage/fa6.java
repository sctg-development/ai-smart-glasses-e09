package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fa6<T, U, R> extends n1<T, R> {
    public final fz0<? super T, ? super U, ? extends R> c;
    public final p1d<? extends U> d;

    public final class a implements v76<U> {
        public final b<T, U, R> a;

        public a(b<T, U, R> bVar) {
            this.a = bVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.otherError(th);
        }

        @Override // defpackage.oof
        public void onNext(U u) {
            this.a.lazySet(u);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (this.a.setOther(vofVar)) {
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public static final class b<T, U, R> extends AtomicReference<U> implements dq2<T>, vof {
        private static final long serialVersionUID = -312246233408980075L;
        public final oof<? super R> a;
        public final fz0<? super T, ? super U, ? extends R> b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final AtomicLong d = new AtomicLong();
        public final AtomicReference<vof> e = new AtomicReference<>();

        public b(oof<? super R> oofVar, fz0<? super T, ? super U, ? extends R> fz0Var) {
            this.a = oofVar;
            this.b = fz0Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.c);
            cpf.cancel(this.e);
        }

        @Override // defpackage.oof
        public void onComplete() {
            cpf.cancel(this.e);
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            cpf.cancel(this.e);
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.c.get().request(1L);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.c, this.d, vofVar);
        }

        public void otherError(Throwable th) {
            cpf.cancel(this.c);
            this.a.onError(th);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.c, this.d, j);
        }

        public boolean setOther(vof vofVar) {
            return cpf.setOnce(this.e, vofVar);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    this.a.onNext(d3b.requireNonNull(this.b.apply(t, u), "The combiner returned a null value"));
                    return true;
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    this.a.onError(th);
                }
            }
            return false;
        }
    }

    public fa6(ww5<T> ww5Var, fz0<? super T, ? super U, ? extends R> fz0Var, p1d<? extends U> p1dVar) {
        super(ww5Var);
        this.c = fz0Var;
        this.d = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        vie vieVar = new vie(oofVar);
        b bVar = new b(vieVar, this.c);
        vieVar.onSubscribe(bVar);
        this.d.subscribe(new a(bVar));
        this.b.subscribe((v76) bVar);
    }
}
