package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ke7 {
    public static final int b = 0;
    public static final String c = "androidx.work.util.id";
    public static final String d = "next_job_scheduler_id";
    public static final String e = "next_alarm_manager_id";
    public final WorkDatabase a;

    public ke7(@kya WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void migrateLegacyIdGenerator(@kya Context context, @kya brf sqLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(c, 0);
        if (sharedPreferences.contains(d) || sharedPreferences.contains(d)) {
            int i = sharedPreferences.getInt(d, 0);
            int i2 = sharedPreferences.getInt(e, 0);
            sqLiteDatabase.beginTransaction();
            try {
                sqLiteDatabase.execSQL(a.v, new Object[]{d, Integer.valueOf(i)});
                sqLiteDatabase.execSQL(a.v, new Object[]{e, Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.setTransactionSuccessful();
            } finally {
                sqLiteDatabase.endTransaction();
            }
        }
    }

    private int nextId(String key) {
        this.a.beginTransaction();
        try {
            Long longValue = this.a.preferenceDao().getLongValue(key);
            int i = 0;
            int iIntValue = longValue != null ? longValue.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i = iIntValue + 1;
            }
            update(key, i);
            this.a.setTransactionSuccessful();
            return iIntValue;
        } finally {
            this.a.endTransaction();
        }
    }

    private void update(String key, int value) {
        this.a.preferenceDao().insertPreference(new arc(key, value));
    }

    public int nextAlarmManagerId() {
        int iNextId;
        synchronized (ke7.class) {
            iNextId = nextId(e);
        }
        return iNextId;
    }

    public int nextJobSchedulerIdWithRange(int minInclusive, int maxInclusive) {
        synchronized (ke7.class) {
            int iNextId = nextId(d);
            if (iNextId < minInclusive || iNextId > maxInclusive) {
                update(d, minInclusive + 1);
            } else {
                minInclusive = iNextId;
            }
        }
        return minInclusive;
    }
}
