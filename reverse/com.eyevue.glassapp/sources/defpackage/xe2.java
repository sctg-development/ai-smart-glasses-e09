package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class xe2 extends ie2 {
    public final Iterable<? extends ai2> a;

    public static final class a extends AtomicInteger implements nh2 {
        private static final long serialVersionUID = -7965400327305809232L;
        public final nh2 a;
        public final Iterator<? extends ai2> b;
        public final dhe c = new dhe();

        public a(nh2 nh2Var, Iterator<? extends ai2> it) {
            this.a = nh2Var;
            this.b = it;
        }

        public void a() {
            if (!this.c.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends ai2> it = this.b;
                while (!this.c.isDisposed()) {
                    try {
                        if (!it.hasNext()) {
                            this.a.onComplete();
                            return;
                        }
                        try {
                            ((ai2) d3b.requireNonNull(it.next(), "The CompletableSource returned is null")).subscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            this.a.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        this.a.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // defpackage.nh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.c.replace(p84Var);
        }
    }

    public xe2(Iterable<? extends ai2> iterable) {
        this.a = iterable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        try {
            a aVar = new a(nh2Var, (Iterator) d3b.requireNonNull(this.a.iterator(), "The iterator returned is null"));
            nh2Var.onSubscribe(aVar.c);
            aVar.a();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, nh2Var);
        }
    }
}
