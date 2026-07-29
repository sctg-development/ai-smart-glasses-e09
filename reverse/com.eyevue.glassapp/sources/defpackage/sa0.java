package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public class sa0 implements qz9 {
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;

    @k07("MESSAGE_PARAMS_INSTANCE_POOL")
    public static final ArrayDeque<b> k = new ArrayDeque<>();
    public static final Object l = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public Handler c;
    public final AtomicReference<RuntimeException> d;
    public final zp2 e;
    public boolean f;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sa0.this.doHandleMessage(message);
        }
    }

    public static class b {
        public int a;
        public int b;
        public int c;
        public final MediaCodec.CryptoInfo d = new MediaCodec.CryptoInfo();
        public long e;
        public int f;

        public void setQueueParams(int i, int i2, int i3, long j, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.e = j;
            this.f = i4;
        }
    }

    public sa0(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new zp2());
    }

    private void blockUntilHandlerThreadIsIdle() throws InterruptedException {
        this.e.close();
        ((Handler) r80.checkNotNull(this.c)).obtainMessage(3).sendToTarget();
        this.e.block();
    }

    private static void copy(x83 x83Var, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = x83Var.f;
        cryptoInfo.numBytesOfClearData = copy(x83Var.d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = copy(x83Var.e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) r80.checkNotNull(copy(x83Var.b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) r80.checkNotNull(copy(x83Var.a, cryptoInfo.iv));
        cryptoInfo.mode = x83Var.c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(x83Var.g, x83Var.h));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doHandleMessage(Message message) {
        b bVar;
        int i2 = message.what;
        if (i2 == 1) {
            bVar = (b) message.obj;
            doQueueInputBuffer(bVar.a, bVar.b, bVar.c, bVar.e, bVar.f);
        } else if (i2 != 2) {
            bVar = null;
            if (i2 == 3) {
                this.e.open();
            } else if (i2 != 4) {
                fra.a(this.d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                doSetParameters((Bundle) message.obj);
            }
        } else {
            bVar = (b) message.obj;
            doQueueSecureInputBuffer(bVar.a, bVar.b, bVar.d, bVar.e, bVar.f);
        }
        if (bVar != null) {
            recycleMessageParams(bVar);
        }
    }

    private void doQueueInputBuffer(int i2, int i3, int i4, long j2, int i5) {
        try {
            this.a.queueInputBuffer(i2, i3, i4, j2, i5);
        } catch (RuntimeException e) {
            fra.a(this.d, null, e);
        }
    }

    private void doQueueSecureInputBuffer(int i2, int i3, MediaCodec.CryptoInfo cryptoInfo, long j2, int i4) {
        try {
            synchronized (l) {
                this.a.queueSecureInputBuffer(i2, i3, cryptoInfo, j2, i4);
            }
        } catch (RuntimeException e) {
            fra.a(this.d, null, e);
        }
    }

    private void doSetParameters(Bundle bundle) {
        try {
            this.a.setParameters(bundle);
        } catch (RuntimeException e) {
            fra.a(this.d, null, e);
        }
    }

    private void flushHandlerThread() throws InterruptedException {
        ((Handler) r80.checkNotNull(this.c)).removeCallbacksAndMessages(null);
        blockUntilHandlerThreadIsIdle();
    }

    private static b getMessageParams() {
        ArrayDeque<b> arrayDeque = k;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void recycleMessageParams(b bVar) {
        ArrayDeque<b> arrayDeque = k;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @mkh(otherwise = 5)
    public void b(RuntimeException runtimeException) {
        this.d.set(runtimeException);
    }

    @Override // defpackage.qz9
    public void flush() {
        if (this.f) {
            try {
                flushHandlerThread();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.qz9
    public void maybeThrowException() {
        RuntimeException andSet = this.d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // defpackage.qz9
    public void queueInputBuffer(int i2, int i3, int i4, long j2, int i5) {
        maybeThrowException();
        b messageParams = getMessageParams();
        messageParams.setQueueParams(i2, i3, i4, j2, i5);
        ((Handler) x8h.castNonNull(this.c)).obtainMessage(1, messageParams).sendToTarget();
    }

    @Override // defpackage.qz9
    public void queueSecureInputBuffer(int i2, int i3, x83 x83Var, long j2, int i4) {
        maybeThrowException();
        b messageParams = getMessageParams();
        messageParams.setQueueParams(i2, i3, 0, j2, i4);
        copy(x83Var, messageParams.d);
        ((Handler) x8h.castNonNull(this.c)).obtainMessage(2, messageParams).sendToTarget();
    }

    @Override // defpackage.qz9
    public void setParameters(Bundle bundle) {
        maybeThrowException();
        ((Handler) x8h.castNonNull(this.c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.qz9
    public void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // defpackage.qz9
    public void start() {
        if (this.f) {
            return;
        }
        this.b.start();
        this.c = new a(this.b.getLooper());
        this.f = true;
    }

    @Override // defpackage.qz9
    public void waitUntilQueueingComplete() throws InterruptedException {
        blockUntilHandlerThreadIsIdle();
    }

    @mkh
    public sa0(MediaCodec mediaCodec, HandlerThread handlerThread, zp2 zp2Var) {
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = zp2Var;
        this.d = new AtomicReference<>();
    }

    @l1b
    private static int[] copy(@l1b int[] iArr, @l1b int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 != null && iArr2.length >= iArr.length) {
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @l1b
    private static byte[] copy(@l1b byte[] bArr, @l1b byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 != null && bArr2.length >= bArr.length) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
