package com.eyevue.glassapp.view.translate.simultaneous;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.watchfun.base.BaseApplication;
import defpackage.rc4;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String l = "AudioPlayerManager";
    public static final ReentrantLock m = new ReentrantLock();
    public static a n;
    public int a;
    public MediaPlayer c;
    public d d;
    public c e;
    public int f;
    public AudioManager g;
    public AudioManager.OnAudioFocusChangeListener i;
    public final Handler b = new Handler(Looper.getMainLooper());
    public String h = "";
    public volatile boolean j = false;
    public final Runnable k = new b();

    /* JADX INFO: renamed from: com.eyevue.glassapp.view.translate.simultaneous.a$a, reason: collision with other inner class name */
    public class C0241a implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ int a;

        public C0241a(final int val$resId) {
            this.a = val$resId;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (this.a == R.raw.ai_thinking_music) {
                a aVar = a.this;
                aVar.playRaw(aVar.a);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c != null) {
                a aVar = a.this;
                aVar.f = aVar.c.getCurrentPosition();
            }
            a.this.b.postDelayed(a.this.k, 200L);
        }
    }

    public static class c extends FileObserver {
        public volatile boolean a;

        public c(String path) {
            super(path, 2);
            this.a = false;
        }

        public boolean isFileUpdated() {
            boolean z = this.a;
            this.a = false;
            return z;
        }

        @Override // android.os.FileObserver
        public void onEvent(int event, String path) {
            if (event == 2) {
                this.a = true;
            }
        }
    }

    public interface d {
        void onAudioPlaybackCompleted();
    }

    private a() {
        initAudioFocusListener();
    }

    public static a getInstance() {
        if (n == null) {
            synchronized (a.class) {
                try {
                    if (n == null) {
                        n = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private void initAudioFocusListener() {
        this.i = new AudioManager.OnAudioFocusChangeListener() { // from class: vd0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                this.a.lambda$initAudioFocusListener$0(i);
            }
        };
    }

    private boolean isMediaPlayerValid(MediaPlayer mp) {
        if (mp != null && !this.j) {
            try {
                mp.getDuration();
                return true;
            } catch (IllegalStateException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAudioFocusListener$0(int i) {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        if (i == 1) {
                            if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                                this.c.setVolume(1.0f, 1.0f);
                            }
                        }
                        reentrantLock.unlock();
                    }
                    stopAudio();
                } else if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                    this.c.pause();
                }
            } else if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                this.c.setVolume(0.2f, 0.2f);
            }
            reentrantLock.unlock();
        } catch (IllegalStateException e) {
            Log.e(l, "音频焦点变化处理异常", e);
        } finally {
            m.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playAudioFile$1(MediaPlayer mediaPlayer) {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            if (mediaPlayer != null) {
                try {
                    if (this.c == mediaPlayer && isMediaPlayerValid(mediaPlayer) && !this.j && !mediaPlayer.isPlaying()) {
                        mediaPlayer.start();
                        reentrantLock.unlock();
                        return;
                    }
                } catch (IllegalStateException e) {
                    Log.e(l, "SeekComplete启动播放异常", e);
                    m.unlock();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            m.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playAudioFile$2(int i, MediaPlayer mediaPlayer) {
        m.lock();
        if (mediaPlayer != null) {
            try {
                if (this.c == mediaPlayer && isMediaPlayerValid(mediaPlayer) && !this.j) {
                    setupAudioPlayMode(i);
                    mediaPlayer.seekTo(this.f);
                    mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: zd0
                        @Override // android.media.MediaPlayer.OnSeekCompleteListener
                        public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                            this.a.lambda$playAudioFile$1(mediaPlayer2);
                        }
                    });
                    requestAudioFocus();
                }
            } finally {
                m.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playAudioFile$3(AudioManager audioManager, File file, int i, MediaPlayer mediaPlayer) {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            try {
                c cVar = this.e;
                if (cVar == null || !cVar.isFileUpdated()) {
                    this.f = 0;
                    resetMediaPlayer();
                    notifyPlaybackCompleted();
                } else {
                    this.f = isMediaPlayerValid(mediaPlayer) ? mediaPlayer.getDuration() : 0;
                    playAudioFile(audioManager, file, i);
                }
                reentrantLock.unlock();
            } catch (IllegalStateException e) {
                Log.e(l, "播放完成处理异常", e);
                resetMediaPlayer();
                notifyPlaybackCompleted();
                m.unlock();
            }
        } catch (Throwable th) {
            m.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$playAudioFile$4(MediaPlayer mediaPlayer, int i, int i2) {
        m.lock();
        try {
            Log.e(l, "MediaPlayer播放错误: what=" + i + ", extra=" + i2);
            resetMediaPlayer();
            notifyPlaybackCompleted();
            return true;
        } finally {
            m.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playRaw$5(MediaPlayer mediaPlayer) {
        this.c.start();
    }

    private void notifyPlaybackCompleted() {
        m.lock();
        try {
            d dVar = this.d;
            if (dVar != null) {
                dVar.onAudioPlaybackCompleted();
            }
        } finally {
            m.unlock();
        }
    }

    private void releaseAudioFocus() {
        AudioManager audioManager = this.g;
        if (audioManager != null) {
            try {
                audioManager.abandonAudioFocus(this.i);
            } catch (IllegalStateException e) {
                Log.e(l, "释放音频焦点异常", e);
            }
        }
    }

    private void requestAudioFocus() {
        AudioManager audioManager = this.g;
        if (audioManager == null || audioManager.requestAudioFocus(this.i, 3, 1) == 1) {
            return;
        }
        Log.w(l, "音频焦点请求失败，可能影响播放体验");
    }

    private void resetMediaPlayer() {
        m.lock();
        try {
            this.j = true;
            MediaPlayer mediaPlayer = this.c;
            try {
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.setOnPreparedListener(null);
                        this.c.setOnCompletionListener(null);
                        this.c.setOnErrorListener(null);
                        this.c.setOnSeekCompleteListener(null);
                        if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                            this.c.stop();
                        }
                        this.c.reset();
                        this.c.release();
                    } catch (IllegalStateException e) {
                        Log.e(l, "重置MediaPlayer异常", e);
                    }
                    this.c = null;
                }
                this.c = new MediaPlayer();
                this.j = false;
                this.c.setOnPreparedListener(null);
                this.c.setOnCompletionListener(null);
                this.c.setOnErrorListener(null);
                this.c.setOnSeekCompleteListener(null);
                m.unlock();
            } catch (Throwable th) {
                this.c = null;
                throw th;
            }
        } catch (Throwable th2) {
            m.unlock();
            throw th2;
        }
    }

    private void setupAudioPlayMode(int type) {
        AudioManager audioManager = this.g;
        if (audioManager == null) {
            return;
        }
        try {
            if (type != 1 && type == 2) {
                audioManager.setMode(3);
                this.g.setSpeakerphoneOn(true);
                this.g.setBluetoothScoOn(false);
                this.g.stopBluetoothSco();
            } else {
                audioManager.setMode(0);
                this.g.setSpeakerphoneOn(false);
            }
        } catch (IllegalStateException e) {
            e = e;
            Log.e(l, "设置音频模式异常", e);
        } catch (SecurityException e2) {
            e = e2;
            Log.e(l, "设置音频模式异常", e);
        }
    }

    private void stopFileObserver() {
        m.lock();
        try {
            c cVar = this.e;
            if (cVar != null) {
                cVar.stopWatching();
                this.e = null;
            }
        } finally {
            m.unlock();
        }
    }

    public void audioStopMusic(Context context) {
        AudioManager audioManager;
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null || audioManager.requestAudioFocus(this.i, 3, 1) == 1) {
            return;
        }
        Log.w(l, "音频焦点抢占失败，第三方音乐可能未停止");
    }

    public void destroy() {
        m.lock();
        try {
            stopAudio();
            this.d = null;
            this.g = null;
            this.i = null;
            this.j = true;
            n = null;
        } finally {
            m.unlock();
        }
    }

    public int getDurtion() {
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return 0;
    }

    public boolean isPlaying() {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        boolean z = false;
        try {
            try {
                if (this.c != null && !this.j) {
                    if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                        z = true;
                    }
                    reentrantLock.unlock();
                    return z;
                }
                reentrantLock.unlock();
                return false;
            } catch (IllegalStateException e) {
                Log.e(l, "isPlaying()异常", e);
                m.unlock();
                return false;
            }
        } catch (Throwable th) {
            m.unlock();
            throw th;
        }
    }

    public void pause() {
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.c.pause();
        }
        this.b.removeCallbacks(this.k);
    }

    public void playAudioFile(final AudioManager audioManager, final File file, final int type) {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            if (file != null) {
                try {
                    if (file.exists() && file.length() != 0) {
                        if (isPlaying() && this.h.equals(file.getAbsolutePath())) {
                            reentrantLock.unlock();
                            return;
                        }
                        this.g = audioManager;
                        String absolutePath = file.getAbsolutePath();
                        StringBuilder sb = new StringBuilder();
                        sb.append("playAudioFile type =");
                        sb.append(type);
                        sb.append("::::");
                        sb.append(absolutePath);
                        sb.append(":::");
                        sb.append(this.h);
                        int i = 0;
                        if (!this.h.equals(absolutePath)) {
                            this.f = 0;
                        }
                        this.h = absolutePath;
                        stopFileObserver();
                        c cVar = new c(absolutePath);
                        this.e = cVar;
                        cVar.startWatching();
                        resetMediaPlayer();
                        this.c.setDataSource(absolutePath);
                        MediaPlayer mediaPlayer = this.c;
                        if (type != 2) {
                            i = 3;
                        }
                        mediaPlayer.setAudioStreamType(i);
                        this.c.prepareAsync();
                        this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: be0
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mediaPlayer2) {
                                this.a.lambda$playAudioFile$2(type, mediaPlayer2);
                            }
                        });
                        this.c.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: de0
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer2) {
                                this.a.lambda$playAudioFile$3(audioManager, file, type, mediaPlayer2);
                            }
                        });
                        this.c.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: fe0
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                                return this.a.lambda$playAudioFile$4(mediaPlayer2, i2, i3);
                            }
                        });
                        reentrantLock.unlock();
                        return;
                    }
                } catch (IOException e) {
                    Log.e(l, "播放音频文件时发生IO错误", e);
                    resetMediaPlayer();
                    notifyPlaybackCompleted();
                    m.unlock();
                    return;
                }
            }
            f.e("playAudioFile", "文件无效或为空！");
            notifyPlaybackCompleted();
            reentrantLock.unlock();
        } catch (Throwable th) {
            m.unlock();
            throw th;
        }
    }

    public void playRaw(int resId) {
        try {
            f.e(l, "播放提示音！！！：" + resId);
            this.a = resId;
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.c.reset();
            } else {
                this.c = new MediaPlayer();
            }
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(BaseApplication.getInstance(), Uri.parse("android.resource://" + BaseApplication.getInstance().getPackageName() + rc4.b + resId));
            this.c.prepareAsync();
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: xd0
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    this.a.lambda$playRaw$5(mediaPlayer2);
                }
            });
            this.c.setOnCompletionListener(new C0241a(resId));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void seek(int curPosition) {
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(curPosition);
        }
    }

    public void setAudioPlayerListener(d listener) {
        m.lock();
        try {
            this.d = listener;
        } finally {
            m.unlock();
        }
    }

    public void stopAudio() {
        m.lock();
        try {
            this.f = 0;
            this.j = true;
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer != null) {
                try {
                    try {
                        mediaPlayer.setOnPreparedListener(null);
                        this.c.setOnCompletionListener(null);
                        this.c.setOnErrorListener(null);
                        this.c.setOnSeekCompleteListener(null);
                        if (isMediaPlayerValid(this.c) && this.c.isPlaying()) {
                            this.c.stop();
                        }
                        this.c.release();
                    } catch (IllegalStateException e) {
                        Log.e(l, "停止MediaPlayer异常", e);
                    }
                    this.c = null;
                } catch (Throwable th) {
                    this.c = null;
                    throw th;
                }
            }
            stopFileObserver();
            releaseAudioFocus();
            this.h = "";
            m.unlock();
        } catch (Throwable th2) {
            m.unlock();
            throw th2;
        }
    }
}
