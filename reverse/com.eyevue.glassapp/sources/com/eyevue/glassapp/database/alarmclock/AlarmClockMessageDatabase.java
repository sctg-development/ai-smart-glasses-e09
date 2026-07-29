package com.eyevue.glassapp.database.alarmclock;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;

/* JADX INFO: loaded from: classes4.dex */
@eh3(entities = {AlarmClockMessage.class}, version = 1)
public abstract class AlarmClockMessageDatabase extends lsd {
    private static volatile AlarmClockMessageDatabase INSTANCE;

    @fpd({fpd.a.LIBRARY})
    public static AlarmClockMessageDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (AlarmClockMessageDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (AlarmClockMessageDatabase) ksd.databaseBuilder(context.getApplicationContext(), AlarmClockMessageDatabase.class, "AlarmClock").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public abstract AlarmClockMessageDao messageDao();
}
