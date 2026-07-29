package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ga6<T, U, R> extends m1<T, R> {
    public final ez0<? super T, ? super U, ? extends R> c;
    public final p1d<? extends U> d;

    public final class a implements u76<U> {
        public final b<T, U, R> a;

        public a(b<T, U, R> wlf) {
            this.a = wlf;
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.otherError(t);
        }

        @Override // defpackage.oof
        public void onNext(U t) {
            this.a.lazySet(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (this.a.setOther(s)) {
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public static final class b<T, U, R> extends AtomicReference<U> implements cq2<T>, vof {
        private static final long serialVersionUID = -312246233408980075L;
        public final oof<? super R> a;
        public final ez0<? super T, ? super U, ? extends R> b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final AtomicLong d = new AtomicLong();
        public final AtomicReference<vof> e = new AtomicReference<>();

        public b(oof<? super R> actual, ez0<? super T, ? super U, ? extends R> combiner) {
            this.a = actual;
            this.b = combiner;
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.c);
            bpf.cancel(this.e);
        }

        @Override // defpackage.oof
        public void onComplete() {
            bpf.cancel(this.e);
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            bpf.cancel(this.e);
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.c.get().request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.c, this.d, s);
        }

        public void otherError(Throwable e) {
            bpf.cancel(this.c);
            this.a.onError(e);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.c, this.d, n);
        }

        public boolean setOther(vof o) {
            return bpf.setOnce(this.e, o);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    R rApply = this.b.apply(t, u);
                    Objects.requireNonNull(rApply, "The combiner returned a null value");
                    this.a.onNext(rApply);
                    return true;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    cancel();
                    this.a.onError(th);
                }
            }
            return false;
        }
    }

    public ga6(vw5<T> source, ez0<? super T, ? super U, ? extends R> combiner, p1d<? extends U> other) {
        super(source);
        this.c = combiner;
        this.d = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        wie wieVar = new wie(s);
        b bVar = new b(wieVar, this.c);
        wieVar.onSubscribe(bVar);
        this.d.subscribe(new a(bVar));
        this.b.subscribe((u76) bVar);
    }
}
