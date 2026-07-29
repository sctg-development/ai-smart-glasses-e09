package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ig1 implements bg1 {
    public final String a;
    public final int b;
    public final v7f c;
    public final int d;
    public final long e;

    public ig1(String str, int i, v7f v7fVar, int i2, long j) {
        this.a = str;
        this.b = i;
        this.c = v7fVar;
        this.d = i2;
        this.e = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ig1 ig1Var = (ig1) obj;
        if (this.b == ig1Var.b && this.d == ig1Var.d && this.e == ig1Var.e && this.a.equals(ig1Var.a)) {
            return this.c.equals(ig1Var.c);
        }
        return false;
    }

    public String getBundleId() {
        return this.a;
    }

    public v7f getCreateTime() {
        return this.c;
    }

    public int getSchemaVersion() {
        return this.b;
    }

    public long getTotalBytes() {
        return this.e;
    }

    public int getTotalDocuments() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b) * 31) + this.d) * 31;
        long j = this.e;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c.hashCode();
    }
}
