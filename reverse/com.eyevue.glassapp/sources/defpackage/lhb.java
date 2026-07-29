package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.utils.AiLangUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class lhb {
    public static final String[] l = {y6c.E, y6c.D};
    public static final String m = "TRANS_OFFLINE_AUTH_SUCCESS";
    public static final String n = "OfflineBaseInvoke";
    public boolean a;
    public on4 b;
    public PermissionExplanationDialog c;
    public on4 d;
    public boolean e;
    public long f;
    public StringBuilder g = new StringBuilder();
    public StringBuilder h = new StringBuilder();
    public List<dib.h> i = new ArrayList();
    public boolean j;
    public long k;

    public class a implements dib.h {
        public a() {
        }

        @Override // dib.h
        public void offlineResourceMissing() {
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.offlineResourceMissing();
                }
            }
        }

        @Override // dib.h
        public void onAuthResult(int code) {
            kxd.getInstance().putBoolean("TRANS_OFFLINE_AUTH_SUCCESS", true);
            StringBuilder sb = new StringBuilder();
            sb.append("onAuthResult: code ");
            sb.append(code);
            if (code == 0) {
                lhb.this.a = true;
                dib.getInstance().engineInit();
            }
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onAuthResult(code);
                }
            }
        }

        @Override // dib.h
        public void onRecognizeResult(String result, String s1) {
            StringBuilder sb = new StringBuilder();
            sb.append("onRecognizeResult: ");
            sb.append(result);
            lhb.this.g.setLength(0);
            lhb.this.g.append(result);
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onRecognizeResult(result, s1);
                }
            }
        }

        @Override // dib.h
        public void onRecognizeVadTimeOut() {
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onRecognizeVadTimeOut();
                }
            }
        }

        @Override // dib.h
        public void onTranslateResult(String result, String s1) {
            StringBuilder sb = new StringBuilder();
            sb.append("onTranslateResult: ");
            sb.append(result);
            lhb.this.h.setLength(0);
            lhb.this.h.append(result);
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onTranslateResult(result, s1);
                }
            }
        }

        @Override // dib.h
        public void onTtsConvertMp3Finish(String s) {
            Log.e(lhb.n, "onTtsConvertMp3Finish : " + s);
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onTtsConvertMp3Finish(s);
                }
            }
        }

        @Override // dib.h
        public void onTtsResult(String result) {
            StringBuilder sb = new StringBuilder();
            sb.append("onTtsResult: ");
            sb.append(result);
            for (dib.h hVar : lhb.this.i) {
                if (hVar != null) {
                    hVar.onTtsResult(result);
                }
            }
        }
    }

    public class b implements on4.c {
        public b() {
        }

        @Override // on4.c
        public void onLeftClick() {
            lhb.this.b = null;
        }

        @Override // on4.c
        public void onRightClick() {
            lhb.this.b = null;
        }
    }

    public class c implements on4.c {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ Activity b;

        public c(final String[] val$permissions, final Activity val$act) {
            this.a = val$permissions;
            this.b = val$act;
        }

        @Override // on4.c
        public void onLeftClick() {
        }

        @Override // on4.c
        public void onRightClick() {
            Arrays.asList(this.a);
            if (Build.VERSION.SDK_INT >= 33 || gx2.checkSelfPermission(this.b, y6c.E) == 0) {
                return;
            }
            ActivityCompat.requestPermissions(this.b, new String[]{y6c.E}, 10000);
        }
    }

    public class d implements PermissionExplanationDialog.OnClickListListener {
        public final /* synthetic */ Activity a;

        public d(final Activity val$act) {
            this.a = val$act;
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            lhb.this.checkPermission(this.a);
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(this.a, R.string.permission_tip5, 0).show();
        }
    }

    public static class e {
        public static final lhb a = new lhb();

        private e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission(Activity act) {
        for (String str : l) {
            if (gx2.checkSelfPermission(act, str) != 0) {
                ActivityCompat.requestPermissions(act, l, 200);
                return;
            }
        }
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.c;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.c.dismiss();
            }
            this.c = null;
        }
    }

    public static lhb getInstance() {
        return e.a;
    }

    private boolean isOfflineResExist(Context context, TransLanguageData transLanguageData) {
        ohb ohbVarFromCode = ohb.fromCode(transLanguageData.getKeyName());
        if (ohbVarFromCode != null) {
            int iCheckOfflineResource = yhb.checkOfflineResource(ohbVarFromCode.getOfflineLanguageType());
            if (iCheckOfflineResource == 0) {
                showDownloadDialog(context, String.format(context.getString(com.watchfun.trans.R.string.language_resource_not_download), context.getResources().getString(ohbVarFromCode.getLanguageId())));
                return false;
            }
            if (iCheckOfflineResource == 1) {
                return true;
            }
            if (iCheckOfflineResource == 2) {
                showDownloadDialog(context, context.getString(com.watchfun.trans.R.string.base_resource_not_download));
                return false;
            }
        } else {
            ToastUtils.showShort(context.getString(com.watchfun.trans.R.string.language_resource_not_support) + AiLangUtil.getValue(context, transLanguageData.getKeyName()));
        }
        return false;
    }

    private void showDownloadDialog(Context context, String text) {
        if (this.b == null) {
            this.b = new on4(context);
        }
        this.b.setMessage(text).setLeftButtonText(context.getString(R.string.cancel)).setRightButtonText(context.getString(R.string.confirm));
        this.b.setOnDialogClickListener(new b());
        this.b.show();
    }

    private void showPermissionExplanationDialog(Activity act) {
        dismissPermissionExplanationDialog();
        if (this.c == null) {
            this.c = new PermissionExplanationDialog(act, new d(act));
        }
        if (this.c.isShowing()) {
            return;
        }
        this.c.show();
    }

    private void showPermissionReqDialog(Activity act, String[] permissions2) {
        if (this.d == null) {
            this.d = new on4(act);
        }
        this.d.setMessage(act.getString(com.watchfun.trans.R.string.permission_download_language)).setLeftButtonText(act.getString(R.string.cancel)).setRightButtonText(act.getString(R.string.confirm));
        this.d.setOnDialogClickListener(new c(permissions2, act));
        this.d.show();
    }

    public void addOfflineListener(dib.h listener) {
        if (listener != null) {
            this.i.add(listener);
        }
    }

    public boolean checkAndRequestOfflinePermissions(Activity act) {
        if (!this.j) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        String[] strArr = l;
        if (dif.hasPermissions(act, strArr)) {
            return true;
        }
        showPermissionReqDialog(act, strArr);
        return false;
    }

    public void checkAndStart() {
    }

    public boolean checkOfflineResource(Context context, TransLanguageData fromLanguageData, TransLanguageData toLanguageData) {
        return this.j && isOfflineResExist(context, fromLanguageData) && isOfflineResExist(context, toLanguageData);
    }

    public void clearCacheStr() {
        this.g.setLength(0);
        this.h.setLength(0);
    }

    public String getLastRecognizeStr() {
        return this.g.toString();
    }

    public String getLastTransStr() {
        return this.h.toString();
    }

    public void initOffLineTrans(Context context) {
        if (this.j && context != null) {
            cf4.getInstance().init(context);
            if (Build.VERSION.SDK_INT >= 33) {
                if (dib.getInstance().getAuthResult() != 0) {
                    dib.getInstance().initSDK(context);
                } else {
                    this.a = true;
                }
            } else if (dif.hasPermissions(context, l)) {
                if (dib.getInstance().getAuthResult() != 0) {
                    dib.getInstance().initSDK(context);
                } else {
                    this.a = true;
                }
            }
            dib.getInstance().setOfflineSdkListener(new a());
        }
    }

    public boolean isFastTransCallback() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.k <= 40) {
            return true;
        }
        this.k = jCurrentTimeMillis;
        return false;
    }

    public boolean isOfflineSdkInit() {
        return this.a;
    }

    public boolean isOfflineStartTooFast() {
        if (System.currentTimeMillis() - this.f < 400) {
            return true;
        }
        this.f = System.currentTimeMillis();
        return false;
    }

    public boolean isSupportOfflineTranslation() {
        return this.j;
    }

    public void offlineStop() {
        if (this.j) {
            if (this.e) {
                this.e = false;
                dib.getInstance().recognizeStopRecord();
            }
            this.f = System.currentTimeMillis();
        }
    }

    public void removeOfflineListener(dib.h listener) {
        if (listener != null) {
            this.i.remove(listener);
        }
    }

    public void setLanguage(TransLanguageData fromLan, TransLanguageData toLan) {
        if (this.j) {
            if (!this.a) {
                Log.e(n, "setLanguage: 离线SDK未初始化");
                return;
            }
            if (fromLan == null || toLan == null) {
                Log.e(n, "setLanguage: fromLan or toLan is null");
                return;
            }
            dib.getInstance().setLanguage(ohb.fromCode(fromLan.getKeyName()).getOfflineLanguageType(), ohb.fromCode(toLan.getKeyName()).getOfflineLanguageType());
        }
    }

    public void setOfflineSdkInit(boolean offlineSdkInit) {
        this.a = offlineSdkInit;
    }

    public void setSupportOfflineTranslation(boolean supportOfflineTranslation) {
        this.j = supportOfflineTranslation;
    }

    public void translate(Context context, String txt) {
        if (this.j) {
            StringBuilder sb = new StringBuilder();
            sb.append("translate: ");
            sb.append(txt);
            if (!this.a) {
                vdg.showToastShort(context.getString(com.watchfun.trans.R.string.sdk_not_init));
                return;
            }
            String str = System.currentTimeMillis() + "";
            clearCacheStr();
            AudioPlayerManager.getInstance().stopAudio();
            dib.getInstance().translateStart(txt, str);
        }
    }

    public void useOfflineTrans(Context context) {
        if (this.j) {
            if (!kxd.getInstance().getBoolean("TRANS_OFFLINE_AUTH_SUCCESS", false)) {
                vdg.showToastShort(context.getString(com.watchfun.trans.R.string.sdk_not_auth));
                return;
            }
            if (!this.a) {
                vdg.showToastShort(context.getString(com.watchfun.trans.R.string.sdk_not_init));
                return;
            }
            this.e = true;
            clearCacheStr();
            AudioPlayerManager.getInstance().stopAudio();
            dib.getInstance().recognizeStartRecord();
        }
    }
}
