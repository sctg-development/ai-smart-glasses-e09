package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f36<T> extends fr9<T> {
    public final p1d<T> a;

    public static final class a<T> implements u76<T>, o84 {
        public final yv9<? super T> a;
        public vof b;
        public T c;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.cancel();
            this.b = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = bpf.CANCELLED;
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b = bpf.CANCELLED;
            this.c = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.c = t;
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public f36(p1d<T> source) {
        this.a = source;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
