package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
@fpd({fpd.a.LIBRARY_GROUP})
public class puf implements a6e {
    public static final String e = u59.tagWithPrefix("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final cxh c;
    public final ouf d;

    public puf(@kya Context context, @kya cxh workManager) {
        this(context, workManager, (JobScheduler) context.getSystemService("jobscheduler"), new ouf(context));
    }

    public static void cancelAll(@kya Context context) {
        List<JobInfo> pendingJobs;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (pendingJobs = getPendingJobs(context, jobScheduler)) == null || pendingJobs.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = pendingJobs.iterator();
        while (it.hasNext()) {
            cancelJobById(jobScheduler, it.next().getId());
        }
    }

    private static void cancelJobById(@kya JobScheduler jobScheduler, int id) {
        try {
            jobScheduler.cancel(id);
        } catch (Throwable th) {
            u59.get().error(e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(id)), th);
        }
    }

    @l1b
    private static List<Integer> getPendingJobIds(@kya Context context, @kya JobScheduler jobScheduler, @kya String workSpecId) {
        List<JobInfo> pendingJobs = getPendingJobs(context, jobScheduler);
        if (pendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : pendingJobs) {
            if (workSpecId.equals(getWorkSpecIdFromJobInfo(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    @l1b
    private static List<JobInfo> getPendingJobs(@kya Context context, @kya JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            u59.get().error(e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @l1b
    private static String getWorkSpecIdFromJobInfo(@kya JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey(ouf.c)) {
                return extras.getString(ouf.c);
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean reconcileJobs(@kya Context context, @kya cxh workManager) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> pendingJobs = getPendingJobs(context, jobScheduler);
        List<String> workSpecIds = workManager.getWorkDatabase().systemIdInfoDao().getWorkSpecIds();
        boolean z = false;
        HashSet hashSet = new HashSet(pendingJobs != null ? pendingJobs.size() : 0);
        if (pendingJobs != null && !pendingJobs.isEmpty()) {
            for (JobInfo jobInfo : pendingJobs) {
                String workSpecIdFromJobInfo = getWorkSpecIdFromJobInfo(jobInfo);
                if (TextUtils.isEmpty(workSpecIdFromJobInfo)) {
                    cancelJobById(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(workSpecIdFromJobInfo);
                }
            }
        }
        Iterator<String> it = workSpecIds.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                u59.get().debug(e, "Reconciling jobs", new Throwable[0]);
                z = true;
                break;
            }
        }
        if (z) {
            WorkDatabase workDatabase = workManager.getWorkDatabase();
            workDatabase.beginTransaction();
            try {
                sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
                Iterator<String> it2 = workSpecIds.iterator();
                while (it2.hasNext()) {
                    sxhVarWorkSpecDao.markWorkSpecScheduled(it2.next(), -1L);
                }
                workDatabase.setTransactionSuccessful();
            } finally {
                workDatabase.endTransaction();
            }
        }
        return z;
    }

    @Override // defpackage.a6e
    public void cancel(@kya String workSpecId) {
        List<Integer> pendingJobIds = getPendingJobIds(this.a, this.b, workSpecId);
        if (pendingJobIds == null || pendingJobIds.isEmpty()) {
            return;
        }
        Iterator<Integer> it = pendingJobIds.iterator();
        while (it.hasNext()) {
            cancelJobById(this.b, it.next().intValue());
        }
        this.c.getWorkDatabase().systemIdInfoDao().removeSystemIdInfo(workSpecId);
    }

    @Override // defpackage.a6e
    public boolean hasLimitedSchedulingSlots() {
        return true;
    }

    @Override // defpackage.a6e
    public void schedule(@kya rxh... workSpecs) {
        WorkDatabase workDatabase = this.c.getWorkDatabase();
        ke7 ke7Var = new ke7(workDatabase);
        for (rxh rxhVar : workSpecs) {
            workDatabase.beginTransaction();
            try {
                rxh workSpec = workDatabase.workSpecDao().getWorkSpec(rxhVar.a);
                if (workSpec == null) {
                    u59.get().warning(e, "Skipping scheduling " + rxhVar.a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabase.setTransactionSuccessful();
                } else if (workSpec.b != wwh.a.ENQUEUED) {
                    u59.get().warning(e, "Skipping scheduling " + rxhVar.a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabase.setTransactionSuccessful();
                } else {
                    huf systemIdInfo = workDatabase.systemIdInfoDao().getSystemIdInfo(rxhVar.a);
                    int iNextJobSchedulerIdWithRange = systemIdInfo != null ? systemIdInfo.b : ke7Var.nextJobSchedulerIdWithRange(this.c.getConfiguration().getMinJobSchedulerId(), this.c.getConfiguration().getMaxJobSchedulerId());
                    if (systemIdInfo == null) {
                        this.c.getWorkDatabase().systemIdInfoDao().insertSystemIdInfo(new huf(rxhVar.a, iNextJobSchedulerIdWithRange));
                    }
                    scheduleInternal(rxhVar, iNextJobSchedulerIdWithRange);
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    @mkh
    public void scheduleInternal(rxh workSpec, int jobId) {
        JobInfo jobInfoA = this.d.a(workSpec, jobId);
        u59 u59Var = u59.get();
        String str = e;
        u59Var.debug(str, String.format("Scheduling work ID %s Job ID %s", workSpec.a, Integer.valueOf(jobId)), new Throwable[0]);
        try {
            if (this.b.schedule(jobInfoA) == 0) {
                u59.get().warning(str, String.format("Unable to schedule work ID %s", workSpec.a), new Throwable[0]);
                if (workSpec.q && workSpec.r == prb.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.q = false;
                    u59.get().debug(str, String.format("Scheduling a non-expedited job (work ID %s)", workSpec.a), new Throwable[0]);
                    scheduleInternal(workSpec, jobId);
                }
            }
        } catch (IllegalStateException e2) {
            List<JobInfo> pendingJobs = getPendingJobs(this.a, this.b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(pendingJobs != null ? pendingJobs.size() : 0), Integer.valueOf(this.c.getWorkDatabase().workSpecDao().getScheduledWork().size()), Integer.valueOf(this.c.getConfiguration().getMaxSchedulerLimit()));
            u59.get().error(e, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e2);
        } catch (Throwable th) {
            u59.get().error(e, String.format("Unable to schedule %s", workSpec), th);
        }
    }

    @mkh
    public puf(Context context, cxh workManager, JobScheduler jobScheduler, ouf systemJobInfoConverter) {
        this.a = context;
        this.c = workManager;
        this.b = jobScheduler;
        this.d = systemJobInfoConverter;
    }
}
