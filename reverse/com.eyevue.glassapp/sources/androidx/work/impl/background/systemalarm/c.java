package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import defpackage.ayh;
import defpackage.d05;
import defpackage.fpd;
import defpackage.ioh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pwh;
import defpackage.qwh;
import defpackage.rxh;
import defpackage.u59;
import defpackage.xxh;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class c implements pwh, d05, xxh.b {
    public static final String H = u59.tagWithPrefix("DelayMetCommandHandler");
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;

    @l1b
    public PowerManager.WakeLock C;
    public final Context a;
    public final int b;
    public final String c;
    public final d d;
    public final qwh e;
    public boolean F = false;
    public int m = 0;
    public final Object f = new Object();

    public c(@kya Context context, int startId, @kya String workSpecId, @kya d dispatcher) {
        this.a = context;
        this.b = startId;
        this.d = dispatcher;
        this.c = workSpecId;
        this.e = new qwh(context, dispatcher.c(), this);
    }

    private void cleanUp() {
        synchronized (this.f) {
            try {
                this.e.reset();
                this.d.e().stopTimer(this.c);
                PowerManager.WakeLock wakeLock = this.C;
                if (wakeLock != null && wakeLock.isHeld()) {
                    u59.get().debug(H, String.format("Releasing wakelock %s for WorkSpec %s", this.C, this.c), new Throwable[0]);
                    this.C.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void stopWork() {
        synchronized (this.f) {
            try {
                if (this.m < 2) {
                    this.m = 2;
                    u59 u59Var = u59.get();
                    String str = H;
                    u59Var.debug(str, String.format("Stopping work for WorkSpec %s", this.c), new Throwable[0]);
                    Intent intentF = a.f(this.a, this.c);
                    d dVar = this.d;
                    dVar.g(new d.b(dVar, intentF, this.b));
                    if (this.d.b().isEnqueued(this.c)) {
                        u59.get().debug(str, String.format("WorkSpec %s needs to be rescheduled", this.c), new Throwable[0]);
                        Intent intentE = a.e(this.a, this.c);
                        d dVar2 = this.d;
                        dVar2.g(new d.b(dVar2, intentE, this.b));
                    } else {
                        u59.get().debug(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.c), new Throwable[0]);
                    }
                } else {
                    u59.get().debug(H, String.format("Already stopped work for %s", this.c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ayh
    public void a() {
        this.C = ioh.newWakeLock(this.a, String.format("%s (%s)", this.c, Integer.valueOf(this.b)));
        u59 u59Var = u59.get();
        String str = H;
        u59Var.debug(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.C, this.c), new Throwable[0]);
        this.C.acquire();
        rxh workSpec = this.d.d().getWorkDatabase().workSpecDao().getWorkSpec(this.c);
        if (workSpec == null) {
            stopWork();
            return;
        }
        boolean zHasConstraints = workSpec.hasConstraints();
        this.F = zHasConstraints;
        if (zHasConstraints) {
            this.e.replace(Collections.singletonList(workSpec));
        } else {
            u59.get().debug(str, String.format("No constraints for %s", this.c), new Throwable[0]);
            onAllConstraintsMet(Collections.singletonList(this.c));
        }
    }

    @Override // defpackage.pwh
    public void onAllConstraintsMet(@kya List<String> workSpecIds) {
        if (workSpecIds.contains(this.c)) {
            synchronized (this.f) {
                try {
                    if (this.m == 0) {
                        this.m = 1;
                        u59.get().debug(H, String.format("onAllConstraintsMet for %s", this.c), new Throwable[0]);
                        if (this.d.b().startWork(this.c)) {
                            this.d.e().startTimer(this.c, 600000L, this);
                        } else {
                            cleanUp();
                        }
                    } else {
                        u59.get().debug(H, String.format("Already started work for %s", this.c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.pwh
    public void onAllConstraintsNotMet(@kya List<String> workSpecIds) {
        stopWork();
    }

    @Override // defpackage.d05
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        u59.get().debug(H, String.format("onExecuted %s, %s", workSpecId, Boolean.valueOf(needsReschedule)), new Throwable[0]);
        cleanUp();
        if (needsReschedule) {
            Intent intentE = a.e(this.a, this.c);
            d dVar = this.d;
            dVar.g(new d.b(dVar, intentE, this.b));
        }
        if (this.F) {
            Intent intentA = a.a(this.a);
            d dVar2 = this.d;
            dVar2.g(new d.b(dVar2, intentA, this.b));
        }
    }

    @Override // xxh.b
    public void onTimeLimitExceeded(@kya String workSpecId) {
        u59.get().debug(H, String.format("Exceeded time limits on execution for %s", workSpecId), new Throwable[0]);
        stopWork();
    }
}
