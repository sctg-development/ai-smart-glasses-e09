package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class yeb<T> extends x3<T, T> {
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final int f;
    public final boolean m;

    public static final class a<T> extends AtomicBoolean implements vgb<T>, p84 {
        private static final long serialVersionUID = -5677354903406201275L;
        public p84 C;
        public volatile boolean F;
        public Throwable H;
        public final vgb<? super T> a;
        public final long b;
        public final long c;
        public final TimeUnit d;
        public final d6e e;
        public final ucf<Object> f;
        public final boolean m;

        public a(vgb<? super T> vgbVar, long j, long j2, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
            this.a = vgbVar;
            this.b = j;
            this.c = j2;
            this.d = timeUnit;
            this.e = d6eVar;
            this.f = new ucf<>(i);
            this.m = z;
        }

        public void a() {
            Throwable th;
            if (compareAndSet(false, true)) {
                vgb<? super T> vgbVar = this.a;
                ucf<Object> ucfVar = this.f;
                boolean z = this.m;
                long jNow = this.e.now(this.d) - this.c;
                while (!this.F) {
                    if (!z && (th = this.H) != null) {
                        ucfVar.clear();
                        vgbVar.onError(th);
                        return;
                    }
                    Object objPoll = ucfVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.H;
                        if (th2 != null) {
                            vgbVar.onError(th2);
                            return;
                        } else {
                            vgbVar.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = ucfVar.poll();
                    if (((Long) objPoll).longValue() >= jNow) {
                        vgbVar.onNext(objPoll2);
                    }
                }
                ucfVar.clear();
            }
        }

        @Override // defpackage.p84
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.H = th;
            a();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            ucf<Object> ucfVar = this.f;
            long jNow = this.e.now(this.d);
            long j = this.c;
            long j2 = this.b;
            boolean z = j2 == Long.MAX_VALUE;
            ucfVar.offer(Long.valueOf(jNow), t);
            while (!ucfVar.isEmpty()) {
                if (((Long) ucfVar.peek()).longValue() > jNow - j && (z || (ucfVar.size() >> 1) <= j2)) {
                    return;
                }
                ucfVar.poll();
                ucfVar.poll();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public yeb(eeb<T> eebVar, long j, long j2, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = i;
        this.m = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d, this.e, this.f, this.m));
    }
}
