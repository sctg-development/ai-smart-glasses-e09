package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class scb<T> extends w3<T, T> {
    public final hz0<? super Integer, ? super Throwable> b;

    public static final class a<T> extends AtomicInteger implements wgb<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final wgb<? super T> a;
        public final che b;
        public final deb<? extends T> c;
        public final hz0<? super Integer, ? super Throwable> d;
        public int e;

        public a(wgb<? super T> actual, hz0<? super Integer, ? super Throwable> predicate, che sa, deb<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = predicate;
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
            try {
                hz0<? super Integer, ? super Throwable> hz0Var = this.d;
                int i = this.e + 1;
                this.e = i;
                if (hz0Var.test(Integer.valueOf(i), t)) {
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

    public scb(c4b<T> source, hz0<? super Integer, ? super Throwable> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        che cheVar = new che();
        observer.onSubscribe(cheVar);
        new a(observer, this.b, cheVar, this.a).a();
    }
}
