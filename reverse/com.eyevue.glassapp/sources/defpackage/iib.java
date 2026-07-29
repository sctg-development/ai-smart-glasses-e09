package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.aikit.core.AiHelper;
import com.watchfun.callvideo.base.BaseCallActivity;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class iib {
    public static String k = null;
    public static String l = null;
    public static final String m = "e09712bcb";
    public static final String n = "OfflineTts";
    public dib.h a;
    public mk c;
    public String d;
    public phb e;
    public int b = 1001;
    public uzh f = new uzh();
    public AtomicBoolean g = new AtomicBoolean(false);
    public boolean h = false;
    public sk i = new a();
    public Handler j = new Handler(Looper.myLooper(), new b());

    public class a implements sk {
        public a() {
        }

        @Override // defpackage.sk
        public void onError(int i, int i2, String str, Object obj) {
            StringBuilder sb = new StringBuilder();
            sb.append("能力运行出错，错误码:");
            sb.append(i2);
            sb.append(",错误信息:");
            sb.append(str);
        }

        @Override // defpackage.sk
        public void onEvent(int i, int i2, List<yk> list, Object obj) {
            if (i2 == ii.AEE_EVENT_END.getValue()) {
                iib.this.j.sendEmptyMessage(iib.this.b);
                return;
            }
            if (i2 == ii.AEE_EVENT_PROGRESS.getValue()) {
                int iBytesToInt = -1;
                int iBytesToInt2 = -1;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    yk ykVar = list.get(i3);
                    if (ykVar.getKey().equals("progress_pos")) {
                        iBytesToInt = f2b.bytesToInt(ykVar.getValue());
                    } else if (ykVar.getKey().equals("progress_len")) {
                        iBytesToInt2 = f2b.bytesToInt(ykVar.getValue());
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("handleID:");
                sb.append(i);
                sb.append("进度:");
                sb.append(iBytesToInt);
                sb.append(rc4.b);
                sb.append(iBytesToInt2);
            }
        }

        @Override // defpackage.sk
        public void onResult(int i, List<yk> list, Object obj) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                byte[] value = list.get(i2).getValue();
                if (value != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onResult:handleID:");
                    sb.append(i);
                    sb.append(j9h.c);
                    sb.append(list.get(i2).getKey());
                    iib.this.makeOutPutDir();
                    mhb.writeFile(iib.this.getOutFileName(), value);
                }
            }
        }
    }

    public class b implements Handler.Callback {

        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                File fileCreateMP3File = mhb.createMP3File(dib.getInstance().getContext());
                mhb.convertPCMToMP3(new File(this.a), fileCreateMP3File);
                if (iib.this.a != null) {
                    iib.this.a.onTtsConvertMp3Finish(fileCreateMP3File.getAbsolutePath());
                }
            }
        }

        public b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            if (message.what == iib.this.b) {
                mk unused = iib.this.c;
                String str = iib.l + File.separator + "OutPut_" + iib.this.d + ".pcm";
                StringBuilder sb = new StringBuilder();
                sb.append("输出的文件路径为:");
                sb.append(str);
                sf0.getInstance().setSampleRate(sf0.c.SAMPLE_RATE_24k);
                if (iib.this.h) {
                    sf0.getInstance().startPlay(str);
                }
                if (iib.this.a != null) {
                    iib.this.a.onTtsResult(str);
                }
                gib.postOnBackgroundThread(new a(str));
            }
            iib.this.g.set(false);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getOutFileName() {
        return l + File.separator + "OutPut_" + this.d + ".pcm";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeOutPutDir() {
        File file = new File(l);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void end() {
        if (this.c != null) {
            AiHelper.getInst().end(this.c);
        }
    }

    public void engineUnInit() {
        AiHelper.getInst().engineUnInit(m);
    }

    public uzh getXttsParams() {
        return this.f;
    }

    public void initInfo() {
        k = bib.a + "xtts";
        l = k + File.separator + "output";
        makeOutPutDir();
    }

    public void registerListener() {
        AiHelper.getInst().registerListener(m, this.i);
    }

    public int runTTS(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("runTTS: isStart ");
        sb.append(this.g.get());
        File file = new File(getOutFileName());
        if (file.exists()) {
            file.delete();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("runTTS: text:");
        sb2.append(str);
        sb2.append("vcn :");
        sb2.append(this.f.a);
        sb2.append(", pitch ");
        sb2.append(this.f.c);
        sb2.append(", language ");
        sb2.append(this.f.b);
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.payload(fl.get("text").data(str).valid());
        int iWrite = AiHelper.getInst().write(c0267aBuilder.build(), this.c);
        if (iWrite == 0) {
            return 1000;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("tts write失败:");
        sb3.append(iWrite);
        return 1003;
    }

    public void setOfflineSdkListener(dib.h hVar) {
        this.a = hVar;
    }

    public void setTtsFileName(String str) {
        this.d = str;
    }

    public void setTtsLanguage(phb phbVar) {
        this.e = phbVar;
        this.f.b = phbVar.getTtsLanguageType();
        this.f.a = uzh.getVcn(this.e.getTtsLanguageType());
        start();
    }

    public void setTtsPlayOnRecording(boolean z) {
        this.h = z;
    }

    public void setXttsParams(uzh uzhVar) {
        if (uzhVar != null) {
            this.f = uzhVar;
        }
    }

    public int start() {
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.param("vcn", this.f.a);
        c0267aBuilder.param(BaseCallActivity.s1, this.f.b);
        c0267aBuilder.param("textEncoding", "UTF-8");
        c0267aBuilder.param("pitch", this.f.c);
        c0267aBuilder.param("volume", this.f.e);
        c0267aBuilder.param("speed", this.f.d);
        mk mkVarStart = AiHelper.getInst().start(m, c0267aBuilder.build(), null);
        this.c = mkVarStart;
        if (mkVarStart.getCode() == 0) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("tts start failed:");
        sb.append(this.c.getCode());
        this.c = null;
        return 1002;
    }
}
