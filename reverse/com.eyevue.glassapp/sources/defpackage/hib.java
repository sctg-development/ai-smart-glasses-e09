package defpackage;

import android.util.Log;
import com.iflytek.aikit.core.AiHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class hib {
    public static String k = null;
    public static final String l = "ed4f63e83";
    public static final String m = "OfflineTransfer";
    public mk a;
    public dib.h c;
    public String d;
    public volatile boolean e;
    public volatile boolean f;
    public StringBuilder b = new StringBuilder();
    public List<String> g = Collections.synchronizedList(new ArrayList());
    public StringBuilder h = new StringBuilder();
    public StringBuilder i = new StringBuilder();
    public sk j = new a();

    public class a implements sk {
        public a() {
        }

        @Override // defpackage.sk
        public void onError(int i, int i2, String str, Object obj) {
            Log.e(hib.m, "onError ERROR::" + str + ",err code:" + i2);
        }

        @Override // defpackage.sk
        public void onEvent(int i, int i2, List<yk> list, Object obj) {
            Log.i(hib.m, "OnEvent event code:" + i2);
            if (i2 == ii.AEE_EVENT_END.getValue()) {
                AiHelper.getInst().end(hib.this.a);
                if (hib.this.g.size() > 0) {
                    String str = (String) hib.this.g.get(0);
                    hib hibVar = hib.this;
                    hibVar.a = hibVar.start(str);
                    hib hibVar2 = hib.this;
                    hibVar2.doTranslate(hibVar2.h.toString());
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("onEvent: 翻译结果：");
                sb.append(hib.this.b.toString());
                if (hib.this.c != null) {
                    hib.this.c.onTranslateResult(hib.this.b.toString(), hib.this.i.toString());
                }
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
                    String str = new String(value);
                    if (hib.this.g.size() > 0) {
                        hib.this.h.append(str);
                    } else {
                        hib.this.i.append(str);
                        hib.this.b.append(str);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("trans onResult: ");
                    sb.append(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doTranslate(String str) {
        if (this.g.size() == 0) {
            return;
        }
        String str2 = this.g.get(0);
        this.g.remove(0);
        StringBuilder sb = new StringBuilder();
        sb.append("transfer type:");
        sb.append(str2);
        sb.append(",text: ");
        sb.append(str);
        mk mkVar = this.a;
        if (mkVar == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("doTranslate: handle is null for type: ");
            sb2.append(str2);
            return;
        }
        if (mkVar.getCode() != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("start失败:");
            sb3.append(this.a.getCode());
            return;
        }
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.payload(fl.get("txt").data(str).valid());
        int iWrite = AiHelper.getInst().write(c0267aBuilder.build(), this.a);
        if (iWrite != 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("translate write失败:");
            sb4.append(iWrite);
            if (iWrite == 18307) {
                this.f = false;
                Log.e(m, "doTranslate: 18307错误码，表示引擎未启动，需要重新启动引擎");
                engineStart();
                translate(str);
            }
        }
    }

    private void engineStart() {
        String str = this.d;
        if (str == null || str.length() < 4) {
            return;
        }
        this.g.clear();
        if (this.d.startsWith("cn") || this.d.endsWith("cn")) {
            this.g.add(this.d);
            this.a = start(this.d);
            return;
        }
        String str2 = this.d.substring(0, 2) + "cn";
        String str3 = "cn" + this.d.substring(2, 4);
        StringBuilder sb = new StringBuilder();
        sb.append("translate: transTypeOne ");
        sb.append(str2);
        sb.append(", transTypeTwo ");
        sb.append(str3);
        this.g.add(str2);
        this.g.add(str3);
        this.a = start(str2);
    }

    public void clearTranslateStringBuilder() {
        this.b.setLength(0);
        this.h.setLength(0);
        this.i.setLength(0);
    }

    public void end() {
        AiHelper.getInst().end(this.a);
        clearTranslateStringBuilder();
    }

    public void engineInit() {
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.param("res_dir", k + "/resource");
        c0267aBuilder.param("log_level", dpg.a);
        int iEngineInit = AiHelper.getInst().engineInit(l, c0267aBuilder.build());
        if (iEngineInit == 0) {
            this.e = true;
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("offlineTransfer engineInitFailed:");
        sb.append(iEngineInit);
    }

    public void engineUnInit() {
        if (this.e) {
            AiHelper.getInst().engineUnInit(l);
        }
        this.e = false;
        clearTranslateStringBuilder();
    }

    public void initInfo() {
        k = bib.a + "itrans";
    }

    public void registerListener() {
        AiHelper.getInst().registerListener(l, this.j);
        engineInit();
    }

    public void setOfflineSdkListener(dib.h hVar) {
        this.c = hVar;
    }

    public void setTransType(String str) {
        this.d = str;
        this.f = false;
    }

    public mk start(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("transfer start type:");
        sb.append(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.iflytek.aikit.core.a.C0267a c0267aBuilder = com.iflytek.aikit.core.a.builder();
        c0267aBuilder.param(p23.e, "type=" + str);
        c0267aBuilder.param("translateType", str);
        mk mkVarStart = AiHelper.getInst().start(l, c0267aBuilder.build(), null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("transfer engine start time : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        if (mkVarStart == null || mkVarStart.getCode() != 0) {
            Log.e(m, "offlineTransfer start failed: " + mkVarStart.getCode() + ", type: " + str);
        } else {
            Log.e(m, "offlineTransfer start success, type: " + str);
        }
        return mkVarStart;
    }

    public synchronized void translate(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("translate: transType:");
        sb.append(this.d);
        sb.append(",text:");
        sb.append(str);
        this.h.setLength(0);
        this.i.setLength(0);
        engineStart();
        doTranslate(str);
    }
}
