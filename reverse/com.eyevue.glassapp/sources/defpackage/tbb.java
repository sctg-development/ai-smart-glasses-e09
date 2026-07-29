package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tbb<T, R> extends w3<T, R> {
    public final im6<? super c4b<T>, ? extends deb<R>> b;

    public static final class a<T> implements wgb<T> {
        public final m1d<T> a;
        public final AtomicReference<o84> b;

        public a(m1d<T> subject, AtomicReference<o84> target) {
            this.a = subject;
            this.b = target;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            this.a.onNext(value);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.b, d);
        }
    }

    public static final class b<R> extends AtomicReference<o84> implements wgb<R>, o84 {
        private static final long serialVersionUID = 854110278590336484L;
        public final wgb<? super R> a;
        public o84 b;

        public b(wgb<? super R> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            c94.dispose(this);
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            c94.dispose(this);
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(R value) {
            this.a.onNext(value);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public tbb(final deb<T> source, final im6<? super c4b<T>, ? extends deb<R>> selector) {
        super(source);
        this.b = selector;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> wgbVar) {
        m1d m1dVarCreate = m1d.create();
        try {
            deb<R> debVarApply = this.b.apply(m1dVarCreate);
            Objects.requireNonNull(debVarApply, "The selector returned a null ObservableSource");
            deb<R> debVar = debVarApply;
            b bVar = new b(wgbVar);
            debVar.subscribe(bVar);
            this.a.subscribe(new a(m1dVarCreate, bVar));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, wgbVar);
        }
    }
}
