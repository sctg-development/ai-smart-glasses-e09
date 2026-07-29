package cn.watchfun.videostabilizer;

import com.blankj.utilcode.util.ToastUtils;

/* JADX INFO: loaded from: classes3.dex */
public enum StabilizationMode {
    LIGHT,
    MODERATE,
    AGGRESSIVE;

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    public static StabilizationMode fromString(String str) {
        byte b;
        if (str == null) {
            return AGGRESSIVE;
        }
        String lowerCase = str.toLowerCase();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -618857213) {
            if (iHashCode != 102970646) {
                if (iHashCode == 1147132932 && lowerCase.equals("aggressive")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (lowerCase.equals(ToastUtils.f.u0)) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (lowerCase.equals("moderate")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 0) {
            return b != 1 ? AGGRESSIVE : MODERATE;
        }
        return LIGHT;
    }
}
