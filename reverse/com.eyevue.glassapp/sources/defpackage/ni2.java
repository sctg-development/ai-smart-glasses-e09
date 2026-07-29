package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class ni2<T> extends Observable<T> {
    public final ai2 a;

    public static final class a extends yt0<Void> implements nh2 {
        public final vgb<?> a;
        public p84 b;

        public a(vgb<?> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.fxe
        public void clear() {
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return true;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return i & 2;
        }

        @Override // defpackage.fxe
        public Void poll() throws Exception {
            return null;
        }
    }

    public ni2(ai2 ai2Var) {
        this.a = ai2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
