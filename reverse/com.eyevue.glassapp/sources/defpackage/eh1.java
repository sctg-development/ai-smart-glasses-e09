package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class eh1 implements gg3 {
    public ByteArrayOutputStream a;

    @Override // defpackage.gg3
    public void close() throws IOException {
        ((ByteArrayOutputStream) x8h.castNonNull(this.a)).close();
    }

    @l1b
    public byte[] getData() {
        ByteArrayOutputStream byteArrayOutputStream = this.a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.gg3
    public void open(qg3 qg3Var) {
        long j = qg3Var.h;
        if (j == -1) {
            this.a = new ByteArrayOutputStream();
        } else {
            r80.checkArgument(j <= 2147483647L);
            this.a = new ByteArrayOutputStream((int) qg3Var.h);
        }
    }

    @Override // defpackage.gg3
    public void write(byte[] bArr, int i, int i2) {
        ((ByteArrayOutputStream) x8h.castNonNull(this.a)).write(bArr, i, i2);
    }
}
