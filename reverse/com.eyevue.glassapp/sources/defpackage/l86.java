package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class l86<T> extends n1<T, T> {
    public final int c;

    public static final class a<T> extends ArrayDeque<T> implements v76<T>, vof {
        private static final long serialVersionUID = 7240042530241604978L;
        public final oof<? super T> a;
        public final int b;
        public vof c;
        public volatile boolean d;
        public volatile boolean e;
        public final AtomicLong f = new AtomicLong();
        public final AtomicInteger m = new AtomicInteger();

        public a(oof<? super T> oofVar, int i) {
            this.a = oofVar;
            this.b = i;
        }

        public void a() {
            if (this.m.getAndIncrement() == 0) {
                oof<? super T> oofVar = this.a;
                long jAddAndGet = this.f.get();
                while (!this.e) {
                    if (this.d) {
                        long j = 0;
                        while (j != jAddAndGet) {
                            if (this.e) {
                                return;
                            }
                            T tPoll = poll();
                            if (tPoll == null) {
                                oofVar.onComplete();
                                return;
                            } else {
                                oofVar.onNext(tPoll);
                                j++;
                            }
                        }
                        if (j != 0 && jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = this.f.addAndGet(-j);
                        }
                    }
                    if (this.m.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.e = true;
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.f, j);
                a();
            }
        }
    }

    public l86(ww5<T> ww5Var, int i) {
        super(ww5Var);
        this.c = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
