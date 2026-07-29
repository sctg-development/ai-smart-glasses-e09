package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class a8b<T> extends w3<T, T> {
    public final tqc<? super T> b;

    public static final class a<T> extends jt0<T, T> {
        public final tqc<? super T> f;

        public a(wgb<? super T> actual, tqc<? super T> filter) {
            super(actual);
            this.f = filter;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                if (this.f.test(t)) {
                    this.a.onNext((Object) t);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll;
            do {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f.test(tPoll));
            return tPoll;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public a8b(deb<T> source, tqc<? super T> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
