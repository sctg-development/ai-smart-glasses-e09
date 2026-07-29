package defpackage;

import android.media.AudioTrack;
import android.os.Process;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes6.dex */
public class tf0 {
    public static final String i = "AudioTrackManager";
    public static final int j = 44100;
    public static tf0 k;
    public DataInputStream b;
    public Thread c;
    public boolean f;
    public b h;
    public boolean d = false;
    public Runnable g = new a();
    public int e = AudioTrack.getMinBufferSize(44100, 4, 2);
    public AudioTrack a = new AudioTrack(3, 44100, 4, 2, this.e * 2, 1);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(-19);
                byte[] bArr = new byte[tf0.this.e];
                while (tf0.this.b.available() > 0) {
                    if (tf0.this.f) {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        int i = tf0.this.b.read(bArr);
                        if (i != -3 && i != -2 && i != 0 && i != -1) {
                            tf0.this.a.play();
                            tf0.this.a.write(bArr, 0, i);
                        }
                    }
                }
                b bVar = tf0.this.h;
                if (bVar != null) {
                    bVar.onPlaybackCompletion();
                }
                tf0.this.stopPlay();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public interface b {
        void onPlaybackCompletion();
    }

    private void destroyThread() {
        try {
            try {
                this.d = false;
                Thread thread = this.c;
                if (thread != null && Thread.State.RUNNABLE == thread.getState()) {
                    try {
                        Thread.sleep(500L);
                        this.c.interrupt();
                    } catch (Exception unused) {
                        this.c = null;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.c = null;
        }
    }

    public static tf0 getInstance() {
        if (k == null) {
            synchronized (tf0.class) {
                try {
                    if (k == null) {
                        k = new tf0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k;
    }

    private void setPath(String str) throws Exception {
        this.b = new DataInputStream(new FileInputStream(new File(str)));
    }

    private void startThread() {
        destroyThread();
        this.d = true;
        if (this.c == null) {
            Thread thread = new Thread(this.g);
            this.c = thread;
            thread.start();
        }
    }

    public int getCurrentPosition() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            return audioTrack.getPlaybackHeadPosition() / 44100;
        }
        return 0;
    }

    public boolean isPlaying() {
        return this.d;
    }

    public void pausePlay() {
        AudioTrack audioTrack = this.a;
        if (audioTrack == null || audioTrack.getPlayState() != 3) {
            return;
        }
        this.a.pause();
        this.f = true;
    }

    public void release() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            audioTrack.release();
        }
    }

    public void resumePlay() {
        AudioTrack audioTrack = this.a;
        if (audioTrack == null || !this.f) {
            return;
        }
        audioTrack.play();
        this.f = false;
    }

    public void setOnPlaybackCompletionListener(b bVar) {
        this.h = bVar;
    }

    public void startPlay(String str) {
        if (this.f) {
            resumePlay();
            return;
        }
        try {
            setPath(str);
            startThread();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopPlay() {
        try {
            destroyThread();
            AudioTrack audioTrack = this.a;
            if (audioTrack != null && audioTrack.getState() == 1) {
                this.a.stop();
            }
            DataInputStream dataInputStream = this.b;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
