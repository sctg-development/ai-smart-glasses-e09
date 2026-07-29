package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ptf implements oz9 {
    public final MediaCodec a;

    @l1b
    public final xb9 b;

    public static class b implements oz9.b {
        public MediaCodec a(oz9.a aVar) throws IOException {
            r80.checkNotNull(aVar.a);
            String str = aVar.a.a;
            ggg.beginSection("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            ggg.endSection();
            return mediaCodecCreateByCodecName;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0045  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [ptf$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // oz9.b
        @nrf({"WrongConstant"})
        public oz9 createAdapter(oz9.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecA = a(aVar);
                try {
                    ggg.beginSection("configureCodec");
                    Surface surface = aVar.d;
                    mediaCodecA.configure(aVar.b, surface, aVar.e, (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    ggg.endSection();
                    ggg.beginSection("startCodec");
                    mediaCodecA.start();
                    ggg.endSection();
                    return new ptf(mediaCodecA, aVar.f);
                } catch (IOException e) {
                    e = e;
                    mediaCodec = mediaCodecA;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e2) {
                    e = e2;
                    mediaCodec = mediaCodecA;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (RuntimeException e4) {
                e = e4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnFrameRenderedListener$0(oz9.d dVar, MediaCodec mediaCodec, long j, long j2) {
        dVar.onFrameRendered(this, j, j2);
    }

    @Override // defpackage.oz9
    public int dequeueInputBufferIndex() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // defpackage.oz9
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // defpackage.oz9
    @smd(35)
    public void detachOutputSurface() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.oz9
    public void flush() {
        this.a.flush();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.oz9
    @smd(26)
    public PersistableBundle getMetrics() {
        return this.a.getMetrics();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.oz9
    public MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.oz9
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // defpackage.oz9
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // defpackage.oz9
    public void queueSecureInputBuffer(int i, int i2, x83 x83Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, x83Var.getFrameworkCryptoInfo(), j, i3);
    }

    @Override // defpackage.oz9
    public void release() {
        xb9 xb9Var;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                this.a.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (xb9Var = this.b) != null) {
                xb9Var.removeMediaCodec(this.a);
            }
            this.a.release();
        }
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // defpackage.oz9
    @smd(23)
    public void setOnFrameRenderedListener(final oz9.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: otf
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.a.lambda$setOnFrameRenderedListener$0(dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // defpackage.oz9
    @smd(23)
    public void setOutputSurface(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.oz9
    public void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.oz9
    public void setVideoScalingMode(int i) {
        this.a.setVideoScalingMode(i);
    }

    private ptf(MediaCodec mediaCodec, @l1b xb9 xb9Var) {
        this.a = mediaCodec;
        this.b = xb9Var;
        if (Build.VERSION.SDK_INT < 35 || xb9Var == null) {
            return;
        }
        xb9Var.addMediaCodec(mediaCodec);
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }
}
