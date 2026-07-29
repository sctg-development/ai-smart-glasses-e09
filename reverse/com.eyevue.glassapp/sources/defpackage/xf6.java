package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class xf6 implements q85 {
    public final q85 b;

    public xf6(q85 q85Var) {
        this.b = q85Var;
    }

    @Override // defpackage.q85
    public boolean advancePeekPosition(int i, boolean z) throws IOException {
        return this.b.advancePeekPosition(i, z);
    }

    @Override // defpackage.q85
    public long getLength() {
        return this.b.getLength();
    }

    @Override // defpackage.q85
    public long getPeekPosition() {
        return this.b.getPeekPosition();
    }

    @Override // defpackage.q85
    public long getPosition() {
        return this.b.getPosition();
    }

    @Override // defpackage.q85
    public int peek(byte[] bArr, int i, int i2) throws IOException {
        return this.b.peek(bArr, i, i2);
    }

    @Override // defpackage.q85
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.b.peekFully(bArr, i, i2, z);
    }

    @Override // defpackage.q85, defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.b.read(bArr, i, i2);
    }

    @Override // defpackage.q85
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.b.readFully(bArr, i, i2, z);
    }

    @Override // defpackage.q85
    public void resetPeekPosition() {
        this.b.resetPeekPosition();
    }

    @Override // defpackage.q85
    public <E extends Throwable> void setRetryPosition(long j, E e) throws Throwable {
        this.b.setRetryPosition(j, e);
    }

    @Override // defpackage.q85
    public int skip(int i) throws IOException {
        return this.b.skip(i);
    }

    @Override // defpackage.q85
    public boolean skipFully(int i, boolean z) throws IOException {
        return this.b.skipFully(i, z);
    }

    @Override // defpackage.q85
    public void advancePeekPosition(int i) throws IOException {
        this.b.advancePeekPosition(i);
    }

    @Override // defpackage.q85
    public void peekFully(byte[] bArr, int i, int i2) throws IOException {
        this.b.peekFully(bArr, i, i2);
    }

    @Override // defpackage.q85
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.b.readFully(bArr, i, i2);
    }

    @Override // defpackage.q85
    public void skipFully(int i) throws IOException {
        this.b.skipFully(i);
    }
}
