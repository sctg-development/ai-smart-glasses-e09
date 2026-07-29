package okhttp3;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.bkd;
import defpackage.ckb;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g2;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.pg9;
import defpackage.qz3;
import defpackage.t08;
import defpackage.t82;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.zvb;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: loaded from: classes7.dex */
public final class Request {

    @k1b
    private final RequestBody body;

    @dza
    private final Headers headers;

    @k1b
    private CacheControl lazyCacheControl;

    @dza
    private final String method;

    @dza
    private final Map<Class<?>, Object> tags;

    @dza
    private final HttpUrl url;

    public static class Builder {

        @k1b
        private RequestBody body;

        @dza
        private Headers.Builder headers;

        @dza
        private String method;

        @dza
        private Map<Class<?>, Object> tags;

        @k1b
        private HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i & 1) != 0) {
                requestBody = Util.EMPTY_REQUEST;
            }
            return builder.delete(requestBody);
        }

        @dza
        public Builder addHeader(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            getHeaders$okhttp().add(str, str2);
            return this;
        }

        @dza
        public Request build() {
            HttpUrl httpUrl = this.url;
            if (httpUrl != null) {
                return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
            }
            throw new IllegalStateException("url == null");
        }

        @dza
        public Builder cacheControl(@dza CacheControl cacheControl) {
            t08.checkNotNullParameter(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", string);
        }

        @gb8
        @dza
        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        @dza
        public Builder get() {
            return method("GET", null);
        }

        @k1b
        public final RequestBody getBody$okhttp() {
            return this.body;
        }

        @dza
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @dza
        public final String getMethod$okhttp() {
            return this.method;
        }

        @dza
        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }

        @k1b
        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }

        @dza
        public Builder head() {
            return method("HEAD", null);
        }

        @dza
        public Builder header(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            getHeaders$okhttp().set(str, str2);
            return this;
        }

        @dza
        public Builder headers(@dza Headers headers) {
            t08.checkNotNullParameter(headers, "headers");
            setHeaders$okhttp(headers.newBuilder());
            return this;
        }

        @dza
        public Builder method(@dza String str, @k1b RequestBody requestBody) {
            t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
            if (str.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (requestBody == null) {
                if (HttpMethod.requiresRequestBody(str)) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!HttpMethod.permitsRequestBody(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            setMethod$okhttp(str);
            setBody$okhttp(requestBody);
            return this;
        }

        @dza
        public Builder patch(@dza RequestBody requestBody) {
            t08.checkNotNullParameter(requestBody, "body");
            return method(ckb.d.d, requestBody);
        }

        @dza
        public Builder post(@dza RequestBody requestBody) {
            t08.checkNotNullParameter(requestBody, "body");
            return method("POST", requestBody);
        }

        @dza
        public Builder put(@dza RequestBody requestBody) {
            t08.checkNotNullParameter(requestBody, "body");
            return method(ckb.d.c, requestBody);
        }

        @dza
        public Builder removeHeader(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            getHeaders$okhttp().removeAll(str);
            return this;
        }

        public final void setBody$okhttp(@k1b RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setHeaders$okhttp(@dza Headers.Builder builder) {
            t08.checkNotNullParameter(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMethod$okhttp(@dza String str) {
            t08.checkNotNullParameter(str, "<set-?>");
            this.method = str;
        }

        public final void setTags$okhttp(@dza Map<Class<?>, Object> map) {
            t08.checkNotNullParameter(map, "<set-?>");
            this.tags = map;
        }

        public final void setUrl$okhttp(@k1b HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        @dza
        public Builder tag(@k1b Object obj) {
            return tag(Object.class, obj);
        }

        @dza
        public Builder url(@dza HttpUrl httpUrl) {
            t08.checkNotNullParameter(httpUrl, "url");
            setUrl$okhttp(httpUrl);
            return this;
        }

        @gb8
        @dza
        public Builder delete(@k1b RequestBody requestBody) {
            return method(ckb.d.b, requestBody);
        }

        @dza
        public <T> Builder tag(@dza Class<? super T> cls, @k1b T t) {
            t08.checkNotNullParameter(cls, "type");
            if (t == null) {
                getTags$okhttp().remove(cls);
            } else {
                if (getTags$okhttp().isEmpty()) {
                    setTags$okhttp(new LinkedHashMap());
                }
                Map<Class<?>, Object> tags$okhttp = getTags$okhttp();
                T tCast = cls.cast(t);
                t08.checkNotNull(tCast);
                tags$okhttp.put(cls, tCast);
            }
            return this;
        }

        @dza
        public Builder url(@dza String str) {
            t08.checkNotNullParameter(str, "url");
            if (ulf.startsWith(str, "ws:", true)) {
                String strSubstring = str.substring(3);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                str = t08.stringPlus("http:", strSubstring);
            } else if (ulf.startsWith(str, "wss:", true)) {
                String strSubstring2 = str.substring(4);
                t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                str = t08.stringPlus("https:", strSubstring2);
            }
            return url(HttpUrl.Companion.get(str));
        }

        public Builder(@dza Request request) {
            Map<Class<?>, Object> mutableMap;
            t08.checkNotNullParameter(request, "request");
            this.tags = new LinkedHashMap();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            if (request.getTags$okhttp().isEmpty()) {
                mutableMap = new LinkedHashMap<>();
            } else {
                mutableMap = pg9.toMutableMap(request.getTags$okhttp());
            }
            this.tags = mutableMap;
            this.headers = request.headers().newBuilder();
        }

        @dza
        public Builder url(@dza URL url) {
            t08.checkNotNullParameter(url, "url");
            HttpUrl.Companion companion = HttpUrl.Companion;
            String string = url.toString();
            t08.checkNotNullExpressionValue(string, "url.toString()");
            return url(companion.get(string));
        }
    }

    public Request(@dza HttpUrl httpUrl, @dza String str, @dza Headers headers, @k1b RequestBody requestBody, @dza Map<Class<?>, ? extends Object> map) {
        t08.checkNotNullParameter(httpUrl, "url");
        t08.checkNotNullParameter(str, FirebaseAnalytics.d.v);
        t08.checkNotNullParameter(headers, "headers");
        t08.checkNotNullParameter(map, "tags");
        this.url = httpUrl;
        this.method = str;
        this.headers = headers;
        this.body = requestBody;
        this.tags = map;
    }

    @fb8(name = "-deprecated_body")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "body", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final RequestBody m3723deprecated_body() {
        return this.body;
    }

    @fb8(name = "-deprecated_cacheControl")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cacheControl", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m3724deprecated_cacheControl() {
        return cacheControl();
    }

    @fb8(name = "-deprecated_headers")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "headers", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m3725deprecated_headers() {
        return this.headers;
    }

    @fb8(name = "-deprecated_method")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = FirebaseAnalytics.d.v, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_method, reason: not valid java name */
    public final String m3726deprecated_method() {
        return this.method;
    }

    @fb8(name = "-deprecated_url")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "url", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m3727deprecated_url() {
        return this.url;
    }

    @fb8(name = "body")
    @k1b
    public final RequestBody body() {
        return this.body;
    }

    @fb8(name = "cacheControl")
    @dza
    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = cacheControl2;
        return cacheControl2;
    }

    @dza
    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    @k1b
    public final String header(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return this.headers.get(str);
    }

    @fb8(name = "headers")
    @dza
    public final Headers headers() {
        return this.headers;
    }

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    @fb8(name = FirebaseAnalytics.d.v)
    @dza
    public final String method() {
        return this.method;
    }

    @dza
    public final Builder newBuilder() {
        return new Builder(this);
    }

    @k1b
    public final Object tag() {
        return tag(Object.class);
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(method());
        sb.append(", url=");
        sb.append(url());
        if (headers().size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (zvb<? extends String, ? extends String> zvbVar : headers()) {
                int i2 = i + 1;
                if (i < 0) {
                    t82.throwIndexOverflow();
                }
                zvb<? extends String, ? extends String> zvbVar2 = zvbVar;
                String strComponent1 = zvbVar2.component1();
                String strComponent2 = zvbVar2.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(strComponent1);
                sb.append(':');
                sb.append(strComponent2);
                i = i2;
            }
            sb.append(g2.l);
        }
        if (!getTags$okhttp().isEmpty()) {
            sb.append(", tags=");
            sb.append(getTags$okhttp());
        }
        sb.append('}');
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @fb8(name = "url")
    @dza
    public final HttpUrl url() {
        return this.url;
    }

    @dza
    public final List<String> headers(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return this.headers.values(str);
    }

    @k1b
    public final <T> T tag(@dza Class<? extends T> cls) {
        t08.checkNotNullParameter(cls, "type");
        return cls.cast(this.tags.get(cls));
    }
}
