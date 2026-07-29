package defpackage;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes5.dex */
public class axe {
    public static final String m = "AudioPlayer";
    public static final int n = 16;
    public static final int o = 5;
    public s1i a;
    public byte[] b;
    public AudioTrack c;
    public b e;
    public c f;
    public q2i g;
    public boolean d = false;
    public Object h = this;
    public boolean i = false;
    public int j = 0;
    public int k = 0;
    public int l = 0;

    public class b extends Thread {
        private b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    axe.this.f.onStart();
                    synchronized (axe.this.h) {
                        try {
                            if (axe.this.l != 0 && axe.this.l != 3) {
                                axe.this.l = 2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    while (true) {
                        if (axe.this.i) {
                            axe.this.f.onStop();
                            break;
                        }
                        if (axe.this.l == 3) {
                            axe.this.f.onPause();
                            axe.this.c.pause();
                        } else if (axe.this.l == 2) {
                            axe.this.c.play();
                        }
                        axe.this.c.write(axe.this.b, axe.this.k, axe.this.j);
                        axe.this.k += axe.this.j;
                        if (axe.this.k >= axe.this.b.length) {
                            axe.this.onPlayComplete();
                            break;
                        }
                    }
                    synchronized (axe.this.h) {
                        axe.this.l = 1;
                    }
                    if (axe.this.c == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    synchronized (axe.this.h) {
                        axe.this.l = 1;
                        if (axe.this.c != null) {
                            axe.this.c.release();
                            axe.this.c = null;
                        }
                        throw th2;
                    }
                }
            } catch (Exception e) {
                q1i.b(axe.m, "play media failed:" + e);
                synchronized (axe.this.h) {
                    axe.this.l = 1;
                    if (axe.this.c == null) {
                        return;
                    }
                }
            }
            axe.this.c.release();
            axe.this.c = null;
        }
    }

    public interface c {
        void onCompleted();

        void onError(int i);

        void onPause();

        void onStart();

        void onStop();
    }

    public axe(c cVar) {
        this.f = cVar;
    }

    private void createAudioTrack() throws Exception {
        s1i s1iVar = this.a;
        int minBufferSize = AudioTrack.getMinBufferSize(s1iVar.a, s1iVar.b, s1iVar.c);
        this.j = minBufferSize * 2;
        s1i s1iVar2 = this.a;
        this.c = new AudioTrack(3, s1iVar2.a, s1iVar2.b, s1iVar2.c, minBufferSize, 1);
    }

    private void releaseAudioTrack() {
        AudioTrack audioTrack = this.c;
        if (audioTrack != null) {
            audioTrack.stop();
            this.c.release();
            this.c = null;
        }
    }

    private boolean setPlayState(int i) {
        synchronized (this.h) {
            this.l = i;
        }
        return true;
    }

    private void startThread() {
        if (this.e == null) {
            this.i = false;
            b bVar = new b();
            this.e = bVar;
            bVar.start();
        }
    }

    private void stopThread() {
        if (this.e != null) {
            this.i = true;
            this.e = null;
        }
    }

    public void onPlayComplete() {
        this.e = null;
        if (this.l != 3) {
            setPlayState(1);
            c cVar = this.f;
            if (cVar != null) {
                cVar.onCompleted();
            }
        }
    }

    public boolean pause() {
        if (!this.d) {
            return false;
        }
        if (this.l != 2) {
            return true;
        }
        setPlayState(3);
        stopThread();
        return true;
    }

    public boolean play() {
        if (!this.d) {
            return false;
        }
        int i = this.l;
        if (i != 1) {
            if (i == 3) {
            }
            return true;
        }
        this.k = 0;
        setPlayState(2);
        startThread();
        return true;
    }

    public boolean prepare() {
        if (this.b != null && this.a != null) {
            if (this.d) {
                return true;
            }
            try {
                createAudioTrack();
                this.d = true;
                setPlayState(1);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean release() {
        stop();
        releaseAudioTrack();
        this.d = false;
        setPlayState(0);
        return true;
    }

    public boolean resume() {
        return true;
    }

    public void setAudioParam(s1i s1iVar) {
        this.a = s1iVar;
    }

    public void setDataSource(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.b = bArr;
    }

    public void setListener(c cVar) {
        this.f = cVar;
    }

    public boolean stop() {
        if (!this.d) {
            return false;
        }
        setPlayState(1);
        stopThread();
        return true;
    }

    public axe(c cVar, s1i s1iVar) {
        this.f = cVar;
        setAudioParam(s1iVar);
    }

    public void setListener(q2i q2iVar) {
        this.g = q2iVar;
    }

    public axe(q2i q2iVar) {
        setListener(q2iVar);
    }

    public axe(q2i q2iVar, s1i s1iVar) {
        setListener(q2iVar);
        setAudioParam(s1iVar);
    }
}
