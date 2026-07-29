package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import defpackage.eu6;
import defpackage.i7d;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ui4;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    public static class b extends f {
        public final AssetFileDescriptor a;

        public b(@kya AssetFileDescriptor assetFileDescriptor) {
            super();
            this.a = assetFileDescriptor;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a);
        }
    }

    public static final class c extends f {
        public final AssetManager a;
        public final String b;

        public c(@kya AssetManager assetManager, @kya String str) {
            super();
            this.a = assetManager;
            this.b = str;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a.openFd(this.b));
        }
    }

    public static final class d extends f {
        public final byte[] a;

        public d(@kya byte[] bArr) {
            super();
            this.a = bArr;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws GifIOException {
            return new GifInfoHandle(this.a);
        }
    }

    public static final class e extends f {
        public final ByteBuffer a;

        public e(@kya ByteBuffer byteBuffer) {
            super();
            this.a = byteBuffer;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws GifIOException {
            return new GifInfoHandle(this.a);
        }
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.f$f, reason: collision with other inner class name */
    public static final class C0598f extends f {
        public final FileDescriptor a;

        public C0598f(@kya FileDescriptor fileDescriptor) {
            super();
            this.a = fileDescriptor;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a);
        }
    }

    public static final class h extends f {
        public final InputStream a;

        public h(@kya InputStream inputStream) {
            super();
            this.a = inputStream;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a);
        }
    }

    public static class i extends f {
        public final Resources a;
        public final int b;

        public i(@kya Resources resources, @i7d @ui4 int i) {
            super();
            this.a = resources;
            this.b = i;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a.openRawResourceFd(this.b));
        }
    }

    public static final class j extends f {
        public final ContentResolver a;
        public final Uri b;

        public j(@l1b ContentResolver contentResolver, @kya Uri uri) {
            super();
            this.a = contentResolver;
            this.b = uri;
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws IOException {
            return GifInfoHandle.w(this.a, this.b);
        }
    }

    public final pl.droidsonroids.gif.b a(pl.droidsonroids.gif.b bVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z, eu6 eu6Var) throws IOException {
        return new pl.droidsonroids.gif.b(b(eu6Var), bVar, scheduledThreadPoolExecutor, z);
    }

    public final GifInfoHandle b(@kya eu6 eu6Var) throws IOException {
        GifInfoHandle gifInfoHandleC = c();
        gifInfoHandleC.I(eu6Var.a, eu6Var.b);
        return gifInfoHandleC;
    }

    public abstract GifInfoHandle c() throws IOException;

    public static final class g extends f {
        public final String a;

        public g(@kya File file) {
            super();
            this.a = file.getPath();
        }

        @Override // pl.droidsonroids.gif.f
        public GifInfoHandle c() throws GifIOException {
            return new GifInfoHandle(this.a);
        }

        public g(@kya String str) {
            super();
            this.a = str;
        }
    }

    private f() {
    }
}
