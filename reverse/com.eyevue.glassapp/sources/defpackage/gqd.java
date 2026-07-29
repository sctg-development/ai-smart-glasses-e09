package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
public class gqd {
    public static Context a = null;
    public static volatile Retrofit b = null;
    public static OkHttpClient c = null;
    public static boolean d = false;
    public static final Map<String, Object> e = new ConcurrentHashMap();
    public static final Map<String, Retrofit> f = new ConcurrentHashMap();

    private static String buildServiceCacheKey(Class<?> cls, String str) {
        return cls.getName() + "@" + str;
    }

    public static void clearCache() {
        e.clear();
        f.clear();
    }

    private static OkHttpClient createOptimizedOkHttpClient(Context context) {
        ConnectionPool connectionPool = new ConnectionPool(5, 5L, TimeUnit.MINUTES);
        n5f n5fVar = new n5f();
        Cache cache = new Cache(new File(context.getCacheDir(), "http_cache"), 10485760L);
        int dynamicTimeout = fua.getDynamicTimeout(context);
        OkHttpClient.Builder builderRetryOnConnectionFailure = new OkHttpClient.Builder().retryOnConnectionFailure(false);
        long j = dynamicTimeout;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builderRetryOnConnectionFailure.connectTimeout(j, timeUnit).readTimeout(j, timeUnit).writeTimeout(j, timeUnit).connectionPool(connectionPool).dns(n5fVar).cache(cache).addInterceptor(new vpb(context, true, true)).hostnameVerifier(new HostnameVerifier() { // from class: eqd
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return gqd.lambda$createOptimizedOkHttpClient$0(str, sSLSession);
            }
        }).build();
    }

    public static Context getAppContext() {
        Context context = a;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("MyLibrary not initialized. Call initialize() first.");
    }

    public static OkHttpClient getOkHttpClient() {
        return c;
    }

    private static OkHttpClient getOrThrowClient() {
        OkHttpClient okHttpClient = c;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        throw new IllegalStateException("Http client not initialized. Call initHttpClient(context) first.");
    }

    public static <T> T getService(Class<T> cls, String str) {
        String strNormalizeBaseUrl = normalizeBaseUrl(str);
        String strBuildServiceCacheKey = buildServiceCacheKey(cls, strNormalizeBaseUrl);
        Map<String, Object> map = e;
        T t = (T) map.get(strBuildServiceCacheKey);
        if (t != null) {
            return t;
        }
        OkHttpClient orThrowClient = getOrThrowClient();
        Map<String, Retrofit> map2 = f;
        Retrofit retrofit = map2.get(strNormalizeBaseUrl);
        if (retrofit == null) {
            Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(strNormalizeBaseUrl).client(orThrowClient).addConverterFactory(akf.create()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
            Retrofit retrofitPutIfAbsent = map2.putIfAbsent(strNormalizeBaseUrl, retrofitBuild);
            retrofit = retrofitPutIfAbsent != null ? retrofitPutIfAbsent : retrofitBuild;
        }
        T t2 = (T) retrofit.create(cls);
        T t3 = (T) map.putIfAbsent(strBuildServiceCacheKey, t2);
        return t3 != null ? t3 : t2;
    }

    public static void initHttpClient(Context context) {
        a = context.getApplicationContext();
        if (c == null) {
            synchronized (gqd.class) {
                try {
                    if (c == null) {
                        OkHttpClient okHttpClientCreateOptimizedOkHttpClient = createOptimizedOkHttpClient(context);
                        c = okHttpClientCreateOptimizedOkHttpClient;
                        initRetrofit(okHttpClientCreateOptimizedOkHttpClient);
                        d = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static void initRetrofit(OkHttpClient okHttpClient) {
        if (okHttpClient == null) {
            return;
        }
        try {
            String strNormalizeBaseUrl = normalizeBaseUrl(b10.g);
            Map<String, Retrofit> map = f;
            Retrofit retrofit = map.get(strNormalizeBaseUrl);
            if (retrofit != null) {
                b = retrofit;
                return;
            }
            Retrofit retrofitBuild = new Retrofit.Builder().client(okHttpClient).baseUrl(strNormalizeBaseUrl).addConverterFactory(akf.create()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
            Retrofit retrofitPutIfAbsent = map.putIfAbsent(strNormalizeBaseUrl, retrofitBuild);
            if (retrofitPutIfAbsent != null) {
                retrofitBuild = retrofitPutIfAbsent;
            }
            b = retrofitBuild;
        } catch (IllegalArgumentException e2) {
            r59.w("RetrofitUtil", "Skip default retrofit init: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$createOptimizedOkHttpClient$0(String str, SSLSession sSLSession) {
        return true;
    }

    private static String normalizeBaseUrl(String str) {
        if (str == null) {
            throw new IllegalArgumentException("baseUrl is null");
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            throw new IllegalArgumentException("baseUrl is empty");
        }
        if (strTrim.endsWith(rc4.b)) {
            return strTrim;
        }
        return strTrim + rc4.b;
    }

    public static void reinitialize(Context context) {
        safeCleanup();
        initHttpClient(context);
    }

    public static void safeCleanup() {
        if (d) {
            try {
                OkHttpClient okHttpClient = c;
                if (okHttpClient != null) {
                    okHttpClient.dispatcher().cancelAll();
                    c.connectionPool().evictAll();
                    if (c.cache() != null) {
                        c.cache().close();
                    }
                    c.dispatcher().executorService().shutdown();
                }
                c = null;
                b = null;
                d = false;
                clearCache();
                r59.d("RetrofitUtil", "Network resources cleaned up successfully");
            } catch (Exception e2) {
                r59.e("RetrofitUtil", "Error during cleanup", e2);
            }
        }
    }
}
