package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class h36<T> extends oxe<T> {
    public final p1d<T> a;
    public final T b;

    public static final class a<T> implements u76<T>, o84 {
        public final l1f<? super T> a;
        public final T b;
        public vof c;
        public T d;

        public a(l1f<? super T> actual, T defaultItem) {
            this.a = actual;
            this.b = defaultItem;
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
            T t = this.d;
            if (t != null) {
                this.d = null;
                this.a.onSuccess(t);
                return;
            }
            T t2 = this.b;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.c = bpf.CANCELLED;
            this.d = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.d = t;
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

    public h36(p1d<T> source, T defaultItem) {
        this.a = source;
        this.b = defaultItem;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
