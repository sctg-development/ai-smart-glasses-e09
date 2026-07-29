package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.q;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class irc {
    public static final String b = "androidx.work.util.preferences";
    public static final String c = "last_cancel_all_time_ms";
    public static final String d = "reschedule_needed";
    public final WorkDatabase a;

    public class a implements vn6<Long, Long> {
        public a() {
        }

        @Override // defpackage.vn6
        public Long apply(Long value) {
            return Long.valueOf(value != null ? value.longValue() : 0L);
        }
    }

    public irc(@kya WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void migrateLegacyPreferences(@kya Context context, @kya brf sqLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(b, 0);
        if (sharedPreferences.contains(d) || sharedPreferences.contains(c)) {
            long j = sharedPreferences.getLong(c, 0L);
            long j2 = sharedPreferences.getBoolean(d, false) ? 1L : 0L;
            sqLiteDatabase.beginTransaction();
            try {
                sqLiteDatabase.execSQL(androidx.work.impl.a.v, new Object[]{c, Long.valueOf(j)});
                sqLiteDatabase.execSQL(androidx.work.impl.a.v, new Object[]{d, Long.valueOf(j2)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.setTransactionSuccessful();
            } finally {
                sqLiteDatabase.endTransaction();
            }
        }
    }

    public long getLastCancelAllTimeMillis() {
        Long longValue = this.a.preferenceDao().getLongValue(c);
        if (longValue != null) {
            return longValue.longValue();
        }
        return 0L;
    }

    @kya
    public q<Long> getLastCancelAllTimeMillisLiveData() {
        return ong.map(this.a.preferenceDao().getObservableLongValue(c), new a());
    }

    public boolean getNeedsReschedule() {
        Long longValue = this.a.preferenceDao().getLongValue(d);
        return longValue != null && longValue.longValue() == 1;
    }

    public void setLastCancelAllTimeMillis(final long timeMillis) {
        this.a.preferenceDao().insertPreference(new arc(c, timeMillis));
    }

    public void setNeedsReschedule(boolean needsReschedule) {
        this.a.preferenceDao().insertPreference(new arc(d, needsReschedule));
    }
}
