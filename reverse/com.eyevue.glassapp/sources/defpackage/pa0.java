package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PersistableBundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public final class pa0 implements oz9 {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public final MediaCodec a;
    public final ua0 b;
    public final qz9 c;

    @l1b
    public final xb9 d;
    public boolean e;
    public int f;

    public static final class b implements oz9.b {
        public final qqf<HandlerThread> b;
        public final qqf<HandlerThread> c;
        public boolean d;

        public b(final int i) {
            this(new qqf() { // from class: qa0
                @Override // defpackage.qqf
                public final Object get() {
                    return pa0.b.lambda$new$0(i);
                }
            }, new qqf() { // from class: ra0
                @Override // defpackage.qqf
                public final Object get() {
                    return pa0.b.lambda$new$1(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread lambda$new$0(int i) {
            return new HandlerThread(pa0.createCallbackThreadLabel(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread lambda$new$1(int i) {
            return new HandlerThread(pa0.createQueueingThreadLabel(i));
        }

        @ow1(api = 34)
        private static boolean useSynchronousBufferQueueingWithAsyncCryptoFlag(androidx.media3.common.a aVar) {
            int i = Build.VERSION.SDK_INT;
            if (i < 34) {
                return false;
            }
            return i >= 35 || hfa.isVideo(aVar.o);
        }

        public void experimentalSetAsyncCryptoFlagEnabled(boolean z) {
            this.d = z;
        }

        public b(qqf<HandlerThread> qqfVar, qqf<HandlerThread> qqfVar2) {
            this.b = qqfVar;
            this.c = qqfVar2;
            this.d = false;
        }

        @Override // oz9.b
        public pa0 createAdapter(oz9.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            qz9 sa0Var;
            int i;
            String str = aVar.a.a;
            pa0 pa0Var = null;
            try {
                ggg.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.d && useSynchronousBufferQueueingWithAsyncCryptoFlag(aVar.c)) {
                        sa0Var = new qtf(mediaCodecCreateByCodecName);
                        i = 4;
                    } else {
                        sa0Var = new sa0(mediaCodecCreateByCodecName, this.c.get());
                        i = 0;
                    }
                    qz9 qz9Var = sa0Var;
                    int i2 = i;
                    pa0 pa0Var2 = new pa0(mediaCodecCreateByCodecName, this.b.get(), qz9Var, aVar.f);
                    try {
                        ggg.endSection();
                        Surface surface = aVar.d;
                        if (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) {
                            i2 |= 8;
                        }
                        pa0Var2.initialize(aVar.b, surface, aVar.e, i2);
                        return pa0Var2;
                    } catch (Exception e) {
                        e = e;
                        pa0Var = pa0Var2;
                        if (pa0Var != null) {
                            pa0Var.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String createCallbackThreadLabel(int i2) {
        return createThreadLabel(i2, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String createQueueingThreadLabel(int i2) {
        return createThreadLabel(i2, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String createThreadLabel(int i2, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(wja.d);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize(@l1b MediaFormat mediaFormat, @l1b Surface surface, @l1b MediaCrypto mediaCrypto, int i2) {
        xb9 xb9Var;
        this.b.initialize(this.a);
        ggg.beginSection("configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, i2);
        ggg.endSection();
        this.c.start();
        ggg.beginSection("startCodec");
        this.a.start();
        ggg.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (xb9Var = this.d) != null) {
            xb9Var.addMediaCodec(this.a);
        }
        this.f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnFrameRenderedListener$0(oz9.d dVar, MediaCodec mediaCodec, long j, long j2) {
        dVar.onFrameRendered(this, j, j2);
    }

    @Override // defpackage.oz9
    public int dequeueInputBufferIndex() {
        this.c.maybeThrowException();
        return this.b.dequeueInputBufferIndex();
    }

    @Override // defpackage.oz9
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        this.c.maybeThrowException();
        return this.b.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // defpackage.oz9
    @smd(35)
    public void detachOutputSurface() {
        this.a.detachOutputSurface();
    }

    @mkh
    public void e(MediaCodec.CodecException codecException) {
        this.b.onError(this.a, codecException);
    }

    @mkh
    public void f(MediaFormat mediaFormat) {
        this.b.onOutputFormatChanged(this.a, mediaFormat);
    }

    @Override // defpackage.oz9
    public void flush() {
        this.c.flush();
        this.a.flush();
        this.b.flush();
        this.a.start();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getInputBuffer(int i2) {
        return this.a.getInputBuffer(i2);
    }

    @Override // defpackage.oz9
    @smd(26)
    public PersistableBundle getMetrics() {
        return this.a.getMetrics();
    }

    @Override // defpackage.oz9
    @l1b
    public ByteBuffer getOutputBuffer(int i2) {
        return this.a.getOutputBuffer(i2);
    }

    @Override // defpackage.oz9
    public MediaFormat getOutputFormat() {
        return this.b.getOutputFormat();
    }

    @Override // defpackage.oz9
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // defpackage.oz9
    public void queueInputBuffer(int i2, int i3, int i4, long j, int i5) {
        this.c.queueInputBuffer(i2, i3, i4, j, i5);
    }

    @Override // defpackage.oz9
    public void queueSecureInputBuffer(int i2, int i3, x83 x83Var, long j, int i4) {
        this.c.queueSecureInputBuffer(i2, i3, x83Var, j, i4);
    }

    @Override // defpackage.oz9
    public boolean registerOnBufferAvailableListener(oz9.c cVar) {
        this.b.setOnBufferAvailableListener(cVar);
        return true;
    }

    @Override // defpackage.oz9
    public void release() {
        xb9 xb9Var;
        xb9 xb9Var2;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                this.b.shutdown();
            }
            this.f = 2;
            if (this.e) {
                return;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30 && i2 < 33) {
                    this.a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (xb9Var2 = this.d) != null) {
                    xb9Var2.removeMediaCodec(this.a);
                }
                this.a.release();
                this.e = true;
            }
        } catch (Throwable th) {
            if (!this.e) {
                try {
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 30 && i3 < 33) {
                        this.a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (xb9Var = this.d) != null) {
                        xb9Var.removeMediaCodec(this.a);
                    }
                    this.a.release();
                    this.e = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i2, boolean z) {
        this.a.releaseOutputBuffer(i2, z);
    }

    @Override // defpackage.oz9
    public void setOnFrameRenderedListener(final oz9.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: oa0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.a.lambda$setOnFrameRenderedListener$0(dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // defpackage.oz9
    public void setOutputSurface(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.oz9
    public void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }

    @Override // defpackage.oz9
    public void setVideoScalingMode(int i2) {
        this.a.setVideoScalingMode(i2);
    }

    private pa0(MediaCodec mediaCodec, HandlerThread handlerThread, qz9 qz9Var, @l1b xb9 xb9Var) {
        this.a = mediaCodec;
        this.b = new ua0(handlerThread);
        this.c = qz9Var;
        this.d = xb9Var;
        this.f = 0;
    }

    @Override // defpackage.oz9
    public void releaseOutputBuffer(int i2, long j) {
        this.a.releaseOutputBuffer(i2, j);
    }
}
