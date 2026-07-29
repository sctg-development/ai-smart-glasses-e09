package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessage;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase;
import com.eyevue.glassapp.services.AlarmReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class gm {
    public static final String a = "AlarmUtils";

    public static void cancelAlarm(Context context, long timestamp, int repeatType, String remarks, boolean isSyncCalendar, long calendarId) {
        Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
        intent.putExtra("timestamp", timestamp);
        intent.putExtra(AlarmReceiver.b, repeatType);
        intent.putExtra(AlarmReceiver.c, remarks);
        intent.putExtra(AlarmReceiver.d, isSyncCalendar);
        intent.putExtra(AlarmReceiver.e, calendarId);
        intent.setAction("intent_alarm");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (timestamp % 2147483647L), intent, 603979776);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (broadcast != null && alarmManager != null) {
            f.e(a, "取消闹钟：" + timestamp);
            alarmManager.cancel(broadcast);
            broadcast.cancel();
        }
        xl1.deleteCalendarEventById(context, calendarId);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0171  */
    /* JADX WARN: Code duplicated, block: B:33:0x0190  */
    @nrf({"ScheduleExactAlarm", "ResourceType"})
    public static void setAlarm(Context context, int i, long j, long j2, int i2, String str, boolean z, long j3, boolean z2) {
        long jAddCalendarEvent;
        AlarmClockMessage alarmClockMessage;
        int i3 = i2;
        boolean z3 = z ? 1 : 0;
        boolean z4 = false;
        if (j2 < System.currentTimeMillis() && i3 == 0) {
            AlarmClockMessage alarmClockMessage2 = new AlarmClockMessage();
            alarmClockMessage2.setCalendarId(0L);
            alarmClockMessage2.setAlarmDescription(str);
            alarmClockMessage2.setAlarmTime(j2);
            alarmClockMessage2.setAlarmRepeat(i3);
            alarmClockMessage2.setSyncCalendar(z3);
            alarmClockMessage2.setOutOfTime(true);
            alarmClockMessage2.setOpen(false);
            alarmClockMessage2.setCreateTime(System.currentTimeMillis());
            if (z2) {
                AlarmClockMessageDatabase.getDatabase(context).messageDao().updateTimeByAlarmTime(i, j, j2, str, i2, z ? 1 : 0, 0L, 0, 1);
            } else {
                AlarmClockMessageDatabase.getDatabase(context).messageDao().insert(alarmClockMessage2);
            }
            ToastUtils.make().setLeftIcon(R.drawable.ic_alarm_expired).setBgColor(0).setDurationIsLong(false).show(context.getString(R.string.string_alarm_expired_tip));
            e0b.defaultCenter().publish(new cm());
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
        intent.putExtra("timestamp", j2);
        intent.putExtra(AlarmReceiver.b, i3);
        intent.putExtra(AlarmReceiver.c, str);
        intent.putExtra(AlarmReceiver.d, z3);
        intent.putExtra(AlarmReceiver.e, j3);
        intent.putExtra(AlarmReceiver.f, i);
        intent.setAction("intent_alarm");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (j2 % 2147483647L), intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager != null) {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                setExactAlarmCompat(alarmManager, j2, broadcast);
            } else {
                Intent intent2 = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent2.setData(Uri.parse("package:" + context.getPackageName()));
                if (a.getTopActivity() != null) {
                    a.getTopActivity().startActivity(intent2);
                    return;
                }
            }
        }
        if (z3) {
            xl1.deleteCalendarEventById(context, j3);
            if (xl1.checkAndAddCalendarAccount(context) > 0) {
                z3 = z3 ? 1 : 0;
                z4 = false;
                i3 = i3;
                jAddCalendarEvent = xl1.addCalendarEvent(context, str, str, j2, j2 + 3600000, 1);
            } else {
                f.e(a, "添加日历账户失败");
            }
            alarmClockMessage = new AlarmClockMessage();
            alarmClockMessage.setCalendarId(jAddCalendarEvent);
            alarmClockMessage.setAlarmDescription(str);
            alarmClockMessage.setAlarmTime(j2);
            alarmClockMessage.setAlarmRepeat(i3);
            alarmClockMessage.setSyncCalendar(z3);
            alarmClockMessage.setOutOfTime(z4);
            alarmClockMessage.setOpen(true);
            alarmClockMessage.setCreateTime(System.currentTimeMillis());
            if (z2) {
                AlarmClockMessageDatabase.getDatabase(context).messageDao().updateTimeByAlarmTime(i, j, j2, str, i2, z ? 1 : 0, jAddCalendarEvent, 1, 0);
            } else {
                AlarmClockMessageDatabase.getDatabase(context).messageDao().insert(alarmClockMessage);
            }
            ToastUtils.make().setLeftIcon(R.drawable.ic_alarm_reminder_created).setDurationIsLong(z4).show(context.getString(R.string.string_alarm_reminder_created_tip));
            e0b.defaultCenter().publish(new cm());
        }
        jAddCalendarEvent = 0;
        alarmClockMessage = new AlarmClockMessage();
        alarmClockMessage.setCalendarId(jAddCalendarEvent);
        alarmClockMessage.setAlarmDescription(str);
        alarmClockMessage.setAlarmTime(j2);
        alarmClockMessage.setAlarmRepeat(i3);
        alarmClockMessage.setSyncCalendar(z3);
        alarmClockMessage.setOutOfTime(z4);
        alarmClockMessage.setOpen(true);
        alarmClockMessage.setCreateTime(System.currentTimeMillis());
        if (z2) {
            AlarmClockMessageDatabase.getDatabase(context).messageDao().updateTimeByAlarmTime(i, j, j2, str, i2, z ? 1 : 0, jAddCalendarEvent, 1, 0);
        } else {
            AlarmClockMessageDatabase.getDatabase(context).messageDao().insert(alarmClockMessage);
        }
        ToastUtils.make().setLeftIcon(R.drawable.ic_alarm_reminder_created).setDurationIsLong(z4).show(context.getString(R.string.string_alarm_reminder_created_tip));
        e0b.defaultCenter().publish(new cm());
    }

    @nrf({"ScheduleExactAlarm"})
    private static void setExactAlarmCompat(AlarmManager alarmManager, long newTimestamp, PendingIntent pendingIntent) {
        alarmManager.setExactAndAllowWhileIdle(0, newTimestamp, pendingIntent);
    }
}
