package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class x56<T> extends m1<T, T> {
    public final long c;

    public static final class a<T> extends AtomicInteger implements u76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final wof b;
        public final p1d<? extends T> c;
        public long d;
        public long e;

        public a(oof<? super T> actual, long count, wof sa, p1d<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = count;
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

    public x56(vw5<T> source, long count) {
        super(source);
        this.c = count;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wof wofVar = new wof(false);
        s.onSubscribe(wofVar);
        long j = this.c;
        new a(s, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, wofVar, this.b).a();
    }
}
