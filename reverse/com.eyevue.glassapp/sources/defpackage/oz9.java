package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface oz9 {

    public static final class a {
        public final sz9 a;
        public final MediaFormat b;
        public final androidx.media3.common.a c;

        @l1b
        public final Surface d;

        @l1b
        public final MediaCrypto e;

        @l1b
        public final xb9 f;

        private a(sz9 sz9Var, MediaFormat mediaFormat, androidx.media3.common.a aVar, @l1b Surface surface, @l1b MediaCrypto mediaCrypto, @l1b xb9 xb9Var) {
            this.a = sz9Var;
            this.b = mediaFormat;
            this.c = aVar;
            this.d = surface;
            this.e = mediaCrypto;
            this.f = xb9Var;
        }

        public static a createForAudioDecoding(sz9 sz9Var, MediaFormat mediaFormat, androidx.media3.common.a aVar, @l1b MediaCrypto mediaCrypto, @l1b xb9 xb9Var) {
            return new a(sz9Var, mediaFormat, aVar, null, mediaCrypto, xb9Var);
        }

        public static a createForVideoDecoding(sz9 sz9Var, MediaFormat mediaFormat, androidx.media3.common.a aVar, @l1b Surface surface, @l1b MediaCrypto mediaCrypto) {
            return new a(sz9Var, mediaFormat, aVar, surface, mediaCrypto, null);
        }
    }

    public interface b {

        @Deprecated
        public static final b a = new zq3();

        static b getDefault(Context context) {
            return new zq3(context);
        }

        oz9 createAdapter(a aVar) throws IOException;
    }

    public interface c {
        default void onInputBufferAvailable() {
        }

        default void onOutputBufferAvailable() {
        }
    }

    public interface d {
        void onFrameRendered(oz9 oz9Var, long j, long j2);
    }

    int dequeueInputBufferIndex();

    int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo);

    @smd(35)
    void detachOutputSurface();

    void flush();

    @l1b
    ByteBuffer getInputBuffer(int i);

    @smd(26)
    PersistableBundle getMetrics();

    @l1b
    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    boolean needsReconfiguration();

    void queueInputBuffer(int i, int i2, int i3, long j, int i4);

    void queueSecureInputBuffer(int i, int i2, x83 x83Var, long j, int i3);

    default boolean registerOnBufferAvailableListener(c cVar) {
        return false;
    }

    void release();

    void releaseOutputBuffer(int i, long j);

    void releaseOutputBuffer(int i, boolean z);

    @smd(23)
    void setOnFrameRenderedListener(d dVar, Handler handler);

    @smd(23)
    void setOutputSurface(Surface surface);

    void setParameters(Bundle bundle);

    void setVideoScalingMode(int i);
}
