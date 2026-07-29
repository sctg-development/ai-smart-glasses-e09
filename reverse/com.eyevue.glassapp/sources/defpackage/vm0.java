package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class vm0 implements nqd {
    public static final Logger f = Logger.getLogger(vm0.class.getName());
    public final ScheduledExecutorService a;
    public final xsf b;
    public final sm0.a c;
    public sm0 d;
    public xsf.d e;

    public vm0(sm0.a aVar, ScheduledExecutorService scheduledExecutorService, xsf xsfVar) {
        this.c = aVar;
        this.a = scheduledExecutorService;
        this.b = xsfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$0() {
        xsf.d dVar = this.e;
        if (dVar != null && dVar.isPending()) {
            this.e.cancel();
        }
        this.d = null;
    }

    @Override // defpackage.nqd
    public void reset() {
        this.b.throwIfNotInThisSynchronizationContext();
        this.b.execute(new Runnable() { // from class: um0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$reset$0();
            }
        });
    }

    @Override // defpackage.nqd
    public void schedule(Runnable runnable) {
        this.b.throwIfNotInThisSynchronizationContext();
        if (this.d == null) {
            this.d = this.c.get();
        }
        xsf.d dVar = this.e;
        if (dVar == null || !dVar.isPending()) {
            long jNextBackoffNanos = this.d.nextBackoffNanos();
            this.e = this.b.schedule(runnable, jNextBackoffNanos, TimeUnit.NANOSECONDS, this.a);
            f.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jNextBackoffNanos));
        }
    }
}
