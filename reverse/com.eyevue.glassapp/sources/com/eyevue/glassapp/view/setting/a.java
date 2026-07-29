package com.eyevue.glassapp.view.setting;

import com.eyevue.glassapp.view.setting.a;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Callback;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final OkHttpClient a;

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).retryOnConnectionFailure(true).addInterceptor(new Interceptor() { // from class: krb
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return a.lambda$static$0(chain);
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response lambda$static$0(Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("Connection", "close").build());
    }

    public static void uploadFile(String url, File file, b.a listener, Callback callback) {
        a.newCall(new Request.Builder().url(url).post(new b(file, listener)).build()).enqueue(callback);
    }
}
