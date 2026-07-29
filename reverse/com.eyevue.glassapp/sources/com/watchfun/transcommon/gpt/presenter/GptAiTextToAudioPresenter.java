package com.watchfun.transcommon.gpt.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.watchfun.transcommon.ApiPath;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.gpt.GPTResponseData;
import com.watchfun.transcommon.utils.MD5Util;
import defpackage.b10;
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
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class GptAiTextToAudioPresenter implements GPTContract.AiGPTTextToAudioPresenter {
    private static final String TAG = "GptAiTextToAudioPresenter";
    private String mContents;
    private Context mContext;
    private String mFilePath;
    private final GPTContract.AiGPTTextToAudioView mGPTAudioView;
    private String mLanguage;
    private float mSpeed;
    private GPTResponseData resultData;

    public GptAiTextToAudioPresenter(GPTContract.AiGPTTextToAudioView aiGPTTextToAudioView) {
        this.mGPTAudioView = aiGPTTextToAudioView;
    }

    private Map<String, String> buildHttpHeader() throws Exception {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strStringToMD5 = MD5Util.stringToMD5(b10.e + b10.f + strValueOf);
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
    public /* synthetic */ void lambda$doOkHttpPostRx$0(String str, String str2, Map map, t7b t7bVar) throws Exception {
        OkHttpClient okHttpClient = new OkHttpClient();
        StringBuilder sb = new StringBuilder();
        sb.append(" mContents = ");
        sb.append(str);
        try {
            Response responseExecute = okHttpClient.newCall(new Request.Builder().url(str2).headers(Headers.of((Map<String, String>) map)).addHeader(mb7.w, new URL(str2).getHost()).post(RequestBody.create(new Gson().toJson(new ContentRequest(str, this.mLanguage, this.mSpeed)), MediaType.parse("application/json; charset=utf-8"))).build()).execute();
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
            doOkHttpPostRx(b10.i + "audio/tts", buildHttpHeader(), this.mContents).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.watchfun.transcommon.gpt.presenter.GptAiTextToAudioPresenter.1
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
                public void onNext(Map<String, Object> map) {
                    if (map == null || map.get("file") == null) {
                        return;
                    }
                    File file = (File) map.get("file");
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

    private void loadDataBySpeed() {
        try {
            doOkHttpPostRx(b10.i + ApiPath.GPT_AUDIO_V2, buildHttpHeader(), this.mContents).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.watchfun.transcommon.gpt.presenter.GptAiTextToAudioPresenter.2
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
                public void onNext(Map<String, Object> map) {
                    if (map == null || map.get("file") == null) {
                        return;
                    }
                    File file = (File) map.get("file");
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

    public Observable<Map<String, Object>> doOkHttpPostRx(final String str, final Map<String, String> map, final String str2) {
        return Observable.create(new kbb() { // from class: bw6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                this.a.lambda$doOkHttpPostRx$0(str2, str, map, t7bVar);
            }
        });
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioPresenter
    public void refreshData(Context context, String str, String str2, String str3) {
        this.mContext = context;
        this.mContents = str;
        this.mLanguage = str2;
        this.mFilePath = str3;
        loadData();
    }

    public void refreshDataBySpeed(Context context, String str, String str2, String str3, float f) {
        this.mContext = context;
        this.mContents = str;
        this.mLanguage = str2;
        this.mFilePath = str3;
        this.mSpeed = f;
        loadDataBySpeed();
    }

    public class ContentRequest {
        private String content;
        private String language;
        private float voiceSpeed;

        public ContentRequest(String str, String str2) {
            this.content = str;
            this.language = str2;
        }

        public String getContent() {
            return this.content;
        }

        public String getLanguage() {
            return this.language;
        }

        public float getVoiceSpeed() {
            return this.voiceSpeed;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setLanguage(String str) {
            this.language = str;
        }

        public void setVoiceSpeed(float f) {
            this.voiceSpeed = f;
        }

        public ContentRequest(String str, String str2, float f) {
            this.content = str;
            this.language = str2;
            this.voiceSpeed = f;
        }
    }
}
