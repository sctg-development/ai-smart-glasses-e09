package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class wwb extends bp2 {
    public final boolean a;
    public final boolean b;

    public static class a implements kvd {
        public final ExecutorService a = Executors.newCachedThreadPool();

        @Override // defpackage.kvd
        public void finished() {
            try {
                this.a.shutdown();
                this.a.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace(System.err);
            }
        }

        @Override // defpackage.kvd
        public void schedule(Runnable runnable) {
            this.a.submit(runnable);
        }
    }

    public wwb(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static bp2 classes() {
        return new wwb(true, false);
    }

    public static bp2 methods() {
        return new wwb(false, true);
    }

    private static ivd parallelize(ivd ivdVar) {
        if (ivdVar instanceof l0c) {
            ((l0c) ivdVar).setScheduler(new a());
        }
        return ivdVar;
    }

    @Override // defpackage.bp2
    public ivd a(jvd jvdVar, Class<?> cls) throws Throwable {
        ivd ivdVarA = super.a(jvdVar, cls);
        return this.b ? parallelize(ivdVarA) : ivdVarA;
    }

    @Override // defpackage.bp2
    public ivd getSuite(jvd jvdVar, Class<?>[] clsArr) throws wo7 {
        ivd suite = super.getSuite(jvdVar, clsArr);
        return this.a ? parallelize(suite) : suite;
    }
}
