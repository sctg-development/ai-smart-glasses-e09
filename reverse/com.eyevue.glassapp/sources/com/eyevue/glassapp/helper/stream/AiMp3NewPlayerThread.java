package com.eyevue.glassapp.helper.stream;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.e;
import com.eyevue.glassapp.helper.stream.AiMp3NewPlayerThread;
import defpackage.b59;
import defpackage.dc0;
import defpackage.dxc;
import defpackage.e5c;
import defpackage.h1a;
import defpackage.hfa;
import defpackage.hg3;
import defpackage.hhc;
import defpackage.jka;
import defpackage.nrf;
import defpackage.p85;
import defpackage.rc4;
import defpackage.rc7;
import defpackage.u85;
import defpackage.yhc;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class AiMp3NewPlayerThread {
    private static final long END_FALLBACK_CHECK_DELAY_MS = 150;
    private static final long END_FALLBACK_MIN_BUFFER_REMAINING_MS = 200;
    private static final int END_FALLBACK_REQUIRED_STABLE_CHECKS = 3;
    private static final String TAG = "Mp3NewPlayerThread";
    private AudioManager audioManager;
    private rc7 audioPlayerTime;
    private final Context context;
    private Mp3NewStreamDataSource dataSource;
    private ExoPlayer exoPlayer;

    @nrf({"UnsafeOptInUsageError"})
    private dxc.b mediaSourceFactory;
    private AudioOutputMode currentAudioMode = AudioOutputMode.SPEAKER;
    private volatile PlayerState currentState = PlayerState.IDLE;
    private final LinkedBlockingQueue<byte[]> audioQueue = new LinkedBlockingQueue<>();
    private boolean isAudioEnd = false;
    private final LinkedBlockingQueue<byte[]> preBufferQueue = new LinkedBlockingQueue<>();
    private volatile boolean isPreBufferMode = false;
    private volatile long preBufferTotalBytes = 0;
    private volatile boolean playEndNotified = false;
    private int endFallbackStableCheckCount = 0;
    private final Runnable audioEndFallbackRunnable = new Runnable() { // from class: com.eyevue.glassapp.helper.stream.AiMp3NewPlayerThread.1
        @Override // java.lang.Runnable
        public void run() {
            AiMp3NewPlayerThread.this.checkAndNotifyPlaybackEnded();
        }
    };
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    public enum AudioOutputMode {
        SPEAKER,
        EARPIECE
    }

    public enum PlayerState {
        IDLE,
        INITIALIZING,
        READY,
        PLAYING,
        BUFFERING,
        ERROR,
        SHUTDOWN
    }

    public AiMp3NewPlayerThread(Context context) {
        this.context = context.getApplicationContext();
        this.audioManager = (AudioManager) context.getSystemService("audio");
        initializePlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndNotifyPlaybackEnded() {
        if (this.exoPlayer == null || this.dataSource == null || this.playEndNotified || this.currentState == PlayerState.SHUTDOWN) {
            return;
        }
        if (!this.dataSource.isStreamEnded() || this.dataSource.hasPendingData()) {
            this.endFallbackStableCheckCount = 0;
            scheduleEndFallbackCheck();
            return;
        }
        if (this.exoPlayer.getPlaybackState() == 4) {
            handlePlaybackEnded("fallbackStateEnded");
            return;
        }
        int playbackState = this.exoPlayer.getPlaybackState();
        if (this.exoPlayer.isPlaying() || !this.exoPlayer.getPlayWhenReady() || this.exoPlayer.getPlaybackSuppressionReason() != 0 || playbackState == 2) {
            this.endFallbackStableCheckCount = 0;
            scheduleEndFallbackCheck();
            return;
        }
        if (this.exoPlayer.getBufferedPosition() - this.exoPlayer.getCurrentPosition() > 200) {
            this.endFallbackStableCheckCount = 0;
            scheduleEndFallbackCheck();
            return;
        }
        int i = this.endFallbackStableCheckCount + 1;
        this.endFallbackStableCheckCount = i;
        if (i >= 3) {
            b59.w("Mp3NewPlayerThread", "MP3 Player did not enter STATE_ENDED, notify end by fallback. playbackState: " + playbackState);
            handlePlaybackEnded("fallback");
            return;
        }
        b59.d("Mp3NewPlayerThread", "MP3 Player end fallback stable check: " + this.endFallbackStableCheckCount + rc4.b + "3, playbackState: " + playbackState);
        scheduleEndFallbackCheck();
    }

    @nrf({"UnsafeOptInUsageError"})
    private void clearAndPrepare() {
        Mp3NewStreamDataSource mp3NewStreamDataSource = this.dataSource;
        if (mp3NewStreamDataSource != null) {
            mp3NewStreamDataSource.resetStreamEnded();
        }
        dxc dxcVarCreateMediaSource = this.mediaSourceFactory.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build());
        this.exoPlayer.clearMediaItems();
        this.exoPlayer.setMediaSource(dxcVarCreateMediaSource);
        this.exoPlayer.prepare();
    }

    private dc0 createAudioAttributes(AudioOutputMode mode) {
        dc0.e eVar = new dc0.e();
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            eVar.setUsage(2).setContentType(1);
        }
        return eVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePlaybackEnded(String reason) {
        if (this.playEndNotified) {
            return;
        }
        this.playEndNotified = true;
        this.endFallbackStableCheckCount = 0;
        this.mainHandler.removeCallbacks(this.audioEndFallbackRunnable);
        b59.d("Mp3NewPlayerThread", "MP3 Player playback ended, reason: " + reason);
        rc7 rc7Var = this.audioPlayerTime;
        if (rc7Var != null) {
            rc7Var.audioPlayEnd();
        }
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.exoPlayer.seekTo(0L);
        }
    }

    @nrf({"UnsafeOptInUsageError"})
    private void initializePlayer() {
        try {
            this.currentState = PlayerState.INITIALIZING;
            this.dataSource = new Mp3NewStreamDataSource(this.audioQueue);
            this.mediaSourceFactory = new dxc.b(new hg3.a() { // from class: com.eyevue.glassapp.helper.stream.AiMp3NewPlayerThread.2
                @Override // hg3.a
                @nrf({"UnsafeOptInUsageError"})
                public hg3 createDataSource() {
                    return AiMp3NewPlayerThread.this.dataSource;
                }
            }, new u85() { // from class: wk
                @Override // defpackage.u85
                public final p85[] createExtractors() {
                    return AiMp3NewPlayerThread.lambda$initializePlayer$0();
                }
            });
            this.exoPlayer = new ExoPlayer.b(this.context).setLoadControl(new e.b().setBufferDurationsMs(100, 1000, 100, 80).setTargetBufferBytes(-1).setPrioritizeTimeOverSizeThresholds(true).setBackBuffer(0, false).build()).build();
            this.exoPlayer.setAudioAttributes(createAudioAttributes(this.currentAudioMode), true);
            this.exoPlayer.setHandleAudioBecomingNoisy(true);
            setVolume(e5c.y);
            this.exoPlayer.addListener(new yhc.g() { // from class: com.eyevue.glassapp.helper.stream.AiMp3NewPlayerThread.3
                @Override // yhc.g
                public void onIsPlayingChanged(boolean playing) {
                    int playbackSuppressionReason;
                    b59.d("Mp3NewPlayerThread", " MP3 Player isPlaying changed: " + playing);
                    if (playing && AiMp3NewPlayerThread.this.currentState == PlayerState.READY) {
                        AiMp3NewPlayerThread.this.currentState = PlayerState.PLAYING;
                    } else if (!playing && AiMp3NewPlayerThread.this.currentState == PlayerState.PLAYING) {
                        AiMp3NewPlayerThread.this.currentState = PlayerState.READY;
                    }
                    if (AiMp3NewPlayerThread.this.audioPlayerTime != null) {
                        AiMp3NewPlayerThread.this.audioPlayerTime.onPlayingChanged(playing);
                    }
                    if (!playing && (playbackSuppressionReason = AiMp3NewPlayerThread.this.exoPlayer.getPlaybackSuppressionReason()) != 0) {
                        b59.d("Mp3NewPlayerThread", " MP3 Player isPlaying playbackSuppressionReason: " + playbackSuppressionReason);
                        if (AiMp3NewPlayerThread.this.audioPlayerTime != null) {
                            AiMp3NewPlayerThread.this.audioPlayerTime.onPlaybackIsSuppressed();
                        }
                    }
                    AiMp3NewPlayerThread.this.notifyStateChanged();
                }

                @Override // yhc.g
                public void onPlayWhenReadyChanged(boolean playWhenReady, int reason) {
                    if (reason == 2) {
                        b59.e("Mp3NewPlayerThread", "播放被暂停：音频焦点已被其他应用占用");
                        if (AiMp3NewPlayerThread.this.audioPlayerTime != null) {
                            AiMp3NewPlayerThread.this.audioPlayerTime.onPlaybackAudioFocusLoss();
                        }
                    }
                }

                @Override // yhc.g
                public void onPlaybackStateChanged(int playbackState) {
                    b59.d("Mp3NewPlayerThread", "Playback state changed: " + playbackState);
                    if (playbackState == 1) {
                        b59.d("Mp3NewPlayerThread", "MP3 Player idle");
                        AiMp3NewPlayerThread.this.currentState = PlayerState.IDLE;
                    } else if (playbackState == 2) {
                        b59.d("Mp3NewPlayerThread", "MP3 Player buffering");
                        AiMp3NewPlayerThread.this.currentState = PlayerState.BUFFERING;
                    } else if (playbackState == 3) {
                        b59.d("Mp3NewPlayerThread", "MP3 Player ready");
                        AiMp3NewPlayerThread.this.currentState = PlayerState.READY;
                        AiMp3NewPlayerThread.this.startPlayback();
                    } else if (playbackState == 4) {
                        AiMp3NewPlayerThread.this.handlePlaybackEnded("stateEnded");
                    }
                    AiMp3NewPlayerThread.this.notifyStateChanged();
                }

                @Override // yhc.g
                public void onPlayerError(hhc error) {
                    b59.e("Mp3NewPlayerThread", "MP3 Player error: " + error.getMessage() + ", errorCode: " + error.a);
                    AiMp3NewPlayerThread.this.currentState = PlayerState.ERROR;
                    if (error.a == 3003) {
                        AiMp3NewPlayerThread.this.reseatMediaSource();
                    }
                    AiMp3NewPlayerThread.this.notifyStateChanged();
                }
            });
            this.exoPlayer.setMediaSource(this.mediaSourceFactory.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build()));
            this.exoPlayer.prepare();
            b59.i("Mp3NewPlayerThread", "MP3 player initialized successfully");
        } catch (Exception e) {
            b59.e("Mp3NewPlayerThread", "Failed to initialize MP3 player: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$initializePlayer$0() {
        return new p85[]{new jka(1)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStateChanged() {
        b59.d("Mp3NewPlayerThread", "Player state changed to: " + this.currentState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"UnsafeOptInUsageError"})
    public void reseatMediaSource() {
        this.playEndNotified = false;
        this.endFallbackStableCheckCount = 0;
        this.mainHandler.removeCallbacks(this.audioEndFallbackRunnable);
        Mp3NewStreamDataSource mp3NewStreamDataSource = this.dataSource;
        if (mp3NewStreamDataSource != null) {
            mp3NewStreamDataSource.resetStreamEnded();
        }
        dxc dxcVarCreateMediaSource = this.mediaSourceFactory.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build());
        this.exoPlayer.clearMediaItems();
        this.exoPlayer.setMediaSource(dxcVarCreateMediaSource);
        this.exoPlayer.prepare();
    }

    private void scheduleEndFallbackCheck() {
        Handler handler = this.mainHandler;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.audioEndFallbackRunnable);
        this.mainHandler.postDelayed(this.audioEndFallbackRunnable, 150L);
    }

    public void addAudioData(byte[] audioData) {
        if (audioData == null || audioData.length <= 0) {
            return;
        }
        if (this.currentState == PlayerState.PLAYING || this.currentState == PlayerState.READY || this.currentState == PlayerState.BUFFERING) {
            if (!this.isPreBufferMode) {
                if (!this.audioQueue.offer(audioData)) {
                    b59.w("Mp3NewPlayerThread", "MP3 queue full, data discarded");
                    return;
                }
                b59.d("Mp3NewPlayerThread", "MP3 data added to queue, size: " + audioData.length + " bytes, queue size: " + this.audioQueue.size() + ", state: " + this.currentState);
                return;
            }
            if (!this.preBufferQueue.offer(audioData)) {
                b59.w("Mp3NewPlayerThread", "MP3 pre-buffer queue full, data discarded");
                return;
            }
            this.preBufferTotalBytes += (long) audioData.length;
            b59.d("Mp3NewPlayerThread", "MP3 data added to PRE-BUFFER queue, size: " + audioData.length + " bytes, pre-buffer queue size: " + this.preBufferQueue.size() + ", total bytes: " + this.preBufferTotalBytes);
        }
    }

    public void cancelPreBuffer() {
        if (this.isPreBufferMode) {
            int size = this.preBufferQueue.size();
            this.preBufferQueue.clear();
            this.isPreBufferMode = false;
            this.preBufferTotalBytes = 0L;
            b59.i("Mp3NewPlayerThread", "Pre-buffer cancelled. Cleared " + size + " chunks");
        }
    }

    @nrf({"UnsafeOptInUsageError"})
    public void clearAudioQueue(boolean isReCreateMediaSource) {
        pausePlayback();
        this.audioQueue.clear();
        this.isAudioEnd = false;
        this.playEndNotified = false;
        this.endFallbackStableCheckCount = 0;
        this.mainHandler.removeCallbacks(this.audioEndFallbackRunnable);
        b59.i("Mp3NewPlayerThread", "MP3 audio queue cleared, state: " + this.currentState);
    }

    public void confirmPreBufferAndPlay() {
        if (!this.isPreBufferMode || this.preBufferQueue.isEmpty()) {
            b59.w("Mp3NewPlayerThread", "No pre-buffered data to play or not in pre-buffer mode");
            this.isPreBufferMode = false;
            this.preBufferTotalBytes = 0L;
            return;
        }
        int i = 0;
        while (true) {
            try {
                byte[] bArrPoll = this.preBufferQueue.poll();
                if (bArrPoll == null) {
                    b59.i("Mp3NewPlayerThread", "Pre-buffer confirmed. Transferred " + i + " chunks, " + this.preBufferTotalBytes + " bytes to play queue");
                    this.isPreBufferMode = false;
                    this.preBufferTotalBytes = 0L;
                    return;
                }
                this.audioQueue.offer(bArrPoll);
                i++;
            } catch (Exception e) {
                b59.e("Mp3NewPlayerThread", "Error confirming pre-buffer: " + e.getMessage());
                return;
            }
        }
    }

    public void disablePreBufferMode() {
        this.isPreBufferMode = false;
        this.preBufferQueue.clear();
        this.preBufferTotalBytes = 0L;
        b59.i("Mp3NewPlayerThread", "Pre-buffer mode disable");
    }

    public void enablePreBufferMode() {
        this.isPreBufferMode = true;
        this.preBufferQueue.clear();
        this.preBufferTotalBytes = 0L;
        b59.i("Mp3NewPlayerThread", "Pre-buffer mode enabled");
    }

    public AudioOutputMode getCurrentAudioMode() {
        return this.currentAudioMode;
    }

    public PlayerState getCurrentState() {
        return this.currentState;
    }

    public int getPreBufferSize() {
        return this.preBufferQueue.size();
    }

    public long getPreBufferTotalBytes() {
        return this.preBufferTotalBytes;
    }

    public int getQueueSize() {
        return this.audioQueue.size();
    }

    public boolean isPlayerReady() {
        ExoPlayer exoPlayer = this.exoPlayer;
        return exoPlayer != null && exoPlayer.getPlayWhenReady();
    }

    public boolean isPreBufferMode() {
        return this.isPreBufferMode;
    }

    public Boolean isSoundPlaying() {
        ExoPlayer exoPlayer = this.exoPlayer;
        return Boolean.valueOf(exoPlayer != null && exoPlayer.isPlaying());
    }

    public void pausePlayback() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            this.exoPlayer.stop();
            Mp3NewStreamDataSource mp3NewStreamDataSource = this.dataSource;
            if (mp3NewStreamDataSource != null) {
                mp3NewStreamDataSource.clearBuffer();
                this.dataSource.markStreamEnded();
            }
            b59.i("Mp3NewPlayerThread", "MP3 playback paused, state: " + this.currentState);
            notifyStateChanged();
        }
    }

    public void resumePlayback() {
        startPlayback();
    }

    public void setAudioPlayerTime(rc7 audioPlayerTime) {
        b59.d("Mp3NewPlayerThread", audioPlayerTime + " MP3 Player isPlaying changed:0000 ");
        this.audioPlayerTime = audioPlayerTime;
    }

    public void setIsAudioEnd(boolean isAudioEnd) {
        Mp3NewStreamDataSource mp3NewStreamDataSource;
        this.isAudioEnd = isAudioEnd;
        if (isAudioEnd && (mp3NewStreamDataSource = this.dataSource) != null) {
            mp3NewStreamDataSource.markStreamEnded();
            scheduleEndFallbackCheck();
        } else if (!isAudioEnd) {
            this.playEndNotified = false;
            this.endFallbackStableCheckCount = 0;
            this.mainHandler.removeCallbacks(this.audioEndFallbackRunnable);
            Mp3NewStreamDataSource mp3NewStreamDataSource2 = this.dataSource;
            if (mp3NewStreamDataSource2 != null) {
                mp3NewStreamDataSource2.resetStreamEnded();
            }
        }
        b59.d("Mp3NewPlayerThread", "MP3 audio end flag set to: " + isAudioEnd);
    }

    public void setVolume(boolean mute) {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            float f = mute ? 0.0f : 1.0f;
            exoPlayer.setVolume(f);
            b59.d("Mp3NewPlayerThread", "MP3 volume set to: " + f);
        }
    }

    public void shutdown() {
        this.currentState = PlayerState.SHUTDOWN;
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            try {
                audioManager.setMode(0);
                this.audioManager.setSpeakerphoneOn(true);
            } catch (Exception e) {
                b59.e("Mp3NewPlayerThread", "Failed to reset audio mode: " + e.getMessage());
            }
        }
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.exoPlayer.release();
            this.exoPlayer = null;
        }
        clearAudioQueue(false);
        b59.i("Mp3NewPlayerThread", "MP3 player shutdown completed");
    }

    public void startPlayback() {
        if (this.exoPlayer != null && this.currentState == PlayerState.READY) {
            this.exoPlayer.setPlayWhenReady(true);
            b59.i("Mp3NewPlayerThread", "MP3 playback started, state: " + this.currentState);
            notifyStateChanged();
            return;
        }
        if (this.exoPlayer != null && this.currentState == PlayerState.IDLE) {
            reseatMediaSource();
            return;
        }
        if (this.exoPlayer != null && this.currentState == PlayerState.INITIALIZING) {
            reseatMediaSource();
            return;
        }
        b59.w("Mp3NewPlayerThread", "Cannot start playback, current state: " + this.currentState);
    }

    public void switchToAudioMode(AudioOutputMode mode) {
        if (this.audioManager == null || this.exoPlayer == null) {
            b59.w("Mp3NewPlayerThread", "AudioManager/ExoPlayer not initialized, cannot switch mode");
            return;
        }
        this.currentAudioMode = mode;
        b59.d("Mp3NewPlayerThread", "Switching audio output mode to: " + mode);
        this.exoPlayer.setAudioAttributes(createAudioAttributes(mode), true);
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            try {
                this.audioManager.setSpeakerphoneOn(true);
                this.audioManager.setMode(3);
            } catch (Exception e) {
                b59.e("Mp3NewPlayerThread", "Force speaker error: " + e.getMessage());
            }
        } else if (iOrdinal == 1) {
            this.audioManager.setSpeakerphoneOn(false);
            this.audioManager.setMode(0);
        }
        b59.i("Mp3NewPlayerThread", "Audio output mode switched to: " + mode + ", speakerphone: " + this.audioManager.isSpeakerphoneOn());
        if (this.currentState == PlayerState.PLAYING) {
            this.exoPlayer.setPlayWhenReady(true);
        }
    }
}
