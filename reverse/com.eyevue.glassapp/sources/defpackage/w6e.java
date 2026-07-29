package defpackage;

import android.content.Context;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class w6e {
    public static final String a = "androidx.work.impl.background.gcm.GcmScheduler";
    public static final String b = u59.tagWithPrefix("Schedulers");

    private w6e() {
    }

    @kya
    public static a6e a(@kya Context context, @kya cxh workManager) {
        puf pufVar = new puf(context, workManager);
        wtb.setComponentEnabled(context, SystemJobService.class, true);
        u59.get().debug(b, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return pufVar;
    }

    public static void schedule(@kya a configuration, @kya WorkDatabase workDatabase, List<a6e> schedulers) {
        if (schedulers == null || schedulers.size() == 0) {
            return;
        }
        sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            List<rxh> eligibleWorkForScheduling = sxhVarWorkSpecDao.getEligibleWorkForScheduling(configuration.getMaxSchedulerLimit());
            List<rxh> allEligibleWorkSpecsForScheduling = sxhVarWorkSpecDao.getAllEligibleWorkSpecsForScheduling(200);
            if (eligibleWorkForScheduling != null && eligibleWorkForScheduling.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<rxh> it = eligibleWorkForScheduling.iterator();
                while (it.hasNext()) {
                    sxhVarWorkSpecDao.markWorkSpecScheduled(it.next().a, jCurrentTimeMillis);
                }
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (eligibleWorkForScheduling != null && eligibleWorkForScheduling.size() > 0) {
                rxh[] rxhVarArr = (rxh[]) eligibleWorkForScheduling.toArray(new rxh[eligibleWorkForScheduling.size()]);
                for (a6e a6eVar : schedulers) {
                    if (a6eVar.hasLimitedSchedulingSlots()) {
                        a6eVar.schedule(rxhVarArr);
                    }
                }
            }
            if (allEligibleWorkSpecsForScheduling == null || allEligibleWorkSpecsForScheduling.size() <= 0) {
                return;
            }
            rxh[] rxhVarArr2 = (rxh[]) allEligibleWorkSpecsForScheduling.toArray(new rxh[allEligibleWorkSpecsForScheduling.size()]);
            for (a6e a6eVar2 : schedulers) {
                if (!a6eVar2.hasLimitedSchedulingSlots()) {
                    a6eVar2.schedule(rxhVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }

    @l1b
    private static a6e tryCreateGcmBasedScheduler(@kya Context context) {
        try {
            a6e a6eVar = (a6e) Class.forName(a).getConstructor(Context.class).newInstance(context);
            u59.get().debug(b, String.format("Created %s", a), new Throwable[0]);
            return a6eVar;
        } catch (Throwable th) {
            u59.get().debug(b, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
