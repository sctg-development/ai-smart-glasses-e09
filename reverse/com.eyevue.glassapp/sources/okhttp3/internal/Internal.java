package okhttp3.internal;

import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.t08;
import javax.net.ssl.SSLSocket;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "Internal")
public final class Internal {
    @dza
    public static final Headers.Builder addHeaderLenient(@dza Headers.Builder builder, @dza String str) {
        t08.checkNotNullParameter(builder, "builder");
        t08.checkNotNullParameter(str, "line");
        return builder.addLenient$okhttp(str);
    }

    public static final void applyConnectionSpec(@dza ConnectionSpec connectionSpec, @dza SSLSocket sSLSocket, boolean z) {
        t08.checkNotNullParameter(connectionSpec, "connectionSpec");
        t08.checkNotNullParameter(sSLSocket, "sslSocket");
        connectionSpec.apply$okhttp(sSLSocket, z);
    }

    @k1b
    public static final Response cacheGet(@dza Cache cache, @dza Request request) {
        t08.checkNotNullParameter(cache, "cache");
        t08.checkNotNullParameter(request, "request");
        return cache.get$okhttp(request);
    }

    @dza
    public static final String cookieToString(@dza Cookie cookie, boolean z) {
        t08.checkNotNullParameter(cookie, "cookie");
        return cookie.toString$okhttp(z);
    }

    @k1b
    public static final Cookie parseCookie(long j, @dza HttpUrl httpUrl, @dza String str) {
        t08.checkNotNullParameter(httpUrl, "url");
        t08.checkNotNullParameter(str, "setCookie");
        return Cookie.Companion.parse$okhttp(j, httpUrl, str);
    }

    @dza
    public static final Headers.Builder addHeaderLenient(@dza Headers.Builder builder, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(builder, "builder");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(str2, "value");
        return builder.addLenient$okhttp(str, str2);
    }
}
