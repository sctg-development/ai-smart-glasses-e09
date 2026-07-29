package defpackage;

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
public interface hfh {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;

    @Target({ElementType.TYPE_USE})
    @f4h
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
        public static final c a = new a();

        public class a implements c {
        }

        default void onError(e eVar) {
        }

        default void onFirstFrameRendered() {
        }

        default void onFrameAvailableForRendering() {
        }

        default void onFrameDropped() {
        }

        default void onVideoSizeChanged(ifh ifhVar) {
        }
    }

    public interface d {
        void render(long j);

        void skip();
    }

    public static final class e extends Exception {
        public final androidx.media3.common.a a;

        public e(Throwable th, androidx.media3.common.a aVar) {
            super(th);
            this.a = aVar;
        }
    }

    void allowReleaseFirstFrameBeforeStarted();

    void clearOutputSurfaceInfo();

    void flush(boolean z);

    Surface getInputSurface();

    boolean handleInputBitmap(Bitmap bitmap, vcg vcgVar);

    boolean handleInputFrame(long j, d dVar);

    boolean initialize(androidx.media3.common.a aVar) throws e;

    boolean isEnded();

    boolean isInitialized();

    boolean isReady(boolean z);

    void join(boolean z);

    void onInputStreamChanged(int i, androidx.media3.common.a aVar, long j, int i2, List<cp4> list);

    void redraw();

    void release();

    void render(long j, long j2) throws e;

    void setBufferTimestampAdjustmentUs(long j);

    void setChangeFrameRateStrategy(int i);

    void setListener(c cVar, Executor executor);

    void setOutputSurfaceInfo(Surface surface, w3f w3fVar);

    void setPlaybackSpeed(@it5(from = 0.0d, fromInclusive = false) float f);

    void setVideoEffects(List<cp4> list);

    void setVideoFrameMetadataListener(neh nehVar);

    void signalEndOfCurrentInputStream();

    void signalEndOfInput();

    void startRendering();

    void stopRendering();
}
