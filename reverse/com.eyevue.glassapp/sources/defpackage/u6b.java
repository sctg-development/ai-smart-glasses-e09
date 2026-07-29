package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class u6b<T, U> extends Observable<T> {
    public final eeb<? extends T> a;
    public final eeb<U> b;

    public final class a implements vgb<U> {
        public final dhe a;
        public final vgb<? super T> b;
        public boolean c;

        /* JADX INFO: renamed from: u6b$a$a, reason: collision with other inner class name */
        public final class C0706a implements vgb<T> {
            public C0706a() {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.b.onComplete();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.b.onError(th);
            }

            @Override // defpackage.vgb
            public void onNext(T t) {
                a.this.b.onNext(t);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                a.this.a.update(p84Var);
            }
        }

        public a(dhe dheVar, vgb<? super T> vgbVar) {
            this.a = dheVar;
            this.b = vgbVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            u6b.this.a.subscribe(new C0706a());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(U u) {
            onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.update(p84Var);
        }
    }

    public u6b(eeb<? extends T> eebVar, eeb<U> eebVar2) {
        this.a = eebVar;
        this.b = eebVar2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        dhe dheVar = new dhe();
        vgbVar.onSubscribe(dheVar);
        this.b.subscribe(new a(dheVar, vgbVar));
    }
}
