package defpackage;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class q36<T, R> extends vw5<R> {
    public final vw5<T> b;
    public final im6<? super T, Optional<? extends R>> c;

    public static final class a<T, R> extends ht0<T, R> {
        public final im6<? super T, Optional<? extends R>> f;

        public a(cq2<? super R> downstream, im6<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.f = mapper;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.exe
        public R poll() throws Throwable {
            while (true) {
                T tPoll = this.c.poll();
                if (tPoll == null) {
                    return null;
                }
                Optional<? extends R> optionalApply = this.f.apply(tPoll);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    return optional.get();
                }
                if (this.e == 2) {
                    this.c.request(1L);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return true;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return true;
            }
            try {
                Optional<? extends R> optionalApply = this.f.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    return this.a.tryOnNext(optional.get());
                }
                return false;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, R> extends lt0<T, R> implements cq2<T> {
        public final im6<? super T, Optional<? extends R>> f;

        public b(oof<? super R> downstream, im6<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.f = mapper;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.exe
        public R poll() throws Throwable {
            while (true) {
                T tPoll = this.c.poll();
                if (tPoll == null) {
                    return null;
                }
                Optional<? extends R> optionalApply = this.f.apply(tPoll);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    return optional.get();
                }
                if (this.e == 2) {
                    this.c.request(1L);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return true;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return true;
            }
            try {
                Optional<? extends R> optionalApply = this.f.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (!optional.isPresent()) {
                    return false;
                }
                this.a.onNext(optional.get());
                return true;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public q36(vw5<T> source, im6<? super T, Optional<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c));
        } else {
            this.b.subscribe((u76) new b(s, this.c));
        }
    }
}
