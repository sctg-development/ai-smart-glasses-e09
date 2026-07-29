package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class ctg {
    public static final String j = "TsDurationReader";
    public final int a;
    public boolean d;
    public boolean e;
    public boolean f;
    public final tcg b = new tcg(0);
    public long g = ij1.b;
    public long h = ij1.b;
    public long i = ij1.b;
    public final o0c c = new o0c();

    public ctg(int i) {
        this.a = i;
    }

    private int finishReadDuration(q85 q85Var) {
        this.c.reset(x8h.f);
        this.d = true;
        q85Var.resetPeekPosition();
        return 0;
    }

    private int readFirstPcrValue(q85 q85Var, jnc jncVar, int i) throws IOException {
        int iMin = (int) Math.min(this.a, q85Var.getLength());
        long j2 = 0;
        if (q85Var.getPosition() != j2) {
            jncVar.a = j2;
            return 1;
        }
        this.c.reset(iMin);
        q85Var.resetPeekPosition();
        q85Var.peekFully(this.c.getData(), 0, iMin);
        this.g = readFirstPcrValueFromBuffer(this.c, i);
        this.e = true;
        return 0;
    }

    private long readFirstPcrValueFromBuffer(o0c o0cVar, int i) {
        int iLimit = o0cVar.limit();
        for (int position = o0cVar.getPosition(); position < iLimit; position++) {
            if (o0cVar.getData()[position] == 71) {
                long pcrFromPacket = htg.readPcrFromPacket(o0cVar, position, i);
                if (pcrFromPacket != ij1.b) {
                    return pcrFromPacket;
                }
            }
        }
        return ij1.b;
    }

    private int readLastPcrValue(q85 q85Var, jnc jncVar, int i) throws IOException {
        long length = q85Var.getLength();
        int iMin = (int) Math.min(this.a, length);
        long j2 = length - ((long) iMin);
        if (q85Var.getPosition() != j2) {
            jncVar.a = j2;
            return 1;
        }
        this.c.reset(iMin);
        q85Var.resetPeekPosition();
        q85Var.peekFully(this.c.getData(), 0, iMin);
        this.h = readLastPcrValueFromBuffer(this.c, i);
        this.f = true;
        return 0;
    }

    private long readLastPcrValueFromBuffer(o0c o0cVar, int i) {
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        for (int i2 = iLimit - 188; i2 >= position; i2--) {
            if (htg.isStartOfTsPacket(o0cVar.getData(), position, iLimit, i2)) {
                long pcrFromPacket = htg.readPcrFromPacket(o0cVar, i2, i);
                if (pcrFromPacket != ij1.b) {
                    return pcrFromPacket;
                }
            }
        }
        return ij1.b;
    }

    public long getDurationUs() {
        return this.i;
    }

    public tcg getPcrTimestampAdjuster() {
        return this.b;
    }

    public boolean isDurationReadFinished() {
        return this.d;
    }

    public int readDuration(q85 q85Var, jnc jncVar, int i) throws IOException {
        if (i <= 0) {
            return finishReadDuration(q85Var);
        }
        if (!this.f) {
            return readLastPcrValue(q85Var, jncVar, i);
        }
        if (this.h == ij1.b) {
            return finishReadDuration(q85Var);
        }
        if (!this.e) {
            return readFirstPcrValue(q85Var, jncVar, i);
        }
        long j2 = this.g;
        if (j2 == ij1.b) {
            return finishReadDuration(q85Var);
        }
        this.i = this.b.adjustTsTimestampGreaterThanPreviousTimestamp(this.h) - this.b.adjustTsTimestamp(j2);
        return finishReadDuration(q85Var);
    }
}
