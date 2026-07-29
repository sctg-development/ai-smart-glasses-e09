package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.a;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class hm {
    public static final String a = u59.tagWithPrefix("Alarms");

    private hm() {
    }

    public static void cancelAlarm(@kya Context context, @kya cxh workManager, @kya String workSpecId) {
        iuf iufVarSystemIdInfoDao = workManager.getWorkDatabase().systemIdInfoDao();
        huf systemIdInfo = iufVarSystemIdInfoDao.getSystemIdInfo(workSpecId);
        if (systemIdInfo != null) {
            cancelExactAlarm(context, workSpecId, systemIdInfo.b);
            u59.get().debug(a, String.format("Removing SystemIdInfo for workSpecId (%s)", workSpecId), new Throwable[0]);
            iufVarSystemIdInfoDao.removeSystemIdInfo(workSpecId);
        }
    }

    private static void cancelExactAlarm(@kya Context context, @kya String workSpecId, int alarmId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service = PendingIntent.getService(context, alarmId, a.b(context, workSpecId), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        u59.get().debug(a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", workSpecId, Integer.valueOf(alarmId)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void setAlarm(@kya Context context, @kya cxh workManager, @kya String workSpecId, long triggerAtMillis) {
        WorkDatabase workDatabase = workManager.getWorkDatabase();
        iuf iufVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        huf systemIdInfo = iufVarSystemIdInfoDao.getSystemIdInfo(workSpecId);
        if (systemIdInfo != null) {
            cancelExactAlarm(context, workSpecId, systemIdInfo.b);
            setExactAlarm(context, workSpecId, systemIdInfo.b, triggerAtMillis);
        } else {
            int iNextAlarmManagerId = new ke7(workDatabase).nextAlarmManagerId();
            iufVarSystemIdInfoDao.insertSystemIdInfo(new huf(workSpecId, iNextAlarmManagerId));
            setExactAlarm(context, workSpecId, iNextAlarmManagerId, triggerAtMillis);
        }
    }

    private static void setExactAlarm(@kya Context context, @kya String workSpecId, int alarmId, long triggerAtMillis) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service = PendingIntent.getService(context, alarmId, a.b(context, workSpecId), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, triggerAtMillis, service);
        }
    }
}
