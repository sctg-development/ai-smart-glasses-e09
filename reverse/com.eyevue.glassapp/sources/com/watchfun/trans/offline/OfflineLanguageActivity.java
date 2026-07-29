package com.watchfun.trans.offline;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.utils.AppUtils;
import defpackage.ce4;
import defpackage.cf4;
import defpackage.d07;
import defpackage.dib;
import defpackage.dif;
import defpackage.eib;
import defpackage.eva;
import defpackage.gx2;
import defpackage.kb;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lhb;
import defpackage.of4;
import defpackage.on4;
import defpackage.vdg;
import defpackage.y6c;
import defpackage.yhb;
import defpackage.zhb;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class OfflineLanguageActivity extends BaseActivity<kb> {
    public static final String M = "OfflineLanguageActivity";
    public String C;
    public int F;
    public ce4 H;
    public RecyclerView a;
    public Handler c;
    public com.watchfun.trans.offline.a d;
    public String[] e;
    public on4 f;
    public List<ce4> b = new ArrayList();
    public long m = 2000;
    public long L = System.currentTimeMillis();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            OfflineLanguageActivity.this.finish();
        }
    }

    public class b implements dib.h {
        public b() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
        }

        @Override // dib.h
        public void onAuthResult(int code) {
            if (code == 0) {
                kxd.getInstance().putBoolean("TRANS_OFFLINE_AUTH_SUCCESS", true);
                lhb.getInstance().setOfflineSdkInit(true);
            }
        }

        @Override // dib.h
        public void onRecognizeResult(String s, String s1) {
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
        }

        @Override // dib.h
        public void onTranslateResult(String s, String s1) {
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String s) {
        }

        @Override // dib.h
        public void onTtsResult(String s) {
        }
    }

    public class c implements on4.c {
        public final /* synthetic */ ce4 a;
        public final /* synthetic */ int b;

        public c(final ce4 val$bean, final int val$pos) {
            this.a = val$bean;
            this.b = val$pos;
        }

        @Override // on4.c
        public void onLeftClick() {
        }

        @Override // on4.c
        public void onRightClick() {
            OfflineLanguageActivity.this.getPermission(this.a, this.b);
        }
    }

    public class d extends TypeToken<List<eib>> {
        public d() {
        }
    }

    public class e implements com.watchfun.trans.offline.a.c {
        public e() {
        }

        @Override // com.watchfun.trans.offline.a.c
        public void onDownload(ce4 bean, int pos) {
            OfflineLanguageActivity.this.H = bean;
            OfflineLanguageActivity.this.F = pos;
            if (Build.VERSION.SDK_INT >= 33) {
                OfflineLanguageActivity.this.doDownload(bean, pos);
                return;
            }
            OfflineLanguageActivity offlineLanguageActivity = OfflineLanguageActivity.this;
            if (dif.hasPermissions(offlineLanguageActivity, offlineLanguageActivity.e)) {
                OfflineLanguageActivity.this.doDownload(bean, pos);
            } else {
                OfflineLanguageActivity.this.showPermissionReqDialog(bean, pos);
            }
        }

        @Override // com.watchfun.trans.offline.a.c
        public void onRedownload(ce4 bean, int pos) {
            if (Build.VERSION.SDK_INT >= 33) {
                OfflineLanguageActivity.this.doDownload(bean, pos);
                return;
            }
            OfflineLanguageActivity offlineLanguageActivity = OfflineLanguageActivity.this;
            if (dif.hasPermissions(offlineLanguageActivity, offlineLanguageActivity.e)) {
                OfflineLanguageActivity.this.doDownload(bean, pos);
            } else {
                OfflineLanguageActivity.this.showPermissionReqDialog(bean, pos);
            }
        }
    }

    public class f implements cf4.e {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
            }
        }

        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
                if (eva.isNetworkAvailable(OfflineLanguageActivity.this)) {
                    return;
                }
                vdg.showToastShort(OfflineLanguageActivity.this, R.string.loading_no_net_view_text_hint);
            }
        }

        /* JADX INFO: renamed from: com.watchfun.trans.offline.OfflineLanguageActivity$f$f, reason: collision with other inner class name */
        public class RunnableC0282f implements Runnable {
            public RunnableC0282f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OfflineLanguageActivity.this.d.setData(OfflineLanguageActivity.this.b);
            }
        }

        public f() {
        }

        @Override // cf4.e
        public void onComplete(String taskId, File file) {
            StringBuilder sb = new StringBuilder();
            sb.append("onComplete: ");
            sb.append(taskId);
            sb.append("file: ");
            sb.append(file);
            ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.SUCCESS);
                OfflineLanguageActivity.this.c.post(new d());
            }
            if (dib.getInstance().getAuthResult() != 0) {
                dib.getInstance().initSDK(OfflineLanguageActivity.this);
            }
        }

        @Override // cf4.e
        public void onCopy(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onCopy: taskId ");
            sb.append(taskId);
        }

        @Override // cf4.e
        public void onError(String taskId, int downloadError, Exception e2) {
            StringBuilder sb = new StringBuilder();
            sb.append("onError: taskId ");
            sb.append(taskId);
            ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.FAILED);
                OfflineLanguageActivity.this.c.post(new e());
            }
        }

        @Override // cf4.e
        public void onPaused(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onPaused: taskId ");
            sb.append(taskId);
        }

        @Override // cf4.e
        public void onProgress(String taskId, int progress) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - OfflineLanguageActivity.this.L >= OfflineLanguageActivity.this.m || progress == 100) {
                ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
                ce4VarFindDownloadBean.setDownloadStatus(of4.DOWNLOADING);
                StringBuilder sb = new StringBuilder();
                sb.append("onProgress: find bean for taskId: ");
                sb.append(taskId);
                ce4VarFindDownloadBean.getProgress();
                ce4VarFindDownloadBean.setProgress(progress);
                OfflineLanguageActivity.this.c.post(new c());
                OfflineLanguageActivity.this.L = jCurrentTimeMillis;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onProgress: progress ");
            sb2.append(progress);
            sb2.append(",taskId ");
            sb2.append(taskId);
        }

        @Override // cf4.e
        public void onResumed(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onResumed: taskId ");
            sb.append(taskId);
        }

        @Override // cf4.e
        public void onStart(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStart: ");
            sb.append(taskId);
            ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.DOWNLOADING);
                ce4VarFindDownloadBean.setProgress(0);
                OfflineLanguageActivity.this.c.post(new a());
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onStart: bean is null for taskId: ");
                sb2.append(taskId);
            }
        }

        @Override // cf4.e
        public void onUnzip(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onUnzip: taskId ");
            sb.append(taskId);
            ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.UNZIPING);
                OfflineLanguageActivity.this.c.post(new RunnableC0282f());
            }
        }

        @Override // cf4.e
        public void onWaiting(String taskId) {
            StringBuilder sb = new StringBuilder();
            sb.append("onWaiting: ");
            sb.append(taskId);
            ce4 ce4VarFindDownloadBean = OfflineLanguageActivity.this.findDownloadBean(taskId);
            if (ce4VarFindDownloadBean != null) {
                ce4VarFindDownloadBean.setDownloadStatus(of4.DOWNLOADING);
                OfflineLanguageActivity.this.c.post(new b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDownload(ce4 bean, int pos) {
        String strDownloadOfflineLanguageResource;
        dib.getInstance().initDirs(this);
        String resourceCode = bean.getResourceCode();
        if ("base".equals(resourceCode)) {
            updateUiOnDownload(bean, cf4.getInstance().downloadOfflineBasicResource(bean.getUrl()));
            return;
        }
        if (cf4.getInstance().isExistInActiveTasksByUrl(this.C)) {
            vdg.showToastShort(getString(com.watchfun.trans.R.string.base_resource_is_downloading));
            return;
        }
        if (yhb.checkOfflineBaseResource()) {
            strDownloadOfflineLanguageResource = cf4.getInstance().downloadOfflineLanguageResource(resourceCode, bean.getUrl());
        } else {
            String strDownloadOfflineBasicResource = cf4.getInstance().downloadOfflineBasicResource(this.C);
            strDownloadOfflineLanguageResource = strDownloadOfflineBasicResource;
            bean = findDownloadBeanByUrl(this.C);
        }
        updateUiOnDownload(bean, strDownloadOfflineLanguageResource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ce4 findDownloadBean(String taskId) {
        for (ce4 ce4Var : this.b) {
            if (TextUtils.equals(ce4Var.getTaskId(), taskId)) {
                return ce4Var;
            }
        }
        return null;
    }

    private ce4 findDownloadBeanByUrl(String url) {
        for (ce4 ce4Var : this.b) {
            if (TextUtils.equals(ce4Var.getUrl(), url)) {
                return ce4Var;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPermission(ce4 bean, int pos) {
        if (Build.VERSION.SDK_INT >= 33) {
            doDownload(bean, pos);
        } else if (gx2.checkSelfPermission(this, y6c.E) != 0) {
            ActivityCompat.requestPermissions(this, new String[]{y6c.E}, 10000);
        } else {
            doDownload(bean, pos);
        }
    }

    private void initListData() throws Throwable {
        String textFromAssets = AppUtils.getTextFromAssets(this, "offline_sdk_resource.json");
        StringBuilder sb = new StringBuilder();
        sb.append("initListData: json ");
        sb.append(textFromAssets);
        List<eib> list = (List) d07.fromJson(textFromAssets, new d().getType());
        zhb[] zhbVarArr = {zhb.BASE, zhb.CN, zhb.EN, zhb.JA, zhb.KO, zhb.FR, zhb.ES, zhb.RU, zhb.DE, zhb.VI, zhb.TH, zhb.PT, zhb.AR, zhb.HI};
        List<ce4> allDownloadData = cf4.getInstance().getAllDownloadData();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onResume: getAllDownloadData ");
        sb2.append(allDownloadData.toString());
        int i = 0;
        for (eib eibVar : list) {
            ce4 ce4Var = new ce4();
            if (14 > i) {
                ce4Var.setName(getString(zhbVarArr[i].getResNameId()));
            }
            ce4Var.setResourceCode(eibVar.getAbbr());
            ce4Var.setUrl(eibVar.getDownload_url());
            if ("base".equals(eibVar.getAbbr())) {
                this.C = eibVar.getDownload_url();
            }
            ce4Var.setSize(eibVar.getSize());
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
            this.b.add(ce4Var);
            i++;
        }
    }

    private void initOfflineListener() {
        dib.getInstance().setOfflineSdkListener(new b());
    }

    private void initRv() {
        this.d = new com.watchfun.trans.offline.a(this, this.b);
        RecyclerView recyclerView = ((kb) this.binding).d;
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a.setAdapter(this.d);
    }

    private void setListener() {
        this.d.setListener(new e());
        cf4.getInstance().setDownloadListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPermissionReqDialog(ce4 bean, int pos) {
        on4 on4Var = new on4(this);
        this.f = on4Var;
        on4Var.setMessage(getString(com.watchfun.trans.R.string.permission_download_language)).setLeftButtonText(getString(R.string.cancel)).setRightButtonText(getString(R.string.confirm));
        this.f.setOnDialogClickListener(new c(bean, pos));
        this.f.show();
    }

    private void updateUiOnDownload(ce4 bean, String taskId) {
        if (bean == null) {
            return;
        }
        bean.setTaskId(taskId);
        bean.setDownloadStatus(of4.DOWNLOADING);
        bean.setProgress(0);
        this.d.setData(this.b);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() throws Throwable {
        super.initView();
        this.c = new Handler();
        this.e = new String[]{y6c.D, y6c.E};
        cf4.getInstance().init(this);
        initListData();
        ((kb) this.binding).b.setOnClickListener(new a());
        initRv();
        setListener();
        initOfflineListener();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        supportRequestWindowFeature(1);
        super.onCreate(savedInstanceState);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        cf4.getInstance().setDownloadListener(null);
        on4 on4Var = this.f;
        if (on4Var != null) {
            on4Var.dismiss();
        }
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 10000) {
            for (int i : grantResults) {
                if (i != 0) {
                    vdg.showToastShort(this, com.watchfun.trans.R.string.file_permission_denied);
                    return;
                }
            }
            doDownload(this.H, this.F);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public kb getViewBinding() {
        return kb.inflate(getLayoutInflater());
    }
}
