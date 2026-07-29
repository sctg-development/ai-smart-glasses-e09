package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;

/* JADX INFO: loaded from: classes6.dex */
public class r4a {
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 3;
    public static final int p = 4;
    public static final String q = "MediaPlayerHelper";
    public static final int r = 5000;
    public static volatile r4a s;
    public MediaPlayer h;

    @l1b
    public g a = null;

    @l1b
    public e b = null;

    @l1b
    public Handler c = null;
    public boolean d = false;
    public int e = 1;
    public boolean f = false;
    public int g = 0;
    public float i = 1.0f;
    public String j = "";
    public Runnable k = new d();

    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (r4a.this.c == null) {
                r4a.this.c = new Handler(Looper.getMainLooper());
            }
            r4a.this.c.removeCallbacks(r4a.this.k);
            e eVar = r4a.this.b;
            if (eVar != null) {
                eVar.onState(0);
            }
            r4a.this.f = false;
        }
    }

    public class b implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ MediaNewButtonReceiver.IKeyDownListener c;

        public b(String str, Context context, MediaNewButtonReceiver.IKeyDownListener iKeyDownListener) {
            this.a = str;
            this.b = context;
            this.c = iKeyDownListener;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            r4a r4aVar = r4a.this;
            r4aVar.d = false;
            r4aVar.h.reset();
            if (r4a.this.c != null) {
                r4a.this.c.removeCallbacks(r4a.this.k);
            }
            e eVar = r4a.this.b;
            if (eVar != null) {
                eVar.onState(4);
            }
            r4a.this.f = true;
            r4a.this.setAudioSeek(0);
            r4a.this.setUpMediaPlayer(this.a, this.b, this.c);
        }
    }

    public class c implements MediaPlayer.OnSeekCompleteListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r4a.this.h == null || r4a.this.h.isPlaying()) {
                r4a r4aVar = r4a.this;
                r4aVar.setAudioSeek(r4aVar.h != null ? r4a.this.h.getCurrentPosition() : 0);
                r4a.this.nextProgress(1000L);
            }
        }
    }

    public interface e {
        void onState(int i);
    }

    public interface f {
        void onState(boolean z);
    }

    public interface g {
        void onSeek(int i, float f, boolean z, boolean z2);
    }

    private r4a() {
    }

    public static r4a getInstance() {
        if (s == null) {
            synchronized (r4a.class) {
                try {
                    if (s == null) {
                        s = new r4a();
                        return s;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nextProgress(long j) {
        nextProgress(j, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudioSeek(int i) {
        this.g = i;
        StringBuilder sb = new StringBuilder();
        sb.append("initMediaPlayListener in seek ---> value: ");
        sb.append(i);
        g gVar = this.a;
        if (gVar != null) {
            gVar.onSeek(i, i / this.e, true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpMediaPlayer(String str, Context context, MediaNewButtonReceiver.IKeyDownListener iKeyDownListener) {
        if (this.h == null) {
            return;
        }
        this.j = str;
        try {
            this.h.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.h.setDataSource(this.j);
            this.h.setOnPreparedListener(new a());
            this.h.prepare();
            this.e = this.h.getDuration() > 0 ? this.h.getDuration() : 1;
            this.h.setOnCompletionListener(new b(str, context, iKeyDownListener));
            this.h.setOnSeekCompleteListener(new c());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public int getAudioSeek() {
        return this.g;
    }

    public float getSeekPercent() {
        return this.g / this.e;
    }

    public void initMediaPayer(String str, float f2, Context context, MediaNewButtonReceiver.IKeyDownListener iKeyDownListener) {
        if (this.h == null || str == null || str.isEmpty() || !str.equals(this.j)) {
            this.i = f2;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.h = mediaPlayer;
            mediaPlayer.reset();
            setUpMediaPlayer(str, context, iKeyDownListener);
        }
    }

    public void play(@l1b f fVar) {
        if (this.d) {
            return;
        }
        playOrPause(fVar);
    }

    public boolean playOrPause(@l1b f fVar) {
        if (this.h == null) {
            return false;
        }
        if (this.d) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeCallbacks(this.k);
            }
            if (this.h.isPlaying()) {
                this.h.pause();
                e eVar = this.b;
                if (eVar != null) {
                    eVar.onState(2);
                }
            } else {
                this.d = this.h.isPlaying();
            }
        } else {
            f1a.audioStopMusic(ol.getInstance().getAppContext());
            if (this.h.isPlaying()) {
                this.d = this.h.isPlaying();
            } else {
                if (this.f) {
                    this.f = false;
                    setAudioSeek(0);
                    this.h.seekTo(getAudioSeek());
                }
                MediaPlayer mediaPlayer = this.h;
                if (mediaPlayer != null) {
                    mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(this.i));
                }
                e eVar2 = this.b;
                if (eVar2 != null) {
                    eVar2.onState(getAudioSeek() == 0 ? 1 : 3);
                }
            }
            nextProgress(10L);
        }
        this.d = !this.d;
        Log.e(q, "playOrPause.isPlaying: " + this.d + ou6.a.d);
        if (fVar != null) {
            fVar.onState(this.d);
        }
        return true;
    }

    public void release() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.c = null;
        }
        this.d = false;
        MediaPlayer mediaPlayer = this.h;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            this.h.release();
            this.h = null;
        }
        setAudioSeek(0);
    }

    public boolean seekTo(boolean z) {
        if (this.h == null) {
            return false;
        }
        if (this.d) {
            f1a.audioStopMusic(ol.getInstance().getAppContext());
        }
        if (z) {
            setAudioSeek(Math.max(getAudioSeek() - 5000, 0));
        } else {
            setAudioSeek(Math.min(getAudioSeek() + 5000, this.e - 10));
        }
        this.h.seekTo(getAudioSeek());
        nextProgress(10L);
        Log.e(q, "seekTo.mAudioSeek: " + getAudioSeek() + " / currentPosition: " + this.h.getCurrentPosition());
        return true;
    }

    public void setPlayCallback(@l1b e eVar) {
        this.b = eVar;
    }

    public void setSeekCallback(@l1b g gVar) {
        this.a = gVar;
    }

    public void setSpeed(float f2) {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        this.i = f2;
        boolean z = this.d;
        if (z && (mediaPlayer2 = this.h) != null) {
            mediaPlayer2.pause();
        }
        MediaPlayer mediaPlayer3 = this.h;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setPlaybackParams(mediaPlayer3.getPlaybackParams().setSpeed(f2));
        }
        if (z || (mediaPlayer = this.h) == null) {
            return;
        }
        mediaPlayer.pause();
    }

    private void nextProgress(long j, long j2) {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacks(this.k);
            this.c.postDelayed(this.k, j);
        }
    }

    public boolean seekTo(float f2) {
        if (this.h == null || f2 > 1.0f) {
            return false;
        }
        if (this.d) {
            f1a.audioStopMusic(ol.getInstance().getAppContext());
        }
        if (this.h != null) {
            setAudioSeek((int) (this.e * f2));
            this.h.seekTo(getAudioSeek());
        }
        nextProgress(10L);
        StringBuilder sb = new StringBuilder();
        sb.append("seekTo.mAudioSeek: ");
        sb.append(getAudioSeek());
        sb.append(" / currentPosition: ");
        MediaPlayer mediaPlayer = this.h;
        sb.append(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0);
        sb.append(" / duration: ");
        MediaPlayer mediaPlayer2 = this.h;
        sb.append(mediaPlayer2 != null ? mediaPlayer2.getDuration() : 0);
        Log.e(q, sb.toString());
        return true;
    }
}
