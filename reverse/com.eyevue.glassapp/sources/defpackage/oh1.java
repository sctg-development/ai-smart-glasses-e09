package defpackage;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@umd(extension = 31, version = 7)
public final class oh1 extends UploadDataProvider {
    public final byte[] a;
    public int b;

    public oh1(byte[] bArr) {
        this.a = bArr;
    }

    public long getLength() {
        return this.a.length;
    }

    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int iMin = Math.min(byteBuffer.remaining(), this.a.length - this.b);
        byteBuffer.put(this.a, this.b, iMin);
        this.b += iMin;
        uploadDataSink.onReadSucceeded(false);
    }

    public void rewind(UploadDataSink uploadDataSink) throws IOException {
        this.b = 0;
        uploadDataSink.onRewindSucceeded();
    }
}
