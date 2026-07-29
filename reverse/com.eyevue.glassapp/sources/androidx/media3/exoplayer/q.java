package androidx.media3.exoplayer;

import defpackage.f4h;
import defpackage.gcg;
import defpackage.l1b;
import defpackage.njd;
import defpackage.nz9;
import defpackage.p15;
import defpackage.q8a;
import defpackage.uic;
import defpackage.v22;
import defpackage.y2e;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface q extends p.b {
    public static final int A0 = 11;
    public static final int B0 = 12;
    public static final int C0 = 13;
    public static final int D0 = 14;
    public static final int E0 = 15;
    public static final int F0 = 16;
    public static final int G0 = 17;
    public static final int H0 = 18;
    public static final int I0 = 10000;
    public static final int J0 = 0;
    public static final int K0 = 1;
    public static final int L0 = 2;
    public static final long o0 = 10000;
    public static final long p0 = 1000000;
    public static final int q0 = 1;
    public static final int r0 = 2;
    public static final int s0 = 3;
    public static final int t0 = 4;
    public static final int u0 = 5;
    public static final int v0 = 6;
    public static final int w0 = 7;
    public static final int x0 = 8;
    public static final int y0 = 9;
    public static final int z0 = 10;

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

    public interface c {
        void onSleep();

        void onWakeup();
    }

    void disable();

    void enable(njd njdVar, androidx.media3.common.a[] aVarArr, y2e y2eVar, long j, boolean z, boolean z2, long j2, long j3, q8a.b bVar) throws p15;

    default void enableMayRenderStartOfStream() {
    }

    s getCapabilities();

    default long getDurationToProgressUs(long j, long j2) {
        return (getState() == 1 && (isReady() || isEnded())) ? 1000000L : 10000L;
    }

    @l1b
    nz9 getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    @l1b
    y2e getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    void init(int i, uic uicVar, v22 v22Var);

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws IOException;

    default void release() {
    }

    void render(long j, long j2) throws p15;

    void replaceStream(androidx.media3.common.a[] aVarArr, y2e y2eVar, long j, long j2, q8a.b bVar) throws p15;

    void reset();

    void resetPosition(long j) throws p15;

    void setCurrentStreamFinal();

    default void setPlaybackSpeed(float f, float f2) throws p15 {
    }

    void setTimeline(gcg gcgVar);

    void start() throws p15;

    void stop();
}
