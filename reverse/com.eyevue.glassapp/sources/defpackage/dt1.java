package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dt1 extends ge7 {
    public static final String h = "CHAP";
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final ge7[] g;

    public dt1(String str, int i, int i2, long j, long j2, ge7[] ge7VarArr) {
        super(h);
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = ge7VarArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dt1.class != obj.getClass()) {
            return false;
        }
        dt1 dt1Var = (dt1) obj;
        return this.c == dt1Var.c && this.d == dt1Var.d && this.e == dt1Var.e && this.f == dt1Var.f && Objects.equals(this.b, dt1Var.b) && Arrays.equals(this.g, dt1Var.g);
    }

    public ge7 getSubFrame(int i) {
        return this.g[i];
    }

    public int getSubFrameCount() {
        return this.g.length;
    }

    public int hashCode() {
        int i = (((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }
}
