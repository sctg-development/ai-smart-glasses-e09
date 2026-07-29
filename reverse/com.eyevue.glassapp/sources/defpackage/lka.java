package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class lka {
    public static final String o = "Mp3NewPlayerThread";
    public ExoPlayer a;
    public mka b;

    @nrf({"UnsafeOptInUsageError"})
    public dxc.b c;
    public AudioManager d;
    public rc7 l;
    public final Context m;
    public d e = d.SPEAKER;
    public volatile e f = e.IDLE;
    public final LinkedBlockingQueue<byte[]> g = new LinkedBlockingQueue<>();
    public boolean h = false;
    public final LinkedBlockingQueue<byte[]> i = new LinkedBlockingQueue<>();
    public volatile boolean j = false;
    public volatile long k = 0;
    public Handler n = new Handler(Looper.getMainLooper());

    public class a implements hg3.a {
        public a() {
        }

        @Override // hg3.a
        @nrf({"UnsafeOptInUsageError"})
        public hg3 createDataSource() {
            return lka.this.b;
        }
    }

    public class b implements yhc.g {
        public b() {
        }

        @Override // yhc.g
        public void onIsPlayingChanged(boolean z) {
            int playbackSuppressionReason;
            b59.d(lka.o, " MP3 Player isPlaying changed: " + z);
            if (z && lka.this.f == e.READY) {
                lka.this.f = e.PLAYING;
            } else if (!z && lka.this.f == e.PLAYING) {
                lka.this.f = e.READY;
            }
            if (lka.this.l != null) {
                lka.this.l.onPlayingChanged(z);
            }
            if (!z && (playbackSuppressionReason = lka.this.a.getPlaybackSuppressionReason()) != 0) {
                b59.d(lka.o, " MP3 Player isPlaying playbackSuppressionReason: " + playbackSuppressionReason);
                if (lka.this.l != null) {
                    lka.this.l.onPlaybackIsSuppressed();
                }
            }
            lka.this.notifyStateChanged();
        }

        @Override // yhc.g
        public void onPlayWhenReadyChanged(boolean z, int i) {
            if (i == 2) {
                b59.e(lka.o, "播放被暂停：音频焦点已被其他应用占用");
                if (lka.this.l != null) {
                    lka.this.l.onPlaybackAudioFocusLoss();
                }
            }
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int i) {
            b59.d(lka.o, "Playback state changed: " + i);
            if (i == 1) {
                b59.d(lka.o, "MP3 Player idle");
                lka.this.f = e.IDLE;
            } else if (i == 2) {
                b59.d(lka.o, "MP3 Player buffering");
                lka.this.f = e.BUFFERING;
            } else if (i == 3) {
                b59.d(lka.o, "MP3 Player ready");
                lka.this.f = e.READY;
                lka.this.startPlayback();
            } else if (i == 4) {
                b59.d(lka.o, "MP3 Player playback ended");
                if (lka.this.l != null) {
                    lka.this.l.audioPlayEnd();
                }
                lka.this.a.stop();
                lka.this.a.seekTo(0L);
            }
            lka.this.notifyStateChanged();
        }

        @Override // yhc.g
        public void onPlayerError(hhc hhcVar) {
            b59.e(lka.o, "MP3 Player error: " + hhcVar.getMessage() + ", errorCode: " + hhcVar.a);
            lka.this.f = e.ERROR;
            if (hhcVar.a == 3003) {
                lka.this.reseatMediaSource();
            }
            lka.this.notifyStateChanged();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.SPEAKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.EARPIECE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum d {
        SPEAKER,
        EARPIECE
    }

    public enum e {
        IDLE,
        INITIALIZING,
        READY,
        PLAYING,
        BUFFERING,
        ERROR,
        SHUTDOWN
    }

    public lka(Context context) {
        this.m = context.getApplicationContext();
        this.d = (AudioManager) context.getSystemService("audio");
        initializePlayer();
    }

    @nrf({"UnsafeOptInUsageError"})
    private void clearAndPrepare() {
        dxc dxcVarCreateMediaSource = this.c.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build());
        this.a.clearMediaItems();
        this.a.setMediaSource(dxcVarCreateMediaSource);
        this.a.prepare();
    }

    private dc0 createAudioAttributes(d dVar) {
        dc0.e eVar = new dc0.e();
        int i = c.a[dVar.ordinal()];
        if (i == 1 || i == 2) {
            eVar.setUsage(2).setContentType(1);
        }
        return eVar.build();
    }

    @nrf({"UnsafeOptInUsageError"})
    private void initializePlayer() {
        try {
            this.f = e.INITIALIZING;
            this.b = new mka(this.g);
            this.c = new dxc.b(new a(), new u85() { // from class: kka
                @Override // defpackage.u85
                public final p85[] createExtractors() {
                    return lka.lambda$initializePlayer$0();
                }
            });
            this.a = new ExoPlayer.b(this.m).setLoadControl(new androidx.media3.exoplayer.e.b().setBufferDurationsMs(100, 1000, 100, 80).setTargetBufferBytes(-1).setPrioritizeTimeOverSizeThresholds(true).setBackBuffer(0, false).build()).build();
            this.a.setAudioAttributes(createAudioAttributes(this.e), true);
            this.a.setHandleAudioBecomingNoisy(true);
            setVolume(e5c.y);
            this.a.addListener(new b());
            this.a.setMediaSource(this.c.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build()));
            this.a.prepare();
            b59.i(o, "MP3 player initialized successfully");
        } catch (Exception e2) {
            b59.e(o, "Failed to initialize MP3 player: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$initializePlayer$0() {
        return new p85[]{new jka(1)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStateChanged() {
        b59.d(o, "Player state changed to: " + this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"UnsafeOptInUsageError"})
    public void reseatMediaSource() {
        dxc dxcVarCreateMediaSource = this.c.createMediaSource(new h1a.c().setUri(Uri.EMPTY).setMimeType(hfa.K).build());
        this.a.clearMediaItems();
        this.a.setMediaSource(dxcVarCreateMediaSource);
        this.a.prepare();
    }

    public void addAudioData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f == e.PLAYING || this.f == e.READY || this.f == e.BUFFERING) {
            if (!this.j) {
                if (!this.g.offer(bArr)) {
                    b59.w(o, "MP3 queue full, data discarded");
                    return;
                }
                b59.d(o, "MP3 data added to queue, size: " + bArr.length + " bytes, queue size: " + this.g.size() + ", state: " + this.f);
                return;
            }
            if (!this.i.offer(bArr)) {
                b59.w(o, "MP3 pre-buffer queue full, data discarded");
                return;
            }
            this.k += (long) bArr.length;
            b59.d(o, "MP3 data added to PRE-BUFFER queue, size: " + bArr.length + " bytes, pre-buffer queue size: " + this.i.size() + ", total bytes: " + this.k);
        }
    }

    public void cancelPreBuffer() {
        if (this.j) {
            int size = this.i.size();
            this.i.clear();
            this.j = false;
            this.k = 0L;
            b59.i(o, "Pre-buffer cancelled. Cleared " + size + " chunks");
        }
    }

    @nrf({"UnsafeOptInUsageError"})
    public void clearAudioQueue(boolean z) {
        pausePlayback();
        this.g.clear();
        this.h = false;
        b59.i(o, "MP3 audio queue cleared, state: " + this.f);
    }

    public void confirmPreBufferAndPlay() {
        if (!this.j || this.i.isEmpty()) {
            b59.w(o, "No pre-buffered data to play or not in pre-buffer mode");
            this.j = false;
            this.k = 0L;
            return;
        }
        int i = 0;
        while (true) {
            try {
                byte[] bArrPoll = this.i.poll();
                if (bArrPoll == null) {
                    b59.i(o, "Pre-buffer confirmed. Transferred " + i + " chunks, " + this.k + " bytes to play queue");
                    this.j = false;
                    this.k = 0L;
                    return;
                }
                this.g.offer(bArrPoll);
                i++;
            } catch (Exception e2) {
                b59.e(o, "Error confirming pre-buffer: " + e2.getMessage());
                return;
            }
        }
    }

    public void disablePreBufferMode() {
        this.j = false;
        this.i.clear();
        this.k = 0L;
        b59.i(o, "Pre-buffer mode disable");
    }

    public void enablePreBufferMode() {
        this.j = true;
        this.i.clear();
        this.k = 0L;
        b59.i(o, "Pre-buffer mode enabled");
    }

    public d getCurrentAudioMode() {
        return this.e;
    }

    public e getCurrentState() {
        return this.f;
    }

    public int getPreBufferSize() {
        return this.i.size();
    }

    public long getPreBufferTotalBytes() {
        return this.k;
    }

    public int getQueueSize() {
        return this.g.size();
    }

    public boolean isPlayerReady() {
        ExoPlayer exoPlayer = this.a;
        return exoPlayer != null && exoPlayer.getPlayWhenReady();
    }

    public boolean isPreBufferMode() {
        return this.j;
    }

    public Boolean isSoundPlaying() {
        ExoPlayer exoPlayer = this.a;
        return Boolean.valueOf(exoPlayer != null && exoPlayer.isPlaying());
    }

    public void pausePlayback() {
        ExoPlayer exoPlayer = this.a;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            this.a.stop();
            mka mkaVar = this.b;
            if (mkaVar != null) {
                mkaVar.clearBuffer();
                this.b.markStreamEnded();
            }
            b59.i(o, "MP3 playback paused, state: " + this.f);
            notifyStateChanged();
        }
    }

    public void resumePlayback() {
        startPlayback();
    }

    public void setAudioPlayerTime(rc7 rc7Var) {
        b59.d(o, rc7Var + " MP3 Player isPlaying changed:0000 ");
        this.l = rc7Var;
    }

    public void setIsAudioEnd(boolean z) {
        if (this.b != null) {
            this.g.add(t7.generate300msSilentMp3());
            this.g.add(t7.generate300msSilentMp3());
            this.b.markStreamEnded();
        }
        b59.d(o, "MP3 audio end flag set to: " + z);
    }

    public void setVolume(boolean z) {
        ExoPlayer exoPlayer = this.a;
        if (exoPlayer != null) {
            float f = z ? 0.0f : 1.0f;
            exoPlayer.setVolume(f);
            b59.d(o, "MP3 volume set to: " + f);
        }
    }

    public void shutdown() {
        this.f = e.SHUTDOWN;
        AudioManager audioManager = this.d;
        if (audioManager != null) {
            try {
                audioManager.setMode(0);
                this.d.setSpeakerphoneOn(true);
            } catch (Exception e2) {
                b59.e(o, "Failed to reset audio mode: " + e2.getMessage());
            }
        }
        ExoPlayer exoPlayer = this.a;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.a.release();
            this.a = null;
        }
        clearAudioQueue(false);
        b59.i(o, "MP3 player shutdown completed");
    }

    public void startPlayback() {
        if (this.a != null && this.f == e.READY) {
            this.a.setPlayWhenReady(true);
            b59.i(o, "MP3 playback started, state: " + this.f);
            notifyStateChanged();
            return;
        }
        if (this.a != null && this.f == e.IDLE) {
            reseatMediaSource();
            return;
        }
        if (this.a != null && this.f == e.INITIALIZING) {
            reseatMediaSource();
            return;
        }
        b59.w(o, "Cannot start playback, current state: " + this.f);
    }

    public void switchToAudioMode(d dVar) {
        if (this.d == null || this.a == null) {
            b59.w(o, "AudioManager/ExoPlayer not initialized, cannot switch mode");
            return;
        }
        this.e = dVar;
        b59.d(o, "Switching audio output mode to: " + dVar);
        this.a.setAudioAttributes(createAudioAttributes(dVar), true);
        int i = c.a[dVar.ordinal()];
        if (i == 1) {
            try {
                this.d.setSpeakerphoneOn(true);
                this.d.setMode(3);
            } catch (Exception e2) {
                b59.e(o, "Force speaker error: " + e2.getMessage());
            }
        } else if (i == 2) {
            this.d.setSpeakerphoneOn(false);
            this.d.setMode(0);
        }
        b59.i(o, "Audio output mode switched to: " + dVar + ", speakerphone: " + this.d.isSpeakerphoneOn());
        if (this.f == e.PLAYING) {
            this.a.setPlayWhenReady(true);
        }
    }
}
