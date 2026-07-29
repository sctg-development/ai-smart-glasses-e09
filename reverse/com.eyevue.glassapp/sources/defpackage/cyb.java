package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class cyb<T> extends lxb<T> {
    public final lxb<T> a;
    public final tu2<? super T> b;
    public final tu2<? super T> c;
    public final tu2<? super Throwable> d;
    public final k8 e;
    public final k8 f;
    public final tu2<? super vof> g;
    public final o79 h;
    public final k8 i;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final cyb<T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> actual, cyb<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        @Override // defpackage.vof
        public void cancel() {
            try {
                this.b.i.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            try {
                this.b.e.run();
                this.a.onComplete();
                try {
                    this.b.f.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.a.onError(th2);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            try {
                this.b.d.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                t = new an2(t, th);
            }
            this.a.onError(t);
            try {
                this.b.f.run();
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(th2);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                this.b.b.accept(t);
                this.a.onNext(t);
                try {
                    this.b.c.accept(t);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                onError(th2);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                try {
                    this.b.g.accept(s);
                    this.a.onSubscribe(this);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    s.cancel();
                    this.a.onSubscribe(os4.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            try {
                this.b.h.accept(n);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.c.request(n);
        }
    }

    public cyb(lxb<T> source, tu2<? super T> onNext, tu2<? super T> onAfterNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminated, tu2<? super vof> onSubscribe, o79 onRequest, k8 onCancel) {
        this.a = source;
        Objects.requireNonNull(onNext, "onNext is null");
        this.b = onNext;
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        this.c = onAfterNext;
        Objects.requireNonNull(onError, "onError is null");
        this.d = onError;
        Objects.requireNonNull(onComplete, "onComplete is null");
        this.e = onComplete;
        Objects.requireNonNull(onAfterTerminated, "onAfterTerminated is null");
        this.f = onAfterTerminated;
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        this.g = onSubscribe;
        Objects.requireNonNull(onRequest, "onRequest is null");
        this.h = onRequest;
        Objects.requireNonNull(onCancel, "onCancel is null");
        this.i = onCancel;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super T>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oofVarArr[i] = new a(oofVarArrOnSubscribe[i], this);
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
