package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class kcb<T> extends w3<T, T> {
    public final long b;

    public static final class a<T> extends AtomicInteger implements wgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final wgb<? super T> a;
        public final che b;
        public final deb<? extends T> c;
        public long d;

        public a(wgb<? super T> actual, long count, che sd, deb<? extends T> source) {
            this.a = actual;
            this.b = sd;
            this.c = source;
            this.d = count;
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

        @Override // defpackage.wgb, defpackage.yv9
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

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.b.replace(d);
        }
    }

    public kcb(c4b<T> source, long count) {
        super(source);
        this.b = count;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        che cheVar = new che();
        observer.onSubscribe(cheVar);
        long j = this.b;
        new a(observer, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, cheVar, this.a).a();
    }
}
