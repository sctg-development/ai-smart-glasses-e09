package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d76<T> extends fr9<T> implements lo6<T> {
    public final vw5<T> a;

    public static final class a<T> implements u76<T>, o84 {
        public final yv9<? super T> a;
        public vof b;
        public boolean c;
        public T d;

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
            if (this.c) {
                return;
            }
            this.c = true;
            this.b = bpf.CANCELLED;
            T t = this.d;
            this.d = null;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
                return;
            }
            this.c = true;
            this.b = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.c) {
                return;
            }
            if (this.d == null) {
                this.d = t;
                return;
            }
            this.c = true;
            this.b.cancel();
            this.b = bpf.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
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

    public d76(vw5<T> source) {
        this.a = source;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new b76(this.a, null, false));
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe((u76) new a(observer));
    }
}
