package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import defpackage.eu6;
import defpackage.l1b;
import defpackage.nu7;
import defpackage.vy0;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import okhttp3.internal.ws.WebSocketProtocol;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c<T extends c<T>> {
    public f a;
    public b b;
    public ScheduledThreadPoolExecutor c;
    public boolean d = true;
    public final eu6 e = new eu6();

    public abstract T a();

    public b build() throws IOException {
        f fVar = this.a;
        if (fVar != null) {
            return fVar.a(this.b, this.c, this.d, this.e);
        }
        throw new NullPointerException("Source is not set");
    }

    public T from(InputStream inputStream) {
        this.a = new f.h(inputStream);
        return (T) a();
    }

    public ScheduledThreadPoolExecutor getExecutor() {
        return this.c;
    }

    public f getInputSource() {
        return this.a;
    }

    public b getOldDrawable() {
        return this.b;
    }

    public eu6 getOptions() {
        return this.e;
    }

    public boolean isRenderingTriggeredOnDraw() {
        return this.d;
    }

    @vy0
    public T options(@l1b eu6 eu6Var) {
        this.e.a(eu6Var);
        return (T) a();
    }

    public T renderingTriggeredOnDraw(boolean z) {
        this.d = z;
        return (T) a();
    }

    public T sampleSize(@nu7(from = 1, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i) {
        this.e.setInSampleSize(i);
        return (T) a();
    }

    public T setRenderingTriggeredOnDraw(boolean z) {
        return (T) renderingTriggeredOnDraw(z);
    }

    public T taskExecutor(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        return (T) a();
    }

    public T threadPoolSize(int i) {
        this.c = new ScheduledThreadPoolExecutor(i);
        return (T) a();
    }

    public T with(b bVar) {
        this.b = bVar;
        return (T) a();
    }

    public T from(AssetFileDescriptor assetFileDescriptor) {
        this.a = new f.b(assetFileDescriptor);
        return (T) a();
    }

    public T from(FileDescriptor fileDescriptor) {
        this.a = new f.C0598f(fileDescriptor);
        return (T) a();
    }

    public T from(AssetManager assetManager, String str) {
        this.a = new f.c(assetManager, str);
        return (T) a();
    }

    public T from(ContentResolver contentResolver, Uri uri) {
        this.a = new f.j(contentResolver, uri);
        return (T) a();
    }

    public T from(File file) {
        this.a = new f.g(file);
        return (T) a();
    }

    public T from(String str) {
        this.a = new f.g(str);
        return (T) a();
    }

    public T from(byte[] bArr) {
        this.a = new f.d(bArr);
        return (T) a();
    }

    public T from(ByteBuffer byteBuffer) {
        this.a = new f.e(byteBuffer);
        return (T) a();
    }

    public T from(Resources resources, int i) {
        this.a = new f.i(resources, i);
        return (T) a();
    }
}
