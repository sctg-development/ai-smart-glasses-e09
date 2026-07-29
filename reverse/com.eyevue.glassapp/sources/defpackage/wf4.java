package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class wf4 {
    public static final String f = "Downsampler";
    public static final ypb<oj3> g = ypb.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", oj3.c);
    public static final ypb<trc> h = ypb.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    @Deprecated
    public static final ypb<vf4> i = vf4.h;
    public static final ypb<Boolean> j;
    public static final ypb<Boolean> k;
    public static final String l = "image/vnd.wap.wbmp";
    public static final String m = "image/x-ico";
    public static final Set<String> n;
    public static final b o;
    public static final Set<ImageHeaderParser.ImageType> p;
    public static final Queue<BitmapFactory.Options> q;
    public final y11 a;
    public final DisplayMetrics b;
    public final v60 c;
    public final List<ImageHeaderParser> d;
    public final h47 e = h47.getInstance();

    public class a implements b {
        @Override // wf4.b
        public void onDecodeComplete(y11 y11Var, Bitmap bitmap) {
        }

        @Override // wf4.b
        public void onObtainBounds() {
        }
    }

    public interface b {
        void onDecodeComplete(y11 y11Var, Bitmap bitmap) throws IOException;

        void onObtainBounds();
    }

    static {
        Boolean bool = Boolean.FALSE;
        j = ypb.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        k = ypb.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        n = Collections.unmodifiableSet(new HashSet(Arrays.asList(l, m)));
        o = new a();
        p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        q = z8h.createQueue(0);
    }

    public wf4(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, y11 y11Var, v60 v60Var) {
        this.d = list;
        this.b = (DisplayMetrics) zpc.checkNotNull(displayMetrics);
        this.a = (y11) zpc.checkNotNull(y11Var);
        this.c = (v60) zpc.checkNotNull(v60Var);
    }

    private static int adjustTargetDensityForError(double d) {
        int densityMultiplier = getDensityMultiplier(d);
        int iRound = round(((double) densityMultiplier) * d);
        return round((d / ((double) (iRound / densityMultiplier))) * ((double) iRound));
    }

    private void calculateConfig(vi7 vi7Var, oj3 oj3Var, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean zHasAlpha;
        if (this.e.a(i2, i3, options, z, z2)) {
            return;
        }
        if (oj3Var == oj3.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = vi7Var.getImageType().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable(f, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot determine whether the image has alpha or not from header, format ");
                sb.append(oj3Var);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void calculateScaling(ImageHeaderParser.ImageType imageType, vi7 vi7Var, b bVar, y11 y11Var, vf4 vf4Var, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) throws IOException {
        int i7;
        int i8;
        int iFloor;
        int iFloor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable(f, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to determine dimensions for: ");
                sb.append(imageType);
                sb.append(" with target [");
                sb.append(i5);
                sb.append("x");
                sb.append(i6);
                sb.append("]");
                return;
            }
            return;
        }
        if (isRotationRequired(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float scaleFactor = vf4Var.getScaleFactor(i7, i8, i5, i6);
        if (scaleFactor <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + scaleFactor + " from: " + vf4Var + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        vf4.g sampleSizeRounding = vf4Var.getSampleSizeRounding(i7, i8, i5, i6);
        if (sampleSizeRounding == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i7;
        float f3 = i8;
        int iRound = i7 / round(scaleFactor * f2);
        int iRound2 = i8 / round(scaleFactor * f3);
        vf4.g gVar = vf4.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(sampleSizeRounding == gVar ? Math.max(iRound, iRound2) : Math.min(iRound, iRound2)));
        if (sampleSizeRounding == gVar && iMax < 1.0f / scaleFactor) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f2 / fMin);
            iFloor2 = (int) Math.ceil(f3 / fMin);
            int i9 = iMax / 8;
            if (i9 > 0) {
                iFloor /= i9;
                iFloor2 /= i9;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f4 = iMax;
            iFloor = (int) Math.floor(f2 / f4);
            iFloor2 = (int) Math.floor(f3 / f4);
        } else if (imageType.isWebp()) {
            float f5 = iMax;
            iFloor = Math.round(f2 / f5);
            iFloor2 = Math.round(f3 / f5);
        } else if (i7 % iMax == 0 && i8 % iMax == 0) {
            iFloor = i7 / iMax;
            iFloor2 = i8 / iMax;
        } else {
            int[] dimensions = getDimensions(vi7Var, options, bVar, y11Var);
            iFloor = dimensions[0];
            iFloor2 = dimensions[1];
        }
        double scaleFactor2 = vf4Var.getScaleFactor(iFloor, iFloor2, i5, i6);
        options.inTargetDensity = adjustTargetDensityForError(scaleFactor2);
        options.inDensity = getDensityMultiplier(scaleFactor2);
        if (isScaling(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable(f, 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculate scaling, source: [");
            sb2.append(i3);
            sb2.append("x");
            sb2.append(i4);
            sb2.append("], degreesToRotate: ");
            sb2.append(i2);
            sb2.append(", target: [");
            sb2.append(i5);
            sb2.append("x");
            sb2.append(i6);
            sb2.append("], power of two scaled: [");
            sb2.append(iFloor);
            sb2.append("x");
            sb2.append(iFloor2);
            sb2.append("], exact scale factor: ");
            sb2.append(scaleFactor);
            sb2.append(", power of 2 sample size: ");
            sb2.append(iMax);
            sb2.append(", adjusted scale factor: ");
            sb2.append(scaleFactor2);
            sb2.append(", target density: ");
            sb2.append(options.inTargetDensity);
            sb2.append(", density: ");
            sb2.append(options.inDensity);
        }
    }

    private Bitmap decodeFromWrappedStreams(vi7 vi7Var, BitmapFactory.Options options, vf4 vf4Var, oj3 oj3Var, trc trcVar, boolean z, int i2, int i3, boolean z2, b bVar) throws IOException {
        int i4;
        int i5;
        int i6;
        String str;
        ColorSpace colorSpace;
        int iRound;
        int i7;
        long logTime = k59.getLogTime();
        int[] dimensions = getDimensions(vi7Var, options, bVar, this.a);
        int i8 = dimensions[0];
        int i9 = dimensions[1];
        String str2 = options.outMimeType;
        boolean z3 = (i8 == -1 || i9 == -1) ? false : z;
        int imageOrientation = vi7Var.getImageOrientation();
        int exifOrientationDegrees = nng.getExifOrientationDegrees(imageOrientation);
        boolean zIsExifOrientationRequired = nng.isExifOrientationRequired(imageOrientation);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            i5 = isRotationRequired(exifOrientationDegrees) ? i9 : i8;
        } else {
            i4 = i3;
            i5 = i2;
        }
        if (i4 == Integer.MIN_VALUE) {
            i6 = isRotationRequired(exifOrientationDegrees) ? i8 : i9;
        } else {
            i6 = i4;
        }
        ImageHeaderParser.ImageType imageType = vi7Var.getImageType();
        calculateScaling(imageType, vi7Var, bVar, this.a, vf4Var, exifOrientationDegrees, i8, i9, i5, i6, options);
        calculateConfig(vi7Var, oj3Var, z3, zIsExifOrientationRequired, options, i5, i6);
        int i10 = Build.VERSION.SDK_INT;
        if (shouldUsePool(imageType)) {
            if (i8 < 0 || i9 < 0 || !z2) {
                float f2 = isScaling(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i11 = options.inSampleSize;
                float f3 = i11;
                int iCeil = (int) Math.ceil(i8 / f3);
                int iCeil2 = (int) Math.ceil(i9 / f3);
                int iRound2 = Math.round(iCeil * f2);
                iRound = Math.round(iCeil2 * f2);
                str = f;
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound2);
                    sb.append("x");
                    sb.append(iRound);
                    sb.append("] for source [");
                    sb.append(i8);
                    sb.append("x");
                    sb.append(i9);
                    sb.append("], sampleSize: ");
                    sb.append(i11);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f2);
                }
                i7 = iRound2;
            } else {
                str = f;
                i7 = i5;
                iRound = i6;
            }
            if (i7 > 0 && iRound > 0) {
                setInBitmap(options, this.a, i7, iRound);
            }
        } else {
            str = f;
        }
        if (trcVar != null) {
            if (i10 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((trcVar == trc.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapDecodeStream = decodeStream(vi7Var, options, bVar, this.a);
        bVar.onDecodeComplete(this.a, bitmapDecodeStream);
        if (Log.isLoggable(str, 2)) {
            logDecode(i8, i9, str2, options, bitmapDecodeStream, i2, i3, logTime);
        }
        if (bitmapDecodeStream == null) {
            return null;
        }
        bitmapDecodeStream.setDensity(this.b.densityDpi);
        Bitmap bitmapRotateImageExif = nng.rotateImageExif(this.a, bitmapDecodeStream, imageOrientation);
        if (bitmapDecodeStream.equals(bitmapRotateImageExif)) {
            return bitmapRotateImageExif;
        }
        this.a.put(bitmapDecodeStream);
        return bitmapRotateImageExif;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap decodeStream(defpackage.vi7 r4, android.graphics.BitmapFactory.Options r5, wf4.b r6, defpackage.y11 r7) throws java.io.IOException {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.onObtainBounds()
            r4.stopGrowingBuffers()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = defpackage.nng.getBitmapDrawableLock()
            r3.lock()
            android.graphics.Bitmap r4 = r4.decodeBitmap(r5)     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
            java.util.concurrent.locks.Lock r5 = defpackage.nng.getBitmapDrawableLock()
            r5.unlock()
            return r4
        L23:
            r4 = move-exception
            goto L48
        L25:
            r3 = move-exception
            java.io.IOException r0 = newIoExceptionForInBitmapAssertion(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = "Downsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L23
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L47
            r7.put(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L46
            r1 = 0
            r5.inBitmap = r1     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L46
            android.graphics.Bitmap r4 = decodeStream(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L46
            java.util.concurrent.locks.Lock r5 = defpackage.nng.getBitmapDrawableLock()
            r5.unlock()
            return r4
        L46:
            throw r0     // Catch: java.lang.Throwable -> L23
        L47:
            throw r0     // Catch: java.lang.Throwable -> L23
        L48:
            java.util.concurrent.locks.Lock r5 = defpackage.nng.getBitmapDrawableLock()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf4.decodeStream(vi7, android.graphics.BitmapFactory$Options, wf4$b, y11):android.graphics.Bitmap");
    }

    @l1b
    @pxf(19)
    private static String getBitmapString(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + wja.d);
    }

    private static synchronized BitmapFactory.Options getDefaultOptions() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = q;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            resetOptions(optionsPoll);
        }
        return optionsPoll;
    }

    private static int getDensityMultiplier(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    private static int[] getDimensions(vi7 vi7Var, BitmapFactory.Options options, b bVar, y11 y11Var) throws IOException {
        options.inJustDecodeBounds = true;
        decodeStream(vi7Var, options, bVar, y11Var);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String getInBitmapString(BitmapFactory.Options options) {
        return getBitmapString(options.inBitmap);
    }

    private static boolean isRotationRequired(int i2) {
        return i2 == 90 || i2 == 270;
    }

    private static boolean isScaling(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private static void logDecode(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoded ");
        sb.append(getBitmapString(bitmap));
        sb.append(" from [");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        sb.append("] ");
        sb.append(str);
        sb.append(" with inBitmap ");
        sb.append(getInBitmapString(options));
        sb.append(" for [");
        sb.append(i4);
        sb.append("x");
        sb.append(i5);
        sb.append("], sample size: ");
        sb.append(options.inSampleSize);
        sb.append(", density: ");
        sb.append(options.inDensity);
        sb.append(", target density: ");
        sb.append(options.inTargetDensity);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        sb.append(", duration: ");
        sb.append(k59.getElapsedMillis(j2));
    }

    private static IOException newIoExceptionForInBitmapAssertion(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + getInBitmapString(options), illegalArgumentException);
    }

    private static void releaseOptions(BitmapFactory.Options options) {
        resetOptions(options);
        Queue<BitmapFactory.Options> queue = q;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void resetOptions(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int round(double d) {
        return (int) (d + 0.5d);
    }

    @pxf(26)
    private static void setInBitmap(BitmapFactory.Options options, y11 y11Var, int i2, int i3) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = y11Var.getDirty(i2, i3, config);
    }

    private boolean shouldUsePool(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    @mkh
    public void a(File file, int i2, int i3, oqb oqbVar) throws IOException {
        decode(new vi7.c(file, this.d, this.c), i2, i3, oqbVar, o);
    }

    @mkh
    public void b(byte[] bArr, int i2, int i3, oqb oqbVar) throws IOException {
        decode(new vi7.a(bArr, this.d, this.c), i2, i3, oqbVar, o);
    }

    public jnd<Bitmap> decode(InputStream inputStream, int i2, int i3, oqb oqbVar) throws IOException {
        return decode(inputStream, i2, i3, oqbVar, o);
    }

    public boolean handles(InputStream inputStream) {
        return true;
    }

    public jnd<Bitmap> decode(ByteBuffer byteBuffer, int i2, int i3, oqb oqbVar) throws IOException {
        return decode(new vi7.b(byteBuffer, this.d, this.c), i2, i3, oqbVar, o);
    }

    public boolean handles(ByteBuffer byteBuffer) {
        return true;
    }

    public jnd<Bitmap> decode(InputStream inputStream, int i2, int i3, oqb oqbVar, b bVar) throws IOException {
        return decode(new vi7.d(inputStream, this.d, this.c), i2, i3, oqbVar, bVar);
    }

    public boolean handles(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.isSupported();
    }

    @smd(21)
    public jnd<Bitmap> decode(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, oqb oqbVar) throws IOException {
        return decode(new vi7.e(parcelFileDescriptor, this.d, this.c), i2, i3, oqbVar, o);
    }

    private jnd<Bitmap> decode(vi7 vi7Var, int i2, int i3, oqb oqbVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.c.get(65536, byte[].class);
        BitmapFactory.Options defaultOptions = getDefaultOptions();
        defaultOptions.inTempStorage = bArr;
        oj3 oj3Var = (oj3) oqbVar.get(g);
        trc trcVar = (trc) oqbVar.get(h);
        vf4 vf4Var = (vf4) oqbVar.get(vf4.h);
        boolean zBooleanValue = ((Boolean) oqbVar.get(j)).booleanValue();
        ypb<Boolean> ypbVar = k;
        try {
            return c21.obtain(decodeFromWrappedStreams(vi7Var, defaultOptions, vf4Var, oj3Var, trcVar, oqbVar.get(ypbVar) != null && ((Boolean) oqbVar.get(ypbVar)).booleanValue(), i2, i3, zBooleanValue, bVar), this.a);
        } finally {
            releaseOptions(defaultOptions);
            this.c.put(bArr);
        }
    }
}
