package defpackage;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class heh<T> implements rnd<T, Bitmap> {
    public static final String d = "VideoDecoder";
    public static final long e = -1;

    @mkh
    public static final int f = 2;
    public static final ypb<Long> g = ypb.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
    public static final ypb<Integer> h = ypb.disk("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
    public static final e i = new e();
    public final f<T> a;
    public final y11 b;
    public final e c;

    public class a implements ypb.b<Long> {
        public final ByteBuffer a = ByteBuffer.allocate(8);

        @Override // ypb.b
        public void update(@kya byte[] bArr, @kya Long l, @kya MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.a) {
                this.a.position(0);
                messageDigest.update(this.a.putLong(l.longValue()).array());
            }
        }
    }

    public class b implements ypb.b<Integer> {
        public final ByteBuffer a = ByteBuffer.allocate(4);

        @Override // ypb.b
        public void update(@kya byte[] bArr, @kya Integer num, @kya MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.a) {
                this.a.position(0);
                messageDigest.update(this.a.putInt(num.intValue()).array());
            }
        }
    }

    public static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // heh.f
        public void initialize(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    @smd(23)
    public static final class d implements f<ByteBuffer> {

        public class a extends MediaDataSource {
            public final /* synthetic */ ByteBuffer a;

            public a(ByteBuffer byteBuffer) {
                this.a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.a.limit()) {
                    return -1;
                }
                this.a.position((int) j);
                int iMin = Math.min(i2, this.a.remaining());
                this.a.get(bArr, i, iMin);
                return iMin;
            }
        }

        @Override // heh.f
        public void initialize(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }
    }

    @mkh
    public static class e {
        public MediaMetadataRetriever build() {
            return new MediaMetadataRetriever();
        }
    }

    @mkh
    public interface f<T> {
        void initialize(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    public static final class g implements f<ParcelFileDescriptor> {
        @Override // heh.f
        public void initialize(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public static final class h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public heh(y11 y11Var, f<T> fVar) {
        this(y11Var, fVar, i);
    }

    public static rnd<AssetFileDescriptor, Bitmap> asset(y11 y11Var) {
        return new heh(y11Var, new c(null));
    }

    @smd(api = 23)
    public static rnd<ByteBuffer, Bitmap> byteBuffer(y11 y11Var) {
        return new heh(y11Var, new d());
    }

    @l1b
    private static Bitmap decodeFrame(MediaMetadataRetriever mediaMetadataRetriever, long j, int i2, int i3, int i4, vf4 vf4Var) {
        Bitmap bitmapDecodeScaledFrame = (Build.VERSION.SDK_INT < 27 || i3 == Integer.MIN_VALUE || i4 == Integer.MIN_VALUE || vf4Var == vf4.f) ? null : decodeScaledFrame(mediaMetadataRetriever, j, i2, i3, i4, vf4Var);
        if (bitmapDecodeScaledFrame == null) {
            bitmapDecodeScaledFrame = decodeOriginalFrame(mediaMetadataRetriever, j, i2);
        }
        if (bitmapDecodeScaledFrame != null) {
            return bitmapDecodeScaledFrame;
        }
        throw new h();
    }

    private static Bitmap decodeOriginalFrame(MediaMetadataRetriever mediaMetadataRetriever, long j, int i2) {
        return mediaMetadataRetriever.getFrameAtTime(j, i2);
    }

    @l1b
    @pxf(27)
    private static Bitmap decodeScaledFrame(MediaMetadataRetriever mediaMetadataRetriever, long j, int i2, int i3, int i4, vf4 vf4Var) {
        try {
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i7 == 90 || i7 == 270) {
                i6 = i5;
                i5 = i6;
            }
            float scaleFactor = vf4Var.getScaleFactor(i5, i6, i3, i4);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i2, Math.round(i5 * scaleFactor), Math.round(scaleFactor * i6));
        } catch (Throwable unused) {
            Log.isLoggable(d, 3);
            return null;
        }
    }

    public static rnd<ParcelFileDescriptor, Bitmap> parcel(y11 y11Var) {
        return new heh(y11Var, new g());
    }

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya T t, int i2, int i3, @kya oqb oqbVar) throws IOException {
        long jLongValue = ((Long) oqbVar.get(g)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) oqbVar.get(h);
        if (num == null) {
            num = 2;
        }
        vf4 vf4Var = (vf4) oqbVar.get(vf4.h);
        if (vf4Var == null) {
            vf4Var = vf4.g;
        }
        vf4 vf4Var2 = vf4Var;
        MediaMetadataRetriever mediaMetadataRetrieverBuild = this.c.build();
        try {
            this.a.initialize(mediaMetadataRetrieverBuild, t);
            return c21.obtain(decodeFrame(mediaMetadataRetrieverBuild, jLongValue, num.intValue(), i2, i3, vf4Var2), this.b);
        } finally {
            if (Build.VERSION.SDK_INT >= 29) {
                mediaMetadataRetrieverBuild.release();
            } else {
                mediaMetadataRetrieverBuild.release();
            }
        }
    }

    @Override // defpackage.rnd
    public boolean handles(@kya T t, @kya oqb oqbVar) {
        return true;
    }

    @mkh
    public heh(y11 y11Var, f<T> fVar, e eVar) {
        this.b = y11Var;
        this.a = fVar;
        this.c = eVar;
    }
}
