package com.watchfun.transcommon.gpt.presenter;

import com.google.gson.Gson;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.gpt.presenter.GptAiAudioFilePresenter;
import com.watchfun.transcommon.utils.MD5Util;
import defpackage.b10;
import defpackage.hfa;
import defpackage.kbb;
import defpackage.kxd;
import defpackage.mb7;
import defpackage.p84;
import defpackage.t7b;
import defpackage.u33;
import defpackage.v6e;
import defpackage.vgb;
import defpackage.yu;
import io.reactivex.Observable;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class GptAiAudioFilePresenter implements GPTContract.AiGPTAudioFilePresenter {
    private static final String TAG = "GptAiAudioFilePresenter";
    private String language;
    private File mFile;
    private final GPTContract.AiGPTAudioView mGPTAudioView;

    public GptAiAudioFilePresenter(GPTContract.AiGPTAudioView aiGPTAudioView) {
        this.mGPTAudioView = aiGPTAudioView;
    }

    private Map<String, String> buildHttpHeader() throws Exception {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String str = b10.e + b10.f + strValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append("authorization = ");
        sb.append(str);
        String strStringToMD5 = MD5Util.stringToMD5(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("md5Authorization = ");
        sb2.append(strStringToMD5);
        map.put("x-request-appid", b10.e);
        map.put("x-request-timestamp", strValueOf);
        map.put("x-request-sign", strStringToMD5);
        String string = kxd.getInstance().getString("SP_KEY_LOCATION_LATITUDE");
        String string2 = kxd.getInstance().getString("SP_KEY_LOCATION_LONGITUDE");
        map.put("latitude", string);
        map.put("longitude", string2);
        map.put("isInChina", u33.l);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doOkHttpPostRx$0(File file, String str, String str2, Map map, t7b t7bVar) throws Exception {
        OkHttpClient okHttpClient = new OkHttpClient();
        StringBuilder sb = new StringBuilder();
        sb.append("file = ");
        sb.append(file);
        sb.append(", language = ");
        sb.append(str);
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        type.addFormDataPart("file", file.getName(), RequestBody.create(file, MediaType.parse(hfa.K)));
        type.addFormDataPart(BaseCallActivity.s1, str);
        try {
            Response responseExecute = okHttpClient.newCall(new Request.Builder().url(str2).headers(Headers.of((Map<String, String>) map)).addHeader(mb7.w, new URL(str2).getHost()).post(type.build()).build()).execute();
            if (!responseExecute.isSuccessful()) {
                t7bVar.onError(new Throwable("HTTP error " + responseExecute.code()));
                return;
            }
            String strString = responseExecute.body().string();
            HashMap map2 = new HashMap();
            map2.put("body", strString);
            t7bVar.onNext(map2);
            t7bVar.onComplete();
        } catch (IOException e) {
            t7bVar.onError(e);
        }
    }

    private void loadData() {
        try {
            Map<String, String> mapBuildHttpHeader = buildHttpHeader();
            String str = b10.i + b10.m;
            StringBuilder sb = new StringBuilder();
            sb.append("uri = ");
            sb.append(str);
            doOkHttpPostRx(str, mapBuildHttpHeader, this.mFile, this.language).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.watchfun.transcommon.gpt.presenter.GptAiAudioFilePresenter.1
                @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
                public void onComplete() {
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onError(Throwable th) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("e = ");
                    sb2.append(th);
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onSubscribe(p84 p84Var) {
                }

                @Override // defpackage.vgb
                public void onNext(Map<String, Object> map) {
                    Object obj;
                    if (map != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("stringObjectMap============");
                        sb2.append(map.toString());
                        String string = map.get("body").toString();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("body============");
                        sb3.append(string);
                        Map map2 = (Map) new Gson().fromJson(string, HashMap.class);
                        if (!map2.containsKey("data") || (obj = map2.get("data")) == null) {
                            return;
                        }
                        String string2 = obj.toString();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("data============");
                        sb4.append(string2);
                        GptAiAudioFilePresenter.this.mGPTAudioView.loadRecListSuccess(string2, false, false, false);
                    }
                }
            });
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("e = ");
            sb2.append(e.toString());
            throw new RuntimeException(e);
        }
    }

    public Observable<Map<String, Object>> doOkHttpPostRx(final String str, final Map<String, String> map, final File file, final String str2) {
        return Observable.create(new kbb() { // from class: aw6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                GptAiAudioFilePresenter.lambda$doOkHttpPostRx$0(file, str2, str, map, t7bVar);
            }
        });
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTAudioFilePresenter
    public void refreshData(File file, String str) {
        this.mFile = file;
        this.language = str;
        StringBuilder sb = new StringBuilder();
        sb.append("mFile = ");
        sb.append(this.mFile);
        sb.append(", language = ");
        sb.append(str);
        loadData();
    }
}
