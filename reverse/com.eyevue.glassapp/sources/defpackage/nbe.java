package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nbe {
    public static final nbe c = new nbe(0, 0);
    public final long a;
    public final long b;

    public nbe(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nbe.class != obj.getClass()) {
            return false;
        }
        nbe nbeVar = (nbe) obj;
        return this.a == nbeVar.a && this.b == nbeVar.b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }
}
