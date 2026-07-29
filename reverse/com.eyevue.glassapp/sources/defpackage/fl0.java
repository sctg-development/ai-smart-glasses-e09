package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fl0 implements cl0 {
    public static final String h = "AviStreamHeaderChunk";
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    private fl0(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public static fl0 parseFrom(o0c o0cVar) {
        int littleEndianInt = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(12);
        int littleEndianInt2 = o0cVar.readLittleEndianInt();
        int littleEndianInt3 = o0cVar.readLittleEndianInt();
        int littleEndianInt4 = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(4);
        int littleEndianInt5 = o0cVar.readLittleEndianInt();
        int littleEndianInt6 = o0cVar.readLittleEndianInt();
        o0cVar.skipBytes(4);
        return new fl0(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4, littleEndianInt5, littleEndianInt6, o0cVar.readLittleEndianInt());
    }

    public long getDurationUs() {
        return x8h.scaleLargeTimestamp(this.e, ((long) this.c) * 1000000, this.d);
    }

    public float getFrameRate() {
        return this.d / this.c;
    }

    public int getTrackType() {
        int i = this.a;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        q49.w(h, "Found unsupported streamType fourCC: " + Integer.toHexString(this.a));
        return -1;
    }

    @Override // defpackage.cl0
    public int getType() {
        return dl0.F;
    }
}
