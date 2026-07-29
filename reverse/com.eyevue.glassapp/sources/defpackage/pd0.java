package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class pd0 extends HandlerThread {
    public static final String L = "AudioPlayerThread";
    public static final int M = 10;
    public final AtomicInteger C;
    public rc7 F;
    public final int H;
    public AudioTrack a;
    public final LinkedBlockingQueue<byte[]> b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicInteger e;
    public final AtomicInteger f;
    public final AtomicBoolean m;

    public pd0(int i) {
        super(L);
        this.b = new LinkedBlockingQueue<>();
        this.c = new AtomicBoolean(true);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicInteger(0);
        this.f = new AtomicInteger(0);
        this.m = new AtomicBoolean(false);
        this.C = new AtomicInteger(0);
        this.H = i;
        Process.setThreadPriority(-16);
    }

    private boolean processNextAudioData() {
        try {
            if (this.b.isEmpty()) {
                return true;
            }
            byte[] bArrPoll = this.b.poll(50L, TimeUnit.MILLISECONDS);
            int iDecrementAndGet = this.C.decrementAndGet() + this.f.get();
            if (this.F != null && this.m.get() && iDecrementAndGet == 0) {
                this.F.audioPlayEnd();
                this.C.set(0);
                this.f.set(0);
                this.m.set(false);
            }
            if (bArrPoll != null && bArrPoll.length != 0) {
                b59.e(L, "processNextAudioData: " + this.a.write(bArrPoll, 0, bArrPoll.length) + x88.a + bArrPoll.length);
            }
            return true;
        } catch (InterruptedException unused) {
            this.c.set(false);
        } catch (Exception e) {
            b59.e(L, "Error processing audio data: " + e.getMessage());
            this.e.incrementAndGet();
        }
        return false;
    }

    private void releaseResources() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            try {
                if (audioTrack.getState() == 1) {
                    this.a.stop();
                    this.a.release();
                }
            } catch (Exception e) {
                b59.e(L, "Error releasing AudioTrack: " + e.getMessage());
            }
            this.a = null;
        }
    }

    private void sleepWhilePaused() {
        try {
            Thread.sleep(50L);
        } catch (InterruptedException unused) {
            this.c.set(false);
        }
    }

    public void addAudioData(byte[] bArr) {
        if (!this.c.get() || bArr == null || bArr.length <= 0) {
            return;
        }
        this.b.offer(bArr);
        this.f.incrementAndGet();
    }

    public void clearAudioQueue() {
        this.b.clear();
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            audioTrack.stop();
            this.a.flush();
            this.a.play();
        }
        this.C.set(0);
        this.f.set(0);
        this.m.set(false);
    }

    public int getErrorCount() {
        return this.e.get();
    }

    public boolean isPlaying() {
        return this.c.get() && !this.d.get();
    }

    public Boolean isSoundPlaying() {
        return Boolean.valueOf(!this.b.isEmpty() && this.a.getPlayState() == 3);
    }

    public void pausePlayback() {
        this.d.set(true);
        AudioTrack audioTrack = this.a;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        try {
            this.a.pause();
        } catch (Exception e) {
            b59.e(L, "Error pausing playback: " + e.getMessage());
        }
    }

    public void resumePlayback() {
        this.d.set(false);
        AudioTrack audioTrack = this.a;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        try {
            this.a.play();
        } catch (Exception e) {
            b59.e(L, "Error resuming playback: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        while (this.c.get() && this.e.get() < 10) {
            try {
                try {
                    int minBufferSize = AudioTrack.getMinBufferSize(this.H, 4, 2) * 4;
                    Log.i("bufferSize", "run: " + minBufferSize);
                    AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.H).setChannelMask(4).setEncoding(2).build()).setBufferSizeInBytes(minBufferSize).setPerformanceMode(1).build();
                    this.a = audioTrackBuild;
                    if (audioTrackBuild.getState() != 1) {
                        throw new IllegalStateException("AudioTrack initialization failed");
                    }
                    setVolume(e5c.y);
                    this.a.play();
                    this.e.set(0);
                    while (this.c.get() && this.e.get() < 10) {
                        if (this.d.get()) {
                            sleepWhilePaused();
                        } else {
                            processNextAudioData();
                        }
                    }
                } catch (Exception e) {
                    b59.e(L, "Audio playback error: " + e.getMessage());
                    this.e.incrementAndGet();
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                        this.c.set(false);
                        releaseResources();
                        if (this.e.get() >= 10) {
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
        if (this.e.get() >= 10) {
            b59.e(L, "Maximum error count reached, thread will exit");
        }
    }

    public void setAudioPlayerTime(rc7 rc7Var) {
        this.F = rc7Var;
    }

    public void setIsAudioEnd(boolean z) {
        for (int i = 0; i < 8; i++) {
            addAudioData(new byte[yx1.m]);
        }
        this.m.set(z);
    }

    public void setVolume(boolean z) {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            if (z) {
                audioTrack.setVolume(0.0f);
            } else {
                audioTrack.setVolume(1.0f);
            }
        }
    }

    public void shutdown() {
        this.b.clear();
        this.C.set(0);
        this.f.set(0);
        this.m.set(false);
        this.c.set(false);
        interrupt();
    }
}
