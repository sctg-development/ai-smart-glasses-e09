package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class yyc extends InputStream implements lh4, zf8 {

    @i1b
    public mca a;
    public final y0c<?> b;

    @i1b
    public ByteArrayInputStream c;

    public yyc(mca mcaVar, y0c<?> y0cVar) {
        this.a = mcaVar;
        this.b = y0cVar;
    }

    public mca a() {
        mca mcaVar = this.a;
        if (mcaVar != null) {
            return mcaVar;
        }
        throw new IllegalStateException("message not available");
    }

    @Override // java.io.InputStream, defpackage.zf8
    public int available() {
        mca mcaVar = this.a;
        if (mcaVar != null) {
            return mcaVar.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    public y0c<?> b() {
        return this.b;
    }

    @Override // defpackage.lh4
    public int drainTo(OutputStream outputStream) throws IOException {
        mca mcaVar = this.a;
        if (mcaVar != null) {
            int serializedSize = mcaVar.getSerializedSize();
            this.a.writeTo(outputStream);
            this.a = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int iA = (int) zyc.a(byteArrayInputStream, outputStream);
        this.c = null;
        return iA;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.a != null) {
            this.c = new ByteArrayInputStream(this.a.toByteArray());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        mca mcaVar = this.a;
        if (mcaVar != null) {
            int serializedSize = mcaVar.getSerializedSize();
            if (serializedSize == 0) {
                this.a = null;
                this.c = null;
                return -1;
            }
            if (i2 >= serializedSize) {
                s42 s42VarNewInstance = s42.newInstance(bArr, i, serializedSize);
                this.a.writeTo(s42VarNewInstance);
                s42VarNewInstance.flush();
                s42VarNewInstance.checkNoSpaceLeft();
                this.a = null;
                this.c = null;
                return serializedSize;
            }
            this.c = new ByteArrayInputStream(this.a.toByteArray());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
