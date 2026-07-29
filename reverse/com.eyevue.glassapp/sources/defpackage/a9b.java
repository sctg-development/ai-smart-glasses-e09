package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class a9b<T> extends Observable<T> {
    public final p1d<? extends T> a;

    public static final class a<T> implements v76<T>, p84 {
        public final vgb<? super T> a;
        public vof b;

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.cancel();
            this.b = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public a9b(p1d<? extends T> p1dVar) {
        this.a = p1dVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
