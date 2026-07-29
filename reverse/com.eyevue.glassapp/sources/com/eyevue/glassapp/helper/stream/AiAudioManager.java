package com.eyevue.glassapp.helper.stream;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import defpackage.b59;
import defpackage.bj7;
import defpackage.f4h;
import defpackage.hhc;
import defpackage.jcd;
import defpackage.pd0;
import defpackage.rc7;
import defpackage.tpb;
import defpackage.wja;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class AiAudioManager {
    private static final long MAX_CONTINUOUS_RUNNING_TIME_MS = 86400000;
    private static final long MONITOR_INTERVAL_MS = 30000;
    private static final String PLAY_AUDIO_TRACK = "audio_track";
    private static final String PLAY_MP3 = "mp3";
    public static boolean SOUND_VOLUME = false;
    private static final String TAG = "AiAudioManager";
    private static final long WATCHDOG_TIMEOUT_MS = 60000;
    private Context appContext;
    private AudioDataCallback audioDataCallback;
    private pd0 audioPlayerThread;
    private int audioSampleRate;
    private volatile AudioModule currentActiveModule;
    private AiMp3NewPlayerThread.AudioOutputMode currentChannelMode;
    private String currentPlay;
    private volatile boolean isInitialized;
    private volatile boolean isMp3Playing;
    private volatile boolean isPlaying;
    private volatile boolean isRecording;
    private final AtomicLong lastMp3PlayerActivity;
    private final AtomicLong lastPlayerActivity;
    private final AtomicLong lastRecorderActivity;
    private Handler mainHandler;
    private final Map<AudioModule, Boolean> moduleChannelSwitchEnable;
    private ScheduledExecutorService monitorScheduler;
    private AiMp3NewPlayerThread mp3PlayerThread;
    private jcd recordingThread;
    private final AtomicLong runningTime;
    private StateCallback stateCallback;

    public interface AudioDataCallback {
        void onAudioDataAvailable(byte[] processedAudioData);

        void onAudioDataAvailableMain(byte[] processedAudioData);
    }

    public enum AudioModule {
        TRANSLATE,
        VOICE_CALL,
        BACKGROUND,
        DEFAULT
    }

    public static class SingletonHolder {
        private static final AiAudioManager INSTANCE = new AiAudioManager();

        private SingletonHolder() {
        }
    }

    public interface StateCallback {
        void onAudioChannelChanged(AiMp3NewPlayerThread.AudioOutputMode mode, AudioModule module);

        void onAutoRecovery(String recoveryMessage, int recoveryCode);

        void onError(String errorMessage, int errorCode);

        void onMp3PlaybackStateChanged(boolean isMp3Playing);

        void onPerformanceMetrics(long runningTime, long memoryUsage);

        void onPlaybackStateChanged(boolean isPlaying);

        void onRecordingStateChanged(boolean isRecording);
    }

    @tpb(markerClass = {f4h.class})
    private void applyModuleChannelConfig() {
        if (this.mp3PlayerThread == null) {
            return;
        }
        Boolean bool = this.moduleChannelSwitchEnable.get(this.currentActiveModule);
        if (bool != null && bool.booleanValue()) {
            this.mp3PlayerThread.switchToAudioMode(this.currentChannelMode);
            b59.d(TAG, "Applied channel config for module " + this.currentActiveModule + ": " + this.currentChannelMode);
            return;
        }
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        AiMp3NewPlayerThread.AudioOutputMode audioOutputMode = AiMp3NewPlayerThread.AudioOutputMode.EARPIECE;
        aiMp3NewPlayerThread.switchToAudioMode(audioOutputMode);
        this.currentChannelMode = audioOutputMode;
        b59.d(TAG, "Module " + this.currentActiveModule + " channel switch disabled, reset to speaker");
    }

    public static AiAudioManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMp3AudioData$8(byte[] bArr) {
        AiMp3NewPlayerThread aiMp3NewPlayerThread;
        if (!this.isMp3Playing || (aiMp3NewPlayerThread = this.mp3PlayerThread) == null || bArr == null || bArr.length <= 0) {
            return;
        }
        aiMp3NewPlayerThread.addAudioData(bArr);
        this.lastMp3PlayerActivity.set(System.currentTimeMillis());
        b59.d(TAG, "MP3 data added to manager queue");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearMp3AudioQueue$12() {
        b59.i(TAG, "Clearing MP3 audio queue");
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.clearAudioQueue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$monitorPerformance$2(long j) {
        this.stateCallback.onPerformanceMetrics(this.runningTime.get(), j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAutoRecovery$6(String str, int i) {
        this.stateCallback.onAutoRecovery(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyError$5(String str, int i) {
        this.stateCallback.onError(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyMp3PlaybackStateChanged$13(boolean z) {
        this.stateCallback.onMp3PlaybackStateChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyPlaybackStateChanged$4(boolean z) {
        this.stateCallback.onPlaybackStateChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyRecordingStateChanged$7(boolean z) {
        this.stateCallback.onRecordingStateChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProcessedAudioData$3(byte[] bArr) {
        this.audioDataCallback.onAudioDataAvailableMain(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pauseMp3Playback$9() {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.pausePlayback();
            this.isMp3Playing = false;
            notifyMp3PlaybackStateChanged(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeMp3Playback$10() {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.resumePlayback();
            this.isMp3Playing = true;
            notifyMp3PlaybackStateChanged(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitoringTasks$0() {
        try {
            monitorPerformance();
        } catch (Exception e) {
            b59.e(TAG, "Performance monitoring error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitoringTasks$1() {
        try {
            watchdogCheck();
        } catch (Exception e) {
            b59.e(TAG, "Watchdog check error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopMp3Playback$11() {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.shutdown();
            this.mp3PlayerThread = null;
            this.isMp3Playing = false;
            notifyMp3PlaybackStateChanged(false);
            b59.i(TAG, "MP3 playback stopped");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchAudioChannel$14(AiMp3NewPlayerThread.AudioOutputMode audioOutputMode) {
        try {
            this.mp3PlayerThread.switchToAudioMode(audioOutputMode);
            this.currentChannelMode = audioOutputMode;
            b59.i(TAG, "Audio channel switched to: " + audioOutputMode + " (module: " + this.currentActiveModule + wja.d);
            StateCallback stateCallback = this.stateCallback;
            if (stateCallback != null) {
                stateCallback.onAudioChannelChanged(audioOutputMode, this.currentActiveModule);
            }
        } catch (Exception e) {
            b59.e(TAG, "Failed to switch audio channel: " + e.getMessage());
            notifyError("Channel switch failed: " + e.getMessage(), 1006);
        }
    }

    private void monitorPerformance() {
        this.runningTime.addAndGet(30000L);
        Runtime runtime = Runtime.getRuntime();
        final long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        double dMaxMemory = (jFreeMemory / runtime.maxMemory()) * 100.0d;
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: mj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$monitorPerformance$2(jFreeMemory);
                }
            });
        }
        if (this.runningTime.get() > 86400000) {
            b59.w(TAG, "Maximum continuous running time reached, performing soft restart");
            softRestart();
        }
        if (dMaxMemory > 80.0d) {
            b59.w(TAG, "High memory usage detected: " + String.format("%.1f", Double.valueOf(dMaxMemory)) + bj7.a);
            System.gc();
        }
    }

    private void notifyAutoRecovery(final String recoveryMessage, final int recoveryCode) {
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: wj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyAutoRecovery$6(recoveryMessage, recoveryCode);
                }
            });
        }
    }

    private void notifyError(final String errorMessage, final int errorCode) {
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: lj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyError$5(errorMessage, errorCode);
                }
            });
        }
    }

    private void notifyMp3PlaybackStateChanged(final boolean isMp3Playing) {
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: pj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyMp3PlaybackStateChanged$13(isMp3Playing);
                }
            });
        }
    }

    private void notifyPlaybackStateChanged(final boolean isPlaying) {
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: nj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyPlaybackStateChanged$4(isPlaying);
                }
            });
        }
    }

    private void notifyRecordingStateChanged(final boolean isRecording) {
        if (this.stateCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: oj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyRecordingStateChanged$7(isRecording);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProcessedAudioData(final byte[] processedAudioData) {
        if (this.audioDataCallback == null || processedAudioData == null) {
            return;
        }
        this.lastRecorderActivity.set(System.currentTimeMillis());
        this.mainHandler.post(new Runnable() { // from class: tj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onProcessedAudioData$3(processedAudioData);
            }
        });
        this.audioDataCallback.onAudioDataAvailable(processedAudioData);
    }

    private void restartMp3Playback() {
        boolean z = this.isMp3Playing;
        stopMp3Playback();
        if (z) {
            startMp3Playback();
            notifyAutoRecovery("MP3 Playback thread restarted", hhc.p1);
        }
    }

    private void restartPlayback() {
        boolean z = this.isPlaying;
        stopPlayback();
        stopMp3Playback();
        if (z) {
            startPlayback();
            notifyAutoRecovery("Playback thread restarted", hhc.n1);
        }
    }

    private void restartRecording() {
        boolean z = this.isRecording;
        stopRecording();
        if (z) {
            startRecording();
            notifyAutoRecovery("Recording thread restarted", hhc.o1);
        }
    }

    private <T> T runOnMainThreadWithResult(Callable<T> callable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                return callable.call();
            } catch (Exception e) {
                b59.e(TAG, "Error executing on main thread: " + e.getMessage());
                return null;
            }
        }
        FutureTask futureTask = new FutureTask(callable);
        this.mainHandler.post(futureTask);
        try {
            return (T) futureTask.get(2L, TimeUnit.SECONDS);
        } catch (TimeoutException unused) {
            b59.e(TAG, "Timeout waiting for main thread execution");
            return null;
        } catch (Exception e2) {
            b59.e(TAG, "Error waiting for main thread execution: " + e2.getMessage());
            return null;
        }
    }

    private void softRestart() {
        boolean z = this.isPlaying;
        stopPlayback();
        if (z) {
            startPlayback();
        }
        this.runningTime.set(0L);
        notifyAutoRecovery("Soft restart completed due to long running time", 2001);
    }

    private void startMonitoringTasks() {
        ScheduledExecutorService scheduledExecutorService = this.monitorScheduler;
        Runnable runnable = new Runnable() { // from class: jj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startMonitoringTasks$0();
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledExecutorService.scheduleWithFixedDelay(runnable, 30000L, 30000L, timeUnit);
        this.monitorScheduler.scheduleWithFixedDelay(new Runnable() { // from class: kj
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
        if (this.isPlaying && jCurrentTimeMillis - this.lastPlayerActivity.get() > 60000 && (pd0Var = this.audioPlayerThread) != null && !pd0Var.isAlive()) {
            b59.w(TAG, "Player thread appears to be stuck, restarting...");
            restartPlayback();
        }
        if (!this.isRecording || jCurrentTimeMillis - this.lastRecorderActivity.get() <= 60000 || (jcdVar = this.recordingThread) == null || jcdVar.isAlive()) {
            return;
        }
        b59.w(TAG, "Recording thread appears to be stuck, restarting...");
        restartRecording();
    }

    public void addAudioData(byte[] audioData) {
        pd0 pd0Var;
        if (!this.isPlaying || (pd0Var = this.audioPlayerThread) == null || audioData == null || audioData.length <= 0) {
            return;
        }
        pd0Var.addAudioData(audioData);
        this.lastPlayerActivity.set(System.currentTimeMillis());
    }

    @tpb(markerClass = {f4h.class})
    public void addMp3AudioData(final byte[] mp3Data) {
        this.mainHandler.post(new Runnable() { // from class: uj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addMp3AudioData$8(mp3Data);
            }
        });
    }

    public void clearAudioQueue() {
        b59.i(TAG, "clearAudioQueue: clearAudioQueue  -----  1");
        if (this.audioPlayerThread != null) {
            b59.i(TAG, "clearAudioQueue: clearAudioQueue  -----  2");
            this.audioPlayerThread.clearAudioQueue();
        }
        if (this.mp3PlayerThread != null) {
            b59.i(TAG, "clearAudioQueue: mp3PlayerThread  -----  2");
            this.mp3PlayerThread.clearAudioQueue(true);
        }
    }

    public void clearMp3AudioQueue() {
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: qj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$clearMp3AudioQueue$12();
                }
            });
        } else {
            b59.e(TAG, "mainHandler is null, cannot clear MP3 audio queue");
        }
    }

    public AudioModule getCurrentActiveModule() {
        return this.currentActiveModule;
    }

    public AiMp3NewPlayerThread.AudioOutputMode getCurrentChannelMode() {
        return this.currentChannelMode;
    }

    @tpb(markerClass = {f4h.class})
    public int getMp3QueueSize() {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            return aiMp3NewPlayerThread.getQueueSize();
        }
        return 0;
    }

    public long getRunningTime() {
        return this.runningTime.get();
    }

    public void initialize(Context context) {
        initialize(context, 16000, false);
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public boolean isMp3Playing() {
        return this.isMp3Playing;
    }

    @tpb(markerClass = {f4h.class})
    public Boolean isMp3SoundPlaying() {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        return Boolean.valueOf(aiMp3NewPlayerThread != null && aiMp3NewPlayerThread.isSoundPlaying().booleanValue());
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    public boolean isRecording() {
        return this.isRecording;
    }

    public Boolean isSoundPlaying() {
        try {
            if (this.currentPlay.equals("audio_track")) {
                pd0 pd0Var = this.audioPlayerThread;
                if (pd0Var != null) {
                    return pd0Var.isSoundPlaying();
                }
            } else if (this.mp3PlayerThread != null) {
                return (Boolean) runOnMainThreadWithResult(new Callable<Boolean>() { // from class: com.eyevue.glassapp.helper.stream.AiAudioManager.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public Boolean call() throws Exception {
                        return AiAudioManager.this.mp3PlayerThread.isSoundPlaying();
                    }
                });
            }
            return Boolean.FALSE;
        } catch (Exception e) {
            b59.e(TAG, e.getMessage());
            return Boolean.FALSE;
        }
    }

    public void pauseMp3Playback() {
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: sj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$pauseMp3Playback$9();
                }
            });
        }
    }

    public void pausePlayback() {
        pd0 pd0Var;
        if (!this.isPlaying || (pd0Var = this.audioPlayerThread) == null) {
            return;
        }
        pd0Var.pausePlayback();
        notifyPlaybackStateChanged(false);
    }

    public void pauseRecording() {
        jcd jcdVar;
        if (!this.isRecording || (jcdVar = this.recordingThread) == null) {
            return;
        }
        jcdVar.pauseRecording();
        notifyRecordingStateChanged(false);
    }

    public void release() {
        ScheduledExecutorService scheduledExecutorService = this.monitorScheduler;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.monitorScheduler.shutdown();
            try {
                if (!this.monitorScheduler.awaitTermination(5L, TimeUnit.SECONDS)) {
                    this.monitorScheduler.shutdownNow();
                }
            } catch (InterruptedException unused) {
                this.monitorScheduler.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        stopPlayback();
    }

    public void resumeMp3Playback() {
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: rj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$resumeMp3Playback$10();
                }
            });
        }
    }

    public void resumePlayback() {
        pd0 pd0Var;
        if (!this.isPlaying || (pd0Var = this.audioPlayerThread) == null) {
            return;
        }
        pd0Var.resumePlayback();
        notifyPlaybackStateChanged(true);
    }

    public void resumeRecording() {
        jcd jcdVar;
        if (!this.isRecording || (jcdVar = this.recordingThread) == null) {
            return;
        }
        jcdVar.resumeRecording();
        notifyRecordingStateChanged(true);
    }

    public void setAudioDataCallback(AudioDataCallback callback) {
        this.audioDataCallback = callback;
    }

    public void setAudioPlayerTime(rc7 audioPlayerTime) {
        if (this.currentPlay.equals("audio_track")) {
            pd0 pd0Var = this.audioPlayerThread;
            if (pd0Var != null) {
                pd0Var.setAudioPlayerTime(audioPlayerTime);
                return;
            }
            return;
        }
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.setAudioPlayerTime(audioPlayerTime);
        }
    }

    public void setCurrentActiveModule(AudioModule module) {
        this.currentActiveModule = module;
        b59.d(TAG, "Current active module set to: " + module);
        applyModuleChannelConfig();
    }

    public void setIsAudioEnd(boolean isAudioEnd) {
        if (this.currentPlay.equals("audio_track")) {
            pd0 pd0Var = this.audioPlayerThread;
            if (pd0Var != null) {
                pd0Var.setIsAudioEnd(isAudioEnd);
                return;
            }
            return;
        }
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.setIsAudioEnd(isAudioEnd);
        }
    }

    public void setIsMp3AudioEnd(boolean isAudioEnd) {
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.setIsAudioEnd(isAudioEnd);
        }
    }

    public void setModuleChannelSwitchEnable(AudioModule module, boolean enable) {
        this.moduleChannelSwitchEnable.put(module, Boolean.valueOf(enable));
        b59.d(TAG, "Module " + module + " channel switch enable: " + enable);
        if (this.currentActiveModule == module) {
            applyModuleChannelConfig();
        }
    }

    public void setStateCallback(StateCallback callback) {
        this.stateCallback = callback;
    }

    public void setVolume(boolean volume) {
        SOUND_VOLUME = volume;
        pd0 pd0Var = this.audioPlayerThread;
        if (pd0Var != null) {
            pd0Var.setVolume(volume);
        }
        AiMp3NewPlayerThread aiMp3NewPlayerThread = this.mp3PlayerThread;
        if (aiMp3NewPlayerThread != null) {
            aiMp3NewPlayerThread.setVolume(SOUND_VOLUME);
        }
    }

    @tpb(markerClass = {f4h.class})
    public void startMp3Playback() {
        if (this.isMp3Playing) {
            return;
        }
        try {
            if (this.mp3PlayerThread == null) {
                Context context = this.appContext;
                if (context == null) {
                    throw new IllegalStateException("Context not initialized. Call initialize(Context) first.");
                }
                this.mp3PlayerThread = new AiMp3NewPlayerThread(context);
                applyModuleChannelConfig();
            }
            this.isMp3Playing = true;
            this.lastMp3PlayerActivity.set(System.currentTimeMillis());
            notifyMp3PlaybackStateChanged(true);
            b59.i(TAG, "MP3 playback started");
        } catch (Exception e) {
            notifyError("Failed to start MP3 playback: " + e.getMessage(), 1005);
        }
    }

    public void startPlayback() {
        if (this.isPlaying) {
            return;
        }
        try {
            this.currentPlay = "audio_track";
            if (this.audioPlayerThread == null) {
                this.audioPlayerThread = new pd0(this.audioSampleRate);
            }
            this.audioPlayerThread.start();
            this.isPlaying = true;
            this.lastPlayerActivity.set(System.currentTimeMillis());
            notifyPlaybackStateChanged(true);
        } catch (Exception e) {
            notifyError("Failed to start playback: " + e.getMessage(), 1001);
        }
    }

    public void startRecording() {
        if (this.isRecording) {
            return;
        }
        try {
            if (this.recordingThread == null) {
                this.recordingThread = new jcd(16000, new jcd.a() { // from class: vj
                    @Override // jcd.a
                    public final void onAudioDataAvailable(byte[] bArr) {
                        this.a.onProcessedAudioData(bArr);
                    }
                });
            }
            this.recordingThread.start();
            this.isRecording = true;
            this.lastRecorderActivity.set(System.currentTimeMillis());
            notifyRecordingStateChanged(true);
        } catch (Exception e) {
            notifyError("Failed to start recording: " + e.getMessage(), 1002);
        }
    }

    public void stopMp3Playback() {
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: hj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$stopMp3Playback$11();
                }
            });
        }
    }

    public void stopPlayback() {
        pd0 pd0Var;
        if (!this.isPlaying || (pd0Var = this.audioPlayerThread) == null) {
            return;
        }
        pd0Var.shutdown();
        this.audioPlayerThread = null;
        this.isPlaying = false;
        notifyPlaybackStateChanged(false);
    }

    public void stopRecording() {
        jcd jcdVar;
        if (!this.isRecording || (jcdVar = this.recordingThread) == null) {
            return;
        }
        jcdVar.stopRecording();
        this.recordingThread = null;
        this.isRecording = false;
        notifyRecordingStateChanged(false);
    }

    @tpb(markerClass = {f4h.class})
    public void switchAudioChannel(final AiMp3NewPlayerThread.AudioOutputMode mode) {
        Boolean bool = this.moduleChannelSwitchEnable.get(this.currentActiveModule);
        if (bool == null || !bool.booleanValue()) {
            b59.w(TAG, "Audio channel switch is disabled for module: " + this.currentActiveModule);
            return;
        }
        if (this.mp3PlayerThread == null) {
            b59.w(TAG, "Mp3PlayerThread not initialized, cannot switch channel");
        } else {
            this.mainHandler.post(new Runnable() { // from class: ij
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$switchAudioChannel$14(mode);
                }
            });
        }
    }

    private AiAudioManager() {
        this.currentPlay = "mp3";
        this.isInitialized = false;
        this.isPlaying = false;
        this.isRecording = false;
        this.runningTime = new AtomicLong(0L);
        this.isMp3Playing = false;
        this.lastMp3PlayerActivity = new AtomicLong(System.currentTimeMillis());
        this.moduleChannelSwitchEnable = new HashMap<AudioModule, Boolean>() { // from class: com.eyevue.glassapp.helper.stream.AiAudioManager.1
            {
                AudioModule audioModule = AudioModule.TRANSLATE;
                Boolean bool = Boolean.TRUE;
                put(audioModule, bool);
                put(AudioModule.VOICE_CALL, bool);
                AudioModule audioModule2 = AudioModule.BACKGROUND;
                Boolean bool2 = Boolean.FALSE;
                put(audioModule2, bool2);
                put(AudioModule.DEFAULT, bool2);
            }
        };
        this.currentActiveModule = AudioModule.DEFAULT;
        this.currentChannelMode = AiMp3NewPlayerThread.AudioOutputMode.EARPIECE;
        this.audioSampleRate = 16000;
        this.lastPlayerActivity = new AtomicLong(System.currentTimeMillis());
        this.lastRecorderActivity = new AtomicLong(System.currentTimeMillis());
    }

    public void initialize(Context context, int audioSampleRate, boolean startMonitoringTasks) {
        if (this.isInitialized) {
            b59.w(TAG, "AECRecordManager is already initialized");
            return;
        }
        this.appContext = context.getApplicationContext();
        this.audioSampleRate = audioSampleRate;
        this.mainHandler = new Handler(Looper.getMainLooper());
        if (startMonitoringTasks) {
            this.monitorScheduler = Executors.newSingleThreadScheduledExecutor();
            startMonitoringTasks();
        }
        this.isInitialized = true;
        b59.i(TAG, "AECRecordManager initialized successfully");
    }
}
