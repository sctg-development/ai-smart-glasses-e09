package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.iflytek.aikit.core.AiHelper;
import com.platon.offlinesdk.R;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class dib {
    public static final String w = "OfflineSdkManager";
    public int a;
    public Context b;
    public Handler c;
    public xhb d;
    public hib e;
    public iib f;
    public volatile boolean g;
    public phb h;
    public phb i;
    public List<h> j;
    public String k;
    public String l;
    public String m;
    public File n;
    public boolean o;
    public boolean p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public e03 v;

    public class a implements h {
        public a() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int i) {
        }

        @Override // dib.h
        public void onRecognizeResult(String str, String str2) {
            dib.this.s = str;
            dib.this.u = str2;
            dib.getInstance().translate(str2, false);
            for (h hVar : dib.this.j) {
                if (hVar != null) {
                    hVar.onRecognizeResult(str, dib.this.u);
                }
            }
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String str, String str2) {
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String str) {
        }

        @Override // dib.h
        public void onTtsResult(String str) {
        }
    }

    public class b implements h {
        public b() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int i) {
        }

        @Override // dib.h
        public void onRecognizeResult(String str, String str2) {
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String str, String str2) {
            dib.this.r = str;
            dib.this.t = str2;
            dib.getInstance().runTts(str2);
            for (h hVar : dib.this.j) {
                if (hVar != null) {
                    hVar.onTranslateResult(str, str2);
                }
            }
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String str) {
        }

        @Override // dib.h
        public void onTtsResult(String str) {
        }
    }

    public class c implements h {
        public c() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int i) {
        }

        @Override // dib.h
        public void onRecognizeResult(String str, String str2) {
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String str, String str2) {
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String str) {
        }

        @Override // dib.h
        public void onTtsResult(String str) {
            dib.this.n = new File(str);
            if (!dib.this.g && dib.this.p && dib.this.n != null && dib.this.n.exists()) {
                sf0.getInstance().startPlay(dib.this.n.getAbsolutePath());
            }
            for (h hVar : dib.this.j) {
                if (hVar != null) {
                    hVar.onTtsResult(str);
                }
            }
        }
    }

    public class d implements e03 {
        public d() {
        }

        @Override // defpackage.eg0
        public void onAuthStateChange(ow4 ow4Var, int i) {
            Log.i(dib.w, "core listener code:" + i);
            for (h hVar : dib.this.j) {
                if (hVar != null) {
                    hVar.onAuthResult(i);
                }
            }
            int i2 = f.a[ow4Var.ordinal()];
            if (i2 == 1) {
                dib.this.a = i;
                if (i == 0) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("onAuthStateChange: SDK授权失败，授权码为: ");
                sb.append(dib.this.a);
                return;
            }
            if (i2 != 2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onAuthStateChange: SDK状态：其他错误");
                sb2.append(i);
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("onAuthStateChange: SDK状态：HTTP认证结果");
                sb3.append(i);
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ com.iflytek.aikit.core.c.d b;

        public e(Context context, com.iflytek.aikit.core.c.d dVar) {
            this.a = context;
            this.b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AiHelper.getInst().initEntry(this.a, this.b);
        }
    }

    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ow4.values().length];
            a = iArr;
            try {
                iArr[ow4.AUTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ow4.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class g {
        public String a;
        public String b;
        public String c;
        public String d;

        public static class a {
            public String a;
            public String b;
            public String c;

            public a apiKey(String str) {
                this.b = str;
                return this;
            }

            public a apiSecret(String str) {
                this.c = str;
                return this;
            }

            public a appId(String str) {
                this.a = str;
                return this;
            }

            public g build() {
                if (TextUtils.isEmpty(this.a)) {
                    throw new IllegalArgumentException("appId cannot be null");
                }
                if (TextUtils.isEmpty(this.b)) {
                    throw new IllegalArgumentException("apiKey cannot be null");
                }
                if (TextUtils.isEmpty(this.c)) {
                    throw new IllegalArgumentException("apiSecret cannot be null");
                }
                return new g(this, null);
            }
        }

        public /* synthetic */ g(a aVar, a aVar2) {
            this(aVar);
        }

        private g(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    public interface h {
        void offlineResourceMissing();

        void onAuthResult(int i);

        void onRecognizeResult(String str, String str2);

        void onRecognizeVadTimeOut();

        void onTranslateResult(String str, String str2);

        void onTtsConvertMp3Finish(String str);

        void onTtsResult(String str);
    }

    public static class i {
        public static final dib a = new dib(null);

        private i() {
        }
    }

    public /* synthetic */ dib(a aVar) {
        this();
    }

    public static dib getInstance() {
        return i.a;
    }

    private void initInfo(Context context) {
        if (context == null) {
            return;
        }
        this.k = context.getResources().getString(R.string.appId);
        this.l = context.getResources().getString(R.string.apiKey);
        this.m = context.getResources().getString(R.string.apiSecret);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$recognizeStartRecord$0(byte[] bArr, int i2, int i3) {
        if (khb.getInstance().getStatus() == khb.d.STATUS_START) {
            recognizeWrite(al.CONTINUE, bArr);
        }
    }

    private void setOfflineListener() {
        this.d.setOfflineSdkListener(new a());
        this.e.setOfflineSdkListener(new b());
        this.f.setOfflineSdkListener(new c());
    }

    public void engineInit() {
        this.d.registerListener();
        this.e.registerListener();
        this.f.registerListener();
    }

    public void engineUninit() {
        khb.getInstance().stopRecord();
        sf0.getInstance().stopPlay();
        this.d.engineUnInit();
        this.e.engineUnInit();
        this.f.engineUnInit();
    }

    public int getAuthResult() {
        return this.a;
    }

    public Context getContext() {
        return this.b;
    }

    public hib getOfflineTransfer() {
        return this.e;
    }

    public void initDirs(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getExternalFilesDir("").getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(bib.b);
        sb.append(str);
        bib.a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("initSDK: WORK_DIR = ");
        sb2.append(bib.a);
        bib.c = bib.a + "download/";
        StringBuilder sb3 = new StringBuilder();
        sb3.append("initSDK: DOWNLOAD_DIR = ");
        sb3.append(bib.c);
        bib.d = bib.c + "base/";
        bib.e = bib.c + "lan/";
        File file = new File(bib.a);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(bib.c);
        if (file2.exists()) {
            return;
        }
        file2.mkdirs();
    }

    public void initSDK(Context context) {
        initInfo(context);
        initSDK(context, new g.a().appId(this.k).apiKey(this.l).apiSecret(this.m).build());
    }

    public boolean isRecordStart() {
        return this.g;
    }

    public void playPcm(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || file.length() == 0) {
            return;
        }
        sf0.getInstance().startPlay(str);
    }

    public void recognizeEnd() {
        this.d.end();
        this.e.clearTranslateStringBuilder();
    }

    public void recognizeRead() {
        this.d.read();
    }

    public void recognizeStart(String str) {
        this.d.start();
        setTtsFileName(str);
    }

    public void recognizeStartRecord() {
        recognizeStartRecord("");
    }

    public void recognizeStopRecord() {
        if (!jib.isFastClick() && this.g) {
            this.g = false;
            this.q = khb.getInstance().stopRecord();
            recognizeWrite(al.END, new byte[]{1});
            File file = this.n;
            if (file == null || !file.exists()) {
                return;
            }
            if (!this.g && this.p) {
                sf0.getInstance().startPlay(this.n.getAbsolutePath());
            }
            for (h hVar : this.j) {
                if (hVar != null) {
                    hVar.onRecognizeResult(this.s, this.u);
                    hVar.onTranslateResult(this.r, this.t);
                    hVar.onTtsResult(this.n.getAbsolutePath());
                }
            }
        }
    }

    public void recognizeWrite(al alVar, byte[] bArr) {
        this.d.write(alVar, bArr);
    }

    public void removeOfflineSdkListener(h hVar) {
        this.j.remove(hVar);
    }

    public void runTts(String str) {
        this.f.runTTS(str);
    }

    public void setLanguage(phb phbVar, phb phbVar2) {
        getInstance().engineUninit();
        getInstance().engineInit();
        this.h = phbVar;
        this.i = phbVar2;
        this.d.setFromLanguage(phbVar);
        this.e.setTransType(phbVar.getCode() + phbVar2.getCode());
        this.f.setTtsLanguage(phbVar2);
    }

    public void setOfflineSdkListener(h hVar) {
        if (this.j.contains(hVar)) {
            return;
        }
        this.j.add(hVar);
    }

    public void setPcmFilePath(String str) {
        this.q = str;
    }

    public void setTtsFileName(String str) {
        this.f.setTtsFileName(str);
    }

    public void setTtsPlayOnRecordStop(boolean z) {
        this.p = z;
        if (z) {
            this.o = false;
        }
    }

    public void setTtsPlayOnRecording(boolean z) {
        this.o = z;
        if (z) {
            this.p = false;
        }
        this.f.setTtsPlayOnRecording(z);
    }

    public void stopPcmPlay() {
        sf0.getInstance().stopPlay();
    }

    public void translate(String str) {
        translate(str, true);
    }

    public void translateEnd() {
        this.e.end();
    }

    public void translateStart(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
        getInstance().stopPcmPlay();
        setTtsFileName(str2);
        translate(str);
    }

    public void writeFile(File file, byte[] bArr) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (Exception e2) {
            Log.e(w, "writeFile: " + e2.toString());
        }
    }

    private dib() {
        this.a = -1;
        this.j = new ArrayList();
        this.o = false;
        this.p = true;
        this.v = new d();
        this.c = new Handler(Looper.getMainLooper());
        this.d = new xhb();
        this.e = new hib();
        this.f = new iib();
        setOfflineListener();
    }

    public void recognizeStartRecord(String str) {
        if (jib.isFastClick() || this.g) {
            return;
        }
        this.g = true;
        this.n = null;
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        recognizeEnd();
        StringBuilder sb = new StringBuilder();
        sb.append("recognizeEnd time ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        recognizeStart(System.currentTimeMillis() + "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("recognizeStart time ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        sf0.getInstance().stopPlay();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("stopPlay time ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            this.q = bib.a + System.currentTimeMillis() + ".pcm";
        } else {
            this.q = str;
        }
        khb.getInstance().startRecord(this.q, new khb.c() { // from class: cib
            @Override // khb.c
            public final void recordOfByte(byte[] bArr, int i2, int i3) {
                this.a.lambda$recognizeStartRecord$0(bArr, i2, i3);
            }
        });
        StringBuilder sb4 = new StringBuilder();
        sb4.append("startRecord time ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis4);
    }

    public void translate(String str, boolean z) {
        if (z) {
            this.e.clearTranslateStringBuilder();
        }
        this.e.translate(str);
    }

    public void initSDK(Context context, g gVar) {
        if (context == null) {
            throw new IllegalArgumentException("initSDK failed, context cannot be null");
        }
        if (gVar != null) {
            this.b = context;
            initDirs(context);
            this.e.initInfo();
            this.f.initInfo();
            AiHelper.getInst().setLogInfo(a59.VERBOSE, 2, bib.a + "aikit/aeeLog.txt");
            AiHelper.getInst().setLogPath(bib.a + "aikit/aeeLog.txt");
            new Thread(new e(context, com.iflytek.aikit.core.c.d.builder().appId(gVar.a).apiKey(gVar.b).apiSecret(gVar.c).workDir(bib.a).build())).start();
            AiHelper.getInst().registerListener(this.v);
            return;
        }
        throw new IllegalArgumentException("initSDK failed, params cannot be null");
    }
}
