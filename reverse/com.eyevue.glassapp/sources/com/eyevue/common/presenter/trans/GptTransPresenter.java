package com.eyevue.common.presenter.trans;

import android.content.Context;
import android.text.TextUtils;
import com.eyevue.glassapp.view.photo.a;
import com.google.gson.Gson;
import com.watchfun.transcommon.gpt.GPTResponseData;
import defpackage.bd9;
import defpackage.e10;
import defpackage.f00;
import defpackage.kbb;
import defpackage.kxd;
import defpackage.mb7;
import defpackage.p84;
import defpackage.r59;
import defpackage.rk;
import defpackage.t7b;
import defpackage.u33;
import defpackage.v6e;
import defpackage.vgb;
import defpackage.yu;
import io.reactivex.Observable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class GptTransPresenter implements rk.c {
    private static final String TAG = "GptTransPresenter";
    private String mContents;
    private Context mContext;
    private final rk.d mGPTTransView;
    private String mLanguage;
    private int mPosition;
    private String mSourceLanguage;
    private GPTResponseData resultData;

    public class ContentRequest {
        private String content;
        private String language;
        private String sourceLanguage;

        public ContentRequest(String content, String language, String sourceLanguage) {
            this.content = content;
            this.language = language;
            this.sourceLanguage = sourceLanguage;
        }

        public String getContent() {
            return this.content;
        }

        public String getLanguage() {
            return this.language;
        }

        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setLanguage(String language) {
            this.language = language;
        }

        public void setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
        }
    }

    public GptTransPresenter(rk.d mGPTTransView) {
        this.mGPTTransView = mGPTTransView;
    }

    private Map<String, String> buildHttpHeader() throws Exception {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strStringToMD5 = bd9.stringToMD5("5a7TD6ySQtOzlezcT564hxqDRVnURO1ZtrWRg6jRNEQjq4m3" + strValueOf);
        map.put("x-request-appid", f00.W);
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
    public /* synthetic */ void lambda$doOkHttpPostRx$0(String str, String str2, String str3, String str4, Map map, int i, t7b t7bVar) throws Exception {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(30L, timeUnit).writeTimeout(90L, timeUnit).readTimeout(90L, timeUnit).callTimeout(60L, timeUnit).build();
        r59.e(TAG, "开始请求翻译 mContents = " + str);
        try {
            Response responseExecute = okHttpClientBuild.newCall(new Request.Builder().url(str4).headers(Headers.of((Map<String, String>) map)).addHeader(mb7.w, "ai.watchfun.cn").post(RequestBody.create(new Gson().toJson(new ContentRequest(str, str2, str3)), MediaType.parse("application/json; charset=utf-8"))).build()).execute();
            if (!responseExecute.isSuccessful()) {
                t7bVar.onError(new Throwable("HTTP error " + responseExecute.code()));
                return;
            }
            String strString = responseExecute.body().string();
            HashMap map2 = new HashMap();
            r59.e(TAG, "翻译成功::::原文:" + str + ":::" + strString);
            map2.put("body", strString);
            map2.put(a.r, Integer.valueOf(i));
            t7bVar.onNext(map2);
            t7bVar.onComplete();
        } catch (IOException e) {
            t7bVar.onError(e);
        }
    }

    private void loadData() {
        try {
            doOkHttpPostRx(f00.U + e10.u, buildHttpHeader(), this.mContents, this.mLanguage, this.mSourceLanguage, this.mPosition).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.eyevue.common.presenter.trans.GptTransPresenter.1
                @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
                public void onComplete() {
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onError(Throwable e) {
                    GptTransPresenter.this.mGPTTransView.transFail();
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onSubscribe(p84 d) {
                }

                @Override // defpackage.vgb
                public void onNext(Map<String, Object> stringObjectMap) {
                    if (stringObjectMap == null) {
                        GptTransPresenter.this.mGPTTransView.transFail();
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("data============");
                    sb.append(stringObjectMap.toString());
                    Object obj = stringObjectMap.get(a.r);
                    int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                    String string = stringObjectMap.get("body").toString();
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    Map map = (Map) new Gson().fromJson(string, HashMap.class);
                    if (!map.containsKey("data")) {
                        GptTransPresenter.this.mGPTTransView.transFail();
                        return;
                    }
                    Object obj2 = map.get("data");
                    if (obj2 == null) {
                        GptTransPresenter.this.mGPTTransView.transFail();
                        return;
                    }
                    String string2 = obj2.toString();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("data============");
                    sb2.append(string2);
                    GptTransPresenter.this.mGPTTransView.transSuccess(string2, false, false, false, iIntValue);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Observable<Map<String, Object>> doOkHttpPostRx(final String url, final Map<String, String> headers, final String mContents, final String mLanguage, final String sourceLanguage, final int position) {
        return Observable.create(new kbb() { // from class: gw6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                this.a.lambda$doOkHttpPostRx$0(mContents, mLanguage, sourceLanguage, url, headers, position, t7bVar);
            }
        });
    }

    @Override // rk.c
    public void refreshData(Context context, String contents, String language, String sourceLanguage) {
        this.mContext = context;
        this.mContents = contents;
        this.mLanguage = language;
        this.mSourceLanguage = sourceLanguage;
        loadData();
    }

    public void refreshDataWithPos(Context context, String contents, String language, String sourceLanguage, int position) {
        this.mContext = context;
        this.mContents = contents;
        this.mLanguage = language;
        this.mSourceLanguage = sourceLanguage;
        this.mPosition = position;
        loadData();
    }
}
