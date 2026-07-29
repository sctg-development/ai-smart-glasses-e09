package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ega extends ge7 {
    public static final String g = "MLLT";
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public ega(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super(g);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ega.class != obj.getClass()) {
            return false;
        }
        ega egaVar = (ega) obj;
        return this.b == egaVar.b && this.c == egaVar.c && this.d == egaVar.d && Arrays.equals(this.e, egaVar.e) && Arrays.equals(this.f, egaVar.f);
    }

    public int hashCode() {
        return ((((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f);
    }
}
