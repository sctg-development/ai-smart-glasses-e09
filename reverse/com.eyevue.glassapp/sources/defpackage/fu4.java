package defpackage;

import android.text.TextUtils;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class fu4 implements Runnable {
    public static final String c = u59.tagWithPrefix("EnqueueRunnable");
    public final swh a;
    public final fpb b = new fpb();

    public fu4(@kya swh workContinuation) {
        this.a = workContinuation;
    }

    private static boolean enqueueContinuation(@kya swh workContinuation) {
        boolean zEnqueueWorkWithPrerequisites = enqueueWorkWithPrerequisites(workContinuation.getWorkManagerImpl(), workContinuation.getWork(), (String[]) swh.prerequisitesFor(workContinuation).toArray(new String[0]), workContinuation.getName(), workContinuation.getExistingWorkPolicy());
        workContinuation.markEnqueued();
        return zEnqueueWorkWithPrerequisites;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0137 A[PHI: r0 r8 r11 r12 r13
      0x0137: PHI (r0v1 java.lang.String[]) = 
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v13 java.lang.String[])
      (r0v13 java.lang.String[])
     binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0136, B:80:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0136, B:80:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0136, B:80:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0136, B:80:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0136, B:80:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean enqueueWorkWithPrerequisites(cxh workManagerImpl, @kya List<? extends oxh> workList, String[] prerequisiteIds, String name, j15 existingWorkPolicy) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String[] strArr = prerequisiteIds;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = workManagerImpl.getWorkDatabase();
        boolean z5 = strArr != null && strArr.length > 0;
        if (z5) {
            z = false;
            z2 = false;
            z3 = true;
            for (String str : strArr) {
                rxh workSpec = workDatabase.workSpecDao().getWorkSpec(str);
                if (workSpec == null) {
                    u59.get().error(c, String.format("Prerequisite %s doesn't exist; not enqueuing", str), new Throwable[0]);
                    return false;
                }
                wwh.a aVar = workSpec.b;
                z3 &= aVar == wwh.a.SUCCEEDED;
                if (aVar == wwh.a.FAILED) {
                    z2 = true;
                } else if (aVar == wwh.a.CANCELLED) {
                    z = true;
                }
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(name);
        if (zIsEmpty || z5) {
            z4 = false;
        } else {
            List<rxh.b> workSpecIdAndStatesForName = workDatabase.workSpecDao().getWorkSpecIdAndStatesForName(name);
            if (workSpecIdAndStatesForName.isEmpty()) {
                z4 = false;
            } else if (existingWorkPolicy == j15.APPEND || existingWorkPolicy == j15.APPEND_OR_REPLACE) {
                lz3 lz3VarDependencyDao = workDatabase.dependencyDao();
                List arrayList = new ArrayList();
                for (rxh.b bVar : workSpecIdAndStatesForName) {
                    if (!lz3VarDependencyDao.hasDependents(bVar.a)) {
                        wwh.a aVar2 = bVar.b;
                        boolean z6 = (aVar2 == wwh.a.SUCCEEDED) & z3;
                        if (aVar2 == wwh.a.FAILED) {
                            z2 = true;
                        } else if (aVar2 == wwh.a.CANCELLED) {
                            z = true;
                        }
                        arrayList.add(bVar.a);
                        z3 = z6;
                    }
                }
                if (existingWorkPolicy == j15.APPEND_OR_REPLACE && (z || z2)) {
                    sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
                    Iterator<rxh.b> it = sxhVarWorkSpecDao.getWorkSpecIdAndStatesForName(name).iterator();
                    while (it.hasNext()) {
                        sxhVarWorkSpecDao.delete(it.next().a);
                    }
                    arrayList = Collections.emptyList();
                    z = false;
                    z2 = false;
                }
                strArr = (String[]) arrayList.toArray(strArr);
                z5 = strArr.length > 0;
                z4 = false;
            } else {
                if (existingWorkPolicy == j15.KEEP) {
                    Iterator<rxh.b> it2 = workSpecIdAndStatesForName.iterator();
                    while (it2.hasNext()) {
                        wwh.a aVar3 = it2.next().b;
                        if (aVar3 == wwh.a.ENQUEUED || aVar3 == wwh.a.RUNNING) {
                            return false;
                        }
                    }
                }
                eo1.forName(name, workManagerImpl, false).run();
                sxh sxhVarWorkSpecDao2 = workDatabase.workSpecDao();
                Iterator<rxh.b> it3 = workSpecIdAndStatesForName.iterator();
                while (it3.hasNext()) {
                    sxhVarWorkSpecDao2.delete(it3.next().a);
                }
                z4 = true;
            }
        }
        Iterator<? extends oxh> it4 = workList.iterator();
        while (it4.hasNext()) {
            oxh next = it4.next();
            rxh workSpec2 = next.getWorkSpec();
            if (!z5 || z3) {
                if (workSpec2.isPeriodic()) {
                    workSpec2.n = 0L;
                } else {
                    workSpec2.n = jCurrentTimeMillis;
                }
            } else if (z2) {
                workSpec2.b = wwh.a.FAILED;
            } else if (z) {
                workSpec2.b = wwh.a.CANCELLED;
            } else {
                workSpec2.b = wwh.a.BLOCKED;
            }
            if (workSpec2.b == wwh.a.ENQUEUED) {
                z4 = true;
            }
            workDatabase.workSpecDao().insertWorkSpec(workSpec2);
            if (z5) {
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    workDatabase.dependencyDao().insertDependency(new hz3(next.getStringId(), strArr[i]));
                    i++;
                    strArr = strArr;
                    it4 = it4;
                }
            }
            String[] strArr2 = strArr;
            Iterator<? extends oxh> it5 = it4;
            Iterator<String> it6 = next.getTags().iterator();
            while (it6.hasNext()) {
                workDatabase.workTagDao().insert(new uxh(it6.next(), next.getStringId()));
            }
            if (!zIsEmpty) {
                workDatabase.workNameDao().insert(new exh(name, next.getStringId()));
            }
            strArr = strArr2;
            it4 = it5;
        }
        return z4;
    }

    private static boolean processContinuation(@kya swh workContinuation) {
        List<swh> parents = workContinuation.getParents();
        boolean z = false;
        if (parents != null) {
            boolean zProcessContinuation = false;
            for (swh swhVar : parents) {
                if (swhVar.isEnqueued()) {
                    u59.get().warning(c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", swhVar.getIds())), new Throwable[0]);
                } else {
                    zProcessContinuation |= processContinuation(swhVar);
                }
            }
            z = zProcessContinuation;
        }
        return enqueueContinuation(workContinuation) | z;
    }

    private static void tryDelegateConstrainedWorkSpec(rxh workSpec) {
        lu2 lu2Var = workSpec.j;
        String str = workSpec.c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (lu2Var.requiresBatteryNotLow() || lu2Var.requiresStorageNotLow()) {
            b.a aVar = new b.a();
            aVar.putAll(workSpec.e).putString(ConstraintTrackingWorker.M, str);
            workSpec.c = ConstraintTrackingWorker.class.getName();
            workSpec.e = aVar.build();
        }
    }

    private static boolean usesScheduler(@kya cxh workManager, @kya String className) {
        try {
            Class<?> cls = Class.forName(className);
            Iterator<a6e> it = workManager.getSchedulers().iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(it.next().getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    @mkh
    public boolean addToDatabase() {
        WorkDatabase workDatabase = this.a.getWorkManagerImpl().getWorkDatabase();
        workDatabase.beginTransaction();
        try {
            boolean zProcessContinuation = processContinuation(this.a);
            workDatabase.setTransactionSuccessful();
            return zProcessContinuation;
        } finally {
            workDatabase.endTransaction();
        }
    }

    @kya
    public zob getOperation() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.hasCycles()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.a));
            }
            if (addToDatabase()) {
                wtb.setComponentEnabled(this.a.getWorkManagerImpl().getApplicationContext(), RescheduleReceiver.class, true);
                scheduleWorkInBackground();
            }
            this.b.setState(zob.a);
        } catch (Throwable th) {
            this.b.setState(new zob.b.a(th));
        }
    }

    @mkh
    public void scheduleWorkInBackground() {
        cxh workManagerImpl = this.a.getWorkManagerImpl();
        w6e.schedule(workManagerImpl.getConfiguration(), workManagerImpl.getWorkDatabase(), workManagerImpl.getSchedulers());
    }
}
