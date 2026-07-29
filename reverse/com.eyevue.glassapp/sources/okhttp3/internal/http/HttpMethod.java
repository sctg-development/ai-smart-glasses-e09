package okhttp3.internal.http;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.ckb;
import defpackage.dza;
import defpackage.lb8;
import defpackage.t08;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpMethod {

    @dza
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    @lb8
    public static final boolean permitsRequestBody(@dza String str) {
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        return (t08.areEqual(str, "GET") || t08.areEqual(str, "HEAD")) ? false : true;
    }

    @lb8
    public static final boolean requiresRequestBody(@dza String str) {
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        return t08.areEqual(str, "POST") || t08.areEqual(str, ckb.d.c) || t08.areEqual(str, ckb.d.d) || t08.areEqual(str, "PROPPATCH") || t08.areEqual(str, "REPORT");
    }

    public final boolean invalidatesCache(@dza String str) {
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        return t08.areEqual(str, "POST") || t08.areEqual(str, ckb.d.d) || t08.areEqual(str, ckb.d.c) || t08.areEqual(str, ckb.d.b) || t08.areEqual(str, "MOVE");
    }

    public final boolean redirectsToGet(@dza String str) {
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        return !t08.areEqual(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(@dza String str) {
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        return t08.areEqual(str, "PROPFIND");
    }
}
