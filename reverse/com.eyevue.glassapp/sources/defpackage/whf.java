package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class whf implements e0g {
    public final b a;
    public volatile long b;
    public volatile long c;

    public static class b {
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    public class c extends q0g {
        private c() {
        }

        @Override // defpackage.q0g
        public void f(Throwable th, j04 j04Var) {
            whf.this.stopping();
            whf whfVar = whf.this;
            whfVar.d(whfVar.getNanos(), th, j04Var);
        }

        @Override // defpackage.q0g
        public void g(j04 j04Var) {
            whf whfVar = whf.this;
            whfVar.e(whfVar.getNanos(), j04Var);
        }

        @Override // defpackage.q0g
        public void i(c90 c90Var, j04 j04Var) {
            whf.this.stopping();
            whf whfVar = whf.this;
            whfVar.f(whfVar.getNanos(), c90Var, j04Var);
        }

        @Override // defpackage.q0g
        public void j(j04 j04Var) {
            whf.this.starting();
        }

        @Override // defpackage.q0g
        public void k(j04 j04Var) {
            whf.this.stopping();
            whf whfVar = whf.this;
            whfVar.g(whfVar.getNanos(), j04Var);
        }
    }

    public whf() {
        this(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getNanos() {
        if (this.b == 0) {
            throw new IllegalStateException("Test has not started");
        }
        long jNanoTime = this.c;
        if (jNanoTime == 0) {
            jNanoTime = this.a.nanoTime();
        }
        return jNanoTime - this.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void starting() {
        this.b = this.a.nanoTime();
        this.c = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopping() {
        this.c = this.a.nanoTime();
    }

    @Override // defpackage.e0g
    public final yff apply(yff yffVar, j04 j04Var) {
        return new c().apply(yffVar, j04Var);
    }

    public void d(long j, Throwable th, j04 j04Var) {
    }

    public void e(long j, j04 j04Var) {
    }

    public void f(long j, c90 c90Var, j04 j04Var) {
    }

    public void g(long j, j04 j04Var) {
    }

    public long runtime(TimeUnit timeUnit) {
        return timeUnit.convert(getNanos(), TimeUnit.NANOSECONDS);
    }

    public whf(b bVar) {
        this.a = bVar;
    }
}
