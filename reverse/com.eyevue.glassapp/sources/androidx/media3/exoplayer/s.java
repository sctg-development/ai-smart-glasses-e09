package androidx.media3.exoplayer;

import defpackage.f4h;
import defpackage.nrf;
import defpackage.p15;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface s {
    public static final int M0 = 7;
    public static final int N0 = 24;
    public static final int O0 = 16;
    public static final int P0 = 8;
    public static final int Q0 = 0;
    public static final int R0 = 32;
    public static final int S0 = 32;
    public static final int T0 = 0;
    public static final int U0 = 64;
    public static final int V0 = 64;
    public static final int W0 = 0;
    public static final int X0 = 384;
    public static final int Y0 = 256;
    public static final int Z0 = 128;
    public static final int a1 = 0;
    public static final int b1 = 3584;
    public static final int c1 = 2048;
    public static final int d1 = 1024;
    public static final int e1 = 512;
    public static final int f1 = 0;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public interface f {
        void onRendererCapabilitiesChanged(q qVar);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @nrf({"WrongConstant"})
    static int create(int i, int i2, int i3, int i4, int i5, int i6) {
        return i | i2 | i3 | i4 | i5 | i6;
    }

    @nrf({"WrongConstant"})
    static int getAdaptiveSupport(int i) {
        return i & 24;
    }

    @nrf({"WrongConstant"})
    static int getAudioOffloadSupport(int i) {
        return i & b1;
    }

    @nrf({"WrongConstant"})
    static int getDecoderSupport(int i) {
        return i & 384;
    }

    @nrf({"WrongConstant"})
    static int getFormatSupport(int i) {
        return i & 7;
    }

    @nrf({"WrongConstant"})
    static int getHardwareAccelerationSupport(int i) {
        return i & 64;
    }

    @nrf({"WrongConstant"})
    static int getTunnelingSupport(int i) {
        return i & 32;
    }

    static boolean isFormatSupported(int i, boolean z) {
        int formatSupport = getFormatSupport(i);
        return formatSupport == 4 || (z && formatSupport == 3);
    }

    default void clearListener() {
    }

    String getName();

    int getTrackType();

    default void setListener(f fVar) {
    }

    int supportsFormat(androidx.media3.common.a aVar) throws p15;

    int supportsMixedMimeTypeAdaptation() throws p15;

    static int create(int i) {
        return create(i, 0, 0, 0);
    }

    static int create(int i, int i2, int i3) {
        return create(i, i2, i3, 0, 128, 0);
    }

    static int create(int i, int i2, int i3, int i4) {
        return create(i, i2, i3, 0, 128, i4);
    }

    static int create(int i, int i2, int i3, int i4, int i5) {
        return create(i, i2, i3, i4, i5, 0);
    }
}
