package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class vr9<T> extends oxe<Boolean> implements r47<T> {
    public final nw9<T> a;
    public final Object b;

    public static final class a implements yv9<Object>, o84 {
        public final l1f<? super Boolean> a;
        public final Object b;
        public o84 c;

        public a(l1f<? super Boolean> actual, Object value) {
            this.a = actual;
            this.b = value;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.c = c94.DISPOSED;
            this.a.onSuccess(Boolean.FALSE);
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.c = c94.DISPOSED;
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(Object value) {
            this.c = c94.DISPOSED;
            this.a.onSuccess(Boolean.valueOf(Objects.equals(value, this.b)));
        }
    }

    public vr9(nw9<T> source, Object value) {
        this.a = source;
        this.b = value;
    }

    @Override // defpackage.r47
    public nw9<T> source() {
        return this.a;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
