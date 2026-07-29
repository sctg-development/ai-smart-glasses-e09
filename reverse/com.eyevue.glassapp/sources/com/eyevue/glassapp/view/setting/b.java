package com.eyevue.glassapp.view.setting;

import defpackage.jqe;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes4.dex */
public class b extends RequestBody {
    public final File a;
    public final a b;

    public interface a {
        void onProgress(long currentBytes, long totalBytes, boolean done);
    }

    public b(File file, a listener) {
        if (file != null && file.exists() && file.canRead()) {
            this.a = file;
            this.b = listener;
        } else {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.a.length();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return MediaType.parse(jqe.l);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink sink) throws IOException {
        long length = this.a.length();
        byte[] bArr = new byte[4096];
        FileInputStream fileInputStream = new FileInputStream(this.a);
        long j = 0;
        while (true) {
            try {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        sink.flush();
                        fileInputStream.close();
                        return;
                    } else {
                        if (Thread.currentThread().isInterrupted()) {
                            throw new IOException("上传被中断");
                        }
                        long j2 = j + ((long) i);
                        sink.write(bArr, 0, i);
                        long j3 = (100 * j2) / length;
                        a aVar = this.b;
                        if (aVar != null) {
                            aVar.onProgress(j2, length, j2 == length);
                        }
                        j = j2;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
        }
    }
}
