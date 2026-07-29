package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zb2 extends ge7 {
    public static final String e = "COMM";
    public final String b;
    public final String c;
    public final String d;

    public zb2(String str, String str2, String str3) {
        super(e);
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zb2.class != obj.getClass()) {
            return false;
        }
        zb2 zb2Var = (zb2) obj;
        return Objects.equals(this.c, zb2Var.c) && Objects.equals(this.b, zb2Var.b) && Objects.equals(this.d, zb2Var.d);
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // defpackage.ge7
    public String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
