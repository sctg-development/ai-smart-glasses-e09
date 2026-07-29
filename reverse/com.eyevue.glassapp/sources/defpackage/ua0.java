package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public final class ua0 extends MediaCodec.Callback {
    public final HandlerThread b;
    public Handler c;

    @k07("lock")
    @l1b
    public MediaFormat h;

    @k07("lock")
    @l1b
    public MediaFormat i;

    @k07("lock")
    @l1b
    public MediaCodec.CodecException j;

    @k07("lock")
    @l1b
    public MediaCodec.CryptoException k;

    @k07("lock")
    public long l;

    @k07("lock")
    public boolean m;

    @k07("lock")
    @l1b
    public IllegalStateException n;

    @k07("lock")
    @l1b
    public oz9.c o;
    public final Object a = new Object();

    @k07("lock")
    public final zx1 d = new zx1();

    @k07("lock")
    public final zx1 e = new zx1();

    @k07("lock")
    public final ArrayDeque<MediaCodec.BufferInfo> f = new ArrayDeque<>();

    @k07("lock")
    public final ArrayDeque<MediaFormat> g = new ArrayDeque<>();

    public ua0(HandlerThread handlerThread) {
        this.b = handlerThread;
    }

    @k07("lock")
    private void addOutputFormat(MediaFormat mediaFormat) {
        this.e.addLast(-2);
        this.g.add(mediaFormat);
    }

    @k07("lock")
    private void flushInternal() {
        if (!this.g.isEmpty()) {
            this.i = this.g.getLast();
        }
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
    }

    @k07("lock")
    private boolean isFlushingOrShutdown() {
        return this.l > 0 || this.m;
    }

    @k07("lock")
    private void maybeThrowException() {
        maybeThrowInternalException();
        maybeThrowMediaCodecException();
        maybeThrowMediaCodecCryptoException();
    }

    @k07("lock")
    private void maybeThrowInternalException() {
        IllegalStateException illegalStateException = this.n;
        if (illegalStateException == null) {
            return;
        }
        this.n = null;
        throw illegalStateException;
    }

    @k07("lock")
    private void maybeThrowMediaCodecCryptoException() {
        MediaCodec.CryptoException cryptoException = this.k;
        if (cryptoException == null) {
            return;
        }
        this.k = null;
        throw cryptoException;
    }

    @k07("lock")
    private void maybeThrowMediaCodecException() {
        MediaCodec.CodecException codecException = this.j;
        if (codecException == null) {
            return;
        }
        this.j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFlushCompleted() {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return;
                }
                long j = this.l - 1;
                this.l = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    setInternalException(new IllegalStateException());
                } else {
                    flushInternal();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setInternalException(IllegalStateException illegalStateException) {
        synchronized (this.a) {
            this.n = illegalStateException;
        }
    }

    public int dequeueInputBufferIndex() {
        synchronized (this.a) {
            try {
                maybeThrowException();
                int iPopFirst = -1;
                if (isFlushingOrShutdown()) {
                    return -1;
                }
                if (!this.d.isEmpty()) {
                    iPopFirst = this.d.popFirst();
                }
                return iPopFirst;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                maybeThrowException();
                if (isFlushingOrShutdown()) {
                    return -1;
                }
                if (this.e.isEmpty()) {
                    return -1;
                }
                int iPopFirst = this.e.popFirst();
                if (iPopFirst >= 0) {
                    r80.checkStateNotNull(this.h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iPopFirst == -2) {
                    this.h = this.g.remove();
                }
                return iPopFirst;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void flush() {
        synchronized (this.a) {
            this.l++;
            ((Handler) x8h.castNonNull(this.c)).post(new Runnable() { // from class: ta0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onFlushCompleted();
                }
            });
        }
    }

    public MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        synchronized (this.a) {
            try {
                mediaFormat = this.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void initialize(MediaCodec mediaCodec) {
        r80.checkState(this.c == null);
        this.b.start();
        Handler handler = new Handler(this.b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.a) {
            this.k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.a) {
            this.j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.a) {
            try {
                this.d.addLast(i);
                oz9.c cVar = this.o;
                if (cVar != null) {
                    cVar.onInputBufferAvailable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                MediaFormat mediaFormat = this.i;
                if (mediaFormat != null) {
                    addOutputFormat(mediaFormat);
                    this.i = null;
                }
                this.e.addLast(i);
                this.f.add(bufferInfo);
                oz9.c cVar = this.o;
                if (cVar != null) {
                    cVar.onOutputBufferAvailable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.a) {
            addOutputFormat(mediaFormat);
            this.i = null;
        }
    }

    public void setOnBufferAvailableListener(oz9.c cVar) {
        synchronized (this.a) {
            this.o = cVar;
        }
    }

    public void shutdown() {
        synchronized (this.a) {
            this.m = true;
            this.b.quit();
            flushInternal();
        }
    }
}
