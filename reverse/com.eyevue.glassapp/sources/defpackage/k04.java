package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class k04 {
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    public k04(String str, @l1b String str2, @l1b String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k04.class != obj.getClass()) {
            return false;
        }
        k04 k04Var = (k04) obj;
        return Objects.equals(this.a, k04Var.a) && Objects.equals(this.b, k04Var.b) && Objects.equals(this.c, k04Var.c);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
