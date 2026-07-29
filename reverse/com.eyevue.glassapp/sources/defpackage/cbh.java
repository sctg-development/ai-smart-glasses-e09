package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cbh implements pbe {
    public static final String j = "VbriSeeker";
    public final long[] d;
    public final long[] e;
    public final long f;
    public final long g;
    public final long h;
    public final int i;

    private cbh(long[] jArr, long[] jArr2, long j2, long j3, long j4, int i) {
        this.d = jArr;
        this.e = jArr2;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = i;
    }

    @l1b
    public static cbh create(long j2, long j3, zka.a aVar, o0c o0cVar) {
        long jMax;
        int unsignedByte;
        o0cVar.skipBytes(6);
        int i = o0cVar.readInt();
        long j4 = j3 + ((long) aVar.c);
        long j5 = ((long) i) + j4;
        int i2 = o0cVar.readInt();
        if (i2 <= 0) {
            return null;
        }
        long jSampleCountToDurationUs = x8h.sampleCountToDurationUs((((long) i2) * ((long) aVar.g)) - 1, aVar.d);
        int unsignedShort = o0cVar.readUnsignedShort();
        int unsignedShort2 = o0cVar.readUnsignedShort();
        int unsignedShort3 = o0cVar.readUnsignedShort();
        o0cVar.skipBytes(2);
        int i3 = unsignedShort2;
        long j6 = j3 + ((long) aVar.c);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i4 = 0;
        while (i4 < unsignedShort) {
            long j7 = j4;
            long j8 = jSampleCountToDurationUs;
            jArr[i4] = (((long) i4) * jSampleCountToDurationUs) / ((long) unsignedShort);
            jArr2[i4] = j6;
            if (unsignedShort3 == 1) {
                unsignedByte = o0cVar.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = o0cVar.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = o0cVar.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = o0cVar.readUnsignedIntToInt();
            }
            int i5 = i3;
            j6 += ((long) unsignedByte) * ((long) i5);
            i4++;
            jArr = jArr;
            jArr2 = jArr2;
            j4 = j7;
            i3 = i5;
            jSampleCountToDurationUs = j8;
        }
        long j9 = jSampleCountToDurationUs;
        long j10 = j4;
        long[] jArr3 = jArr2;
        long[] jArr4 = jArr;
        if (j2 != -1 && j2 != j5) {
            q49.w(j, "VBRI data size mismatch: " + j2 + ", " + j5);
        }
        if (j5 != j6) {
            q49.w(j, "VBRI bytes and ToC mismatch (using max): " + j5 + ", " + j6 + "\nSeeking will be inaccurate.");
            jMax = Math.max(j5, j6);
        } else {
            jMax = j5;
        }
        return new cbh(jArr4, jArr3, j9, j10, jMax, aVar.f);
    }

    @Override // defpackage.pbe
    public int getAverageBitrate() {
        return this.i;
    }

    @Override // defpackage.pbe
    public long getDataEndPosition() {
        return this.h;
    }

    @Override // defpackage.pbe
    public long getDataStartPosition() {
        return this.g;
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j2) {
        int iBinarySearchFloor = x8h.binarySearchFloor(this.d, j2, true, true);
        nbe nbeVar = new nbe(this.d[iBinarySearchFloor], this.e[iBinarySearchFloor]);
        if (nbeVar.a >= j2 || iBinarySearchFloor == this.d.length - 1) {
            return new lbe.a(nbeVar);
        }
        int i = iBinarySearchFloor + 1;
        return new lbe.a(nbeVar, new nbe(this.d[i], this.e[i]));
    }

    @Override // defpackage.pbe
    public long getTimeUs(long j2) {
        return this.d[x8h.binarySearchFloor(this.e, j2, true, true)];
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }
}
