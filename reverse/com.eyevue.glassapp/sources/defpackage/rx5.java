package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class rx5<T, U extends Collection<? super T>, B> extends m1<T, U> {
    public final p1d<B> c;
    public final sqf<U> d;

    public static final class a<T, U extends Collection<? super T>, B> extends q94<B> {
        public final b<T, U, B> b;

        public a(b<T, U, B> parent) {
            this.b = parent;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(B t) {
            this.b.c();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends r4d<T, U, U> implements u76<T>, vof, o84 {
        public final sqf<U> P1;
        public final p1d<B> Q1;
        public vof R1;
        public o84 S1;
        public U T1;

        public b(oof<? super U> actual, sqf<U> bufferSupplier, p1d<B> boundary) {
            super(actual, new dla());
            this.P1 = bufferSupplier;
            this.Q1 = boundary;
        }

        @Override // defpackage.r4d, defpackage.l4d
        public /* bridge */ /* synthetic */ boolean accept(oof a, Object v) {
            return accept((oof<? super Collection>) a, (Collection) v);
        }

        public void c() {
            try {
                U u = this.P1.get();
                Objects.requireNonNull(u, "The buffer supplied is null");
                U u2 = u;
                synchronized (this) {
                    try {
                        U u3 = this.T1;
                        if (u3 == null) {
                            return;
                        }
                        this.T1 = u2;
                        a(u3, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                cancel();
                this.K1.onError(th2);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.M1) {
                return;
            }
            this.M1 = true;
            this.S1.dispose();
            this.R1.cancel();
            if (enter()) {
                this.L1.clear();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            cancel();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.M1;
        }

        @Override // defpackage.oof
        public void onComplete() {
            synchronized (this) {
                try {
                    U u = this.T1;
                    if (u == null) {
                        return;
                    }
                    this.T1 = null;
                    this.L1.offer(u);
                    this.N1 = true;
                    if (enter()) {
                        n4d.drainMaxLoop(this.L1, this.K1, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            cancel();
            this.K1.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.T1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.R1, s)) {
                this.R1 = s;
                try {
                    U u = this.P1.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.T1 = u;
                    a aVar = new a(this);
                    this.S1 = aVar;
                    this.K1.onSubscribe(this);
                    if (this.M1) {
                        return;
                    }
                    s.request(Long.MAX_VALUE);
                    this.Q1.subscribe(aVar);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.M1 = true;
                    s.cancel();
                    os4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            requested(n);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean accept(oof<? super U> oofVar, U u) {
            this.K1.onNext((Object) u);
            return true;
        }
    }

    public rx5(vw5<T> source, p1d<B> boundary, sqf<U> bufferSupplier) {
        super(source);
        this.c = boundary;
        this.d = bufferSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        this.b.subscribe((u76) new b(new wie(s), this.d, this.c));
    }
}
