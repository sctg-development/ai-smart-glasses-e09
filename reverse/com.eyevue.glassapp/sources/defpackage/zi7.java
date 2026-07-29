package defpackage;

import android.text.TextUtils;
import com.arthenica.ffmpegkit.StreamInformation;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class zi7 implements mi7.a {
    public final y83 a;

    public zi7(@kya y83 y83Var) {
        this.a = y83Var;
    }

    @l1b
    @mkh
    public yi7.a a(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        int i = length - 1;
        int i2 = i;
        while (i2 > -1) {
            if (Character.isDigit(str.charAt(i2))) {
                int i3 = i2 + 1;
                try {
                    return new yi7.a(Float.parseFloat(str.substring(0, i3)), i2 == i ? null : str.substring(i3, length));
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            i2--;
        }
        return null;
    }

    @Override // mi7.a
    public yi7 parse(@kya Map<String, String> map) {
        yi7.a aVarA;
        yi7.a aVarA2;
        String str = map.get("style");
        if (!TextUtils.isEmpty(str)) {
            aVarA = null;
            aVarA2 = null;
            for (z83 z83Var : this.a.parse(str)) {
                String strKey = z83Var.key();
                if (StreamInformation.KEY_WIDTH.equals(strKey)) {
                    aVarA = a(z83Var.value());
                } else if (StreamInformation.KEY_HEIGHT.equals(strKey)) {
                    aVarA2 = a(z83Var.value());
                }
                if (aVarA != null && aVarA2 != null) {
                    break;
                }
            }
        } else {
            aVarA = null;
            aVarA2 = null;
        }
        if (aVarA != null && aVarA2 != null) {
            return new yi7(aVarA, aVarA2);
        }
        if (aVarA == null) {
            aVarA = a(map.get(StreamInformation.KEY_WIDTH));
        }
        if (aVarA2 == null) {
            aVarA2 = a(map.get(StreamInformation.KEY_HEIGHT));
        }
        if (aVarA == null && aVarA2 == null) {
            return null;
        }
        return new yi7(aVarA, aVarA2);
    }
}
