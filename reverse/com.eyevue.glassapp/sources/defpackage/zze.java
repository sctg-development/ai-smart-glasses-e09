package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class zze<T, R> extends Observable<R> {
    public final o2f<T> a;
    public final fm6<? super T, ? extends Iterable<? extends R>> b;

    public static final class a<T, R> extends ot0<R> implements m1f<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends Iterable<? extends R>> b;
        public p84 c;
        public volatile Iterator<? extends R> d;
        public volatile boolean e;
        public boolean f;

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
        }

        @Override // defpackage.fxe
        public void clear() {
            this.d = null;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e = true;
            this.c.dispose();
            this.c = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d == null;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            vgb<? super R> vgbVar = this.a;
            try {
                Iterator<? extends R> it = this.b.apply(t).iterator();
                if (!it.hasNext()) {
                    vgbVar.onComplete();
                    return;
                }
                if (this.f) {
                    this.d = it;
                    vgbVar.onNext(null);
                    vgbVar.onComplete();
                    return;
                }
                while (!this.e) {
                    try {
                        vgbVar.onNext(it.next());
                        if (this.e) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                vgbVar.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            vgbVar.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        vgbVar.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                this.a.onError(th3);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public R poll() throws Exception {
            Iterator<? extends R> it = this.d;
            if (it == null) {
                return null;
            }
            R r = (R) d3b.requireNonNull(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.d = null;
            }
            return r;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f = true;
            return 2;
        }
    }

    public zze(o2f<T> o2fVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
        this.a = o2fVar;
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
