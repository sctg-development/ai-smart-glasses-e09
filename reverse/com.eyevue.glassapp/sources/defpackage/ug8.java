package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ug8 {
    public static final String c = x8h.intToStringMaxRadix(0);
    public static final String d = x8h.intToStringMaxRadix(1);

    @l1b
    public final String a;
    public final String b;

    public ug8(@l1b String str, String str2) {
        this.a = x8h.normalizeLanguageCode(str);
        this.b = str2;
    }

    public static ug8 fromBundle(Bundle bundle) {
        return new ug8(bundle.getString(c), (String) r80.checkNotNull(bundle.getString(d)));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ug8 ug8Var = (ug8) obj;
        return Objects.equals(this.a, ug8Var.a) && Objects.equals(this.b, ug8Var.b);
    }

    public int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        String str = this.a;
        if (str != null) {
            bundle.putString(c, str);
        }
        bundle.putString(d, this.b);
        return bundle;
    }
}
