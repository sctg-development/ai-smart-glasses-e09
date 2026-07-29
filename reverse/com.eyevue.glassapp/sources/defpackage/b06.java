package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class b06<T, K> extends m1<T, T> {
    public final im6<? super T, K> c;
    public final hz0<? super K, ? super K> d;

    public static final class a<T, K> extends ht0<T, T> {
        public K C;
        public boolean F;
        public final im6<? super T, K> f;
        public final hz0<? super K, ? super K> m;

        public a(cq2<? super T> actual, im6<? super T, K> keySelector, hz0<? super K, ? super K> comparer) {
            super(actual);
            this.f = keySelector;
            this.m = comparer;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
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
                if (this.e != 1) {
                    this.b.request(1L);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            if (this.e != 0) {
                return this.a.tryOnNext((Object) t);
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
                return true;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, K> extends lt0<T, T> implements cq2<T> {
        public K C;
        public boolean F;
        public final im6<? super T, K> f;
        public final hz0<? super K, ? super K> m;

        public b(oof<? super T> actual, im6<? super T, K> keySelector, hz0<? super K, ? super K> comparer) {
            super(actual);
            this.f = keySelector;
            this.m = comparer;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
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
                if (this.e != 1) {
                    this.b.request(1L);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            if (this.e != 0) {
                this.a.onNext((Object) t);
                return true;
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
                return true;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public b06(vw5<T> source, im6<? super T, K> keySelector, hz0<? super K, ? super K> comparer) {
        super(source);
        this.c = keySelector;
        this.d = comparer;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c, this.d));
        } else {
            this.b.subscribe((u76) new b(s, this.c, this.d));
        }
    }
}
