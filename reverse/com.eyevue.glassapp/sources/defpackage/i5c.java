package defpackage;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class i5c extends Thread {
    public static final String Z = "PcmRecorder";
    public static final int g1 = 4;
    public static final int h1 = 0;
    public static final int i1 = 1;
    public static final int j1 = 2;
    public static final int k1 = 16000;
    public static final int l1 = 40;
    public int N;
    public e X;
    public Handler Y;
    public final short a = 16;
    public byte[] b = null;
    public AudioRecord c = null;
    public m2i d = null;
    public AtomicBoolean e = new AtomicBoolean(false);
    public double f = 0.0d;
    public double m = 0.0d;
    public int C = 16000;
    public int F = 40;
    public int H = 40;
    public short L = 1;
    public int M = 2;
    public int Q = 0;

    public class a implements e {
        public boolean a = false;

        public a() {
        }

        @Override // i5c.e
        public void onFinish() {
            if (this.a) {
                return;
            }
            i5c.this.startRecording();
            this.a = true;
        }
    }

    public class b implements m2i {
        public final /* synthetic */ j5c.a a;

        public b(j5c.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.m2i
        public void onBuffer(byte[] bArr, int i, int i2) {
            this.a.onRecordBuffer(bArr, i, i2);
        }

        @Override // defpackage.m2i
        public void onDecibel(int i) {
            this.a.onDecibel(i);
        }

        @Override // defpackage.m2i
        public void onError(cbf cbfVar) {
            this.a.onError((dbf) cbfVar);
        }

        @Override // defpackage.m2i
        public void onRelease() {
            this.a.onRecordReleased();
        }

        @Override // defpackage.m2i
        public void onStart(boolean z) {
            this.a.onRecordStarted(z);
        }
    }

    public class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 0) {
                    q1i.c("mRecordHandle: ", "msg.what: " + message.what);
                    i5c.this.e.set(false);
                    if (i5c.this.c == null) {
                        i5c.this.initRetry();
                        i5c.this.startRetry();
                    }
                    i5c.this.startRecord();
                    return;
                }
                if (i == 1) {
                    q1i.c("mRecordHandle: ", "msg.what: " + message.what);
                    i5c.this.stop(((Boolean) message.obj).booleanValue());
                    return;
                }
                if (i != 2) {
                    return;
                }
                q1i.c("mRecordHandle: ", "msg.what: " + message.what);
                i5c.this.release();
            } catch (Exception e) {
                q1i.b(i5c.Z, "Exception：" + e.getMessage());
                if (i5c.this.d != null) {
                    i5c.this.d.onError(new cbf(sw4.k4));
                }
            }
        }
    }

    public static class d {
        public int a = 1;
        public int b = 16000;
        public short c = 1;
        public int d = 2;
        public int e = 0;
        public mj3 f;

        public static d build() {
            return new d();
        }

        public int getAudioFormat() {
            return this.d;
        }

        public int getAudioSource() {
            return this.a;
        }

        public int getBufferSize() {
            return this.e;
        }

        public short getChannel() {
            return this.c;
        }

        public mj3 getDecibelListener() {
            return this.f;
        }

        public int getRate() {
            return this.b;
        }

        public d setAudioFormat(int i) {
            this.d = i;
            return this;
        }

        public d setAudioSource(int i) {
            this.a = i;
            return this;
        }

        public d setBufferSize(int i) {
            this.e = i;
            return this;
        }

        public d setChannel(short s) {
            this.c = s;
            return this;
        }

        public d setDecibelListener(mj3 mj3Var) {
            this.f = mj3Var;
            return this;
        }

        public d setRate(int i) {
            this.b = i;
            return this;
        }
    }

    public interface e {
        void onFinish();
    }

    public i5c(d dVar, j5c.a aVar) {
        setListener(aVar);
        init(dVar.a, dVar.b, dVar.c, dVar.d, dVar.e);
    }

    private int calculateVolume(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i = 0; i < bArr.length; i += 2) {
            int i2 = (bArr[i] & 255) + ((bArr[i + 1] & 255) << 8);
            if (i2 >= 32768) {
                i2 = 65535 - i2;
            }
            dAbs += (double) Math.abs(i2);
        }
        return (int) (Math.log10(((dAbs / ((double) bArr.length)) / 2.0d) + 1.0d) * 10.0d);
    }

    private double checkAudio(byte[] bArr, int i) {
        double dPow = 0.0d;
        if (bArr == null || i <= 0) {
            return 0.0d;
        }
        double d2 = 0.0d;
        for (byte b2 : bArr) {
            d2 += (double) b2;
        }
        double length = d2 / ((double) bArr.length);
        for (byte b3 : bArr) {
            dPow += Math.pow(((double) b3) - length, 2.0d);
        }
        return Math.sqrt(dPow / ((double) (bArr.length - 1)));
    }

    private void init(int i, int i2, short s, int i3, int i4) {
        this.N = i;
        this.C = i2;
        this.L = s;
        this.M = i3;
        this.Q = i4;
        int i5 = this.F;
        if (i5 < 40 || i5 > 100) {
            this.F = 40;
        }
        this.H = 10;
        setPriority(10);
        setFinishListener(new a());
        start();
        q1i.c(Z, "START RUN");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRetry() throws InterruptedException, cbf {
        if (this.e.get()) {
            return;
        }
        try {
            i(this.L, this.C, this.F, this.M, this.Q);
        } catch (Exception unused) {
            Thread.sleep(40L);
            throw new cbf(sw4.k4);
        }
    }

    private int readRecordData() throws cbf {
        m2i m2iVar;
        String str;
        AudioRecord audioRecord = this.c;
        if (audioRecord == null) {
            str = "mRecorder is null";
        } else {
            if (this.d != null) {
                byte[] bArr = this.b;
                int i = audioRecord.read(bArr, 0, bArr.length);
                if (i > 0 && (m2iVar = this.d) != null) {
                    m2iVar.onBuffer(this.b, 0, i);
                    this.d.onDecibel(calculateVolume(this.b));
                } else if (i < 0) {
                    q1i.b(Z, "Record read data error: " + i);
                    m2i m2iVar2 = this.d;
                    if (m2iVar2 != null) {
                        m2iVar2.onError(new cbf(sw4.k4));
                    }
                    throw new cbf(sw4.k4);
                }
                return i;
            }
            str = "mOutListener is null";
        }
        q1i.b(Z, str);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        synchronized (this) {
            try {
                try {
                    if (this.c != null) {
                        q1i.a(Z, "release record begin");
                        this.c.release();
                        this.c = null;
                        m2i m2iVar = this.d;
                        if (m2iVar != null) {
                            m2iVar.onRelease();
                            this.d = null;
                        }
                        q1i.a(Z, "release record over");
                    }
                } catch (Exception e2) {
                    q1i.b(Z, "Exception：" + e2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecord() throws InterruptedException, cbf {
        m2i m2iVar = this.d;
        boolean z = true;
        if (m2iVar != null) {
            m2iVar.onStart(true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.e.get()) {
            int recordData = readRecordData();
            if (z) {
                this.f += (double) recordData;
                double d2 = this.m;
                byte[] bArr = this.b;
                this.m = d2 + checkAudio(bArr, bArr.length);
                if (System.currentTimeMillis() - jCurrentTimeMillis >= 1000) {
                    if (this.f == 0.0d || this.m == 0.0d) {
                        q1i.b(Z, "checkDataSum=" + this.f + ",checkStandDev=" + this.m);
                        q1i.b(Z, "cannot get record permission, get invalid audio data.");
                        throw new cbf(sw4.k4);
                    }
                    z = false;
                }
            }
            if (this.b.length > recordData) {
                q1i.c(Z, "current record read size is less than buffer size: " + recordData);
                Thread.sleep((long) this.H);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetry() throws InterruptedException, cbf {
        int i = 0;
        while (!this.e.get()) {
            try {
                this.c.startRecording();
                if (this.c.getRecordingState() == 3) {
                    return;
                }
                q1i.b(Z, "recorder state is not recoding");
                throw new cbf(sw4.k4);
            } catch (Exception unused) {
                i++;
                if (i >= 10) {
                    q1i.b(Z, "recoder start failed");
                    throw new cbf(sw4.k4);
                }
                Thread.sleep(40L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop(boolean z) {
        if (z) {
            synchronized (this) {
                try {
                    try {
                        q1i.a(Z, "stopRecord...release");
                        AudioRecord audioRecord = this.c;
                        if (audioRecord != null) {
                            if (3 == audioRecord.getRecordingState() && 1 == this.c.getState()) {
                                q1i.a(Z, "stopRecord releaseRecording ing...");
                                this.c.release();
                                q1i.a(Z, "stopRecord releaseRecording end...");
                                this.c = null;
                            }
                            m2i m2iVar = this.d;
                            if (m2iVar != null) {
                                m2iVar.onRelease();
                                this.d = null;
                            }
                        }
                    } catch (Exception e2) {
                        q1i.b(Z, "Exception: " + e2.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        q1i.a(Z, "stop record");
    }

    public void finalize() throws Throwable {
        q1i.a(Z, "[finalize] release recoder");
        releaseRecord();
        super.finalize();
    }

    public void i(short s, int i, int i2, int i3, int i4) throws cbf {
        if (this.c != null) {
            q1i.a(Z, "[initRecord] recoder release first");
            release();
        }
        int i5 = (i2 * i) / 1000;
        int i6 = ((i5 * 64) * s) / 8;
        int i7 = s == 1 ? 2 : 3;
        int minBufferSize = AudioRecord.getMinBufferSize(i, i7, i3);
        AudioRecord audioRecord = new AudioRecord(this.N, i, i7, i3, i6 < minBufferSize ? minBufferSize : i6);
        this.c = audioRecord;
        if (i4 == 0) {
            i4 = ((i5 * s) * 16) / 8;
        }
        this.b = new byte[i4];
        if (audioRecord.getState() != 1) {
            q1i.b(Z, "create Audio Record error! Recorder state" + this.c.getState());
            m2i m2iVar = this.d;
            if (m2iVar != null) {
                m2iVar.onError(new cbf(sw4.k4));
            }
            throw new cbf(sw4.k4);
        }
    }

    public void releaseRecord() {
        if (this.Y == null) {
            q1i.b(Z, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        this.Y.sendMessage(messageObtain);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        q1i.c("PcmRecord", "run....");
        try {
            initRetry();
            startRetry();
            Looper.prepare();
            this.Y = new c();
            this.X.onFinish();
            Looper.loop();
        } catch (Exception e2) {
            q1i.b("PcmRecord", "Exception：" + e2.getMessage());
            m2i m2iVar = this.d;
            if (m2iVar != null) {
                m2iVar.onError(new cbf(sw4.k4));
            }
        }
    }

    public void setFinishListener(e eVar) {
        this.X = eVar;
    }

    public void setListener(j5c.a aVar) {
        this.d = new b(aVar);
    }

    public void startRecording() {
        if (this.Y == null) {
            q1i.b(Z, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.Y.sendMessage(messageObtain);
    }

    public void stopRecord(boolean z) {
        if (this.Y == null) {
            q1i.b(Z, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = Boolean.valueOf(z);
        q1i.c("mRecordHandle: ", "stopRecord " + messageObtain.what);
        this.e.set(true);
        this.Y.sendMessage(messageObtain);
    }

    public i5c(ecd.d dVar, m2i m2iVar) {
        setListener(m2iVar);
        init(dVar.getSource(), dVar.getRate(), dVar.getChannel(), dVar.getFormat(), dVar.getSize());
    }

    public void setListener(m2i m2iVar) {
        this.d = m2iVar;
    }
}
