package defpackage;

import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class qbi {
    public static final Logger a = new Logger("GetTokenResultFactory", new String[0]);

    public static xs6 zza(String str) {
        Map map;
        try {
            map = pbi.zza(str);
        } catch (zzaao e) {
            a.e("Error parsing token claims", e, new Object[0]);
            map = new HashMap();
        }
        return new xs6(str, map);
    }
}
