package defpackage;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rrf {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public rrf(Surface surface, int i, int i2) {
        this(surface, i, i2, 0);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rrf)) {
            return false;
        }
        rrf rrfVar = (rrf) obj;
        return this.b == rrfVar.b && this.c == rrfVar.c && this.d == rrfVar.d && this.e == rrfVar.e && this.a.equals(rrfVar.a);
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0);
    }

    public rrf(Surface surface, int i, int i2, int i3) {
        this(surface, i, i2, i3, false);
    }

    public rrf(Surface surface, int i, int i2, int i3, boolean z) {
        r80.checkArgument(i3 == 0 || i3 == 90 || i3 == 180 || i3 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }
}
