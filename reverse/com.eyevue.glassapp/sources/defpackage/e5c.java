package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class e5c {
    public static final long A = 86400000;
    public static final long B = 60000;
    public static final String v = "AECRecordManager";
    public static final String w = "mp3";
    public static final String x = "audio_track";
    public static boolean y = false;
    public static final long z = 30000;
    public String a;
    public pd0 b;
    public jcd c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public final AtomicLong g;
    public Handler h;
    public ScheduledExecutorService i;
    public volatile boolean j;
    public lka k;
    public final AtomicLong l;
    public Context m;
    public final Map<d, Boolean> n;
    public volatile d o;
    public lka.d p;
    public c q;
    public f r;
    public int s;
    public final AtomicLong t;
    public final AtomicLong u;

    public class a extends HashMap<d, Boolean> {
        public a() {
            d dVar = d.TRANSLATE;
            Boolean bool = Boolean.TRUE;
            put(dVar, bool);
            put(d.VOICE_CALL, bool);
            d dVar2 = d.BACKGROUND;
            Boolean bool2 = Boolean.FALSE;
            put(dVar2, bool2);
            put(d.DEFAULT, bool2);
        }
    }

    public class b implements Callable<Boolean> {
        public b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return e5c.this.k.isSoundPlaying();
        }
    }

    public interface c {
        void onAudioDataAvailable(byte[] bArr);

        void onAudioDataAvailableMain(byte[] bArr);
    }

    public enum d {
        TRANSLATE,
        VOICE_CALL,
        BACKGROUND,
        DEFAULT
    }

    public static class e {
        public static final e5c a = new e5c(null);

        private e() {
        }
    }

    public interface f {
        void onAudioChannelChanged(lka.d dVar, d dVar2);

        void onAutoRecovery(String str, int i);

        void onError(String str, int i);

        void onMp3PlaybackStateChanged(boolean z);

        void onPerformanceMetrics(long j, long j2);

        void onPlaybackStateChanged(boolean z);

        void onRecordingStateChanged(boolean z);
    }

    public /* synthetic */ e5c(a aVar) {
        this();
    }

    @tpb(markerClass = {f4h.class})
    private void applyModuleChannelConfig() {
        if (this.k == null) {
            return;
        }
        Boolean bool = this.n.get(this.o);
        if (bool != null && bool.booleanValue()) {
            this.k.switchToAudioMode(this.p);
            b59.d(v, "Applied channel config for module " + this.o + ": " + this.p);
            return;
        }
        lka lkaVar = this.k;
        lka.d dVar = lka.d.EARPIECE;
        lkaVar.switchToAudioMode(dVar);
        this.p = dVar;
        b59.d(v, "Module " + this.o + " channel switch disabled, reset to speaker");
    }

    public static e5c getInstance() {
        return e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMp3AudioData$8(byte[] bArr) {
        lka lkaVar;
        if (!this.j || (lkaVar = this.k) == null || bArr == null || bArr.length <= 0) {
            return;
        }
        lkaVar.addAudioData(bArr);
        this.l.set(System.currentTimeMillis());
        b59.d(v, "MP3 data added to manager queue");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearMp3AudioQueue$12() {
        b59.i(v, "Clearing MP3 audio queue");
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.clearAudioQueue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$confirmPreBufferAndPlay$17() {
        b59.d(v, "confirmPreBufferAndPlay>>>>>");
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.confirmPreBufferAndPlay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$disablePreBufferMode$16() {
        b59.i(v, "disablePreBufferMode>>>>>");
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.disablePreBufferMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enablePreBufferMode$15() {
        b59.i(v, "enablePreBufferMode>>>>>");
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.enablePreBufferMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$monitorPerformance$2(long j) {
        this.r.onPerformanceMetrics(this.g.get(), j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAutoRecovery$6(String str, int i) {
        this.r.onAutoRecovery(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyError$5(String str, int i) {
        this.r.onError(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyMp3PlaybackStateChanged$13(boolean z2) {
        this.r.onMp3PlaybackStateChanged(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyPlaybackStateChanged$4(boolean z2) {
        this.r.onPlaybackStateChanged(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyRecordingStateChanged$7(boolean z2) {
        this.r.onRecordingStateChanged(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProcessedAudioData$3(byte[] bArr) {
        this.q.onAudioDataAvailableMain(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pauseMp3Playback$9() {
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.pausePlayback();
            this.j = false;
            notifyMp3PlaybackStateChanged(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeMp3Playback$10() {
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.resumePlayback();
            this.j = true;
            notifyMp3PlaybackStateChanged(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitoringTasks$0() {
        try {
            monitorPerformance();
        } catch (Exception e2) {
            b59.e(v, "Performance monitoring error: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitoringTasks$1() {
        try {
            watchdogCheck();
        } catch (Exception e2) {
            b59.e(v, "Watchdog check error: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopMp3Playback$11() {
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.shutdown();
            this.k = null;
            this.j = false;
            notifyMp3PlaybackStateChanged(false);
            b59.i(v, "MP3 playback stopped");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchAudioChannel$14(lka.d dVar) {
        try {
            this.k.switchToAudioMode(dVar);
            this.p = dVar;
            b59.i(v, "Audio channel switched to: " + dVar + " (module: " + this.o + wja.d);
            f fVar = this.r;
            if (fVar != null) {
                fVar.onAudioChannelChanged(dVar, this.o);
            }
        } catch (Exception e2) {
            b59.e(v, "Failed to switch audio channel: " + e2.getMessage());
            notifyError("Channel switch failed: " + e2.getMessage(), 1006);
        }
    }

    private void monitorPerformance() {
        this.g.addAndGet(30000L);
        Runtime runtime = Runtime.getRuntime();
        final long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        double dMaxMemory = (jFreeMemory / runtime.maxMemory()) * 100.0d;
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: w4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$monitorPerformance$2(jFreeMemory);
                }
            });
        }
        if (this.g.get() > 86400000) {
            b59.w(v, "Maximum continuous running time reached, performing soft restart");
            softRestart();
        }
        if (dMaxMemory > 80.0d) {
            b59.w(v, "High memory usage detected: " + String.format("%.1f", Double.valueOf(dMaxMemory)) + bj7.a);
            System.gc();
        }
    }

    private void notifyAutoRecovery(final String str, final int i) {
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: d5c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyAutoRecovery$6(str, i);
                }
            });
        }
    }

    private void notifyError(final String str, final int i) {
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: s4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyError$5(str, i);
                }
            });
        }
    }

    private void notifyMp3PlaybackStateChanged(final boolean z2) {
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: c5c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyMp3PlaybackStateChanged$13(z2);
                }
            });
        }
    }

    private void notifyPlaybackStateChanged(final boolean z2) {
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: z4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyPlaybackStateChanged$4(z2);
                }
            });
        }
    }

    private void notifyRecordingStateChanged(final boolean z2) {
        if (this.r != null) {
            this.h.post(new Runnable() { // from class: m4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyRecordingStateChanged$7(z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProcessedAudioData(final byte[] bArr) {
        if (this.q == null || bArr == null) {
            return;
        }
        this.u.set(System.currentTimeMillis());
        this.h.post(new Runnable() { // from class: v4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onProcessedAudioData$3(bArr);
            }
        });
        this.q.onAudioDataAvailable(bArr);
    }

    private void restartMp3Playback() {
        boolean z2 = this.j;
        stopMp3Playback();
        if (z2) {
            startMp3Playback();
            notifyAutoRecovery("MP3 Playback thread restarted", hhc.p1);
        }
    }

    private void restartPlayback() {
        boolean z2 = this.e;
        stopPlayback();
        stopMp3Playback();
        if (z2) {
            startPlayback();
            notifyAutoRecovery("Playback thread restarted", hhc.n1);
        }
    }

    private void restartRecording() {
        boolean z2 = this.f;
        stopRecording();
        if (z2) {
            startRecording();
            notifyAutoRecovery("Recording thread restarted", hhc.o1);
        }
    }

    private <T> T runOnMainThreadWithResult(Callable<T> callable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                return callable.call();
            } catch (Exception e2) {
                b59.e(v, "Error executing on main thread: " + e2.getMessage());
                return null;
            }
        }
        FutureTask futureTask = new FutureTask(callable);
        this.h.post(futureTask);
        try {
            return (T) futureTask.get(2L, TimeUnit.SECONDS);
        } catch (TimeoutException unused) {
            b59.e(v, "Timeout waiting for main thread execution");
            return null;
        } catch (Exception e3) {
            b59.e(v, "Error waiting for main thread execution: " + e3.getMessage());
            return null;
        }
    }

    private void softRestart() {
        boolean z2 = this.e;
        stopPlayback();
        if (z2) {
            startPlayback();
        }
        this.g.set(0L);
        notifyAutoRecovery("Soft restart completed due to long running time", 2001);
    }

    private void startMonitoringTasks() {
        ScheduledExecutorService scheduledExecutorService = this.i;
        Runnable runnable = new Runnable() { // from class: q4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startMonitoringTasks$0();
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledExecutorService.scheduleWithFixedDelay(runnable, 30000L, 30000L, timeUnit);
        this.i.scheduleWithFixedDelay(new Runnable() { // from class: r4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startMonitoringTasks$1();
            }
        }, 10000L, 10000L, timeUnit);
    }

    private void watchdogCheck() {
        jcd jcdVar;
        pd0 pd0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.e && jCurrentTimeMillis - this.t.get() > 60000 && (pd0Var = this.b) != null && !pd0Var.isAlive()) {
            b59.w(v, "Player thread appears to be stuck, restarting...");
            restartPlayback();
        }
        if (!this.f || jCurrentTimeMillis - this.u.get() <= 60000 || (jcdVar = this.c) == null || jcdVar.isAlive()) {
            return;
        }
        b59.w(v, "Recording thread appears to be stuck, restarting...");
        restartRecording();
    }

    public void addAudioData(byte[] bArr) {
        pd0 pd0Var;
        if (!this.e || (pd0Var = this.b) == null || bArr == null || bArr.length <= 0) {
            return;
        }
        pd0Var.addAudioData(bArr);
        this.t.set(System.currentTimeMillis());
    }

    @tpb(markerClass = {f4h.class})
    public void addMp3AudioData(final byte[] bArr) {
        this.h.post(new Runnable() { // from class: o4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addMp3AudioData$8(bArr);
            }
        });
    }

    public void clearAudioQueue() {
        b59.i(v, "clearAudioQueue: clearAudioQueue  -----  1");
        if (this.b != null) {
            b59.i(v, "clearAudioQueue: clearAudioQueue  -----  2");
            this.b.clearAudioQueue();
        }
        if (this.k != null) {
            b59.i(v, "clearAudioQueue: mp3PlayerThread  -----  2");
            this.k.clearAudioQueue(true);
        }
    }

    public void clearMp3AudioQueue() {
        Handler handler = this.h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: b5c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$clearMp3AudioQueue$12();
                }
            });
        } else {
            b59.e(v, "mainHandler is null, cannot clear MP3 audio queue");
        }
    }

    public void confirmPreBufferAndPlay() {
        this.h.post(new Runnable() { // from class: l4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$confirmPreBufferAndPlay$17();
            }
        });
    }

    public void disablePreBufferMode() {
        this.h.post(new Runnable() { // from class: y4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$disablePreBufferMode$16();
            }
        });
    }

    public void enablePreBufferMode() {
        this.h.post(new Runnable() { // from class: p4c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$enablePreBufferMode$15();
            }
        });
    }

    public d getCurrentActiveModule() {
        return this.o;
    }

    public lka.d getCurrentChannelMode() {
        return this.p;
    }

    @tpb(markerClass = {f4h.class})
    public int getMp3QueueSize() {
        lka lkaVar = this.k;
        if (lkaVar != null) {
            return lkaVar.getQueueSize();
        }
        return 0;
    }

    public long getRunningTime() {
        return this.g.get();
    }

    public void initialize(Context context) {
        initialize(context, 16000, false);
    }

    public boolean isInitialized() {
        return this.d;
    }

    public boolean isMp3Playing() {
        return this.j;
    }

    @tpb(markerClass = {f4h.class})
    public Boolean isMp3SoundPlaying() {
        lka lkaVar = this.k;
        return Boolean.valueOf(lkaVar != null && lkaVar.isSoundPlaying().booleanValue());
    }

    public boolean isPlaying() {
        return this.e;
    }

    public boolean isRecording() {
        return this.f;
    }

    public Boolean isSoundPlaying() {
        try {
            if (this.a.equals(x)) {
                pd0 pd0Var = this.b;
                if (pd0Var != null) {
                    return pd0Var.isSoundPlaying();
                }
            } else if (this.k != null) {
                return (Boolean) runOnMainThreadWithResult(new b());
            }
            return Boolean.FALSE;
        } catch (Exception e2) {
            b59.e(v, e2.getMessage());
            return Boolean.FALSE;
        }
    }

    public void pauseMp3Playback() {
        Handler handler = this.h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: u4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$pauseMp3Playback$9();
                }
            });
        }
    }

    public void pausePlayback() {
        pd0 pd0Var;
        if (!this.e || (pd0Var = this.b) == null) {
            return;
        }
        pd0Var.pausePlayback();
        notifyPlaybackStateChanged(false);
    }

    public void pauseRecording() {
        jcd jcdVar;
        if (!this.f || (jcdVar = this.c) == null) {
            return;
        }
        jcdVar.pauseRecording();
        notifyRecordingStateChanged(false);
    }

    public void release() {
        ScheduledExecutorService scheduledExecutorService = this.i;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.i.shutdown();
            try {
                if (!this.i.awaitTermination(5L, TimeUnit.SECONDS)) {
                    this.i.shutdownNow();
                }
            } catch (InterruptedException unused) {
                this.i.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        stopPlayback();
    }

    public void resumeMp3Playback() {
        Handler handler = this.h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: a5c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$resumeMp3Playback$10();
                }
            });
        }
    }

    public void resumePlayback() {
        pd0 pd0Var;
        if (!this.e || (pd0Var = this.b) == null) {
            return;
        }
        pd0Var.resumePlayback();
        notifyPlaybackStateChanged(true);
    }

    public void resumeRecording() {
        jcd jcdVar;
        if (!this.f || (jcdVar = this.c) == null) {
            return;
        }
        jcdVar.resumeRecording();
        notifyRecordingStateChanged(true);
    }

    public void setAudioDataCallback(c cVar) {
        this.q = cVar;
    }

    public void setAudioPlayerTime(rc7 rc7Var) {
        if (this.a.equals(x)) {
            pd0 pd0Var = this.b;
            if (pd0Var != null) {
                pd0Var.setAudioPlayerTime(rc7Var);
                return;
            }
            return;
        }
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.setAudioPlayerTime(rc7Var);
        }
    }

    public void setCurrentActiveModule(d dVar) {
        this.o = dVar;
        b59.d(v, "Current active module set to: " + dVar);
        applyModuleChannelConfig();
    }

    public void setIsAudioEnd(boolean z2) {
        if (this.a.equals(x)) {
            pd0 pd0Var = this.b;
            if (pd0Var != null) {
                pd0Var.setIsAudioEnd(z2);
                return;
            }
            return;
        }
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.setIsAudioEnd(z2);
        }
    }

    public void setModuleChannelSwitchEnable(d dVar, boolean z2) {
        this.n.put(dVar, Boolean.valueOf(z2));
        b59.d(v, "Module " + dVar + " channel switch enable: " + z2);
        if (this.o == dVar) {
            applyModuleChannelConfig();
        }
    }

    public void setStateCallback(f fVar) {
        this.r = fVar;
    }

    public void setVolume(boolean z2) {
        y = z2;
        pd0 pd0Var = this.b;
        if (pd0Var != null) {
            pd0Var.setVolume(z2);
        }
        lka lkaVar = this.k;
        if (lkaVar != null) {
            lkaVar.setVolume(y);
        }
    }

    @tpb(markerClass = {f4h.class})
    public void startMp3Playback() {
        if (this.j) {
            return;
        }
        try {
            if (this.k == null) {
                Context context = this.m;
                if (context == null) {
                    throw new IllegalStateException("Context not initialized. Call initialize(Context) first.");
                }
                this.k = new lka(context);
                applyModuleChannelConfig();
            }
            this.j = true;
            this.l.set(System.currentTimeMillis());
            notifyMp3PlaybackStateChanged(true);
            b59.i(v, "MP3 playback started");
        } catch (Exception e2) {
            notifyError("Failed to start MP3 playback: " + e2.getMessage(), 1005);
        }
    }

    public void startPlayback() {
        if (this.e) {
            return;
        }
        try {
            this.a = x;
            if (this.b == null) {
                this.b = new pd0(this.s);
            }
            this.b.start();
            this.e = true;
            this.t.set(System.currentTimeMillis());
            notifyPlaybackStateChanged(true);
        } catch (Exception e2) {
            notifyError("Failed to start playback: " + e2.getMessage(), 1001);
        }
    }

    public void startRecording() {
        if (this.f) {
            return;
        }
        try {
            if (this.c == null) {
                this.c = new jcd(16000, new jcd.a() { // from class: n4c
                    @Override // jcd.a
                    public final void onAudioDataAvailable(byte[] bArr) {
                        this.a.onProcessedAudioData(bArr);
                    }
                });
            }
            this.c.start();
            this.f = true;
            this.u.set(System.currentTimeMillis());
            notifyRecordingStateChanged(true);
        } catch (Exception e2) {
            notifyError("Failed to start recording: " + e2.getMessage(), 1002);
        }
    }

    public void stopMp3Playback() {
        Handler handler = this.h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: t4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$stopMp3Playback$11();
                }
            });
        }
    }

    public void stopPlayback() {
        pd0 pd0Var;
        if (!this.e || (pd0Var = this.b) == null) {
            return;
        }
        pd0Var.shutdown();
        this.b = null;
        this.e = false;
        notifyPlaybackStateChanged(false);
    }

    public void stopRecording() {
        jcd jcdVar;
        if (!this.f || (jcdVar = this.c) == null) {
            return;
        }
        jcdVar.stopRecording();
        this.c = null;
        this.f = false;
        notifyRecordingStateChanged(false);
    }

    @tpb(markerClass = {f4h.class})
    public void switchAudioChannel(final lka.d dVar) {
        Boolean bool = this.n.get(this.o);
        if (bool == null || !bool.booleanValue()) {
            b59.w(v, "Audio channel switch is disabled for module: " + this.o);
            return;
        }
        if (this.k == null) {
            b59.w(v, "Mp3PlayerThread not initialized, cannot switch channel");
        } else {
            this.h.post(new Runnable() { // from class: x4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$switchAudioChannel$14(dVar);
                }
            });
        }
    }

    private e5c() {
        this.a = w;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = new AtomicLong(0L);
        this.j = false;
        this.l = new AtomicLong(System.currentTimeMillis());
        this.n = new a();
        this.o = d.DEFAULT;
        this.p = lka.d.EARPIECE;
        this.s = 16000;
        this.t = new AtomicLong(System.currentTimeMillis());
        this.u = new AtomicLong(System.currentTimeMillis());
    }

    public void initialize(Context context, int i, boolean z2) {
        if (this.d) {
            b59.w(v, "AECRecordManager is already initialized");
            return;
        }
        this.m = context.getApplicationContext();
        this.s = i;
        this.h = new Handler(Looper.getMainLooper());
        if (z2) {
            this.i = Executors.newSingleThreadScheduledExecutor();
            startMonitoringTasks();
        }
        this.d = true;
        b59.i(v, "AECRecordManager initialized successfully");
    }
}
