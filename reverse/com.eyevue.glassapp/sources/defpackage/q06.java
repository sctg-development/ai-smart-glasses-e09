package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class q06<T> extends oxe<T> implements lo6<T> {
    public final vw5<T> a;
    public final long b;
    public final T c;

    public static final class a<T> implements u76<T>, o84 {
        public final l1f<? super T> a;
        public final long b;
        public final T c;
        public vof d;
        public long e;
        public boolean f;

        public a(l1f<? super T> actual, long index, T defaultValue) {
            this.a = actual;
            this.b = index;
            this.c = defaultValue;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.cancel();
            this.d = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d = bpf.CANCELLED;
            if (this.f) {
                return;
            }
            this.f = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.f) {
                dxd.onError(t);
                return;
            }
            this.f = true;
            this.d = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.b) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.cancel();
            this.d = bpf.CANCELLED;
            this.a.onSuccess(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
                s.request(this.b + 1);
            }
        }
    }

    public q06(vw5<T> source, long index, T defaultValue) {
        this.a = source;
        this.b = index;
        this.c = defaultValue;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new l06(this.a, this.b, this.c, true));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe((u76) new a(observer, this.b, this.c));
    }
}
