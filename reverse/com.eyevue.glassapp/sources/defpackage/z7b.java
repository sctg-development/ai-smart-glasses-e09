package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class z7b<T> extends x3<T, T> {
    public final sqc<? super T> b;

    public static final class a<T> extends kt0<T, T> {
        public final sqc<? super T> f;

        public a(vgb<? super T> vgbVar, sqc<? super T> sqcVar) {
            super(vgbVar);
            this.f = sqcVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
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

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f.test(tPoll));
            return tPoll;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public z7b(eeb<T> eebVar, sqc<? super T> sqcVar) {
        super(eebVar);
        this.b = sqcVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
