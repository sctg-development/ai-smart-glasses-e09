package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wka implements ada.a {
    public static final int d = -1;
    public static final int e = 2082844800;
    public final long a;
    public final long b;
    public final long c;

    public wka(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = -1L;
    }

    public static long unixTimeToMp4TimeSeconds(long j) {
        return (j / 1000) + 2082844800;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wka)) {
            return false;
        }
        wka wkaVar = (wka) obj;
        return this.a == wkaVar.a && this.b == wkaVar.b && this.c == wkaVar.c;
    }

    public int hashCode() {
        return ((((527 + z89.hashCode(this.a)) * 31) + z89.hashCode(this.b)) * 31) + z89.hashCode(this.c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }

    public wka(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }
}
