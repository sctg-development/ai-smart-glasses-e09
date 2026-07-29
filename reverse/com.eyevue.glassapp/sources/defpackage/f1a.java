package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaRecorder;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class f1a {
    public static f1a e;
    public MediaRecorder a;
    public String b;
    public String c;
    public b d;

    public class a implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public interface b {
        void preparedDone();
    }

    public interface c {
        default void sendPauseKeyEvent(AudioManager audioManager) {
            StringBuilder sb = new StringBuilder();
            sb.append("=====> sendPauseKeyEvent.audioManager:");
            sb.append(audioManager == null);
            Log.e("testtest", sb.toString());
            audioManager.dispatchMediaKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 127, 0));
        }
    }

    private f1a(String str) {
        this.b = str;
    }

    public static void audioStopMusic(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.setMode(0);
            audioManager.setSpeakerphoneOn(false);
            audioManager.requestAudioFocus(new a(), 3, 1);
            audioManager.dispatchMediaKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 127, 0));
        }
    }

    public static f1a getInstance(String str) {
        if (e == null) {
            synchronized (f1a.class) {
                try {
                    if (e == null) {
                        e = new f1a(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void cancel() {
        release();
        if (this.c != null) {
            File file = new File(this.c);
            if (file.exists()) {
                file.delete();
            }
            this.c = null;
        }
    }

    public String getFilePath() {
        return this.c;
    }

    public void prepare() {
        try {
            File file = new File(this.b);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, System.currentTimeMillis() + pi5.D);
            this.a = new MediaRecorder();
            this.c = file2.getAbsolutePath();
            this.a.setOutputFile(new File(file2.getAbsolutePath()));
            this.a.setAudioSource(1);
            this.a.setOutputFormat(3);
            this.a.setAudioEncoder(1);
            this.a.prepare();
            this.a.start();
            b bVar = this.d;
            if (bVar != null) {
                bVar.preparedDone();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        }
    }

    public void release() {
        this.a.stop();
        this.a.release();
        this.a = null;
    }

    public void setMediaStateListener(b bVar) {
        this.d = bVar;
    }
}
