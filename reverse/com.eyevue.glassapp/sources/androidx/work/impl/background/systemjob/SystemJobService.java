package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import defpackage.cxh;
import defpackage.d05;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ouf;
import defpackage.smd;
import defpackage.u59;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
@fpd({fpd.a.LIBRARY_GROUP})
public class SystemJobService extends JobService implements d05 {
    public static final String c = u59.tagWithPrefix("SystemJobService");
    public cxh a;
    public final Map<String, JobParameters> b = new HashMap();

    @l1b
    private static String getWorkSpecIdFromJobParameters(@kya JobParameters parameters) {
        try {
            PersistableBundle extras = parameters.getExtras();
            if (extras == null || !extras.containsKey(ouf.c)) {
                return null;
            }
            return extras.getString(ouf.c);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            cxh cxhVar = cxh.getInstance(getApplicationContext());
            this.a = cxhVar;
            cxhVar.getProcessor().addExecutionListener(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            u59.get().warning(c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        cxh cxhVar = this.a;
        if (cxhVar != null) {
            cxhVar.getProcessor().removeExecutionListener(this);
        }
    }

    @Override // defpackage.d05
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        JobParameters jobParametersRemove;
        u59.get().debug(c, String.format("%s executed on JobScheduler", workSpecId), new Throwable[0]);
        synchronized (this.b) {
            jobParametersRemove = this.b.remove(workSpecId);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, needsReschedule);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@kya JobParameters params) {
        if (this.a == null) {
            u59.get().debug(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(params, true);
            return false;
        }
        String workSpecIdFromJobParameters = getWorkSpecIdFromJobParameters(params);
        if (TextUtils.isEmpty(workSpecIdFromJobParameters)) {
            u59.get().error(c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.b) {
            try {
                if (this.b.containsKey(workSpecIdFromJobParameters)) {
                    u59.get().debug(c, String.format("Job is already being executed by SystemJobService: %s", workSpecIdFromJobParameters), new Throwable[0]);
                    return false;
                }
                u59.get().debug(c, String.format("onStartJob for %s", workSpecIdFromJobParameters), new Throwable[0]);
                this.b.put(workSpecIdFromJobParameters, params);
                int i = Build.VERSION.SDK_INT;
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (params.getTriggeredContentUris() != null) {
                    aVar.b = Arrays.asList(params.getTriggeredContentUris());
                }
                if (params.getTriggeredContentAuthorities() != null) {
                    aVar.a = Arrays.asList(params.getTriggeredContentAuthorities());
                }
                if (i >= 28) {
                    aVar.c = params.getNetwork();
                }
                this.a.startWork(workSpecIdFromJobParameters, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@kya JobParameters params) {
        if (this.a == null) {
            u59.get().debug(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String workSpecIdFromJobParameters = getWorkSpecIdFromJobParameters(params);
        if (TextUtils.isEmpty(workSpecIdFromJobParameters)) {
            u59.get().error(c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        u59.get().debug(c, String.format("onStopJob for %s", workSpecIdFromJobParameters), new Throwable[0]);
        synchronized (this.b) {
            this.b.remove(workSpecIdFromJobParameters);
        }
        this.a.stopWork(workSpecIdFromJobParameters);
        return !this.a.getProcessor().isCancelled(workSpecIdFromJobParameters);
    }
}
