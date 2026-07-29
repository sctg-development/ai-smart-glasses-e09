package defpackage;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class rab<T, R> extends c4b<R> {
    public final c4b<T> a;
    public final im6<? super T, Optional<? extends R>> b;

    public static final class a<T, R> extends jt0<T, R> {
        public final im6<? super T, Optional<? extends R>> f;

        public a(wgb<? super R> downstream, im6<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.f = mapper;
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                Optional<? extends R> optionalApply = this.f.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    this.a.onNext(optional.get());
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        public R poll() throws Throwable {
            Optional<? extends R> optional;
            do {
                T tPoll = this.c.poll();
                if (tPoll == null) {
                    return null;
                }
                Optional<? extends R> optionalApply = this.f.apply(tPoll);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                optional = optionalApply;
            } while (!optional.isPresent());
            return optional.get();
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public rab(c4b<T> source, im6<? super T, Optional<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
