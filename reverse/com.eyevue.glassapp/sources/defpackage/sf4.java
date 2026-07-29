package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes5.dex */
public class sf4 implements if4 {

    @kya
    public final FileChannel a;

    @kya
    public final ParcelFileDescriptor b;

    @kya
    public final BufferedOutputStream c;

    @kya
    public final FileOutputStream d;

    public static class a implements if4.a {
        @Override // if4.a
        public if4 create(Context context, File file, int i) throws FileNotFoundException {
            return new sf4(context, Uri.fromFile(file), i);
        }

        @Override // if4.a
        public boolean supportSeek() {
            return true;
        }

        @Override // if4.a
        public if4 create(Context context, Uri uri, int i) throws FileNotFoundException {
            return new sf4(context, uri, i);
        }
    }

    public sf4(Context context, Uri uri, int i) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw new FileNotFoundException("result of " + uri + " is null!");
        }
        this.b = parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        this.d = fileOutputStream;
        this.a = fileOutputStream.getChannel();
        this.c = new BufferedOutputStream(fileOutputStream, i);
    }

    @Override // defpackage.if4
    public void close() throws IOException {
        this.c.close();
        this.d.close();
        this.b.close();
    }

    @Override // defpackage.if4
    public void flushAndSync() throws IOException {
        this.c.flush();
        this.b.getFileDescriptor().sync();
    }

    @Override // defpackage.if4
    public void seek(long j) throws IOException {
        this.a.position(j);
    }

    @Override // defpackage.if4
    public void setLength(long j) {
        try {
            Os.posix_fallocate(this.b.getFileDescriptor(), 0L, j);
        } catch (Throwable th) {
            if (!(th instanceof ErrnoException)) {
                u8h.w("DownloadUriOutputStream", "It can't pre-allocate length(" + j + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th);
                return;
            }
            int i = th.errno;
            if (i == OsConstants.ENOSYS || i == OsConstants.ENOTSUP) {
                u8h.w("DownloadUriOutputStream", "fallocate() not supported; falling back to ftruncate()");
                try {
                    Os.ftruncate(this.b.getFileDescriptor(), j);
                } catch (Throwable th2) {
                    u8h.w("DownloadUriOutputStream", "It can't pre-allocate length(" + j + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th2);
                }
            }
        }
    }

    @Override // defpackage.if4
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.c.write(bArr, i, i2);
    }

    public sf4(@kya FileChannel fileChannel, @kya ParcelFileDescriptor parcelFileDescriptor, @kya FileOutputStream fileOutputStream, @kya BufferedOutputStream bufferedOutputStream) {
        this.a = fileChannel;
        this.b = parcelFileDescriptor;
        this.d = fileOutputStream;
        this.c = bufferedOutputStream;
    }
}
