package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class z4b<T, U extends Collection<? super T>, B> extends w3<T, U> {
    public final deb<B> b;
    public final sqf<U> c;

    public static final class a<T, U extends Collection<? super T>, B> extends i94<B> {
        public final b<T, U, B> b;

        public a(b<T, U, B> parent) {
            this.b = parent;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.b.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(B t) {
            this.b.c();
        }
    }

    public static final class b<T, U extends Collection<? super T>, B> extends p4d<T, U, U> implements wgb<T>, o84 {
        public final deb<B> A1;
        public o84 B1;
        public o84 C1;
        public U D1;
        public final sqf<U> z1;

        public b(wgb<? super U> actual, sqf<U> bufferSupplier, deb<B> boundary) {
            super(actual, new dla());
            this.z1 = bufferSupplier;
            this.A1 = boundary;
        }

        @Override // defpackage.p4d, defpackage.ubb
        public /* bridge */ /* synthetic */ void accept(wgb a, Object v) {
            accept((wgb<? super Collection>) a, (Collection) v);
        }

        public void c() {
            try {
                U u = this.z1.get();
                Objects.requireNonNull(u, "The buffer supplied is null");
                U u2 = u;
                synchronized (this) {
                    try {
                        U u3 = this.D1;
                        if (u3 == null) {
                            return;
                        }
                        this.D1 = u2;
                        a(u3, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dispose();
                this.u1.onError(th2);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.w1) {
                return;
            }
            this.w1 = true;
            this.C1.dispose();
            this.B1.dispose();
            if (enter()) {
                this.v1.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            synchronized (this) {
                try {
                    U u = this.D1;
                    if (u == null) {
                        return;
                    }
                    this.D1 = null;
                    this.v1.offer(u);
                    this.x1 = true;
                    if (enter()) {
                        n4d.drainLoop(this.v1, this.u1, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            dispose();
            this.u1.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.D1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.B1, d)) {
                this.B1 = d;
                try {
                    U u = this.z1.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.D1 = u;
                    a aVar = new a(this);
                    this.C1 = aVar;
                    this.u1.onSubscribe(this);
                    if (this.w1) {
                        return;
                    }
                    this.A1.subscribe(aVar);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.w1 = true;
                    d.dispose();
                    ur4.error(th, this.u1);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void accept(wgb<? super U> wgbVar, U u) {
            this.u1.onNext((Object) u);
        }
    }

    public z4b(deb<T> source, deb<B> boundary, sqf<U> bufferSupplier) {
        super(source);
        this.b = boundary;
        this.c = bufferSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        this.a.subscribe(new b(new oie(t), this.c, this.b));
    }
}
