package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d06<T> extends m1<T, T> {
    public final tu2<? super T> c;

    public static final class a<T> extends ht0<T, T> {
        public final tu2<? super T> f;

        public a(cq2<? super T> actual, tu2<? super T> onAfterNext) {
            super(actual);
            this.f = onAfterNext;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext((Object) t);
            if (this.e == 0) {
                try {
                    this.f.accept(t);
                } catch (Throwable th) {
                    c(th);
                }
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll = this.c.poll();
            if (tPoll != null) {
                this.f.accept(tPoll);
            }
            return tPoll;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            boolean zTryOnNext = this.a.tryOnNext((Object) t);
            try {
                this.f.accept(t);
            } catch (Throwable th) {
                c(th);
            }
            return zTryOnNext;
        }
    }

    public static final class b<T> extends lt0<T, T> {
        public final tu2<? super T> f;

        public b(oof<? super T> actual, tu2<? super T> onAfterNext) {
            super(actual);
            this.f = onAfterNext;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            this.a.onNext((Object) t);
            if (this.e == 0) {
                try {
                    this.f.accept(t);
                } catch (Throwable th) {
                    c(th);
                }
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll = this.c.poll();
            if (tPoll != null) {
                this.f.accept(tPoll);
            }
            return tPoll;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public d06(vw5<T> source, tu2<? super T> onAfterNext) {
        super(source);
        this.c = onAfterNext;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c));
        } else {
            this.b.subscribe((u76) new b(s, this.c));
        }
    }
}
