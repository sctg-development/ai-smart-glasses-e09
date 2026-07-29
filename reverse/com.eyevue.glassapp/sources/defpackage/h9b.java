package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class h9b<T, S> extends Observable<T> {
    public final Callable<S> a;
    public final fz0<S, kq4<T>, S> b;
    public final su2<? super S> c;

    public h9b(Callable<S> callable, fz0<S, kq4<T>, S> fz0Var, su2<? super S> su2Var) {
        this.a = callable;
        this.b = fz0Var;
        this.c = su2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            a aVar = new a(vgbVar, this.b, this.c, this.a.call());
            vgbVar.onSubscribe(aVar);
            aVar.run();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }

    public static final class a<T, S> implements kq4<T>, p84 {
        public final vgb<? super T> a;
        public final fz0<S, ? super kq4<T>, S> b;
        public final su2<? super S> c;
        public S d;
        public volatile boolean e;
        public boolean f;
        public boolean m;

        public a(vgb<? super T> vgbVar, fz0<S, ? super kq4<T>, S> fz0Var, su2<? super S> su2Var, S s) {
            this.a = vgbVar;
            this.b = fz0Var;
            this.c = su2Var;
            this.d = s;
        }

        private void dispose(S s) {
            try {
                this.c.accept(s);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.kq4
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.a.onComplete();
        }

        @Override // defpackage.kq4
        public void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f = true;
            this.a.onError(th);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            if (this.m) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.m = true;
                this.a.onNext(t);
            }
        }

        public void run() {
            S sApply = this.d;
            if (this.e) {
                this.d = null;
                dispose(sApply);
                return;
            }
            fz0<S, ? super kq4<T>, S> fz0Var = this.b;
            while (!this.e) {
                this.m = false;
                try {
                    sApply = fz0Var.apply(sApply, this);
                    if (this.f) {
                        this.e = true;
                        this.d = null;
                        dispose(sApply);
                        return;
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.d = null;
                    this.e = true;
                    onError(th);
                    dispose(sApply);
                    return;
                }
            }
            this.d = null;
            dispose(sApply);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e = true;
        }
    }
}
