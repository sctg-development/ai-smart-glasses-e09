package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class we2 extends he2 {
    public final zh2[] a;

    public static final class a extends AtomicInteger implements mh2 {
        private static final long serialVersionUID = -7965400327305809232L;
        public final mh2 a;
        public final zh2[] b;
        public int c;
        public final che d = new che();

        public a(mh2 actual, zh2[] sources) {
            this.a = actual;
            this.b = sources;
        }

        public void a() {
            if (!this.d.isDisposed() && getAndIncrement() == 0) {
                zh2[] zh2VarArr = this.b;
                while (!this.d.isDisposed()) {
                    int i = this.c;
                    this.c = i + 1;
                    if (i == zh2VarArr.length) {
                        this.a.onComplete();
                        return;
                    } else {
                        zh2VarArr[i].subscribe(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // defpackage.mh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.d.replace(d);
        }
    }

    public we2(zh2[] sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        a aVar = new a(observer, this.a);
        observer.onSubscribe(aVar.d);
        aVar.a();
    }
}
