package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class w3f {
    public static final w3f c = new w3f(-1, -1);
    public static final w3f d = new w3f(0, 0);
    public final int a;
    public final int b;

    public w3f(int i, int i2) {
        r80.checkArgument((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public boolean equals(@l1b Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3f)) {
            return false;
        }
        w3f w3fVar = (w3f) obj;
        return this.a == w3fVar.a && this.b == w3fVar.b;
    }

    public int getHeight() {
        return this.b;
    }

    public int getWidth() {
        return this.a;
    }

    public int hashCode() {
        int i = this.b;
        int i2 = this.a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        return this.a + "x" + this.b;
    }
}
