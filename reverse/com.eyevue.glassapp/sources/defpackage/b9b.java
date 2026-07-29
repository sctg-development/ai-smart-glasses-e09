package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class b9b<T> extends c4b<T> {
    public final p1d<? extends T> a;

    public static final class a<T> implements u76<T>, o84 {
        public final wgb<? super T> a;
        public vof b;

        public a(wgb<? super T> o) {
            this.a = o;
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
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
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

    public b9b(p1d<? extends T> publisher) {
        this.a = publisher;
    }

    @Override // defpackage.c4b
    public void subscribeActual(final wgb<? super T> o) {
        this.a.subscribe(new a(o));
    }
}
