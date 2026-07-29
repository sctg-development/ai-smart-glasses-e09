package defpackage;

import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class dkb implements vyh {
    public final Buffer a;
    public int b;
    public int c;

    public dkb(Buffer buffer, int i) {
        this.a = buffer;
        this.b = i;
    }

    public Buffer a() {
        return this.a;
    }

    @Override // defpackage.vyh
    public int readableBytes() {
        return this.c;
    }

    @Override // defpackage.vyh
    public void release() {
    }

    @Override // defpackage.vyh
    public int writableBytes() {
        return this.b;
    }

    @Override // defpackage.vyh
    public void write(byte[] bArr, int i, int i2) {
        this.a.write(bArr, i, i2);
        this.b -= i2;
        this.c += i2;
    }

    @Override // defpackage.vyh
    public void write(byte b) {
        this.a.writeByte((int) b);
        this.b--;
        this.c++;
    }
}
