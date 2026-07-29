package defpackage;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jrh {
    public static final String a = "LicenseDurationRemaining";
    public static final String b = "PlaybackDurationRemaining";

    private jrh() {
    }

    private static long getDurationRemainingSec(Map<String, String> map, String str) {
        if (map == null) {
            return ij1.b;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : ij1.b;
        } catch (NumberFormatException unused) {
            return ij1.b;
        }
    }

    @l1b
    public static Pair<Long, Long> getLicenseDurationRemainingSec(oj4 oj4Var) {
        Map<String, String> mapQueryKeyStatus = oj4Var.queryKeyStatus();
        if (mapQueryKeyStatus == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(getDurationRemainingSec(mapQueryKeyStatus, a)), Long.valueOf(getDurationRemainingSec(mapQueryKeyStatus, b)));
    }
}
