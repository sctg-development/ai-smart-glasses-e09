package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lwc {

    @l1b
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    @l1b
    public final String d;

    @l1b
    public final String e;

    public lwc(@l1b String str, @l1b String str2, @l1b String str3, @l1b String str4, @l1b String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwc)) {
            return false;
        }
        lwc lwcVar = (lwc) obj;
        return Objects.equals(this.a, lwcVar.a) && Objects.equals(this.b, lwcVar.b) && Objects.equals(this.c, lwcVar.c) && Objects.equals(this.d, lwcVar.d) && Objects.equals(this.e, lwcVar.e);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
