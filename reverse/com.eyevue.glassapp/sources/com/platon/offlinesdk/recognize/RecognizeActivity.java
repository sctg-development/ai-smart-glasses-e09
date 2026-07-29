package com.platon.offlinesdk.recognize;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.platon.offlinesdk.R;
import defpackage.bib;
import defpackage.ce4;
import defpackage.cf4;
import defpackage.dib;
import defpackage.dpg;
import defpackage.f07;
import defpackage.fib;
import defpackage.jh8;
import defpackage.l1b;
import defpackage.mhb;
import defpackage.of4;
import defpackage.phb;
import defpackage.sf0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RecognizeActivity extends AppCompatActivity {
    public static final String M = "RecognizeActivity";
    public static final String N = "base";
    public jh8 C;
    public String F;
    public String H;
    public TextView a;
    public File b;
    public String c;
    public RecyclerView e;
    public Handler m;
    public boolean d = true;
    public List<ce4> f = new ArrayList();
    public String L = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecognizeActivity.this.c = cf4.getInstance().downloadOfflineBasicResource("");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecognizeActivity.this.c = cf4.getInstance().downloadOfflineLanguageResource(dpg.e, "");
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecognizeActivity.this.d) {
                cf4.getInstance().pause(RecognizeActivity.this.c);
                RecognizeActivity.this.d = false;
            } else {
                cf4.getInstance().resume(RecognizeActivity.this.c);
                RecognizeActivity.this.d = true;
            }
        }
    }

    public class d implements cf4.e {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        /* JADX INFO: renamed from: com.platon.offlinesdk.recognize.RecognizeActivity$d$d, reason: collision with other inner class name */
        public class RunnableC0276d implements Runnable {
            public RunnableC0276d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecognizeActivity.this.C.setData(RecognizeActivity.this.f);
            }
        }

        public d() {
        }

        @Override // cf4.e
        public void onComplete(String str, File file) {
            StringBuilder sb = new StringBuilder();
            sb.append("onComplete: ");
            sb.append(str);
            sb.append("file: ");
            sb.append(file);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.SUCCESS);
                RecognizeActivity.this.m.postDelayed(new RunnableC0276d(), 1000L);
            }
        }

        @Override // cf4.e
        public void onCopy(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onCopy: taskId ");
            sb.append(str);
        }

        @Override // cf4.e
        public void onError(String str, int i, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("onError: taskId ");
            sb.append(str);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.FAILED);
                RecognizeActivity.this.m.postDelayed(new e(), 1000L);
            }
        }

        @Override // cf4.e
        public void onPaused(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onPaused: taskId ");
            sb.append(str);
        }

        @Override // cf4.e
        public void onProgress(String str, int i) {
            StringBuilder sb = new StringBuilder();
            sb.append("onProgress: progress ");
            sb.append(i);
            sb.append(",taskId ");
            sb.append(str);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setProgress(i);
                RecognizeActivity.this.m.postDelayed(new c(), 1000L);
            }
        }

        @Override // cf4.e
        public void onResumed(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onResumed: taskId ");
            sb.append(str);
        }

        @Override // cf4.e
        public void onStart(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStart: ");
            sb.append(str);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.DOWNLOADING);
                RecognizeActivity.this.m.post(new a());
            }
        }

        @Override // cf4.e
        public void onUnzip(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onUnzip: taskId ");
            sb.append(str);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.UNZIPING);
                RecognizeActivity.this.m.postDelayed(new f(), 1000L);
            }
        }

        @Override // cf4.e
        public void onWaiting(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onWaiting: ");
            sb.append(str);
            ce4 ce4VarFindDownloadBean = RecognizeActivity.this.findDownloadBean(str);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.DOWNLOADING);
                RecognizeActivity.this.m.postDelayed(new b(), 1000L);
            }
        }
    }

    public class e extends TypeToken<List<fib>> {
        public e() {
        }
    }

    public class f implements dib.h {
        public f() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int i) {
        }

        @Override // dib.h
        public void onRecognizeResult(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append("onRecognizeResult result: ");
            sb.append(str);
            sb.append("\n currentRecognizedParagrah: ");
            sb.append(str2);
            RecognizeActivity.this.H = str;
            RecognizeActivity.this.L = str2;
            RecognizeActivity.this.a.setText(str2);
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append("onTranslateResult result: ");
            sb.append(str);
            sb.append("\n currentTransParagrah: ");
            sb.append(str2);
            RecognizeActivity.this.a.getText().toString();
            RecognizeActivity.this.a.setText(RecognizeActivity.this.L + "\n" + str2);
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("onTtsConvertMp3Finish: ");
            sb.append(str);
        }

        @Override // dib.h
        public void onTtsResult(String str) {
            RecognizeActivity.this.b = new File(str);
        }
    }

    public class g implements jh8.b {
        public g() {
        }

        @Override // jh8.b
        public void onClick(ce4 ce4Var, int i) {
            String name = ce4Var.getName();
            String strDownloadOfflineBasicResource = "base".equals(name) ? cf4.getInstance().downloadOfflineBasicResource(ce4Var.getUrl()) : cf4.getInstance().downloadOfflineLanguageResource(name, ce4Var.getUrl());
            ce4Var.setDownloadStatus(of4.DOWNLOADING);
            ce4Var.setTaskId(strDownloadOfflineBasicResource);
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecognizeActivity.this.a.setText("");
            dib.getInstance().setLanguage(phb.EN, phb.KO);
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecognizeActivity.this.a.setText("");
            dib.getInstance().setLanguage(phb.EN, phb.JA);
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecognizeActivity.this.a.setText("");
            RecognizeActivity.this.H = "";
            dib.getInstance().setLanguage(phb.CN, phb.EN);
            RecognizeActivity.this.F = bib.a + System.currentTimeMillis() + ".pcm";
            dib.getInstance().recognizeStartRecord(RecognizeActivity.this.F);
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dib.getInstance().recognizeStopRecord();
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sf0.getInstance().setSampleRate(sf0.c.SAMPLE_RATE_44k);
            sf0.getInstance().startPlay(RecognizeActivity.this.F);
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sf0.getInstance().setSampleRate(sf0.c.SAMPLE_RATE_44k);
            sf0.getInstance().startPlay(bib.a + "test.pcm");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ce4 findDownloadBean(String str) {
        for (ce4 ce4Var : this.f) {
            if (TextUtils.equals(ce4Var.getTaskId(), str)) {
                return ce4Var;
            }
        }
        return null;
    }

    private int findDownloadBeanPos(String str) {
        Iterator<ce4> it = this.f.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getTaskId(), str)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private void initListData() throws Throwable {
        String textFromAssets = mhb.getTextFromAssets(this, "offline_sdk_resource.json");
        StringBuilder sb = new StringBuilder();
        sb.append("initListData: json ");
        sb.append(textFromAssets);
        List<fib> list = (List) f07.fromJson(textFromAssets, new e().getType());
        String[] strArr = {"base", "ar", "cn", dpg.i, dpg.c, dpg.g, dpg.f, dpg.n, dpg.d, dpg.e, dpg.l, dpg.h, dpg.k, dpg.j};
        List<ce4> allDownloadData = cf4.getInstance().getAllDownloadData();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onResume: getAllDownloadData ");
        sb2.append(allDownloadData.toString());
        int i2 = 0;
        for (fib fibVar : list) {
            ce4 ce4Var = new ce4();
            if (14 > i2) {
                ce4Var.setName(strArr[i2]);
            }
            ce4Var.setResourceCode(fibVar.getAbbr());
            ce4Var.setUrl(fibVar.getDownload_url());
            ce4Var.setSize(fibVar.getSize());
            for (ce4 ce4Var2 : allDownloadData) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("onResume: tmp.getUrl ");
                sb3.append(ce4Var2.getUrl());
                sb3.append(",bean.getUrl ");
                sb3.append(ce4Var.getUrl());
                if (TextUtils.equals(ce4Var2.getUrl(), ce4Var.getUrl())) {
                    ce4Var.setTaskId(ce4Var2.getTaskId());
                    ce4Var.setDownloadStatus(ce4Var2.getDownloadStatus());
                    ce4Var.setProgress(ce4Var2.getProgress());
                    break;
                }
            }
            this.f.add(ce4Var);
            i2++;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@l1b Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recognize);
        this.m = new Handler(Looper.getMainLooper());
        initListData();
        dib.getInstance().engineInit();
        dib.getInstance().setOfflineSdkListener(new f());
        this.e = (RecyclerView) findViewById(R.id.rv_language);
        this.C = new jh8(this, this.f);
        this.e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.e.setAdapter(this.C);
        this.C.setListener(new g());
        findViewById(R.id.button_choose_ko).setOnClickListener(new h());
        findViewById(R.id.button_choose_ja).setOnClickListener(new i());
        findViewById(R.id.button_start_record).setOnClickListener(new j());
        findViewById(R.id.button_stop_record).setOnClickListener(new k());
        findViewById(R.id.button_play_one).setOnClickListener(new l());
        findViewById(R.id.button_play_two).setOnClickListener(new m());
        findViewById(R.id.button_download_basic).setOnClickListener(new a());
        findViewById(R.id.button_download_language_en).setOnClickListener(new b());
        findViewById(R.id.button_download_pause).setOnClickListener(new c());
        cf4.getInstance().setDownloadListener(new d());
        this.a = (TextView) findViewById(R.id.tv_result);
        dib.getInstance().setLanguage(phb.CN, phb.JA);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        dib.getInstance().engineUninit();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
