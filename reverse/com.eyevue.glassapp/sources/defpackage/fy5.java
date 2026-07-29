package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class fy5<T> extends vw5<T> {
    public final p1d<? extends T>[] b;
    public final boolean c;

    public static final class a<T> extends wof implements u76<T> {
        private static final long serialVersionUID = -8158322871608889516L;
        public final oof<? super T> F;
        public final p1d<? extends T>[] H;
        public final boolean L;
        public final AtomicInteger M;
        public int N;
        public List<Throwable> Q;
        public long X;

        public a(p1d<? extends T>[] sources, boolean delayError, oof<? super T> downstream) {
            super(false);
            this.F = downstream;
            this.H = sources;
            this.L = delayError;
            this.M = new AtomicInteger();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.M.getAndIncrement() == 0) {
                p1d<? extends T>[] p1dVarArr = this.H;
                int length = p1dVarArr.length;
                int i = this.N;
                while (i != length) {
                    p1d<? extends T> p1dVar = p1dVarArr[i];
                    if (p1dVar == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (!this.L) {
                            this.F.onError(nullPointerException);
                            return;
                        }
                        List arrayList = this.Q;
                        if (arrayList == null) {
                            arrayList = new ArrayList((length - i) + 1);
                            this.Q = arrayList;
                        }
                        arrayList.add(nullPointerException);
                        i++;
                    } else {
                        long j = this.X;
                        if (j != 0) {
                            this.X = 0L;
                            produced(j);
                        }
                        p1dVar.subscribe(this);
                        i++;
                        this.N = i;
                        if (this.M.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.Q;
                if (list == null) {
                    this.F.onComplete();
                } else if (list.size() == 1) {
                    this.F.onError(list.get(0));
                } else {
                    this.F.onError(new an2(list));
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (!this.L) {
                this.F.onError(t);
                return;
            }
            List arrayList = this.Q;
            if (arrayList == null) {
                arrayList = new ArrayList((this.H.length - this.N) + 1);
                this.Q = arrayList;
            }
            arrayList.add(t);
            onComplete();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.X++;
            this.F.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            setSubscription(s);
        }
    }

    public fy5(p1d<? extends T>[] sources, boolean delayError) {
        this.b = sources;
        this.c = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar = new a(this.b, this.c, s);
        s.onSubscribe(aVar);
        aVar.onComplete();
    }
}
