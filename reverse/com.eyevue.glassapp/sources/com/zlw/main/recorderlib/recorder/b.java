package com.zlw.main.recorderlib.recorder;

import android.media.AudioFormat;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import defpackage.a69;
import defpackage.fbd;
import defpackage.gbd;
import defpackage.gka;
import defpackage.ibd;
import defpackage.lf0;
import defpackage.mf0;
import defpackage.nrf;
import defpackage.obd;
import defpackage.uf5;
import defpackage.wbd;
import defpackage.xbd;
import defpackage.xoh;
import defpackage.yi1;
import defpackage.zi5;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static final String o = "b";
    public static volatile b p = null;
    public static final int q = 1;
    public xbd b;
    public fbd c;
    public wbd d;
    public obd e;
    public gbd f;
    public com.zlw.main.recorderlib.recorder.a g;
    public g h;
    public gka m;
    public volatile h a = h.IDLE;
    public Handler i = new Handler(Looper.getMainLooper());
    public File j = null;
    public File k = null;
    public List<File> l = new ArrayList();
    public uf5 n = new uf5(uf5.b.Original);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b.onStateChange(b.this.a);
        }
    }

    /* JADX INFO: renamed from: com.zlw.main.recorderlib.recorder.b$b, reason: collision with other inner class name */
    public class RunnableC0293b implements Runnable {
        public RunnableC0293b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.b != null) {
                b.this.b.onStateChange(h.FINISH);
            }
            if (b.this.e != null) {
                b.this.e.onResult(b.this.j);
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b.onError(this.a);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ byte[] a;

        public d(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] bArrMakeFftData;
            if (b.this.c != null) {
                b.this.c.onData(this.a);
            }
            if ((b.this.f == null && b.this.d == null) || (bArrMakeFftData = b.this.n.makeFftData(this.a)) == null) {
                return;
            }
            if (b.this.d != null) {
                b.this.d.onSoundSize(b.this.getDb(bArrMakeFftData));
            }
            if (b.this.f != null) {
                b.this.f.onFftData(bArrMakeFftData);
            }
        }
    }

    public class e implements gka.b {
        public e() {
        }

        @Override // gka.b
        public void onFinish() {
            b.this.notifyFinish();
            b.this.m = null;
        }
    }

    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.zlw.main.recorderlib.recorder.a.EnumC0292a.values().length];
            a = iArr;
            try {
                iArr[com.zlw.main.recorderlib.recorder.a.EnumC0292a.MP3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.a.EnumC0292a.WAV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.zlw.main.recorderlib.recorder.a.EnumC0292a.PCM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @nrf({"MissingPermission"})
    public class g extends Thread {
        public AudioRecord a;
        public int b;

        public g() {
            this.b = AudioRecord.getMinBufferSize(b.this.g.getSampleRate(), b.this.g.getChannelConfig(), b.this.g.getEncodingConfig());
            a69.d(b.o, "record buffer size = %s", Integer.valueOf(this.b));
            if (b.this.g.getSource() != com.zlw.main.recorderlib.recorder.a.C || Build.VERSION.SDK_INT < 29) {
                this.a = new AudioRecord(1, b.this.g.getSampleRate(), b.this.g.getChannelConfig(), b.this.g.getEncodingConfig(), this.b);
                a69.i(b.o, "old audioRecord", new Object[0]);
            } else {
                if (ibd.getInstance().getMediaProjection() == null) {
                    b.this.e.onError("请授予屏幕权限！");
                    return;
                }
                AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(b.this.g.getEncodingConfig()).setSampleRate(b.this.g.getSampleRate()).setChannelMask(b.this.g.getChannelConfig()).build();
                mf0.a();
                this.a = new AudioRecord.Builder().setAudioFormat(audioFormatBuild).setBufferSizeInBytes(this.b).setAudioPlaybackCaptureConfig(lf0.a(ibd.getInstance().getMediaProjection()).addMatchingUsage(1).addMatchingUsage(14).build()).build();
                a69.i(b.o, "new audioRecord", new Object[0]);
            }
            if (b.this.g.getFormat() == com.zlw.main.recorderlib.recorder.a.EnumC0292a.MP3) {
                if (b.this.m == null) {
                    b.this.initMp3EncoderThread(this.b);
                } else {
                    a69.e(b.o, "mp3EncodeThread != null, 请检查代码", new Object[0]);
                }
            }
        }

        private void startMp3Recorder() {
            b.this.a = h.RECORDING;
            b.this.notifyState();
            try {
                this.a.startRecording();
                int i = this.b;
                short[] sArr = new short[i];
                while (b.this.a == h.RECORDING) {
                    int i2 = this.a.read(sArr, 0, i);
                    if (b.this.m != null) {
                        b.this.m.addChangeBuffer(new gka.a(sArr, i2));
                    }
                    b.this.notifyData(yi1.toBytes(sArr));
                }
                this.a.stop();
            } catch (Exception e) {
                a69.e(e, b.o, e.getMessage(), new Object[0]);
                b.this.notifyError("录音失败");
            }
            if (b.this.a == h.PAUSE) {
                a69.d(b.o, "暂停", new Object[0]);
                return;
            }
            b.this.a = h.IDLE;
            b.this.notifyState();
            b.this.stopMp3Encoded();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v2 */
        private void startPcmRecorder() throws Throwable {
            ?? r2;
            FileOutputStream fileOutputStream;
            Exception e;
            b.this.a = h.RECORDING;
            b.this.notifyState();
            Object[] objArr = new Object[0];
            a69.d(b.o, "开始录制 Pcm", objArr);
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(b.this.k);
                        try {
                            this.a.startRecording();
                            int i = this.b;
                            byte[] bArr = new byte[i];
                            while (b.this.a == h.RECORDING) {
                                int i2 = this.a.read(bArr, 0, i);
                                b.this.notifyData(bArr);
                                fileOutputStream.write(bArr, 0, i2);
                                fileOutputStream.flush();
                            }
                            this.a.stop();
                            b.this.l.add(b.this.k);
                            if (b.this.a == h.STOP) {
                                b.this.makeFile();
                            } else {
                                a69.i(b.o, "暂停！", new Object[0]);
                            }
                            fileOutputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            a69.e(e, b.o, e.getMessage(), new Object[0]);
                            b.this.notifyError("录音失败");
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (b.this.a != h.PAUSE) {
                                b.this.a = h.IDLE;
                                b.this.notifyState();
                                a69.d(b.o, "录音结束", new Object[0]);
                            }
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                } catch (Exception e4) {
                    fileOutputStream = null;
                    e = e4;
                } catch (Throwable th) {
                    r2 = 0;
                    th = th;
                    if (r2 != 0) {
                        try {
                            r2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
                if (b.this.a != h.PAUSE) {
                    b.this.a = h.IDLE;
                    b.this.notifyState();
                    a69.d(b.o, "录音结束", new Object[0]);
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = objArr;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            super.run();
            if (f.a[b.this.g.getFormat().ordinal()] != 1) {
                startPcmRecorder();
            } else {
                startMp3Recorder();
            }
        }
    }

    public enum h {
        IDLE,
        RECORDING,
        PAUSE,
        STOP,
        FINISH
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDb(byte[] bArr) {
        int iMin = Math.min(bArr.length, 128);
        double d2 = 0.0d;
        for (int i = 0; i < iMin; i++) {
            byte b = bArr[i];
            d2 += (double) (b * b);
        }
        int iLog10 = (int) (Math.log10(d2 / ((double) iMin)) * 20.0d);
        if (iLog10 < 0) {
            return 0;
        }
        return iLog10;
    }

    private String getTempFilePath() {
        String recordDir = this.g.getRecordDir();
        if (!zi5.createOrExistsDir(recordDir)) {
            a69.e(o, "文件夹创建失败：%s", recordDir);
        }
        return String.format(Locale.getDefault(), "%s%s.pcm", recordDir, String.format(Locale.getDefault(), "record_tmp_%s", zi5.getNowString(new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.SIMPLIFIED_CHINESE))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMp3EncoderThread(int i) {
        try {
            gka gkaVar = new gka(this.j, i);
            this.m = gkaVar;
            gkaVar.start();
        } catch (Exception e2) {
            a69.e(e2, o, e2.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeFile() throws Throwable {
        int i = f.a[this.g.getFormat().ordinal()];
        if (i != 1) {
            if (i == 2) {
                mergePcmFile();
                makeWav();
            } else if (i == 3) {
                mergePcmFile();
            }
            notifyFinish();
            a69.i(o, "录音完成！ path: %s ； 大小：%s", this.j.getAbsoluteFile(), Long.valueOf(this.j.length()));
        }
    }

    private void makeWav() throws Throwable {
        if (!zi5.isFile(this.j) || this.j.length() == 0) {
            return;
        }
        xoh.writeHeader(this.j, xoh.generateWavFileHeader((int) this.j.length(), this.g.getSampleRate(), this.g.getChannelCount(), this.g.getEncoding()));
    }

    private void mergePcmFile() {
        if (mergePcmFiles(this.j, this.l)) {
            return;
        }
        notifyError("合并失败");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[Catch: IOException -> 0x0085, TRY_LEAVE, TryCatch #3 {IOException -> 0x0085, blocks: (B:43:0x0081, B:47:0x0089), top: B:65:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x009b A[Catch: IOException -> 0x0097, TRY_LEAVE, TryCatch #1 {IOException -> 0x0097, blocks: (B:52:0x0093, B:56:0x009b), top: B:61:0x0093 }] */
    private boolean mergePcmFiles(File file, List<File> list) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null || list == null || list.size() <= 0) {
            return false;
        }
        byte[] bArr = new byte[1024];
        BufferedOutputStream bufferedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    for (int i = 0; i < list.size(); i++) {
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(list.get(i)));
                            while (true) {
                                int i2 = bufferedInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                bufferedOutputStream2.write(bArr, 0, i2);
                            }
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            bufferedOutputStream = bufferedOutputStream2;
                            a69.e(e, o, e.getMessage(), new Object[0]);
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                    return false;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    throw th;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    }
                    try {
                        bufferedOutputStream2.close();
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        list.get(i3).delete();
                    }
                    list.clear();
                    return true;
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyData(byte[] bArr) {
        if (this.c == null && this.d == null && this.f == null) {
            return;
        }
        this.i.post(new d(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyError(String str) {
        if (this.b == null) {
            return;
        }
        this.i.post(new c(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFinish() {
        a69.d(o, "录音结束 file: %s", this.j.getAbsolutePath());
        this.i.post(new RunnableC0293b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyState() {
        wbd wbdVar;
        if (this.b == null) {
            return;
        }
        this.i.post(new a());
        if ((this.a == h.STOP || this.a == h.PAUSE) && (wbdVar = this.d) != null) {
            wbdVar.onSoundSize(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMp3Encoded() {
        gka gkaVar = this.m;
        if (gkaVar != null) {
            gkaVar.stopSafe(new e());
        } else {
            a69.e(o, "mp3EncodeThread is null, 代码业务流程有误，请检查！！ ", new Object[0]);
        }
    }

    public static b x() {
        if (p == null) {
            synchronized (b.class) {
                try {
                    if (p == null) {
                        p = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return p;
    }

    public void A() {
        if (this.a != h.PAUSE) {
            a69.e(o, "状态异常当前状态： %s", this.a.name());
            return;
        }
        String tempFilePath = getTempFilePath();
        a69.i(o, "tmpPCM File: %s", tempFilePath);
        this.k = new File(tempFilePath);
        g gVar = new g();
        this.h = gVar;
        gVar.start();
    }

    public void B(fbd fbdVar) {
        this.c = fbdVar;
    }

    public void C(obd obdVar) {
        this.e = obdVar;
    }

    public void D(wbd wbdVar) {
        this.d = wbdVar;
    }

    public void E(xbd xbdVar) {
        this.b = xbdVar;
    }

    public void setRecordFftDataListener(gbd gbdVar) {
        this.f = gbdVar;
    }

    public void start(String str, com.zlw.main.recorderlib.recorder.a aVar) {
        this.g = aVar;
        if (this.a != h.IDLE && this.a != h.STOP) {
            a69.e(o, "状态异常当前状态： %s", this.a.name());
            return;
        }
        this.j = new File(str);
        String tempFilePath = getTempFilePath();
        String str2 = o;
        a69.d(str2, "----------------开始录制 %s------------------------", this.g.getFormat().name());
        a69.d(str2, "参数： %s", this.g.toString());
        a69.i(str2, "pcm缓存 tmpFile: %s", tempFilePath);
        a69.i(str2, "录音文件 resultFile: %s", str);
        this.k = new File(tempFilePath);
        g gVar = new g();
        this.h = gVar;
        gVar.start();
    }

    public void stop() throws Throwable {
        h hVar = this.a;
        h hVar2 = h.IDLE;
        if (hVar == hVar2) {
            a69.e(o, "状态异常当前状态： %s", this.a.name());
            return;
        }
        if (this.a != h.PAUSE) {
            this.a = h.STOP;
            notifyState();
        } else {
            makeFile();
            this.a = hVar2;
            notifyState();
            stopMp3Encoded();
        }
    }

    public h y() {
        return this.a;
    }

    public void z() {
        if (this.a != h.RECORDING) {
            a69.e(o, "状态异常当前状态： %s", this.a.name());
        } else {
            this.a = h.PAUSE;
            notifyState();
        }
    }
}
