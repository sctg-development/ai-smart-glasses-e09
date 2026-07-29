package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class s6e extends d6e implements p84 {
    public static final p84 f = new g();
    public static final p84 m = s94.disposed();
    public final d6e c;
    public final b56<ww5<ie2>> d;
    public p84 e;

    public static final class a implements fm6<f, ie2> {
        public final d6e.c a;

        /* JADX INFO: renamed from: s6e$a$a, reason: collision with other inner class name */
        public final class C0640a extends ie2 {
            public final f a;

            public C0640a(f fVar) {
                this.a = fVar;
            }

            @Override // defpackage.ie2
            public void subscribeActual(nh2 nh2Var) {
                nh2Var.onSubscribe(this.a);
                this.a.a(a.this.a, nh2Var);
            }
        }

        public a(d6e.c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.fm6
        public ie2 apply(f fVar) {
            return new C0640a(fVar);
        }
    }

    public static class b extends f {
        public final Runnable a;
        public final long b;
        public final TimeUnit c;

        public b(Runnable runnable, long j, TimeUnit timeUnit) {
            this.a = runnable;
            this.b = j;
            this.c = timeUnit;
        }

        @Override // s6e.f
        public p84 b(d6e.c cVar, nh2 nh2Var) {
            return cVar.schedule(new d(this.a, nh2Var), this.b, this.c);
        }
    }

    public static class c extends f {
        public final Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // s6e.f
        public p84 b(d6e.c cVar, nh2 nh2Var) {
            return cVar.schedule(new d(this.a, nh2Var));
        }
    }

    public static class d implements Runnable {
        public final nh2 a;
        public final Runnable b;

        public d(Runnable runnable, nh2 nh2Var) {
            this.b = runnable;
            this.a = nh2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } finally {
                this.a.onComplete();
            }
        }
    }

    public static abstract class f extends AtomicReference<p84> implements p84 {
        public f() {
            super(s6e.f);
        }

        public void a(d6e.c cVar, nh2 nh2Var) {
            p84 p84Var;
            p84 p84Var2 = get();
            if (p84Var2 != s6e.m && p84Var2 == (p84Var = s6e.f)) {
                p84 p84VarB = b(cVar, nh2Var);
                if (compareAndSet(p84Var, p84VarB)) {
                    return;
                }
                p84VarB.dispose();
            }
        }

        public abstract p84 b(d6e.c cVar, nh2 nh2Var);

        @Override // defpackage.p84
        public void dispose() {
            p84 p84Var;
            p84 p84Var2 = s6e.m;
            do {
                p84Var = get();
                if (p84Var == s6e.m) {
                    return;
                }
            } while (!compareAndSet(p84Var, p84Var2));
            if (p84Var != s6e.f) {
                p84Var.dispose();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    public static final class g implements p84 {
        @Override // defpackage.p84
        public void dispose() {
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s6e(fm6<ww5<ww5<ie2>>, ie2> fm6Var, d6e d6eVar) {
        this.c = d6eVar;
        b56 serialized = f1h.create().toSerialized();
        this.d = serialized;
        try {
            this.e = ((ie2) fm6Var.apply(serialized)).subscribe();
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        d6e.c cVarCreateWorker = this.c.createWorker();
        b56<T> serialized = f1h.create().toSerialized();
        ww5<ie2> map = serialized.map(new a(cVarCreateWorker));
        e eVar = new e(serialized, cVarCreateWorker);
        this.d.onNext(map);
        return eVar;
    }

    @Override // defpackage.p84
    public void dispose() {
        this.e.dispose();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    public static final class e extends d6e.c {
        public final AtomicBoolean a = new AtomicBoolean();
        public final b56<f> b;
        public final d6e.c c;

        public e(b56<f> b56Var, d6e.c cVar) {
            this.b = b56Var;
            this.c = cVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.a.compareAndSet(false, true)) {
                this.b.onComplete();
                this.c.dispose();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.a.get();
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            b bVar = new b(runnable, j, timeUnit);
            this.b.onNext(bVar);
            return bVar;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            c cVar = new c(runnable);
            this.b.onNext(cVar);
            return cVar;
        }
    }
}
