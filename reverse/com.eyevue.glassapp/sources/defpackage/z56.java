package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class z56<T> extends m1<T, T> {
    public final j91 c;

    public static final class a<T> extends AtomicInteger implements u76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final wof b;
        public final p1d<? extends T> c;
        public final j91 d;
        public long e;

        public a(oof<? super T> actual, j91 until, wof sa, p1d<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = until;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.b.isCancelled()) {
                    long j = this.e;
                    if (j != 0) {
                        this.e = 0L;
                        this.b.produced(j);
                    }
                    this.c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.oof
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

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.e++;
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            this.b.setSubscription(s);
        }
    }

    public z56(vw5<T> source, j91 until) {
        super(source);
        this.c = until;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wof wofVar = new wof(false);
        s.onSubscribe(wofVar);
        new a(s, this.c, wofVar, this.b).a();
    }
}
