package defpackage;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class zy {
    public static float a = 1.0f;

    @mkh
    public static void setDefaultSystemAnimatorDurationScale(float f) {
        a = f;
    }

    public float getSystemAnimatorDurationScale(@kya ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
