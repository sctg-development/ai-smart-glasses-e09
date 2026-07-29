package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class t4a {
    public static final String l = "MediaPlayerManager";
    public MediaPlayer a;
    public Context b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public AtomicBoolean f;
    public final List<byte[]> g;
    public int h;
    public List<File> i;
    public int j;
    public d k;

    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            t4a.this.e.set(true);
            t4a.this.a.start();
        }
    }

    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            t4a.this.onPlayErrorOrComlete();
        }
    }

    public class c implements MediaPlayer.OnErrorListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            Log.e(t4a.l, "MediaPlayer error: what=" + i + ", extra=" + i2);
            t4a.this.onPlayErrorOrComlete();
            return true;
        }
    }

    public interface d {
        void onHistoryPlayComplete();

        void onPlayPause();

        void onPlayResume();

        void onRealTimePlayComplete();
    }

    public static class e {
        public static final t4a a = new t4a(null);

        private e() {
        }
    }

    public /* synthetic */ t4a(a aVar) {
        this();
    }

    private File createTempFile(byte[] bArr) throws IOException {
        Context context = this.b;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "tmp" + this.h + ".mp3");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            this.h++;
            return file;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static t4a getInstance() {
        return e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPlayErrorOrComlete() {
        if (isPlayingRealTime()) {
            if (!this.g.isEmpty()) {
                this.g.remove(0);
            }
            if (!this.g.isEmpty()) {
                play(this.g.get(0));
                return;
            }
            this.c.set(false);
            this.e.set(false);
            this.f.set(false);
            d dVar = this.k;
            if (dVar != null) {
                dVar.onRealTimePlayComplete();
                return;
            }
            return;
        }
        if (isPlayingHistory()) {
            int i = this.j + 1;
            this.j = i;
            if (i < this.i.size()) {
                play(this.i.get(this.j).getAbsolutePath());
                return;
            }
            this.d.set(false);
            this.e.set(false);
            this.f.set(false);
            d dVar2 = this.k;
            if (dVar2 != null) {
                dVar2.onHistoryPlayComplete();
            }
        }
    }

    private void setupListeners() {
        this.a.setOnPreparedListener(new a());
        this.a.setOnCompletionListener(new b());
        this.a.setOnErrorListener(new c());
    }

    public void addSound(byte[] bArr) {
        if (isPlayInRealTime()) {
            if (bArr != null) {
                this.g.add(bArr);
            }
            if (this.e.get()) {
                return;
            }
            play(bArr);
        }
    }

    public String getHistoryPlayFileName() {
        return this.j < this.i.size() ? this.i.get(this.j).getName() : "";
    }

    public MediaPlayer getMediaPlayer() {
        return this.a;
    }

    public void init() {
        this.a = new MediaPlayer();
        setupListeners();
    }

    public boolean isPaused() {
        return this.f.get();
    }

    public boolean isPlayInRealTime() {
        return this.c.get();
    }

    public boolean isPlayingHistory() {
        return this.d.get();
    }

    public boolean isPlayingRealTime() {
        return this.c.get();
    }

    public void pause() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.a.pause();
        this.f.set(true);
        d dVar = this.k;
        if (dVar != null) {
            dVar.onPlayPause();
        }
    }

    public void play(byte[] bArr) {
        try {
            File fileCreateTempFile = createTempFile(bArr);
            if (fileCreateTempFile == null) {
                return;
            }
            this.a.reset();
            this.a.setDataSource(fileCreateTempFile.getAbsolutePath());
            this.a.prepareAsync();
        } catch (Exception e2) {
            Log.e(l, "Error setting data source or preparing media player", e2);
        }
    }

    public void playHistory(File[] fileArr) {
        if (fileArr == null || fileArr.length == 0) {
            return;
        }
        this.i.clear();
        this.j = 0;
        this.i.addAll(Arrays.asList(fileArr));
        try {
            stop();
            this.d.set(true);
            this.c.set(false);
            this.a.reset();
            this.a.setDataSource(this.i.get(this.j).getAbsolutePath());
            this.a.prepareAsync();
        } catch (Exception e2) {
            Log.e(l, "Error setting data source or preparing media player", e2);
        }
    }

    public void playRealTime(byte[] bArr) {
        this.d.set(false);
        this.c.set(true);
        play(bArr);
    }

    public void readyToPlayInRealTime() {
        this.c.set(true);
        this.d.set(false);
    }

    public void release() {
        stopAndClearData();
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
                this.a = null;
            } catch (Exception e2) {
                Log.e(l, "release: " + e2);
            }
        }
        this.c.set(false);
        this.d.set(false);
        this.g.clear();
        this.i.clear();
    }

    public void resume() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer == null || mediaPlayer.isPlaying()) {
            return;
        }
        this.a.start();
        this.f.set(false);
        d dVar = this.k;
        if (dVar != null) {
            dVar.onPlayResume();
        }
    }

    public void setContext(Context context) {
        if (context != null) {
            this.b = context.getApplicationContext();
        }
    }

    public void setPlayListener(d dVar) {
        this.k = dVar;
    }

    public void setPlayingHistory(boolean z) {
        this.d.set(z);
    }

    public void stop() {
        if (this.a != null) {
            try {
                this.e.set(false);
                this.a.stop();
                this.f.set(false);
            } catch (Exception e2) {
                Log.e(l, "stop: " + e2);
            }
            this.c.set(false);
            this.d.set(false);
            d dVar = this.k;
            if (dVar != null) {
                dVar.onRealTimePlayComplete();
                this.k.onHistoryPlayComplete();
            }
        }
    }

    public void stopAndClearData() {
        this.g.clear();
        this.h = 0;
        stop();
    }

    private t4a() {
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = 0;
        this.i = new ArrayList();
    }

    public void play(String str) {
        try {
            this.a.reset();
            this.a.setDataSource(str);
            this.a.prepareAsync();
        } catch (Exception e2) {
            Log.e(l, "Error setting data source or preparing media player", e2);
        }
    }
}
