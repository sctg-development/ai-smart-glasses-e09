package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.iflytek.aikit.core.AiHelper;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class xhb {
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final String l = "e0e26945b";
    public static final String m = "OfflineRecognizer";
    public mk a;
    public dib.h c;
    public phb d;
    public Future<?> e;
    public long f;
    public StringBuilder b = new StringBuilder();
    public sk h = new a();
    public Handler g = new Handler(Looper.getMainLooper());

    public class a implements sk {
        public a() {
        }

        @Override // defpackage.sk
        public void onError(int i, int i2, String str, Object obj) {
        }

        @Override // defpackage.sk
        public void onEvent(int i, int i2, List<yk> list, Object obj) {
        }

        @Override // defpackage.sk
        public void onResult(int i, List<yk> list, Object obj) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                byte[] value = list.get(i2).getValue();
                if (value != null) {
                    int status = list.get(i2).getStatus();
                    StringBuilder sb = new StringBuilder();
                    sb.append("onResult: status ");
                    sb.append(status);
                    if (status == 2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("onRecognizeVadTimeOut: ");
                        sb2.append(System.currentTimeMillis() - xhb.this.f);
                        if (xhb.this.c != null) {
                            xhb.this.c.onRecognizeVadTimeOut();
                        }
                    } else {
                        xhb.this.f = System.currentTimeMillis();
                    }
                    String key = list.get(i2).getKey();
                    int value2 = list.get(i2).getType().getValue();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("onResult: key ");
                    sb3.append(key);
                    sb3.append(",type ");
                    sb3.append(value2);
                    sb3.append(", handleID ");
                    sb3.append(i);
                    try {
                        String str = (xhb.this.d != null ? xhb.this.d.getRecognizeLanguageType() : 0) == 0 ? new String(value, "GBK") : new String(value, "UTF-8");
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("onResult: ");
                        sb4.append(str);
                        if (!key.equals("pgs") && key.equals("plain")) {
                            if (!TextUtils.isEmpty(str)) {
                                str = str.replaceAll("\\[.*?\\]", "");
                            }
                            xhb.this.b.append(str);
                            if (xhb.this.c != null) {
                                xhb.this.c.onRecognizeResult(xhb.this.b.toString(), str);
                            }
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            xhb.this.writePcmFileData(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writePcmFileData(String str) {
        al alVar = al.BEGIN;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] stream = readStream(str);
            StringBuilder sb = new StringBuilder();
            sb.append("writePcmFileData: readStream ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            if (stream != null && stream.length > 44) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                khb.getInstance().getBufferSizeInBytes();
                write(alVar, stream);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("writePcmFileData: write data ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                write(al.END, new byte[0]);
                return;
            }
            Log.e(m, "pcm 当前文件大小异常！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cancelWritePcmFileData() {
        Future<?> future = this.e;
        if (future == null || future.isDone()) {
            return;
        }
        this.e.cancel(true);
        this.e = null;
    }

    public void clearData() {
        cancelWritePcmFileData();
        clearPlainStringBuilder();
    }

    public void clearPlainStringBuilder() {
        this.b.setLength(0);
    }

    public void end() {
        AiHelper.getInst().end(this.a);
        cancelWritePcmFileData();
        clearPlainStringBuilder();
    }

    public void engineUnInit() {
        AiHelper.getInst().engineUnInit(l);
        cancelWritePcmFileData();
    }

    public void read() {
        try {
            int i2 = AiHelper.getInst().read(l, this.a);
            if (i2 != 0) {
                Log.e(m, "start read failed" + i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public byte[] readStream(String str) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[10240];
        while (true) {
            int i2 = fileInputStream.read(bArr);
            if (-1 == i2) {
                byteArrayOutputStream.close();
                fileInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public void registerListener() {
        AiHelper.getInst().registerListener(l, this.h);
    }

    public void setFromLanguage(phb phbVar) {
        this.d = phbVar;
        start();
    }

    public void setOfflineSdkListener(dib.h hVar) {
        this.c = hVar;
    }

    public void start() {
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.param("languageType", this.d.getRecognizeLanguageType());
        c0267aBuilder.param("vadOn", true);
        c0267aBuilder.param("rltSep", "blank");
        c0267aBuilder.param("vadEnergyThreshold", 9);
        c0267aBuilder.param("vadThreshold", 0.1332d);
        c0267aBuilder.param("vadSpeechEnd", 150000);
        c0267aBuilder.param("vadResponsetime", 170000);
        c0267aBuilder.param("vadLinkOn", false);
        c0267aBuilder.param("pureEnglish", false);
        c0267aBuilder.param("outputType", 1);
        c0267aBuilder.param("puncCache", false);
        if (phb.PT.getRecognizeLanguageType() == this.d.getRecognizeLanguageType() || phb.VI.getRecognizeLanguageType() == this.d.getRecognizeLanguageType() || phb.HI.getRecognizeLanguageType() == this.d.getRecognizeLanguageType()) {
            c0267aBuilder.param("postprocOn", false);
        } else {
            c0267aBuilder.param("postprocOn", true);
        }
        c0267aBuilder.param("vadEndGap", 40);
        mk mkVarStart = AiHelper.getInst().start(l, c0267aBuilder.build(), null);
        this.a = mkVarStart;
        if (mkVarStart.isSuccess()) {
            return;
        }
        Log.e(m, "recognize ERROR::START | handle code:" + this.a.getCode());
    }

    public void write(String str) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            this.e = gib.postOnBackgroundThread(new b(str));
        }
    }

    public void write(al alVar, byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("write: status ");
        sb.append(alVar.name());
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        try {
            gj.a aVarData = gj.get("input").encoding(gj.j).data(bArr);
            aVarData.status(alVar);
            c0267aBuilder.payload(aVarData.valid());
            int iWrite = AiHelper.getInst().write(c0267aBuilder.build(), this.a);
            if (iWrite != 0) {
                Log.e(m, "recognize write failed " + iWrite);
            } else {
                read();
            }
        } catch (Exception e) {
            Log.e(m, "recognize write: " + e.toString());
        }
    }
}
