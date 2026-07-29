package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class s0d {
    public static final String i = "PsDurationReader";
    public static final int j = 20000;
    public boolean c;
    public boolean d;
    public boolean e;
    public final tcg a = new tcg(0);
    public long f = ij1.b;
    public long g = ij1.b;
    public long h = ij1.b;
    public final o0c b = new o0c();

    private static boolean checkMarkerBits(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int finishReadDuration(q85 q85Var) {
        this.b.reset(x8h.f);
        this.c = true;
        q85Var.resetPeekPosition();
        return 0;
    }

    private int peekIntAtPosition(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    private int readFirstScrValue(q85 q85Var, jnc jncVar) throws IOException {
        int iMin = (int) Math.min(20000L, q85Var.getLength());
        long j2 = 0;
        if (q85Var.getPosition() != j2) {
            jncVar.a = j2;
            return 1;
        }
        this.b.reset(iMin);
        q85Var.resetPeekPosition();
        q85Var.peekFully(this.b.getData(), 0, iMin);
        this.f = readFirstScrValueFromBuffer(this.b);
        this.d = true;
        return 0;
    }

    private long readFirstScrValueFromBuffer(o0c o0cVar) {
        int iLimit = o0cVar.limit();
        for (int position = o0cVar.getPosition(); position < iLimit - 3; position++) {
            if (peekIntAtPosition(o0cVar.getData(), position) == 442) {
                o0cVar.setPosition(position + 4);
                long scrValueFromPack = readScrValueFromPack(o0cVar);
                if (scrValueFromPack != ij1.b) {
                    return scrValueFromPack;
                }
            }
        }
        return ij1.b;
    }

    private int readLastScrValue(q85 q85Var, jnc jncVar) throws IOException {
        long length = q85Var.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j2 = length - ((long) iMin);
        if (q85Var.getPosition() != j2) {
            jncVar.a = j2;
            return 1;
        }
        this.b.reset(iMin);
        q85Var.resetPeekPosition();
        q85Var.peekFully(this.b.getData(), 0, iMin);
        this.g = readLastScrValueFromBuffer(this.b);
        this.e = true;
        return 0;
    }

    private long readLastScrValueFromBuffer(o0c o0cVar) {
        int position = o0cVar.getPosition();
        for (int iLimit = o0cVar.limit() - 4; iLimit >= position; iLimit--) {
            if (peekIntAtPosition(o0cVar.getData(), iLimit) == 442) {
                o0cVar.setPosition(iLimit + 4);
                long scrValueFromPack = readScrValueFromPack(o0cVar);
                if (scrValueFromPack != ij1.b) {
                    return scrValueFromPack;
                }
            }
        }
        return ij1.b;
    }

    public static long readScrValueFromPack(o0c o0cVar) {
        int position = o0cVar.getPosition();
        if (o0cVar.bytesLeft() < 9) {
            return ij1.b;
        }
        byte[] bArr = new byte[9];
        o0cVar.readBytes(bArr, 0, 9);
        o0cVar.setPosition(position);
        return !checkMarkerBits(bArr) ? ij1.b : readScrValueFromPackHeader(bArr);
    }

    private static long readScrValueFromPackHeader(byte[] bArr) {
        byte b = bArr[0];
        long j2 = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j2 | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long getDurationUs() {
        return this.h;
    }

    public tcg getScrTimestampAdjuster() {
        return this.a;
    }

    public boolean isDurationReadFinished() {
        return this.c;
    }

    public int readDuration(q85 q85Var, jnc jncVar) throws IOException {
        if (!this.e) {
            return readLastScrValue(q85Var, jncVar);
        }
        if (this.g == ij1.b) {
            return finishReadDuration(q85Var);
        }
        if (!this.d) {
            return readFirstScrValue(q85Var, jncVar);
        }
        long j2 = this.f;
        if (j2 == ij1.b) {
            return finishReadDuration(q85Var);
        }
        this.h = this.a.adjustTsTimestampGreaterThanPreviousTimestamp(this.g) - this.a.adjustTsTimestamp(j2);
        return finishReadDuration(q85Var);
    }
}
