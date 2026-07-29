package defpackage;

import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mbg extends rbf {
    public final long a;
    public final long b;

    private mbg(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static mbg a(o0c o0cVar, long j, tcg tcgVar) {
        long jB = b(o0cVar, j);
        return new mbg(jB, tcgVar.adjustTsTimestamp(jB));
    }

    public static long b(o0c o0cVar, long j) {
        long unsignedByte = o0cVar.readUnsignedByte();
        return (128 & unsignedByte) != 0 ? TarConstants.MAXSIZE & ((((unsignedByte & 1) << 32) | o0cVar.readUnsignedInt()) + j) : ij1.b;
    }

    @Override // defpackage.rbf
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.a + ", playbackPositionUs= " + this.b + " }";
    }
}
