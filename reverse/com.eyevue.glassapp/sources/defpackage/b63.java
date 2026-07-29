package defpackage;

import android.content.Context;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class b63 {
    public static final String a = "cct";

    public static b63 create(Context context, t22 t22Var, t22 t22Var2) {
        return new yi0(context, t22Var, t22Var2, "cct");
    }

    public abstract Context getApplicationContext();

    @kya
    public abstract String getBackendName();

    public abstract t22 getMonotonicClock();

    public abstract t22 getWallClock();

    public static b63 create(Context context, t22 t22Var, t22 t22Var2, String str) {
        return new yi0(context, t22Var, t22Var2, str);
    }
}
