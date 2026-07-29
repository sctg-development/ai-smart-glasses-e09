package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ouc extends ge7 {
    public static final String d = "PRIV";
    public final String b;
    public final byte[] c;

    public ouc(String str, byte[] bArr) {
        super(d);
        this.b = str;
        this.c = bArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ouc.class != obj.getClass()) {
            return false;
        }
        ouc oucVar = (ouc) obj;
        return Objects.equals(this.b, oucVar.b) && Arrays.equals(this.c, oucVar.c);
    }

    public int hashCode() {
        String str = this.b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.c);
    }

    @Override // defpackage.ge7
    public String toString() {
        return this.a + ": owner=" + this.b;
    }
}
