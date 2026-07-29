package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class pwc implements Interceptor {
    public static final Map<String, qwc> a = new HashMap();

    public static void addListener(String str, qwc qwcVar) {
        a.put(str, qwcVar);
    }

    public static void removeListener(String str) {
        a.remove(str);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        return responseProceed.newBuilder().body(new swc(request.url().toString(), responseProceed.body())).build();
    }
}
