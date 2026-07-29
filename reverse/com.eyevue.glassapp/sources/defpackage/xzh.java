package defpackage;

import org.apache.commons.compress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes3.dex */
public final class xzh {
    public final zka.a a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;

    @l1b
    public final long[] f;

    private xzh(zka.a aVar, long j, long j2, @l1b long[] jArr, int i, int i2) {
        this.a = new zka.a(aVar);
        this.b = j;
        this.c = j2;
        this.f = jArr;
        this.d = i;
        this.e = i2;
    }

    public static xzh parse(zka.a aVar, o0c o0cVar) {
        long[] jArr;
        int i;
        int i2;
        int i3 = o0cVar.readInt();
        int unsignedIntToInt = (i3 & 1) != 0 ? o0cVar.readUnsignedIntToInt() : -1;
        long unsignedInt = (i3 & 2) != 0 ? o0cVar.readUnsignedInt() : -1L;
        if ((i3 & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i4 = 0; i4 < 100; i4++) {
                jArr2[i4] = o0cVar.readUnsignedByte();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((i3 & 8) != 0) {
            o0cVar.skipBytes(4);
        }
        if (o0cVar.bytesLeft() >= 24) {
            o0cVar.skipBytes(21);
            int unsignedInt24 = o0cVar.readUnsignedInt24();
            i2 = unsignedInt24 & UnixStat.PERM_MASK;
            i = (16773120 & unsignedInt24) >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new xzh(aVar, unsignedIntToInt, unsignedInt, jArr, i, i2);
    }

    public long computeDurationUs() {
        long j = this.b;
        if (j == -1 || j == 0) {
            return ij1.b;
        }
        zka.a aVar = this.a;
        return x8h.sampleCountToDurationUs((j * ((long) aVar.g)) - 1, aVar.d);
    }
}
