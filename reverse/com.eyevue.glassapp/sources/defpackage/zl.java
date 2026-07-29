package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class zl implements qxh {
    public static final String f = "AlarmManagerScheduler";
    public static final String g = "attemptNumber";
    public static final String h = "backendName";
    public static final String i = "priority";
    public static final String j = "extras";
    public final Context a;
    public final ky4 b;
    public AlarmManager c;
    public final g6e d;
    public final t22 e;

    public zl(Context context, ky4 ky4Var, t22 t22Var, g6e g6eVar) {
        this(context, ky4Var, (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM), t22Var, g6eVar);
    }

    @mkh
    public boolean a(Intent intent) {
        return PendingIntent.getBroadcast(this.a, 0, intent, 603979776) != null;
    }

    @Override // defpackage.qxh
    public void schedule(mqg mqgVar, int i2) {
        schedule(mqgVar, i2, false);
    }

    @Override // defpackage.qxh
    public void schedule(mqg mqgVar, int i2, boolean z) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", mqgVar.getBackendName());
        builder.appendQueryParameter("priority", String.valueOf(kuc.toInt(mqgVar.getPriority())));
        if (mqgVar.getExtras() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(mqgVar.getExtras(), 0));
        }
        Intent intent = new Intent(this.a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i2);
        if (!z && a(intent)) {
            l69.d(f, "Upload for context %s is already scheduled. Returning...", mqgVar);
            return;
        }
        long nextCallTime = this.b.getNextCallTime(mqgVar);
        long scheduleDelay = this.d.getScheduleDelay(mqgVar.getPriority(), nextCallTime, i2);
        l69.d(f, "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", mqgVar, Long.valueOf(scheduleDelay), Long.valueOf(nextCallTime), Integer.valueOf(i2));
        this.c.set(3, this.e.getTime() + scheduleDelay, PendingIntent.getBroadcast(this.a, 0, intent, 67108864));
    }

    @mkh
    public zl(Context context, ky4 ky4Var, AlarmManager alarmManager, t22 t22Var, g6e g6eVar) {
        this.a = context;
        this.b = ky4Var;
        this.c = alarmManager;
        this.e = t22Var;
        this.d = g6eVar;
    }
}
