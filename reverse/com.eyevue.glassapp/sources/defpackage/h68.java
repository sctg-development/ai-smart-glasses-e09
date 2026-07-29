package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class h68 implements fy7 {

    @dza
    public final ru1 a;

    public h68(@dza InputStream inputStream) {
        t08.checkNotNullParameter(inputStream, "stream");
        this.a = new ru1(inputStream, tu1.b);
    }

    @Override // defpackage.fy7
    public int read(@dza char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "buffer");
        return this.a.read(cArr, i, i2);
    }

    public final void release() {
        this.a.release();
    }
}
