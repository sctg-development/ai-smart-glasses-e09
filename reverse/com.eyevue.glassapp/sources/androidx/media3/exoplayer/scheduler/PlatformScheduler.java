package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import defpackage.f4h;
import defpackage.f6e;
import defpackage.q49;
import defpackage.r80;
import defpackage.x8h;
import defpackage.zmd;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class PlatformScheduler implements f6e {
    public static final String d = "PlatformScheduler";
    public static final String e = "service_action";
    public static final String f = "service_package";
    public static final String g = "requirements";
    public static final int h = 16 | 15;
    public final int a;
    public final ComponentName b;
    public final JobScheduler c;

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int notMetRequirements = new Requirements(extras.getInt("requirements")).getNotMetRequirements(this);
            if (notMetRequirements == 0) {
                x8h.startForegroundService(this, new Intent((String) r80.checkNotNull(extras.getString(PlatformScheduler.e))).setPackage((String) r80.checkNotNull(extras.getString(PlatformScheduler.f))));
                return false;
            }
            q49.w(PlatformScheduler.d, "Requirements not met: " + notMetRequirements);
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    @zmd("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        this.a = i;
        this.b = new ComponentName(applicationContext, (Class<?>) PlatformSchedulerService.class);
        this.c = (JobScheduler) r80.checkNotNull((JobScheduler) applicationContext.getSystemService("jobscheduler"));
    }

    private static JobInfo buildJobInfo(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsFilterRequirements = requirements.filterRequirements(h);
        if (!requirementsFilterRequirements.equals(requirements)) {
            q49.w(d, "Ignoring unsupported requirements: " + (requirementsFilterRequirements.getRequirements() ^ requirements.getRequirements()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        if (requirements.isUnmeteredNetworkRequired()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.isNetworkRequired()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.isIdleRequired());
        builder.setRequiresCharging(requirements.isChargingRequired());
        if (requirements.isStorageNotLowRequired()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(e, str);
        persistableBundle.putString(f, str2);
        persistableBundle.putInt("requirements", requirements.getRequirements());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // defpackage.f6e
    public boolean cancel() {
        this.c.cancel(this.a);
        return true;
    }

    @Override // defpackage.f6e
    public Requirements getSupportedRequirements(Requirements requirements) {
        return requirements.filterRequirements(h);
    }

    @Override // defpackage.f6e
    public boolean schedule(Requirements requirements, String str, String str2) {
        return this.c.schedule(buildJobInfo(this.a, this.b, requirements, str2, str)) == 1;
    }
}
