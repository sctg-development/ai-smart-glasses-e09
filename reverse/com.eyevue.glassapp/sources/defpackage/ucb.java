package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ucb<T> extends w3<T, T> {
    public final tqc<? super Throwable> b;
    public final long c;

    public static final class a<T> extends AtomicInteger implements wgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final wgb<? super T> a;
        public final che b;
        public final deb<? extends T> c;
        public final tqc<? super Throwable> d;
        public long e;

        public a(wgb<? super T> actual, long count, tqc<? super Throwable> predicate, che sa, deb<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = predicate;
            this.e = count;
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
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            long j = this.e;
            if (j != Long.MAX_VALUE) {
                this.e = j - 1;
            }
            if (j == 0) {
                this.a.onError(t);
                return;
            }
            try {
                if (this.d.test(t)) {
                    a();
                } else {
                    this.a.onError(t);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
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

    public ucb(c4b<T> source, long count, tqc<? super Throwable> predicate) {
        super(source);
        this.b = predicate;
        this.c = count;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        che cheVar = new che();
        observer.onSubscribe(cheVar);
        new a(observer, this.c, this.b, cheVar, this.a).a();
    }
}
