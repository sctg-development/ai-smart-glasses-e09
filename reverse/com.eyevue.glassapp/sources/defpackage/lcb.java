package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class lcb<T> extends x3<T, T> {
    public final l91 b;

    public static final class a<T> extends AtomicInteger implements vgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final vgb<? super T> a;
        public final dhe b;
        public final eeb<? extends T> c;
        public final l91 d;

        public a(vgb<? super T> vgbVar, l91 l91Var, dhe dheVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = dheVar;
            this.c = eebVar;
            this.d = l91Var;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            try {
                if (this.d.getAsBoolean()) {
                    this.a.onComplete();
                } else {
                    a();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.b.replace(p84Var);
        }
    }

    public lcb(Observable<T> observable, l91 l91Var) {
        super(observable);
        this.b = l91Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        dhe dheVar = new dhe();
        vgbVar.onSubscribe(dheVar);
        new a(vgbVar, this.b, dheVar, this.a).a();
    }
}
