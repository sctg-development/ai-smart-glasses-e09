package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ogb<T, U, R> extends w3<T, R> {
    public final ez0<? super T, ? super U, ? extends R> b;
    public final deb<? extends U> c;

    public static final class a<T, U, R> extends AtomicReference<U> implements wgb<T>, o84 {
        private static final long serialVersionUID = -312246233408980075L;
        public final wgb<? super R> a;
        public final ez0<? super T, ? super U, ? extends R> b;
        public final AtomicReference<o84> c = new AtomicReference<>();
        public final AtomicReference<o84> d = new AtomicReference<>();

        public a(wgb<? super R> actual, ez0<? super T, ? super U, ? extends R> combiner) {
            this.a = actual;
            this.b = combiner;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.c);
            c94.dispose(this.d);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.c.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            c94.dispose(this.d);
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            c94.dispose(this.d);
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    R rApply = this.b.apply(t, u);
                    Objects.requireNonNull(rApply, "The combiner returned a null value");
                    this.a.onNext(rApply);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dispose();
                    this.a.onError(th);
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.c, d);
        }

        public void otherError(Throwable e) {
            c94.dispose(this.c);
            this.a.onError(e);
        }

        public boolean setOther(o84 o) {
            return c94.setOnce(this.d, o);
        }
    }

    public final class b implements wgb<U> {
        public final a<T, U, R> a;

        public b(a<T, U, R> parent) {
            this.a = parent;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.otherError(t);
        }

        @Override // defpackage.wgb
        public void onNext(U t) {
            this.a.lazySet(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.setOther(d);
        }
    }

    public ogb(deb<T> source, ez0<? super T, ? super U, ? extends R> combiner, deb<? extends U> other) {
        super(source);
        this.b = combiner;
        this.c = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> t) {
        oie oieVar = new oie(t);
        a aVar = new a(oieVar, this.b);
        oieVar.onSubscribe(aVar);
        this.c.subscribe(new b(aVar));
        this.a.subscribe(aVar);
    }
}
