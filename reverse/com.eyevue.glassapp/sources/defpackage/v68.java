package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes4.dex */
@smd(api = 21)
public class v68 implements qxh {
    public static final String d = "JobInfoScheduler";
    public static final String e = "attemptNumber";
    public static final String f = "backendName";
    public static final String g = "priority";
    public static final String h = "extras";
    public final Context a;
    public final ky4 b;
    public final g6e c;

    public v68(Context context, ky4 ky4Var, g6e g6eVar) {
        this.a = context;
        this.b = ky4Var;
        this.c = g6eVar;
    }

    private boolean isJobServiceOn(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                return i3 >= i2;
            }
        }
        return false;
    }

    @mkh
    public int a(mqg mqgVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(mqgVar.getBackendName().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(kuc.toInt(mqgVar.getPriority())).array());
        if (mqgVar.getExtras() != null) {
            adler32.update(mqgVar.getExtras());
        }
        return (int) adler32.getValue();
    }

    @Override // defpackage.qxh
    public void schedule(mqg mqgVar, int i) {
        schedule(mqgVar, i, false);
    }

    @Override // defpackage.qxh
    public void schedule(mqg mqgVar, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int iA = a(mqgVar);
        if (!z && isJobServiceOn(jobScheduler, iA, i)) {
            l69.d(d, "Upload for context %s is already scheduled. Returning...", mqgVar);
            return;
        }
        long nextCallTime = this.b.getNextCallTime(mqgVar);
        JobInfo.Builder builderConfigureJob = this.c.configureJob(new JobInfo.Builder(iA, componentName), mqgVar.getPriority(), nextCallTime, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", mqgVar.getBackendName());
        persistableBundle.putInt("priority", kuc.toInt(mqgVar.getPriority()));
        if (mqgVar.getExtras() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(mqgVar.getExtras(), 0));
        }
        builderConfigureJob.setExtras(persistableBundle);
        l69.d(d, "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", mqgVar, Integer.valueOf(iA), Long.valueOf(this.c.getScheduleDelay(mqgVar.getPriority(), nextCallTime, i)), Long.valueOf(nextCallTime), Integer.valueOf(i));
        jobScheduler.schedule(builderConfigureJob.build());
    }
}
