package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sja implements ada.a {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public sja(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sja.class != obj.getClass()) {
            return false;
        }
        sja sjaVar = (sja) obj;
        return this.a == sjaVar.a && this.b == sjaVar.b && this.c == sjaVar.c && this.d == sjaVar.d && this.e == sjaVar.e;
    }

    public int hashCode() {
        return ((((((((527 + z89.hashCode(this.a)) * 31) + z89.hashCode(this.b)) * 31) + z89.hashCode(this.c)) * 31) + z89.hashCode(this.d)) * 31) + z89.hashCode(this.e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
