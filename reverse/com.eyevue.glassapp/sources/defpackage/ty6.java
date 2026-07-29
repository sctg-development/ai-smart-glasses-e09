package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ty6 implements a6e, pwh, d05 {
    public static final String F = u59.tagWithPrefix("GreedyScheduler");
    public Boolean C;
    public final Context a;
    public final cxh b;
    public final qwh c;
    public vw3 e;
    public boolean f;
    public final Set<rxh> d = new HashSet();
    public final Object m = new Object();

    public ty6(@kya Context context, @kya a configuration, @kya pyf taskExecutor, @kya cxh workManagerImpl) {
        this.a = context;
        this.b = workManagerImpl;
        this.c = new qwh(context, taskExecutor, this);
        this.e = new vw3(this, configuration.getRunnableScheduler());
    }

    private void checkDefaultProcess() {
        this.C = Boolean.valueOf(nvc.isDefaultProcess(this.a, this.b.getConfiguration()));
    }

    private void registerExecutionListenerIfNeeded() {
        if (this.f) {
            return;
        }
        this.b.getProcessor().addExecutionListener(this);
        this.f = true;
    }

    private void removeConstraintTrackingFor(@kya String workSpecId) {
        synchronized (this.m) {
            try {
                for (rxh rxhVar : this.d) {
                    if (rxhVar.a.equals(workSpecId)) {
                        u59.get().debug(F, String.format("Stopping tracking for %s", workSpecId), new Throwable[0]);
                        this.d.remove(rxhVar);
                        this.c.replace(this.d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a6e
    public void cancel(@kya String workSpecId) {
        if (this.C == null) {
            checkDefaultProcess();
        }
        if (!this.C.booleanValue()) {
            u59.get().info(F, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        registerExecutionListenerIfNeeded();
        u59.get().debug(F, String.format("Cancelling work ID %s", workSpecId), new Throwable[0]);
        vw3 vw3Var = this.e;
        if (vw3Var != null) {
            vw3Var.unschedule(workSpecId);
        }
        this.b.stopWork(workSpecId);
    }

    @Override // defpackage.a6e
    public boolean hasLimitedSchedulingSlots() {
        return false;
    }

    @Override // defpackage.pwh
    public void onAllConstraintsMet(@kya List<String> workSpecIds) {
        for (String str : workSpecIds) {
            u59.get().debug(F, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.b.startWork(str);
        }
    }

    @Override // defpackage.pwh
    public void onAllConstraintsNotMet(@kya List<String> workSpecIds) {
        for (String str : workSpecIds) {
            u59.get().debug(F, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.b.stopWork(str);
        }
    }

    @Override // defpackage.d05
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        removeConstraintTrackingFor(workSpecId);
    }

    @Override // defpackage.a6e
    public void schedule(@kya rxh... workSpecs) {
        if (this.C == null) {
            checkDefaultProcess();
        }
        if (!this.C.booleanValue()) {
            u59.get().info(F, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        registerExecutionListenerIfNeeded();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (rxh rxhVar : workSpecs) {
            long jCalculateNextRunTime = rxhVar.calculateNextRunTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (rxhVar.b == wwh.a.ENQUEUED) {
                if (jCurrentTimeMillis < jCalculateNextRunTime) {
                    vw3 vw3Var = this.e;
                    if (vw3Var != null) {
                        vw3Var.schedule(rxhVar);
                    }
                } else if (!rxhVar.hasConstraints()) {
                    u59.get().debug(F, String.format("Starting work for %s", rxhVar.a), new Throwable[0]);
                    this.b.startWork(rxhVar.a);
                } else if (rxhVar.j.requiresDeviceIdle()) {
                    u59.get().debug(F, String.format("Ignoring WorkSpec %s, Requires device idle.", rxhVar), new Throwable[0]);
                } else if (rxhVar.j.hasContentUriTriggers()) {
                    u59.get().debug(F, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", rxhVar), new Throwable[0]);
                } else {
                    hashSet.add(rxhVar);
                    hashSet2.add(rxhVar.a);
                }
            }
        }
        synchronized (this.m) {
            try {
                if (!hashSet.isEmpty()) {
                    u59.get().debug(F, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.d.addAll(hashSet);
                    this.c.replace(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @mkh
    public void setDelayedWorkTracker(@kya vw3 delayedWorkTracker) {
        this.e = delayedWorkTracker;
    }

    @mkh
    public ty6(@kya Context context, @kya cxh workManagerImpl, @kya qwh workConstraintsTracker) {
        this.a = context;
        this.b = workManagerImpl;
        this.c = workConstraintsTracker;
    }
}
