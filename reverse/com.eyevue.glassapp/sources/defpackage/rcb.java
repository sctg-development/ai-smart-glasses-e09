package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class rcb<T> extends x3<T, T> {
    public final iz0<? super Integer, ? super Throwable> b;

    public static final class a<T> extends AtomicInteger implements vgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final vgb<? super T> a;
        public final dhe b;
        public final eeb<? extends T> c;
        public final iz0<? super Integer, ? super Throwable> d;
        public int e;

        public a(vgb<? super T> vgbVar, iz0<? super Integer, ? super Throwable> iz0Var, dhe dheVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = dheVar;
            this.c = eebVar;
            this.d = iz0Var;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.b.isDisposed()) {
                    this.c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                iz0<? super Integer, ? super Throwable> iz0Var = this.d;
                int i = this.e + 1;
                this.e = i;
                if (iz0Var.test(Integer.valueOf(i), th)) {
                    a();
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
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

    public rcb(Observable<T> observable, iz0<? super Integer, ? super Throwable> iz0Var) {
        super(observable);
        this.b = iz0Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        dhe dheVar = new dhe();
        vgbVar.onSubscribe(dheVar);
        new a(vgbVar, this.b, dheVar, this.a).a();
    }
}
