package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class hz5<T> extends oxe<Long> implements lo6<Long> {
    public final vw5<T> a;

    public static final class a implements u76<Object>, o84 {
        public final l1f<? super Long> a;
        public vof b;
        public long c;

        public a(l1f<? super Long> downstream) {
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
            this.a.onSuccess(Long.valueOf(this.c));
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            this.c++;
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

    public hz5(vw5<T> source) {
        this.a = source;
    }

    @Override // defpackage.lo6
    public vw5<Long> fuseToFlowable() {
        return dxd.onAssembly(new fz5(this.a));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Long> observer) {
        this.a.subscribe((u76) new a(observer));
    }
}
