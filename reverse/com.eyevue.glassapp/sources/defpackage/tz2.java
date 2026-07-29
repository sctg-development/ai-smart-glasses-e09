package defpackage;

import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public class tz2 implements CookieJar {
    public uz2 a;

    public tz2(uz2 uz2Var) {
        if (uz2Var == null) {
            gz4.illegalArgument("cookieStore can not be null.", new Object[0]);
        }
        this.a = uz2Var;
    }

    public uz2 getCookieStore() {
        return this.a;
    }

    @Override // okhttp3.CookieJar
    public synchronized List<Cookie> loadForRequest(HttpUrl httpUrl) {
        return this.a.get(httpUrl);
    }

    @Override // okhttp3.CookieJar
    public synchronized void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
        this.a.add(httpUrl, list);
    }
}
