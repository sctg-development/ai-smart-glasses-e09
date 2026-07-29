package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ps0 {
    public static final int e = 1;
    public static final int f = 1;
    public static final int g = Integer.MIN_VALUE;
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public ps0(String str) {
        this(str, str, Integer.MIN_VALUE, 1);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps0)) {
            return false;
        }
        ps0 ps0Var = (ps0) obj;
        return this.c == ps0Var.c && this.d == ps0Var.d && Objects.equals(this.a, ps0Var.a) && Objects.equals(this.b, ps0Var.b);
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }

    public ps0(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }
}
