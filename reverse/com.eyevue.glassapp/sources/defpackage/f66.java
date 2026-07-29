package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class f66<T> extends m1<T, T> {
    public final hz0<? super Integer, ? super Throwable> c;

    public static final class a<T> extends AtomicInteger implements u76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final wof b;
        public final p1d<? extends T> c;
        public final hz0<? super Integer, ? super Throwable> d;
        public int e;
        public long f;

        public a(oof<? super T> actual, hz0<? super Integer, ? super Throwable> predicate, wof sa, p1d<? extends T> source) {
            this.a = actual;
            this.b = sa;
            this.c = source;
            this.d = predicate;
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

    public f66(vw5<T> source, hz0<? super Integer, ? super Throwable> predicate) {
        super(source);
        this.c = predicate;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wof wofVar = new wof(false);
        s.onSubscribe(wofVar);
        new a(s, this.c, wofVar, this.b).a();
    }
}
