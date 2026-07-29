package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface peh {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;

    @Deprecated
    public static final long e = -1;
    public static final long f = -2;
    public static final long g = -3;
    public static final qk7<cp4> h = qk7.of(new a());

    public class a implements cp4 {
    }

    public interface b {
        peh create(Context context, fj3 fj3Var, l92 l92Var, boolean z, Executor executor, d dVar) throws oeh;
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public interface d {
        default void onEnded() {
        }

        default void onError(oeh oehVar) {
        }

        default void onInputStreamRegistered(int i, androidx.media3.common.a aVar, List<cp4> list) {
        }

        default void onOutputFrameAvailableForRendering(long j, boolean z) {
        }

        default void onOutputFrameRateChanged(float f) {
        }

        default void onOutputSizeChanged(int i, int i2) {
        }
    }

    void flush();

    Surface getInputSurface();

    int getPendingInputFrameCount();

    boolean queueInputBitmap(Bitmap bitmap, vcg vcgVar);

    boolean queueInputTexture(int i, long j);

    void redraw();

    boolean registerInputFrame();

    void registerInputStream(int i, androidx.media3.common.a aVar, List<cp4> list, long j);

    void release();

    void renderOutputFrame(long j);

    void setOnInputFrameProcessedListener(dmb dmbVar);

    void setOnInputSurfaceReadyListener(Runnable runnable);

    void setOutputSurfaceInfo(@l1b rrf rrfVar);

    void signalEndOfInput();
}
