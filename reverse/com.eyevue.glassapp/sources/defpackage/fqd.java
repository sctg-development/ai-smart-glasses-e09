package defpackage;

import android.content.Context;
import com.watchfun.voicenotes.api.AiVoiceNoteApi;
import com.watchfun.voicenotes.api.ApiService;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
public class fqd {
    public static volatile Retrofit a;
    public static ApiService b;

    public static ApiService getApiService() {
        if (a == null) {
            return null;
        }
        if (b == null) {
            b = (ApiService) a.create(ApiService.class);
        }
        return b;
    }

    public static void initHttpClient(Context context) {
        OkHttpClient.Builder builderRetryOnConnectionFailure = new OkHttpClient.Builder().retryOnConnectionFailure(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient okHttpClientBuild = builderRetryOnConnectionFailure.connectTimeout(30000L, timeUnit).readTimeout(30000L, timeUnit).addInterceptor(new vpb(context, true, true)).hostnameVerifier(new HostnameVerifier() { // from class: dqd
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return fqd.lambda$initHttpClient$0(str, sSLSession);
            }
        }).build();
        okHttpClientBuild.dispatcher().setMaxRequests(128);
        okHttpClientBuild.dispatcher().setMaxRequestsPerHost(10);
        initRetrofit(okHttpClientBuild);
    }

    private static void initRetrofit(OkHttpClient okHttpClient) {
        if (a == null) {
            synchronized (fqd.class) {
                try {
                    if (a == null) {
                        String str = AiVoiceNoteApi.BASE_URL;
                        r59.d("RetrofitUtil", "url =" + str);
                        a = new Retrofit.Builder().client(okHttpClient).baseUrl(str).addConverterFactory(akf.create()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initHttpClient$0(String str, SSLSession sSLSession) {
        return true;
    }
}
