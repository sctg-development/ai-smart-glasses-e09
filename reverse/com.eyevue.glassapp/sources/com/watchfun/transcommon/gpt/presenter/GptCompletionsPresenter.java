package com.watchfun.transcommon.gpt.presenter;

import com.google.gson.Gson;
import com.watchfun.transcommon.ApiPath;
import com.watchfun.transcommon.bean.ai.ChatMessageDTO;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.gpt.presenter.GptCompletionsPresenter;
import com.watchfun.transcommon.utils.MD5Util;
import defpackage.b10;
import defpackage.c;
import defpackage.gk;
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
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class GptCompletionsPresenter implements GPTContract.AiGPTDialoguePresenter {
    private static final String TAG = "GptCompletionsPresenter";
    private ChatMessageDTO mChatMessageDTO;
    private final GPTContract.AiDialogueView mGPTView;

    public GptCompletionsPresenter(GPTContract.AiDialogueView aiDialogueView) {
        this.mGPTView = aiDialogueView;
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
    public static /* synthetic */ void lambda$doOkHttpGetRx$1(String str, Map map, t7b t7bVar) throws Exception {
        OkHttpClient okHttpClient = new OkHttpClient();
        Request requestBuild = new Request.Builder().url(str).headers(Headers.of((Map<String, String>) map)).addHeader(mb7.w, new URL(str).getHost()).get().build();
        StringBuilder sb = new StringBuilder();
        sb.append("headers:");
        sb.append(map.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url: ");
        sb2.append(str);
        try {
            Response responseExecute = okHttpClient.newCall(requestBuild).execute();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doOkHttpPostRx$0(Map map, String str, Map map2, t7b t7bVar) throws Exception {
        OkHttpClient okHttpClient = new OkHttpClient();
        String json = new Gson().toJson(map);
        StringBuilder sb = new StringBuilder();
        sb.append("JSON = ");
        sb.append(json);
        RequestBody requestBodyCreate = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
        new URL(str).getHost();
        try {
            Response responseExecute = okHttpClient.newCall(new Request.Builder().url(str).headers(Headers.of((Map<String, String>) map2)).post(requestBodyCreate).build()).execute();
            if (!responseExecute.isSuccessful()) {
                t7bVar.onError(new Throwable("HTTP error " + responseExecute.code()));
                return;
            }
            String strString = responseExecute.body().string();
            HashMap map3 = new HashMap();
            map3.put("body", strString);
            t7bVar.onNext(map3);
            t7bVar.onComplete();
        } catch (IOException e) {
            t7bVar.onError(e);
        }
    }

    private void loadData(List<c.b> list) {
        gk.getInstance().sendChatCmd(list, this.mChatMessageDTO.getContent());
    }

    public Observable<Map<String, Object>> doOkHttpGetRx(final String str, final Map<String, String> map) {
        return Observable.create(new kbb() { // from class: fw6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                GptCompletionsPresenter.lambda$doOkHttpGetRx$1(str, map, t7bVar);
            }
        });
    }

    public Observable<Map<String, Object>> doOkHttpPostRx(final String str, final Map<String, String> map, final Map<String, Object> map2) {
        return Observable.create(new kbb() { // from class: ew6
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                GptCompletionsPresenter.lambda$doOkHttpPostRx$0(map2, str, map, t7bVar);
            }
        });
    }

    public void getAiModelList(boolean z) {
        try {
            doOkHttpGetRx(b10.i + ApiPath.AI_MODEL_LIST, buildHttpHeader()).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new vgb<Map<String, Object>>() { // from class: com.watchfun.transcommon.gpt.presenter.GptCompletionsPresenter.1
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
                    Object obj;
                    if (map == null || (obj = map.get("body")) == null) {
                        return;
                    }
                    String string = obj.toString();
                    StringBuilder sb = new StringBuilder();
                    sb.append("【getAiModelList】\n");
                    sb.append(string);
                    Map map2 = (Map) new Gson().fromJson(string, HashMap.class);
                    if (!map2.containsKey("data") || map2.get("data") == null) {
                        return;
                    }
                    String string2 = map2.get("data").toString();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("data============");
                    sb2.append(string2);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTDialoguePresenter
    public void refreshData(List<c.b> list, ChatMessageDTO chatMessageDTO) {
        this.mChatMessageDTO = chatMessageDTO;
        loadData(list);
    }
}
