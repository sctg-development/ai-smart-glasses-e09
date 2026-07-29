package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class eq6 {
    public static final String c = "com.apple.iTunes";
    public static final String d = "iTunSMPB";
    public static final Pattern e = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    private boolean setFromComment(String str) {
        Matcher matcher = e.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) x8h.castNonNull(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) x8h.castNonNull(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean hasGaplessInfo() {
        return (this.a == -1 || this.b == -1) ? false : true;
    }

    public boolean setFromMetadata(ada adaVar) {
        for (int i = 0; i < adaVar.length(); i++) {
            ada.a aVar = adaVar.get(i);
            if (aVar instanceof zb2) {
                zb2 zb2Var = (zb2) aVar;
                if (d.equals(zb2Var.c) && setFromComment(zb2Var.d)) {
                    return true;
                }
            } else if (aVar instanceof yx7) {
                yx7 yx7Var = (yx7) aVar;
                if (c.equals(yx7Var.b) && d.equals(yx7Var.c) && setFromComment(yx7Var.d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
