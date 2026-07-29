package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class oab<T, U> extends w3<T, U> {
    public final im6<? super T, ? extends U> b;

    public static final class a<T, U> extends jt0<T, U> {
        public final im6<? super T, ? extends U> f;

        public a(wgb<? super U> actual, im6<? super T, ? extends U> mapper) {
            super(actual);
            this.f = mapper;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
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
                U uApply = this.f.apply(t);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.a.onNext((Object) uApply);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public U poll() throws Throwable {
            T tPoll = this.c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public oab(deb<T> source, im6<? super T, ? extends U> function) {
        super(source);
        this.b = function;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
