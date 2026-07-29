package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class np3 implements q85 {
    public static final int i = 65536;
    public static final int j = 524288;
    public static final int k = 4096;
    public final eg3 c;
    public final long d;
    public long e;
    public int g;
    public int h;
    public byte[] f = new byte[65536];
    public final byte[] b = new byte[4096];

    static {
        o1a.registerModule("media3.extractor");
    }

    public np3(eg3 eg3Var, long j2, long j3) {
        this.c = eg3Var;
        this.e = j2;
        this.d = j3;
    }

    private void commitBytesRead(int i2) {
        if (i2 != -1) {
            this.e += (long) i2;
        }
    }

    private void ensureSpaceForPeek(int i2) {
        int i3 = this.g + i2;
        byte[] bArr = this.f;
        if (i3 > bArr.length) {
            this.f = Arrays.copyOf(this.f, x8h.constrainValue(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    private int readFromPeekBuffer(byte[] bArr, int i2, int i3) {
        int i4 = this.h;
        if (i4 == 0) {
            return 0;
        }
        int iMin = Math.min(i4, i3);
        System.arraycopy(this.f, 0, bArr, i2, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int readFromUpstream(byte[] bArr, int i2, int i3, int i4, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i5 = this.c.read(bArr, i2 + i4, i3 - i4);
        if (i5 != -1) {
            return i4 + i5;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private int skipFromPeekBuffer(int i2) {
        int iMin = Math.min(this.h, i2);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i2) {
        int i3 = this.h - i2;
        this.h = i3;
        this.g = 0;
        byte[] bArr = this.f;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.f = bArr2;
    }

    @Override // defpackage.q85
    public boolean advancePeekPosition(int i2, boolean z) throws IOException {
        ensureSpaceForPeek(i2);
        int fromUpstream = this.h - this.g;
        while (fromUpstream < i2) {
            fromUpstream = readFromUpstream(this.f, this.g, i2, fromUpstream, z);
            if (fromUpstream == -1) {
                return false;
            }
            this.h = this.g + fromUpstream;
        }
        this.g += i2;
        return true;
    }

    public eg3 getDataReader() {
        return this.c;
    }

    @Override // defpackage.q85
    public long getLength() {
        return this.d;
    }

    @Override // defpackage.q85
    public long getPeekPosition() {
        return this.e + ((long) this.g);
    }

    @Override // defpackage.q85
    public long getPosition() {
        return this.e;
    }

    @Override // defpackage.q85
    public int peek(byte[] bArr, int i2, int i3) throws IOException {
        int iMin;
        ensureSpaceForPeek(i3);
        int i4 = this.h;
        int i5 = this.g;
        int i6 = i4 - i5;
        if (i6 == 0) {
            iMin = readFromUpstream(this.f, i5, i3, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.h += iMin;
        } else {
            iMin = Math.min(i3, i6);
        }
        System.arraycopy(this.f, this.g, bArr, i2, iMin);
        this.g += iMin;
        return iMin;
    }

    @Override // defpackage.q85
    public boolean peekFully(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        if (!advancePeekPosition(i3, z)) {
            return false;
        }
        System.arraycopy(this.f, this.g - i3, bArr, i2, i3);
        return true;
    }

    @Override // defpackage.q85, defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i2, i3);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromUpstream(bArr, i2, i3, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    @Override // defpackage.q85
    public boolean readFully(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i2, i3);
        while (fromPeekBuffer < i3 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromUpstream(bArr, i2, i3, fromPeekBuffer, z);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    @Override // defpackage.q85
    public void resetPeekPosition() {
        this.g = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // defpackage.q85
    public <E extends Throwable> void setRetryPosition(long j2, E e) throws Throwable {
        r80.checkArgument(j2 >= 0);
        this.e = j2;
        throw e;
    }

    @Override // defpackage.q85
    public int skip(int i2) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i2);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.b;
            iSkipFromPeekBuffer = readFromUpstream(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    @Override // defpackage.q85
    public boolean skipFully(int i2, boolean z) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i2);
        while (iSkipFromPeekBuffer < i2 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromUpstream(this.b, -iSkipFromPeekBuffer, Math.min(i2, this.b.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    @Override // defpackage.q85
    public void peekFully(byte[] bArr, int i2, int i3) throws IOException {
        peekFully(bArr, i2, i3, false);
    }

    @Override // defpackage.q85
    public void readFully(byte[] bArr, int i2, int i3) throws IOException {
        readFully(bArr, i2, i3, false);
    }

    @Override // defpackage.q85
    public void skipFully(int i2) throws IOException {
        skipFully(i2, false);
    }

    @Override // defpackage.q85
    public void advancePeekPosition(int i2) throws IOException {
        advancePeekPosition(i2, false);
    }
}
