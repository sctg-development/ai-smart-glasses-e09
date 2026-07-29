package defpackage;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class xxb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, Optional<? extends R>> b;

    public static final class a<T, R> implements cq2<T>, vof {
        public final cq2<? super R> a;
        public final im6<? super T, Optional<? extends R>> b;
        public vof c;
        public boolean d;

        public a(cq2<? super R> actual, im6<? super T, Optional<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.c.request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                Optional<? extends R> optionalApply = this.b.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null value");
                Optional<? extends R> optional = optionalApply;
                return optional.isPresent() && this.a.tryOnNext(optional.get());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    public static final class b<T, R> implements cq2<T>, vof {
        public final oof<? super R> a;
        public final im6<? super T, Optional<? extends R>> b;
        public vof c;
        public boolean d;

        public b(oof<? super R> actual, im6<? super T, Optional<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.c.request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return true;
            }
            try {
                Optional<? extends R> optionalApply = this.b.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (!optional.isPresent()) {
                    return false;
                }
                this.a.onNext(optional.get());
                return true;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
                return true;
            }
        }
    }

    public xxb(lxb<T> source, im6<? super T, Optional<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super R>[] subscribers) {
        if (a(subscribers)) {
            int length = subscribers.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<? super R> oofVar = subscribers[i];
                if (oofVar instanceof cq2) {
                    oofVarArr[i] = new a((cq2) oofVar, this.b);
                } else {
                    oofVarArr[i] = new b(oofVar, this.b);
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
