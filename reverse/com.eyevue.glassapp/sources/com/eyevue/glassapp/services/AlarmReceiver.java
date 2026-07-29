package com.eyevue.glassapp.services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.blankj.utilcode.util.f;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessage;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase;
import defpackage.cm;
import defpackage.e0b;
import defpackage.gm;
import defpackage.wle;
import defpackage.xl1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmReceiver extends BroadcastReceiver {
    public static final String a = "timestamp";
    public static final String b = "repeat_type";
    public static final String c = "remarks";
    public static final String d = "is_sync_calendar";
    public static final String e = "calendarId";
    public static final String f = "alarm_Id";

    private static long getNewTimestamp(long timestamp, int repeatType) {
        long j;
        if (repeatType == 1) {
            j = 3600000;
        } else {
            if (repeatType != 2) {
                if (repeatType == 3) {
                    return xl1.addWithCalendar(timestamp, "week");
                }
                return repeatType == 4 ? xl1.addWithCalendar(timestamp, "month") : timestamp;
            }
            j = 86400000;
        }
        return timestamp + j;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        if (intent.getAction().equals("intent_alarm")) {
            Bundle extras = intent.getExtras();
            long j = extras.getLong("timestamp");
            extras.getInt(b, -1);
            String str5 = c;
            String string = extras.getString(c, "");
            extras.getLong(e);
            int i2 = extras.getInt(f, -1);
            extras.getBoolean(d, false);
            StringBuilder sb = new StringBuilder();
            sb.append("启动服务处理长时间运行的操作AlarmReceiver onReceive::::::");
            sb.append(j);
            String str6 = ":::";
            sb.append(":::");
            sb.append(i2);
            String str7 = "lttttt";
            f.e("lttttt", sb.toString());
            List<AlarmClockMessage> listFindByResultList = AlarmClockMessageDatabase.getDatabase(context).messageDao().findByResultList(j);
            if (listFindByResultList != null) {
                for (AlarmClockMessage alarmClockMessage : listFindByResultList) {
                    if (alarmClockMessage.getAlarmRepeat() == 0) {
                        AlarmClockMessageDatabase.getDatabase(context).messageDao().updateOutOfTimeByAlarmTime(alarmClockMessage.getId(), j);
                        str4 = str7;
                        str3 = str6;
                        i = i2;
                    } else {
                        str3 = str6;
                        i = i2;
                        gm.setAlarm(context, alarmClockMessage.getId(), j, getNewTimestamp(j, alarmClockMessage.getAlarmRepeat()), alarmClockMessage.getAlarmRepeat(), alarmClockMessage.getAlarmDescription(), alarmClockMessage.isSyncCalendar(), alarmClockMessage.getCalendarId(), true);
                        str4 = str7;
                        f.e(str4, "更新数据库 实现重复提醒逻辑 AlarmReceiver onReceive::::::" + j + str3 + i);
                    }
                    str7 = str4;
                    str6 = str3;
                    i2 = i;
                    string = string;
                    str5 = str5;
                }
                str = string;
                str2 = str5;
            } else {
                str = string;
                str2 = c;
                f.e("lttttt", "不存在这条数据 AlarmReceiver onReceive::::::" + j + ":::" + i2);
            }
            e0b.defaultCenter().publish(new cm());
            wle.stopService((Class<?>) AlarmService.class);
            Intent intent2 = new Intent(context, (Class<?>) AlarmService.class);
            intent2.putExtra(str2, str);
            context.startService(intent2);
        }
    }
}
