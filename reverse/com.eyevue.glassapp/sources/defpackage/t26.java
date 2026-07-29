package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class t26<T> extends he2 implements lo6<T> {
    public final vw5<T> a;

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
            this.b = bpf.CANCELLED;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b = bpf.CANCELLED;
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

    public t26(vw5<T> source) {
        this.a = source;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new r26(this.a));
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 t) {
        this.a.subscribe((u76) new a(t));
    }
}
