package com.watchfun.voicenotes.utils.webview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.api.AiVoiceNoteApi;
import com.watchfun.voicenotes.api.ApiPath;
import com.watchfun.voicenotes.bean.H5Param;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.utils.webview.AndroidBridge;
import defpackage.f07;
import defpackage.kbb;
import defpackage.ol;
import defpackage.oqe;
import defpackage.p84;
import defpackage.q22;
import defpackage.r59;
import defpackage.ri5;
import defpackage.rmh;
import defpackage.t7b;
import defpackage.udg;
import defpackage.v6e;
import defpackage.vgb;
import defpackage.wc4;
import defpackage.wi5;
import defpackage.yu;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidBridge {
    public static final String KEY_ID = "id";
    public static final String SAVE_JPEG = "SaveJpeg";
    public static final String SHARE_AUDIO = "audio";
    public static final String SHARE_DOC = "ShareDoc";
    public static final String SHARE_DOCX = "DOCX";
    public static final String SHARE_JPG = "ShareJpeg";
    public static final String SHARE_MARKDOWN = "ShareMarkdown";
    public static final String SHARE_PDF = "PDF";
    public static final String SHARE_TXT = "ShareTxt";
    public static final int STATUS_FAILED = 0;
    public static final int STATUS_SUCCESS = 1;
    private static final String TAG = "AndroidBridge";
    private Context context;
    private String voiceNoteId;
    private VoiceNotesDao voiceNotesDao;

    public AndroidBridge(Context context) {
        this.context = context;
        this.voiceNotesDao = VoiceNotesDatabase.getDatabase(context).messageDao();
    }

    public static String getH5ApiDomain() {
        String currentDomain = wc4.getInstance().getCurrentDomain();
        AiVoiceNoteApi.BASE_URL = currentDomain;
        r59.d("RetrofitUtil", "getH5ApiDomain url =" + currentDomain);
        return currentDomain.replace("/api/", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$Export$1(String str, t7b t7bVar) throws Exception {
        String strOptString;
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "paramStr is empty");
            return;
        }
        try {
            strOptString = new JSONObject(str).optString("fileType");
        } catch (JSONException e) {
            Log.e(TAG, "Export: " + e);
            strOptString = "";
        }
        oqe.showSaveLoading((Activity) this.context);
        H5Param.ExportDocumentParam exportDocumentParam = (H5Param.ExportDocumentParam) f07.fromJson(str, H5Param.ExportDocumentParam.class);
        if (exportDocumentParam == null) {
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        byte[] bArr = exportDocumentParam.fileData;
        String str2 = exportDocumentParam.fileName;
        if (TextUtils.equals(strOptString, SHARE_TXT)) {
            oqe.checkPermissionAndShareFile((Activity) this.context, 1, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        if (TextUtils.equals(strOptString, SHARE_DOC)) {
            oqe.checkPermissionAndShareFile((Activity) this.context, 3, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        if (TextUtils.equals(strOptString, SHARE_MARKDOWN)) {
            oqe.checkPermissionAndShareFile((Activity) this.context, 2, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        if (TextUtils.equals(strOptString, SHARE_JPG)) {
            oqe.checkPermissionAndShareFile((Activity) this.context, 4, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        if (TextUtils.equals(strOptString, SAVE_JPEG)) {
            oqe.saveJpegToGallery((Activity) this.context, 4, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
            return;
        }
        if (TextUtils.equals(strOptString, SHARE_DOCX)) {
            oqe.checkPermissionAndShareFile((Activity) this.context, 8, bArr, str2);
            oqe.dismissSaveLoading((Activity) this.context);
        } else {
            if (TextUtils.equals(strOptString, SHARE_PDF)) {
                oqe.checkPermissionAndShareFile((Activity) this.context, 7, bArr, str2);
                oqe.dismissSaveLoading((Activity) this.context);
                return;
            }
            Log.e(TAG, "Unsupported export type: " + strOptString);
            oqe.dismissSaveLoading((Activity) this.context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$ExportAudio$0(VoiceNotesBean voiceNotesBean, t7b t7bVar) throws Exception {
        if (voiceNotesBean != null) {
            String recordPath = voiceNotesBean.getRecordPath();
            if (TextUtils.isEmpty(recordPath)) {
                return;
            }
            File file = new File(recordPath);
            if (file.exists() && file.isFile()) {
                t7bVar.onNext(wi5.copyShareFileToCache(voiceNotesBean.getTitle(), file));
                t7bVar.onComplete();
            }
        }
    }

    private void startToSelectTransActivity(String str) {
        Intent intent = new Intent(this.context, (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, str);
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, "");
        bundle.putInt(SelectTransActivity.KEY_TYPE, 1);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, 6);
        intent.putExtras(bundle);
        this.context.startActivity(intent);
    }

    private void uploadFile(String str, String str2, String str3, String str4) {
        ri5 ri5Var = ri5.getInstance(this.context);
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        File file = new File(str4);
        if (file.exists() && file.isFile()) {
            String str5 = AiVoiceNoteApi.BASE_URL + ApiPath.GENERATE_SUMMARY;
            r59.d("RetrofitUtil", "uploadFile url =" + str5);
            HashMap map = new HashMap();
            map.put("id", str);
            map.put(BaseCallActivity.s1, str2);
            map.put("templateType", str3);
            rmh.startFileUpload(ri5Var, file, str5, map);
        }
    }

    @JavascriptInterface
    public void BackNative() {
        Context context = this.context;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @JavascriptInterface
    public void CopyClipboard(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        q22.copyText(str);
        udg.showToastShort(ol.getInstance().getAppContext().getResources().getString(R.string.text_copy_success));
    }

    @JavascriptInterface
    public void Delete(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "paramStr is empty");
            return;
        }
        H5Param.DeleteParam deleteParam = (H5Param.DeleteParam) f07.fromJson(str, H5Param.DeleteParam.class);
        if (deleteParam == null) {
            return;
        }
        this.voiceNotesDao.deleteMeetInfo(this.voiceNotesDao.findById(deleteParam.id));
        Context context = this.context;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @JavascriptInterface
    public void Export(final String str) {
        Observable.create(new kbb() { // from class: zp
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                this.a.lambda$Export$1(str, t7bVar);
            }
        }).subscribeOn(v6e.single()).observeOn(yu.mainThread()).subscribe(new vgb<File>() { // from class: com.watchfun.voicenotes.utils.webview.AndroidBridge.2
            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                Log.e(AndroidBridge.TAG, "export onError: " + th.getMessage());
                oqe.dismissSaveLoading((Activity) AndroidBridge.this.context);
            }

            @Override // defpackage.vgb
            public void onNext(File file) {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
            }
        });
    }

    @JavascriptInterface
    public void ExportAudio() {
        final VoiceNotesBean voiceNotesBeanFindById = this.voiceNotesDao.findById(this.voiceNoteId);
        Observable.create(new kbb() { // from class: yp
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                AndroidBridge.lambda$ExportAudio$0(voiceNotesBeanFindById, t7bVar);
            }
        }).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<File>() { // from class: com.watchfun.voicenotes.utils.webview.AndroidBridge.1
            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
            }

            @Override // defpackage.vgb
            public void onNext(File file) {
                if (file == null || !file.exists()) {
                    Toast.makeText(AndroidBridge.this.context, "audio is not exist", 0).show();
                } else {
                    oqe.checkPermissionAndShareFile((Activity) AndroidBridge.this.context, 5, file, voiceNotesBeanFindById.getTitle());
                }
            }
        });
    }

    @JavascriptInterface
    public void GenerateSummary(String str) {
        VoiceNotesBean voiceNotesBeanFindById;
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "paramStr is empty");
            return;
        }
        H5Param.GenerateSummaryParam generateSummaryParam = (H5Param.GenerateSummaryParam) f07.fromJson(str, H5Param.GenerateSummaryParam.class);
        if (generateSummaryParam == null || (voiceNotesBeanFindById = this.voiceNotesDao.findById(this.voiceNoteId)) == null) {
            return;
        }
        String recordPath = voiceNotesBeanFindById.getRecordPath();
        if (TextUtils.isEmpty(recordPath)) {
            return;
        }
        File file = new File(recordPath);
        if (file.exists() && file.isFile()) {
            uploadFile(this.voiceNoteId + "", generateSummaryParam.language, generateSummaryParam.templateType, recordPath);
        }
    }

    @JavascriptInterface
    public void Rename(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "paramStr is empty");
            return;
        }
        H5Param.RenameParam renameParam = (H5Param.RenameParam) f07.fromJson(str, H5Param.RenameParam.class);
        if (renameParam == null) {
            return;
        }
        VoiceNotesBean voiceNotesBeanFindById = this.voiceNotesDao.findById(renameParam.id);
        voiceNotesBeanFindById.setTitle(renameParam.name);
        this.voiceNotesDao.updateMeetInfo(voiceNotesBeanFindById);
    }

    @JavascriptInterface
    public void SelectLanguage() {
        startToSelectTransActivity("");
    }

    public void setVoiceNoteId(String str) {
        this.voiceNoteId = str;
    }
}
