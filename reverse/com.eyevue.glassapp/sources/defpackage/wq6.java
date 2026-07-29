package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wq6 extends ge7 {
    public static final String f = "GEOB";
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public wq6(String str, String str2, String str3, byte[] bArr) {
        super(f);
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wq6.class != obj.getClass()) {
            return false;
        }
        wq6 wq6Var = (wq6) obj;
        return Objects.equals(this.b, wq6Var.b) && Objects.equals(this.c, wq6Var.c) && Objects.equals(this.d, wq6Var.d) && Arrays.equals(this.e, wq6Var.e);
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.e);
    }

    @Override // defpackage.ge7
    public String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
