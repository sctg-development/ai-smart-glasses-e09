package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class tcb<T> extends x3<T, T> {
    public final sqc<? super Throwable> b;
    public final long c;

    public static final class a<T> extends AtomicInteger implements vgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final vgb<? super T> a;
        public final dhe b;
        public final eeb<? extends T> c;
        public final sqc<? super Throwable> d;
        public long e;

        public a(vgb<? super T> vgbVar, long j, sqc<? super Throwable> sqcVar, dhe dheVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = dheVar;
            this.c = eebVar;
            this.d = sqcVar;
            this.e = j;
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
            long j = this.e;
            if (j != Long.MAX_VALUE) {
                this.e = j - 1;
            }
            if (j == 0) {
                this.a.onError(th);
                return;
            }
            try {
                if (this.d.test(th)) {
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

    public tcb(Observable<T> observable, long j, sqc<? super Throwable> sqcVar) {
        super(observable);
        this.b = sqcVar;
        this.c = j;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        dhe dheVar = new dhe();
        vgbVar.onSubscribe(dheVar);
        new a(vgbVar, this.c, this.b, dheVar, this.a).a();
    }
}
