package defpackage;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class jcd extends Thread {
    public static final String L = "RecordingThread";
    public static final int M = 10;
    public final a C;
    public AudioRecord F;
    public AcousticEchoCanceler H;
    public final int a;
    public final int b;
    public final int c;
    public final LinkedBlockingQueue<byte[]> d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicInteger m;

    public interface a {
        void onAudioDataAvailable(byte[] bArr);
    }

    public jcd(int i, a aVar) throws Exception {
        super(L);
        this.d = new LinkedBlockingQueue<>();
        this.e = new AtomicBoolean(true);
        this.f = new AtomicBoolean(false);
        this.m = new AtomicInteger(0);
        this.a = i;
        this.C = aVar;
        this.b = 16;
        this.c = 2;
    }

    @zmd(y6c.G)
    private void initAudioRecording() throws Exception {
        AudioRecord audioRecord = new AudioRecord(7, this.a, this.b, this.c, AudioRecord.getMinBufferSize(this.a, this.b, this.c) * 2);
        this.F = audioRecord;
        if (audioRecord.getState() != 1) {
            throw new Exception("无法初始化AudioRecord");
        }
        if (AcousticEchoCanceler.isAvailable()) {
            AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(this.F.getAudioSessionId());
            this.H = acousticEchoCancelerCreate;
            if (acousticEchoCancelerCreate != null) {
                acousticEchoCancelerCreate.setEnabled(true);
            }
        }
    }

    private void processAudioFrame() {
        byte[] bArr;
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            int i = this.F.read(byteBufferAllocateDirect, 4096);
            if (i > 0) {
                bArr = new byte[i];
                byteBufferAllocateDirect.rewind();
                byteBufferAllocateDirect.get(bArr, 0, i);
            } else {
                if (i == -3 || i == -2 || i == -6) {
                    throw new Exception("AudioRecord error: " + i);
                }
                bArr = null;
            }
            a aVar = this.C;
            if (aVar == null || bArr == null) {
                return;
            }
            aVar.onAudioDataAvailable(bArr);
        } catch (Exception e) {
            b59.e(L, "Error processing audio frame: " + e.getMessage());
            this.m.incrementAndGet();
            throw new RuntimeException(e);
        }
    }

    private void releaseResources() {
        AudioRecord audioRecord = this.F;
        if (audioRecord != null) {
            try {
                if (audioRecord.getState() == 1) {
                    this.F.stop();
                    this.F.release();
                }
            } catch (Exception e) {
                b59.e(L, "Error releasing AudioRecord: " + e.getMessage());
            }
            this.F = null;
        }
        AcousticEchoCanceler acousticEchoCanceler = this.H;
        if (acousticEchoCanceler != null) {
            try {
                acousticEchoCanceler.setEnabled(false);
                this.H.release();
            } catch (Exception e2) {
                b59.e(L, "Error releasing AcousticEchoCanceler: " + e2.getMessage());
            }
            this.H = null;
        }
    }

    private void sleepWhilePaused() {
        try {
            Thread.sleep(10L);
        } catch (InterruptedException unused) {
            this.e.set(false);
        }
    }

    public void addExternalAudioData(byte[] bArr) {
        if (!this.e.get() || bArr == null || bArr.length <= 0) {
            return;
        }
        this.d.offer(bArr);
    }

    public void clearExternalAudioQueue() {
        this.d.clear();
    }

    public int getErrorCount() {
        return this.m.get();
    }

    public boolean isRecording() {
        return this.e.get() && !this.f.get();
    }

    public void pauseRecording() {
        this.f.set(true);
        AudioRecord audioRecord = this.F;
        if (audioRecord == null || audioRecord.getState() != 1) {
            return;
        }
        try {
            this.F.stop();
        } catch (Exception e) {
            b59.e(L, "Error pausing recording: " + e.getMessage());
        }
    }

    public void resumeRecording() {
        this.f.set(false);
        AudioRecord audioRecord = this.F;
        if (audioRecord == null || audioRecord.getState() != 1) {
            return;
        }
        try {
            this.F.startRecording();
        } catch (Exception e) {
            b59.e(L, "Error resuming recording: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    @zmd(y6c.G)
    public void run() {
        while (this.e.get() && this.m.get() < 10) {
            try {
                try {
                    initAudioRecording();
                    this.F.startRecording();
                    this.m.set(0);
                    while (this.e.get() && this.m.get() < 10) {
                        if (this.f.get()) {
                            sleepWhilePaused();
                        } else {
                            processAudioFrame();
                        }
                    }
                } catch (Exception e) {
                    b59.e(L, "Audio recording error: " + e.getMessage());
                    this.m.incrementAndGet();
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                        this.e.set(false);
                        releaseResources();
                        if (this.m.get() >= 10) {
                            b59.e(L, "Maximum error count reached, thread will exit");
                        }
                    }
                }
                releaseResources();
            } catch (Throwable th) {
                releaseResources();
                throw th;
            }
        }
        if (this.m.get() >= 10) {
            b59.e(L, "Maximum error count reached, thread will exit");
        }
    }

    public void stopRecording() {
        this.e.set(false);
        interrupt();
    }
}
