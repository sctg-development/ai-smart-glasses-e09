package defpackage;

import android.media.MediaParser$SeekableInputReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@smd(30)
@f4h
public final class kr7 implements MediaParser$SeekableInputReader {

    @l1b
    public eg3 a;
    public long b;
    public long c;
    public long d;

    public long getAndResetSeekPosition() {
        long j = this.d;
        this.d = -1L;
        return j;
    }

    public long getLength() {
        return this.b;
    }

    public long getPosition() {
        return this.c;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((eg3) x8h.castNonNull(this.a)).read(bArr, i, i2);
        this.c += (long) i3;
        return i3;
    }

    public void seekToPosition(long j) {
        this.d = j;
    }

    public void setCurrentPosition(long j) {
        this.c = j;
    }

    public void setDataReader(eg3 eg3Var, long j) {
        this.a = eg3Var;
        this.b = j;
        this.d = -1L;
    }
}
