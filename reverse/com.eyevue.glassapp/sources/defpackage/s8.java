package defpackage;

import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class s8 {
    public static final zzal<String, Integer> g;
    public final String a;
    public final String b;
    public final String c;

    @l1b
    public final String d;

    @l1b
    public final String e;

    @l1b
    public final String f;

    static {
        HashMap map = new HashMap();
        map.put("recoverEmail", 2);
        map.put("resetPassword", 0);
        map.put("signIn", 4);
        map.put("verifyEmail", 1);
        map.put("verifyBeforeChangeEmail", 5);
        map.put("revertSecondFactorAddition", 6);
        g = zzal.zza(map);
    }

    private s8(String str) {
        String strZza = zza(str, "apiKey");
        String strZza2 = zza(str, "oobCode");
        String strZza3 = zza(str, "mode");
        if (strZza == null || strZza2 == null || strZza3 == null) {
            throw new IllegalArgumentException(String.format("%s, %s and %s are required in a valid action code URL", "apiKey", "oobCode", "mode"));
        }
        this.a = Preconditions.checkNotEmpty(strZza);
        this.b = Preconditions.checkNotEmpty(strZza2);
        this.c = Preconditions.checkNotEmpty(strZza3);
        this.d = zza(str, "continueUrl");
        this.e = zza(str, tqh.u);
        this.f = zza(str, "tenantId");
    }

    @l1b
    public static s8 parseLink(@l1b String str) {
        Preconditions.checkNotEmpty(str);
        try {
            return new s8(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @kya
    public String getApiKey() {
        return this.a;
    }

    @l1b
    public String getCode() {
        return this.b;
    }

    @l1b
    public String getContinueUrl() {
        return this.d;
    }

    @l1b
    public String getLanguageCode() {
        return this.e;
    }

    public int getOperation() {
        zzal<String, Integer> zzalVar = g;
        if (zzalVar.containsKey(this.c)) {
            return zzalVar.get(this.c).intValue();
        }
        return 3;
    }

    @l1b
    public final String zza() {
        return this.f;
    }

    @l1b
    private static String zza(String str, String str2) {
        Uri uri = Uri.parse(str);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return uri.getQueryParameter(str2);
            }
            if (queryParameterNames.contains("link")) {
                return Uri.parse(Preconditions.checkNotEmpty(uri.getQueryParameter("link"))).getQueryParameter(str2);
            }
            return null;
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
