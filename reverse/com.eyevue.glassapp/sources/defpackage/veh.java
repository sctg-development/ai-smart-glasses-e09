package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface veh {

    public interface a {
        veh create(Context context, l92 l92Var, fj3 fj3Var, b bVar, Executor executor, long j, boolean z);

        boolean supportsMultipleInputs();
    }

    public interface b {
        default void onEnded(long j) {
        }

        default void onError(oeh oehVar) {
        }

        default void onOutputFrameAvailableForRendering(long j, boolean z) {
        }

        default void onOutputFrameRateChanged(float f) {
        }

        default void onOutputSizeChanged(int i, int i2) {
        }
    }

    void flush();

    Surface getInputSurface(int i);

    int getPendingInputFrameCount(int i);

    boolean hasProducedFrameWithTimestampZero();

    void initialize() throws oeh;

    boolean queueInputBitmap(int i, Bitmap bitmap, vcg vcgVar);

    boolean queueInputTexture(int i, int i2, long j);

    void redraw();

    void registerInput(@nu7(from = 0) int i) throws oeh;

    boolean registerInputFrame(int i);

    void registerInputStream(int i, int i2, androidx.media3.common.a aVar, List<cp4> list, long j);

    void release();

    void renderOutputFrame(long j);

    void setCompositionEffects(List<cp4> list);

    void setCompositorSettings(feh fehVar);

    void setOnInputFrameProcessedListener(int i, dmb dmbVar);

    void setOnInputSurfaceReadyListener(int i, Runnable runnable);

    void setOutputSurfaceInfo(@l1b rrf rrfVar);

    void signalEndOfInput(int i);
}
