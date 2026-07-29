package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r26<T> extends m1<T, T> {

    public static final class a<T> implements u76<T>, r5d<T> {
        public final oof<? super T> a;
        public vof b;

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.exe
        public void clear() {
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return true;
        }

        @Override // defpackage.exe
        public boolean offer(T e) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return null;
        }

        @Override // defpackage.vof
        public void request(long n) {
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return mode & 2;
        }

        @Override // defpackage.exe
        public boolean offer(T v1, T v2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public r26(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(final oof<? super T> t) {
        this.b.subscribe((u76) new a(t));
    }
}
