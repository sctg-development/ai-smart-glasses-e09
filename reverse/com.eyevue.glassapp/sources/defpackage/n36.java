package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class n36<T, U> extends m1<T, U> {
    public final im6<? super T, ? extends U> c;

    public static final class a<T, U> extends ht0<T, U> {
        public final im6<? super T, ? extends U> f;

        public a(cq2<? super U> actual, im6<? super T, ? extends U> function) {
            super(actual);
            this.f = function;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return true;
            }
            if (this.e != 0) {
                this.a.tryOnNext(null);
                return true;
            }
            try {
                U uApply = this.f.apply(t);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                return this.a.tryOnNext((Object) uApply);
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, U> extends lt0<T, U> {
        public final im6<? super T, ? extends U> f;

        public b(oof<? super U> actual, im6<? super T, ? extends U> mapper) {
            super(actual);
            this.f = mapper;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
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

    public n36(vw5<T> source, im6<? super T, ? extends U> mapper) {
        super(source);
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c));
        } else {
            this.b.subscribe((u76) new b(s, this.c));
        }
    }
}
