package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class o0f<T> extends oxe<T> {
    public final p1d<? extends T> a;

    public static final class a<T> implements u76<T>, o84 {
        public final l1f<? super T> a;
        public vof b;
        public T c;
        public boolean d;
        public volatile boolean e;

        public a(l1f<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e = true;
            this.b.cancel();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            T t = this.c;
            this.c = null;
            if (t == null) {
                this.a.onError(new NoSuchElementException("The source Publisher is empty"));
            } else {
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            this.c = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.c == null) {
                this.c = t;
                return;
            }
            this.b.cancel();
            this.d = true;
            this.c = null;
            this.a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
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

    public o0f(p1d<? extends T> publisher) {
        this.a = publisher;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
