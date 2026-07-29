package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f7b<T> extends w3<T, T> {
    public final tu2<? super T> b;

    public static final class a<T> extends jt0<T, T> {
        public final tu2<? super T> f;

        public a(wgb<? super T> actual, tu2<? super T> onAfterNext) {
            super(actual);
            this.f = onAfterNext;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wgb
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
    }

    public f7b(deb<T> source, tu2<? super T> onAfterNext) {
        super(source);
        this.b = onAfterNext;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
