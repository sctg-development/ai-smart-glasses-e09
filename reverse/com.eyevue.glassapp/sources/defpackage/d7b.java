package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d7b<T, K> extends w3<T, T> {
    public final im6<? super T, K> b;
    public final hz0<? super K, ? super K> c;

    public static final class a<T, K> extends jt0<T, T> {
        public K C;
        public boolean F;
        public final im6<? super T, K> f;
        public final hz0<? super K, ? super K> m;

        public a(wgb<? super T> actual, im6<? super T, K> keySelector, hz0<? super K, ? super K> comparer) {
            super(actual);
            this.f = keySelector;
            this.m = comparer;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext((Object) t);
                return;
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            while (true) {
                T tPoll = this.c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f.apply(tPoll);
                if (!this.F) {
                    this.F = true;
                    this.C = kApply;
                    return tPoll;
                }
                if (!this.m.test(this.C, kApply)) {
                    this.C = kApply;
                    return tPoll;
                }
                this.C = kApply;
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public d7b(deb<T> source, im6<? super T, K> keySelector, hz0<? super K, ? super K> comparer) {
        super(source);
        this.b = keySelector;
        this.c = comparer;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
