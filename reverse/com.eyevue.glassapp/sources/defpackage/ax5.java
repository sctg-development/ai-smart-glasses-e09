package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ax5<T> extends oxe<Boolean> implements lo6<Boolean> {
    public final vw5<T> a;
    public final tqc<? super T> b;

    public static final class a<T> implements u76<T>, o84 {
        public final l1f<? super Boolean> a;
        public final tqc<? super T> b;
        public vof c;
        public boolean d;

        public a(l1f<? super Boolean> actual, tqc<? super T> predicate) {
            this.a = actual;
            this.b = predicate;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.cancel();
            this.c = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c = bpf.CANCELLED;
            this.a.onSuccess(Boolean.TRUE);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            this.c = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                if (this.b.test(t)) {
                    return;
                }
                this.d = true;
                this.c.cancel();
                this.c = bpf.CANCELLED;
                this.a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c.cancel();
                this.c = bpf.CANCELLED;
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public ax5(vw5<T> source, tqc<? super T> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.lo6
    public vw5<Boolean> fuseToFlowable() {
        return dxd.onAssembly(new yw5(this.a, this.b));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        this.a.subscribe((u76) new a(observer, this.b));
    }
}
