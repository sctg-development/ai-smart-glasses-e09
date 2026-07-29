package defpackage;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class g75 extends ByteArrayOutputStream {
    public g75(int i) {
        super(i);
    }

    @dza
    public final byte[] getBuffer() {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        t08.checkNotNullExpressionValue(bArr, "buf");
        return bArr;
    }
}
