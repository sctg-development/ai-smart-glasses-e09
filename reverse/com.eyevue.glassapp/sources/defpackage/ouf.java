package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@smd(api = 23)
@fpd({fpd.a.LIBRARY_GROUP})
public class ouf {
    public static final String b = u59.tagWithPrefix("SystemJobInfoConverter");
    public static final String c = "EXTRA_WORK_SPEC_ID";
    public static final String d = "EXTRA_IS_PERIODIC";
    public final ComponentName a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gva.values().length];
            a = iArr;
            try {
                iArr[gva.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gva.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gva.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gva.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gva.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @mkh(otherwise = 3)
    public ouf(@kya Context context) {
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    public static int b(gva networkType) {
        int i = a.a[networkType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 4;
        }
        u59.get().debug(b, String.format("API version too low. Cannot convert network type value %s", networkType), new Throwable[0]);
        return 1;
    }

    public static void c(@kya JobInfo.Builder builder, @kya gva networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != gva.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(b(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    @smd(24)
    private static JobInfo.TriggerContentUri convertContentUriTrigger(ww2.a aVar) {
        return new JobInfo.TriggerContentUri(aVar.getUri(), aVar.shouldTriggerForDescendants() ? 1 : 0);
    }

    public JobInfo a(rxh workSpec, int jobId) {
        lu2 lu2Var = workSpec.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(c, workSpec.a);
        persistableBundle.putBoolean(d, workSpec.isPeriodic());
        JobInfo.Builder extras = new JobInfo.Builder(jobId, this.a).setRequiresCharging(lu2Var.requiresCharging()).setRequiresDeviceIdle(lu2Var.requiresDeviceIdle()).setExtras(persistableBundle);
        c(extras, lu2Var.getRequiredNetworkType());
        if (!lu2Var.requiresDeviceIdle()) {
            extras.setBackoffCriteria(workSpec.m, workSpec.l == tm0.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(workSpec.calculateNextRunTime() - System.currentTimeMillis(), 0L);
        if (Build.VERSION.SDK_INT <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.q) {
            extras.setImportantWhileForeground(true);
        }
        if (lu2Var.hasContentUriTriggers()) {
            Iterator<ww2.a> it = lu2Var.getContentUriTriggers().getTriggers().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(convertContentUriTrigger(it.next()));
            }
            extras.setTriggerContentUpdateDelay(lu2Var.getTriggerContentUpdateDelay());
            extras.setTriggerContentMaxDelay(lu2Var.getTriggerMaxContentDelay());
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(lu2Var.requiresBatteryNotLow());
        extras.setRequiresStorageNotLow(lu2Var.requiresStorageNotLow());
        boolean z = workSpec.k > 0;
        boolean z2 = jMax > 0;
        if (we1.isAtLeastS() && workSpec.q && !z && !z2) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
