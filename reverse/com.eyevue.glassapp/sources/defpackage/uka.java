package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class uka implements ada.a {
    public final float a;
    public final float b;

    public uka(@it5(from = -90.0d, to = 90.0d) float f, @it5(from = -180.0d, to = 180.0d) float f2) {
        r80.checkArgument(f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f, "Invalid latitude or longitude");
        this.a = f;
        this.b = f2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uka.class != obj.getClass()) {
            return false;
        }
        uka ukaVar = (uka) obj;
        return this.a == ukaVar.a && this.b == ukaVar.b;
    }

    public int hashCode() {
        return ((527 + fu5.hashCode(this.a)) * 31) + fu5.hashCode(this.b);
    }

    public String toString() {
        return "xyz: latitude=" + this.a + ", longitude=" + this.b;
    }
}
