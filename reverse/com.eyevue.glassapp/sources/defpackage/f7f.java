package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class f7f {
    public final boolean a;
    public final boolean b;

    public f7f(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7f)) {
            return false;
        }
        f7f f7fVar = (f7f) obj;
        return this.a == f7fVar.a && this.b == f7fVar.b;
    }

    public boolean hasPendingWrites() {
        return this.a;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0);
    }

    public boolean isFromCache() {
        return this.b;
    }

    public String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.a + ", isFromCache=" + this.b + '}';
    }
}
