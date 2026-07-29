package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b66<T> extends m1<T, T> {
    public final im6<? super vw5<Object>, ? extends p1d<?>> c;

    public static final class a<T> extends c<T, Object> {
        private static final long serialVersionUID = -2680129890138081029L;

        public a(oof<? super T> actual, a56<Object> processor, vof receiver) {
            super(actual, processor, receiver);
        }

        @Override // defpackage.oof
        public void onComplete() {
            c(0);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.L.cancel();
            this.F.onError(t);
        }
    }

    public static final class b<T, U> extends AtomicInteger implements u76<Object>, vof {
        private static final long serialVersionUID = 2827772011130406689L;
        public final p1d<T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final AtomicLong c = new AtomicLong();
        public c<T, U> d;

        public b(p1d<T> source) {
            this.a = source;
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.b);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d.cancel();
            this.d.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.d.cancel();
            this.d.F.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            if (getAndIncrement() == 0) {
                while (this.b.get() != bpf.CANCELLED) {
                    this.a.subscribe(this.d);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.b, this.c, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.b, this.c, n);
        }
    }

    public static abstract class c<T, U> extends wof implements u76<T> {
        private static final long serialVersionUID = -5604623027276966720L;
        public final oof<? super T> F;
        public final a56<U> H;
        public final vof L;
        public long M;

        public c(oof<? super T> actual, a56<U> processor, vof receiver) {
            super(false);
            this.F = actual;
            this.H = processor;
            this.L = receiver;
        }

        public final void c(U signal) {
            setSubscription(os4.INSTANCE);
            long j = this.M;
            if (j != 0) {
                this.M = 0L;
                produced(j);
            }
            this.L.request(1L);
            this.H.onNext(signal);
        }

        @Override // defpackage.wof, defpackage.vof
        public final void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            this.M++;
            this.F.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public final void onSubscribe(vof s) {
            setSubscription(s);
        }
    }

    public b66(vw5<T> source, im6<? super vw5<Object>, ? extends p1d<?>> handler) {
        super(source);
        this.c = handler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wie wieVar = new wie(s);
        a56<T> serialized = g1h.create(8).toSerialized();
        try {
            p1d<?> p1dVarApply = this.c.apply(serialized);
            Objects.requireNonNull(p1dVarApply, "handler returned a null Publisher");
            p1d<?> p1dVar = p1dVarApply;
            b bVar = new b(this.b);
            a aVar = new a(wieVar, serialized, bVar);
            bVar.d = aVar;
            s.onSubscribe(aVar);
            p1dVar.subscribe(bVar);
            bVar.onNext(0);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
