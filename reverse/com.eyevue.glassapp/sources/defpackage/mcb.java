package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class mcb<T> extends w3<T, T> {
    public final j91 b;

    public static final class a<T> extends AtomicInteger implements wgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final wgb<? super T> a;
        public final che b;
        public final deb<? extends T> c;
        public final j91 d;

        public a(wgb<? super T> actual, j91 until, che sd, deb<? extends T> source) {
            this.a = actual;
            this.b = sd;
            this.c = source;
            this.d = until;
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            try {
                if (this.d.getAsBoolean()) {
                    this.a.onComplete();
                } else {
                    a();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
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

    public mcb(c4b<T> source, j91 until) {
        super(source);
        this.b = until;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        che cheVar = new che();
        observer.onSubscribe(cheVar);
        new a(observer, this.b, cheVar, this.a).a();
    }
}
