package defpackage;

import android.media.AudioTrack;
import android.os.Process;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class sf0 {
    public static volatile sf0 g = null;
    public static final int h = 3;
    public static final int i = 16000;
    public static final int j = 24000;
    public static final int k = 44100;
    public static final int l = 2;
    public static final int m = 2;
    public static int n = 1;
    public static int o = 24000;
    public AudioTrack a;
    public DataInputStream b;
    public Thread c;
    public int e;
    public boolean d = false;
    public Runnable f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(-19);
                byte[] bArr = new byte[sf0.this.e];
                while (sf0.this.b.available() > 0 && sf0.this.d) {
                    int i = sf0.this.b.read(bArr);
                    if (i != -3 && i != -2 && i != 0 && i != -1) {
                        int state = sf0.this.a.getState();
                        AudioTrack unused = sf0.this.a;
                        if (state == 0) {
                            sf0.this.initData();
                        }
                        sf0.this.a.play();
                        if (sf0.this.a.getState() == 1) {
                            sf0.this.a.write(bArr, 0, i);
                        }
                    }
                }
                sf0.this.stopPlay();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.SAMPLE_RATE_16k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.SAMPLE_RATE_24k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.SAMPLE_RATE_44k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum c {
        SAMPLE_RATE_16k,
        SAMPLE_RATE_24k,
        SAMPLE_RATE_44k
    }

    public sf0() {
        initData();
    }

    private void destroyThread() {
        try {
            try {
                this.d = false;
                Thread thread = this.c;
                if (thread != null && Thread.State.RUNNABLE == thread.getState()) {
                    try {
                        Thread.sleep(100L);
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

    public static sf0 getInstance() {
        if (g == null) {
            synchronized (sf0.class) {
                try {
                    if (g == null) {
                        g = new sf0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        StringBuilder sb = new StringBuilder();
        sb.append("AudioTrackManager:sampleRate=");
        sb.append(o);
        this.e = AudioTrack.getMinBufferSize(o, 2, 2);
        this.a = new AudioTrack(3, o, 2, 2, this.e, n);
    }

    private void setPath(String str) throws Exception {
        this.b = new DataInputStream(new FileInputStream(new File(str)));
    }

    private void startThread() {
        this.d = true;
        if (this.c == null) {
            Thread thread = new Thread(this.f);
            this.c = thread;
            thread.start();
        }
    }

    public int getPlayState() {
        AudioTrack audioTrack = this.a;
        if (audioTrack != null) {
            return audioTrack.getPlayState();
        }
        return 1;
    }

    public void setSampleRate(c cVar) {
        int i2 = b.a[cVar.ordinal()];
        if (i2 == 1) {
            o = 16000;
        } else if (i2 == 2) {
            o = 24000;
        } else {
            if (i2 != 3) {
                return;
            }
            o = 44100;
        }
    }

    public void startPlay(String str) {
        stopPlay();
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
            if (audioTrack != null) {
                if (audioTrack.getState() == 1) {
                    this.a.stop();
                }
                AudioTrack audioTrack2 = this.a;
                if (audioTrack2 != null) {
                    audioTrack2.release();
                }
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
