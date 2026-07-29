package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class m86<T> extends m1<T, T> {
    public final int c;

    public static final class a<T> extends ArrayDeque<T> implements u76<T>, vof {
        private static final long serialVersionUID = 7240042530241604978L;
        public final oof<? super T> a;
        public final int b;
        public vof c;
        public volatile boolean d;
        public volatile boolean e;
        public final AtomicLong f = new AtomicLong();
        public final AtomicInteger m = new AtomicInteger();

        public a(oof<? super T> actual, int count) {
            this.a = actual;
            this.b = count;
        }

        public void a() {
            if (this.m.getAndIncrement() == 0) {
                oof<? super T> oofVar = this.a;
                long jProduced = this.f.get();
                while (!this.e) {
                    if (this.d) {
                        long j = 0;
                        while (j != jProduced) {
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
                        if (isEmpty()) {
                            oofVar.onComplete();
                            return;
                        } else if (j != 0) {
                            jProduced = wm0.produced(this.f, j);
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
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.f, n);
                a();
            }
        }
    }

    public m86(vw5<T> source, int count) {
        super(source);
        this.c = count;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
