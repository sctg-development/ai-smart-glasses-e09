package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class v7f implements Comparable<v7f> {
    public static final v7f b = new v7f(new Timestamp(0, 0));
    public final Timestamp a;

    public v7f(Timestamp timestamp) {
        this.a = timestamp;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v7f) && compareTo((v7f) obj) == 0;
    }

    public Timestamp getTimestamp() {
        return this.a;
    }

    public int hashCode() {
        return getTimestamp().hashCode();
    }

    public String toString() {
        return "SnapshotVersion(seconds=" + this.a.getSeconds() + ", nanos=" + this.a.getNanoseconds() + wja.d;
    }

    @Override // java.lang.Comparable
    public int compareTo(v7f v7fVar) {
        return this.a.compareTo(v7fVar.a);
    }
}
