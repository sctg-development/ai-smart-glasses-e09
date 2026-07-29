package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class h66<T> extends m1<T, T> {
    public final tqc<? super Throwable> c;
    public final long d;

    public static final class a<T> extends AtomicInteger implements u76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final wof b;
        public final p1d<? extends T> c;
        public final tqc<? super Throwable> d;
        public long e;
        public long f;

        public a(oof<? super T> actual, long count, tqc<? super Throwable> predicate, wof sa, p1d<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = predicate;
            this.e = count;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.b.isCancelled()) {
                    long j = this.f;
                    if (j != 0) {
                        this.f = 0L;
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
            this.a.onComplete();
        }

        @Override // defpackage.oof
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

        @Override // defpackage.oof
        public void onNext(T t) {
            this.f++;
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            this.b.setSubscription(s);
        }
    }

    public h66(vw5<T> source, long count, tqc<? super Throwable> predicate) {
        super(source);
        this.c = predicate;
        this.d = count;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wof wofVar = new wof(false);
        s.onSubscribe(wofVar);
        new a(s, this.d, this.c, wofVar, this.b).a();
    }
}
