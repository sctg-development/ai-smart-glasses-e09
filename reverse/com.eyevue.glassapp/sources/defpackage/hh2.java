package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class hh2 extends he2 {
    public final Iterable<? extends zh2> a;

    public static final class a extends AtomicBoolean implements mh2, o84 {
        private static final long serialVersionUID = -7730517613164279224L;
        public final wm2 a;
        public final mh2 b;
        public final AtomicInteger c;

        public a(mh2 actual, wm2 set, AtomicInteger wip) {
            this.b = actual;
            this.a = set;
            this.c = wip;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a.dispose();
            set(true);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.a.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.c.decrementAndGet() == 0) {
                this.b.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.dispose();
            if (compareAndSet(false, true)) {
                this.b.onError(e);
            } else {
                dxd.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.a.add(d);
        }
    }

    public hh2(Iterable<? extends zh2> sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        wm2 wm2Var = new wm2();
        AtomicInteger atomicInteger = new AtomicInteger(1);
        a aVar = new a(observer, wm2Var, atomicInteger);
        observer.onSubscribe(aVar);
        try {
            Iterator<? extends zh2> it = this.a.iterator();
            Objects.requireNonNull(it, "The source iterator returned is null");
            Iterator<? extends zh2> it2 = it;
            while (!wm2Var.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        aVar.onComplete();
                        return;
                    }
                    if (wm2Var.isDisposed()) {
                        return;
                    }
                    try {
                        zh2 next = it2.next();
                        Objects.requireNonNull(next, "The iterator returned a null CompletableSource");
                        zh2 zh2Var = next;
                        if (wm2Var.isDisposed()) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        zh2Var.subscribe(aVar);
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        wm2Var.dispose();
                        aVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    wm2Var.dispose();
                    aVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            observer.onError(th3);
        }
    }
}
