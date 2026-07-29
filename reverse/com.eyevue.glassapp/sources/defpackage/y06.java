package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class y06<T> extends m1<T, T> {
    public final tqc<? super T> c;

    public static final class a<T> extends ht0<T, T> {
        public final tqc<? super T> f;

        public a(cq2<? super T> actual, tqc<? super T> filter) {
            super(actual);
            this.f = filter;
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
            r5d<T> r5dVar = this.c;
            tqc<? super T> tqcVar = this.f;
            while (true) {
                T tPoll = r5dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (tqcVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    r5dVar.request(1L);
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
                return this.a.tryOnNext(null);
            }
            try {
                return this.f.test(t) && this.a.tryOnNext((Object) t);
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T> extends lt0<T, T> implements cq2<T> {
        public final tqc<? super T> f;

        public b(oof<? super T> actual, tqc<? super T> filter) {
            super(actual);
            this.f = filter;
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
            r5d<T> r5dVar = this.c;
            tqc<? super T> tqcVar = this.f;
            while (true) {
                T tPoll = r5dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (tqcVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    r5dVar.request(1L);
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
                this.a.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f.test(t);
                if (zTest) {
                    this.a.onNext((Object) t);
                }
                return zTest;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public y06(vw5<T> source, tqc<? super T> predicate) {
        super(source);
        this.c = predicate;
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
