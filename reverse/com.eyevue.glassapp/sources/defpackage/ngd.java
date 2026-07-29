package defpackage;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class ngd implements l43 {

    @dza
    public static final a c = new a(null);

    @dza
    public static final String d = "firebase-settings.crashlytics.com";

    @dza
    public static final String e = "android";

    @dza
    public final g40 a;

    @dza
    public final y03 b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @p9f({"SMAP\nRemoteSettingsFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteSettingsFetcher.kt\ncom/google/firebase/sessions/settings/RemoteSettingsFetcher$doConfigFetch$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n216#2,2:106\n1#3:108\n*S KotlinDebug\n*F\n+ 1 RemoteSettingsFetcher.kt\ncom/google/firebase/sessions/settings/RemoteSettingsFetcher$doConfigFetch$2\n*L\n58#1:106,2\n*E\n"})
    @si3(c = "com.google.firebase.sessions.settings.RemoteSettingsFetcher$doConfigFetch$2", f = "RemoteSettingsFetcher.kt", i = {}, l = {73, 75, 78}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ Map<String, String> c;
        public final /* synthetic */ wm6<JSONObject, uy2<? super u1h>, Object> d;
        public final /* synthetic */ wm6<String, uy2<? super u1h>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Map<String, String> map, wm6<? super JSONObject, ? super uy2<? super u1h>, ? extends Object> wm6Var, wm6<? super String, ? super uy2<? super u1h>, ? extends Object> wm6Var2, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = map;
            this.d = wm6Var;
            this.e = wm6Var2;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return ngd.this.new b(this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    URLConnection uRLConnectionOpenConnection = ngd.this.settingsUrl().openConnection();
                    t08.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                    httpsURLConnection.setRequestMethod("GET");
                    httpsURLConnection.setRequestProperty("Accept", "application/json");
                    for (Map.Entry<String, String> entry : this.c.entrySet()) {
                        httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    int responseCode = httpsURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        StringBuilder sb = new StringBuilder();
                        gdd.h hVar = new gdd.h();
                        while (true) {
                            ?? line = bufferedReader.readLine();
                            hVar.a = line;
                            if (line == 0) {
                                break;
                            }
                            sb.append((String) line);
                        }
                        bufferedReader.close();
                        inputStream.close();
                        JSONObject jSONObject = new JSONObject(sb.toString());
                        wm6<JSONObject, uy2<? super u1h>, Object> wm6Var = this.d;
                        this.a = 1;
                        if (wm6Var.invoke(jSONObject, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        wm6<String, uy2<? super u1h>, Object> wm6Var2 = this.e;
                        String str = "Bad response code: " + responseCode;
                        this.a = 2;
                        if (wm6Var2.invoke(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1 && i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
            } catch (Exception e) {
                wm6<String, uy2<? super u1h>, Object> wm6Var3 = this.e;
                String message = e.getMessage();
                if (message == null) {
                    message = e.toString();
                }
                this.a = 3;
                if (wm6Var3.invoke(message, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    @ip7
    public ngd(@dza g40 g40Var, @a51 @dza y03 y03Var) {
        t08.checkNotNullParameter(g40Var, "appInfo");
        t08.checkNotNullParameter(y03Var, "blockingDispatcher");
        this.a = g40Var;
        this.b = y03Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final URL settingsUrl() {
        return new URL(new Uri.Builder().scheme("https").authority(d).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp").appendPath(this.a.getAppId()).appendPath("settings").appendQueryParameter(et3.l, this.a.getAndroidAppInfo().getAppBuildVersion()).appendQueryParameter(et3.m, this.a.getAndroidAppInfo().getVersionName()).build().toString());
    }

    @Override // defpackage.l43
    @k1b
    public Object doConfigFetch(@dza Map<String, String> map, @dza wm6<? super JSONObject, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza wm6<? super String, ? super uy2<? super u1h>, ? extends Object> wm6Var2, @dza uy2<? super u1h> uy2Var) {
        Object objWithContext = mf1.withContext(this.b, new b(map, wm6Var, wm6Var2, null), uy2Var);
        return objWithContext == w08.getCOROUTINE_SUSPENDED() ? objWithContext : u1h.a;
    }
}
