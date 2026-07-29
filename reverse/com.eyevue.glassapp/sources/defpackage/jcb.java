package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class jcb<T> extends x3<T, T> {
    public final long b;

    public static final class a<T> extends AtomicInteger implements vgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final vgb<? super T> a;
        public final dhe b;
        public final eeb<? extends T> c;
        public long d;

        public a(vgb<? super T> vgbVar, long j, dhe dheVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = dheVar;
            this.c = eebVar;
            this.d = j;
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
            long j = this.d;
            if (j != Long.MAX_VALUE) {
                this.d = j - 1;
            }
            if (j != 0) {
                a();
            } else {
                this.a.onComplete();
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

    public jcb(Observable<T> observable, long j) {
        super(observable);
        this.b = j;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        dhe dheVar = new dhe();
        vgbVar.onSubscribe(dheVar);
        long j = this.b;
        new a(vgbVar, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, dheVar, this.a).a();
    }
}
