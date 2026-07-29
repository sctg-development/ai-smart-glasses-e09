package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class n06<T> extends fr9<T> implements lo6<T> {
    public final vw5<T> a;
    public final long b;

    public static final class a<T> implements u76<T>, o84 {
        public final yv9<? super T> a;
        public final long b;
        public vof c;
        public long d;
        public boolean e;

        public a(yv9<? super T> actual, long index) {
            this.a = actual;
            this.b = index;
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
            this.c = bpf.CANCELLED;
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
                return;
            }
            this.e = true;
            this.c = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            long j = this.d;
            if (j != this.b) {
                this.d = j + 1;
                return;
            }
            this.e = true;
            this.c.cancel();
            this.c = bpf.CANCELLED;
            this.a.onSuccess(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(this.b + 1);
            }
        }
    }

    public n06(vw5<T> source, long index) {
        this.a = source;
        this.b = index;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new l06(this.a, this.b, null, false));
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe((u76) new a(observer, this.b));
    }
}
