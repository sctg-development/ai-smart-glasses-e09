package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class o6h extends ge7 {

    @l1b
    public final String b;
    public final String c;

    public o6h(String str, @l1b String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o6h.class != obj.getClass()) {
            return false;
        }
        o6h o6hVar = (o6h) obj;
        return this.a.equals(o6hVar.a) && Objects.equals(this.b, o6hVar.b) && Objects.equals(this.c, o6hVar.c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.a.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.ge7
    public String toString() {
        return this.a + ": url=" + this.c;
    }
}
