package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yh2 extends he2 {
    public final zh2 a;
    public final im6<? super Throwable, ? extends zh2> b;

    public static final class a extends AtomicReference<o84> implements mh2, o84 {
        private static final long serialVersionUID = 5018523762564524046L;
        public final mh2 a;
        public final im6<? super Throwable, ? extends zh2> b;
        public boolean c;

        public a(mh2 observer, im6<? super Throwable, ? extends zh2> errorMapper) {
            this.a = observer;
            this.b = errorMapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (this.c) {
                this.a.onError(e);
                return;
            }
            this.c = true;
            try {
                zh2 zh2VarApply = this.b.apply(e);
                Objects.requireNonNull(zh2VarApply, "The errorMapper returned a null CompletableSource");
                zh2VarApply.subscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            c94.replace(this, d);
        }
    }

    public yh2(zh2 source, im6<? super Throwable, ? extends zh2> errorMapper) {
        this.a = source;
        this.b = errorMapper;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        a aVar = new a(observer, this.b);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
