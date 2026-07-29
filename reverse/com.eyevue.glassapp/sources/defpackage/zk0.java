package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zk0 {
    public static final int c = 0;
    public final int a;
    public final float b;

    public zk0(int i, float f) {
        this.a = i;
        this.b = f;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zk0.class != obj.getClass()) {
            return false;
        }
        zk0 zk0Var = (zk0) obj;
        return this.a == zk0Var.a && Float.compare(zk0Var.b, this.b) == 0;
    }

    public int hashCode() {
        return ((527 + this.a) * 31) + Float.floatToIntBits(this.b);
    }
}
