package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ye2 extends he2 {
    public final Iterable<? extends zh2> a;

    public static final class a extends AtomicInteger implements mh2 {
        private static final long serialVersionUID = -7965400327305809232L;
        public final mh2 a;
        public final Iterator<? extends zh2> b;
        public final che c = new che();

        public a(mh2 actual, Iterator<? extends zh2> sources) {
            this.a = actual;
            this.b = sources;
        }

        public void a() {
            if (!this.c.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends zh2> it = this.b;
                while (!this.c.isDisposed()) {
                    try {
                        if (!it.hasNext()) {
                            this.a.onComplete();
                            return;
                        }
                        try {
                            zh2 next = it.next();
                            Objects.requireNonNull(next, "The CompletableSource returned is null");
                            next.subscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            this.a.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        this.a.onError(th2);
                        return;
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
            this.c.replace(d);
        }
    }

    public ye2(Iterable<? extends zh2> sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        try {
            Iterator<? extends zh2> it = this.a.iterator();
            Objects.requireNonNull(it, "The iterator returned is null");
            a aVar = new a(observer, it);
            observer.onSubscribe(aVar.c);
            aVar.a();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
