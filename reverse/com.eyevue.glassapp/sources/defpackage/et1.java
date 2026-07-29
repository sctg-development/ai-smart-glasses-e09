package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class et1 extends ge7 {
    public static final String g = "CTOC";
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final ge7[] f;

    public et1(String str, boolean z, boolean z2, String[] strArr, ge7[] ge7VarArr) {
        super(g);
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = ge7VarArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || et1.class != obj.getClass()) {
            return false;
        }
        et1 et1Var = (et1) obj;
        return this.c == et1Var.c && this.d == et1Var.d && Objects.equals(this.b, et1Var.b) && Arrays.equals(this.e, et1Var.e) && Arrays.equals(this.f, et1Var.f);
    }

    public ge7 getSubFrame(int i) {
        return this.f[i];
    }

    public int getSubFrameCount() {
        return this.f.length;
    }

    public int hashCode() {
        int i = (((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }
}
