package defpackage;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class xs6 {

    @l1b
    public String a;
    public Map<String, Object> b;

    @KeepForSdk
    public xs6(@l1b String str, @kya Map<String, Object> map) {
        this.a = str;
        this.b = map;
    }

    private final long zza(String str) {
        Integer num = (Integer) this.b.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }

    public long getAuthTimestamp() {
        return zza("auth_time");
    }

    @kya
    public Map<String, Object> getClaims() {
        return this.b;
    }

    public long getExpirationTimestamp() {
        return zza("exp");
    }

    public long getIssuedAtTimestamp() {
        return zza("iat");
    }

    @l1b
    public String getSignInProvider() {
        Map map = (Map) this.b.get(am5.a);
        if (map != null) {
            return (String) map.get("sign_in_provider");
        }
        return null;
    }

    @KeepForSdk
    @l1b
    public String getSignInSecondFactor() {
        Map map = (Map) this.b.get(am5.a);
        if (map != null) {
            return (String) map.get("sign_in_second_factor");
        }
        return null;
    }

    @l1b
    public String getToken() {
        return this.a;
    }
}
