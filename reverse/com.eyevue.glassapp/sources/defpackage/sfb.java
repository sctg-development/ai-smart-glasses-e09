package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class sfb<T, U extends Collection<? super T>> extends x3<T, U> {
    public final Callable<U> b;

    public static final class a<T, U extends Collection<? super T>> implements vgb<T>, p84 {
        public final vgb<? super U> a;
        public p84 b;
        public U c;

        public a(vgb<? super U> vgbVar, U u) {
            this.a = vgbVar;
            this.c = u;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            U u = this.c;
            this.c = null;
            this.a.onNext(u);
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = null;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.c.add(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public sfb(eeb<T> eebVar, int i) {
        super(eebVar);
        this.b = ho6.createArrayList(i);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        try {
            this.a.subscribe(new a(vgbVar, (Collection) d3b.requireNonNull(this.b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }

    public sfb(eeb<T> eebVar, Callable<U> callable) {
        super(eebVar);
        this.b = callable;
    }
}
