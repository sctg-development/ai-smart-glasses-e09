package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ig2<T> extends he2 {
    public final p1d<T> a;

    public static final class a<T> implements u76<T>, o84 {
        public final mh2 a;
        public vof b;

        public a(mh2 downstream) {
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
    }

    public ig2(p1d<T> flowable) {
        this.a = flowable;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 downstream) {
        this.a.subscribe(new a(downstream));
    }
}
