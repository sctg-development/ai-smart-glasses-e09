package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class zeb<T> extends w3<T, T> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final int f;
    public final boolean m;

    public static final class a<T> extends AtomicBoolean implements wgb<T>, o84 {
        private static final long serialVersionUID = -5677354903406201275L;
        public o84 C;
        public volatile boolean F;
        public Throwable H;
        public final wgb<? super T> a;
        public final long b;
        public final long c;
        public final TimeUnit d;
        public final e6e e;
        public final tcf<Object> f;
        public final boolean m;

        public a(wgb<? super T> actual, long count, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = count;
            this.c = time;
            this.d = unit;
            this.e = scheduler;
            this.f = new tcf<>(bufferSize);
            this.m = delayError;
        }

        public void a() {
            Throwable th;
            if (compareAndSet(false, true)) {
                wgb<? super T> wgbVar = this.a;
                tcf<Object> tcfVar = this.f;
                boolean z = this.m;
                long jNow = this.e.now(this.d) - this.c;
                while (!this.F) {
                    if (!z && (th = this.H) != null) {
                        tcfVar.clear();
                        wgbVar.onError(th);
                        return;
                    }
                    Object objPoll = tcfVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.H;
                        if (th2 != null) {
                            wgbVar.onError(th2);
                            return;
                        } else {
                            wgbVar.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = tcfVar.poll();
                    if (((Long) objPoll).longValue() >= jNow) {
                        wgbVar.onNext(objPoll2);
                    }
                }
                tcfVar.clear();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.C.dispose();
            if (compareAndSet(false, true)) {
                this.f.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.H = t;
            a();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            tcf<Object> tcfVar = this.f;
            long jNow = this.e.now(this.d);
            long j = this.c;
            long j2 = this.b;
            boolean z = j2 == Long.MAX_VALUE;
            tcfVar.offer(Long.valueOf(jNow), t);
            while (!tcfVar.isEmpty()) {
                if (((Long) tcfVar.peek()).longValue() > jNow - j && (z || (tcfVar.size() >> 1) <= j2)) {
                    return;
                }
                tcfVar.poll();
                tcfVar.poll();
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public zeb(deb<T> source, long count, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
        super(source);
        this.b = count;
        this.c = time;
        this.d = unit;
        this.e = scheduler;
        this.f = bufferSize;
        this.m = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d, this.e, this.f, this.m));
    }
}
