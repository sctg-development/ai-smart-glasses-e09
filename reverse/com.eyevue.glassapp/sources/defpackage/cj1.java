package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class cj1 implements wsa {

    @l1b
    public final byte[] a;

    @kya
    public final String b;

    @kya
    public final String c;

    public cj1(@kya String str, @kya String str2, @l1b byte[] bArr) {
        this.b = str;
        this.c = str2;
        this.a = bArr;
    }

    @l1b
    private byte[] asGzippedBytes() {
        if (isEmpty()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean isEmpty() {
        byte[] bArr = this.a;
        return bArr == null || bArr.length == 0;
    }

    @Override // defpackage.wsa
    @l1b
    public t33.e.b asFilePayload() {
        byte[] bArrAsGzippedBytes = asGzippedBytes();
        if (bArrAsGzippedBytes == null) {
            return null;
        }
        return t33.e.b.builder().setContents(bArrAsGzippedBytes).setFilename(this.b).build();
    }

    @Override // defpackage.wsa
    @kya
    public String getReportsEndpointFilename() {
        return this.c;
    }

    @Override // defpackage.wsa
    @l1b
    public InputStream getStream() {
        if (isEmpty()) {
            return null;
        }
        return new ByteArrayInputStream(this.a);
    }
}
