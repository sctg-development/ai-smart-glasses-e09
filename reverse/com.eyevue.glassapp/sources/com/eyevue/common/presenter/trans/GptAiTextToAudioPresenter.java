package com.eyevue.common.presenter.trans;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.watchfun.transcommon.gpt.GPTResponseData;
import defpackage.bd9;
import defpackage.f00;
import defpackage.kbb;
import defpackage.kxd;
import defpackage.mb7;
import defpackage.p84;
import defpackage.rk;
import defpackage.t7b;
import defpackage.v6e;
import defpackage.vgb;
import defpackage.yu;
import io.reactivex.Observable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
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
public class GptAiTextToAudioPresenter implements rk.a {
    private static final String TAG = "GptAiTextToAudioPresenter";
    private String mContents;
    private Context mContext;
    private String mFilePath;
    private final rk.b mGPTAudioView;
    private String mLanguage;
    private GPTResponseData resultData;

    public class ContentRequest {
        private String content;
        private String language;

        public ContentRequest(String content, String language) {
            this.content = content;
            this.language = language;
        }

        public String getContent() {
            return this.content;
        }

        public String getLanguage() {
            return this.language;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setLanguage(String language) {
            this.language = language;
        }
    }

    public GptAiTextToAudioPresenter(rk.b mGPTAudioView) {
        this.mGPTAudioView = mGPTAudioView;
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
        map.put("isInChina", "1");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doOkHttpPostRx$0(String str, String str2, Map map, t7b t7bVar) throws Exception {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(30L, timeUnit).writeTimeout(90L, timeUnit).readTimeout(90L, timeUnit).callTimeout(60L, timeUnit).build();
        StringBuilder sb = new StringBuilder();
        sb.append(" mContents = ");
        sb.append(str);
        try {
            Response responseExecute = okHttpClientBuild.newCall(new Request.Builder().url(str2).headers(Headers.of((Map<String, String>) map)).addHeader(mb7.w, "ai.watchfun.cn").post(RequestBody.create(new Gson().toJson(new ContentRequest(str, this.mLanguage)), MediaType.parse("application/json; charset=utf-8"))).build()).execute();
            if (!responseExecute.isSuccessful()) {
                t7bVar.onError(new Throwable("HTTP error " + responseExecute.code()));
                return;
            }
            InputStream inputStreamByteStream = responseExecute.body().byteStream();
            File file = TextUtils.isEmpty(this.mFilePath) ? new File(this.mContext.getFilesDir(), "audio_output.mp3") : new File(this.mFilePath);
            saveToFile(inputStreamByteStream, file);
            HashMap map2 = new HashMap();
            map2.put("file", file);
            t7bVar.onNext(map2);
            t7bVar.onComplete();
        } catch (IOException e) {
            t7bVar.onError(e);
        }
    }

    private void loadData() {
        try {
            doOkHttpPostRx(f00.U + "audio/tts", buildHttpHeader(), this.mContents).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.eyevue.common.presenter.trans.GptAiTextToAudioPresenter.1
                @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
                public void onComplete() {
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onError(Throwable e) {
                    GptAiTextToAudioPresenter.this.mGPTAudioView.loadAudioFail();
                }

                @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
                public void onSubscribe(p84 d) {
                }

                @Override // defpackage.vgb
                public void onNext(Map<String, Object> stringObjectMap) {
                    if (stringObjectMap == null || stringObjectMap.get("file") == null) {
                        GptAiTextToAudioPresenter.this.mGPTAudioView.loadAudioFail();
                        return;
                    }
                    File file = (File) stringObjectMap.get("file");
                    StringBuilder sb = new StringBuilder();
                    sb.append("音频文件已保存到: ");
                    sb.append(file != null ? file.getAbsolutePath() : "未知路径");
                    GptAiTextToAudioPresenter.this.mGPTAudioView.loadAudioListSuccess(file);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void saveToFile(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public Observable<Map<String, Object>> doOkHttpPostRx(final String url, final Map<String, String> headers, final String mContents) {
        return Observable.create(new kbb() { // from class: cw6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                this.a.lambda$doOkHttpPostRx$0(mContents, url, headers, t7bVar);
            }
        });
    }

    @Override // rk.a
    public void refreshData(Context context, String contents, String language, String filePath) {
        this.mContext = context;
        this.mContents = contents;
        this.mLanguage = language;
        this.mFilePath = filePath;
        loadData();
    }
}
