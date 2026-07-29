package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class m10 extends ge7 {
    public static final String f = "APIC";
    public final String b;

    @l1b
    public final String c;
    public final int d;
    public final byte[] e;

    public m10(String str, @l1b String str2, int i, byte[] bArr) {
        super(f);
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m10.class != obj.getClass()) {
            return false;
        }
        m10 m10Var = (m10) obj;
        return this.d == m10Var.d && Objects.equals(this.b, m10Var.b) && Objects.equals(this.c, m10Var.c) && Arrays.equals(this.e, m10Var.e);
    }

    public int hashCode() {
        int i = (527 + this.d) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.e);
    }

    @Override // ada.a
    public void populateMediaMetadata(q1a.b bVar) {
        bVar.maybeSetArtworkData(this.e, this.d);
    }

    @Override // defpackage.ge7
    public String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
