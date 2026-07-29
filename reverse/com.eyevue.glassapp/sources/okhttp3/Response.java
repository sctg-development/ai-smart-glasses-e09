package okhttp3;

import defpackage.ax4;
import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.mb7;
import defpackage.qz3;
import defpackage.t08;
import defpackage.t82;
import defpackage.uz3;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
public final class Response implements Closeable {

    @k1b
    private final ResponseBody body;

    @k1b
    private final Response cacheResponse;
    private final int code;

    @k1b
    private final Exchange exchange;

    @k1b
    private final Handshake handshake;

    @dza
    private final Headers headers;

    @k1b
    private CacheControl lazyCacheControl;

    @dza
    private final String message;

    @k1b
    private final Response networkResponse;

    @k1b
    private final Response priorResponse;

    @dza
    private final Protocol protocol;
    private final long receivedResponseAtMillis;

    @dza
    private final Request request;
    private final long sentRequestAtMillis;

    public Response(@dza Request request, @dza Protocol protocol, @dza String str, int i, @k1b Handshake handshake, @dza Headers headers, @k1b ResponseBody responseBody, @k1b Response response, @k1b Response response2, @k1b Response response3, long j, long j2, @k1b Exchange exchange) {
        t08.checkNotNullParameter(request, "request");
        t08.checkNotNullParameter(protocol, "protocol");
        t08.checkNotNullParameter(str, ax4.h);
        t08.checkNotNullParameter(headers, "headers");
        this.request = request;
        this.protocol = protocol;
        this.message = str;
        this.code = i;
        this.handshake = handshake;
        this.headers = headers;
        this.body = responseBody;
        this.networkResponse = response;
        this.cacheResponse = response2;
        this.priorResponse = response3;
        this.sentRequestAtMillis = j;
        this.receivedResponseAtMillis = j2;
        this.exchange = exchange;
    }

    public static /* synthetic */ String header$default(Response response, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return response.header(str, str2);
    }

    @fb8(name = "-deprecated_body")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "body", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final ResponseBody m3728deprecated_body() {
        return this.body;
    }

    @fb8(name = "-deprecated_cacheControl")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cacheControl", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m3729deprecated_cacheControl() {
        return cacheControl();
    }

    @fb8(name = "-deprecated_cacheResponse")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cacheResponse", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_cacheResponse, reason: not valid java name */
    public final Response m3730deprecated_cacheResponse() {
        return this.cacheResponse;
    }

    @fb8(name = "-deprecated_code")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = ax4.e, imports = {}))
    /* JADX INFO: renamed from: -deprecated_code, reason: not valid java name */
    public final int m3731deprecated_code() {
        return this.code;
    }

    @fb8(name = "-deprecated_handshake")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "handshake", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_handshake, reason: not valid java name */
    public final Handshake m3732deprecated_handshake() {
        return this.handshake;
    }

    @fb8(name = "-deprecated_headers")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "headers", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m3733deprecated_headers() {
        return this.headers;
    }

    @fb8(name = "-deprecated_message")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = ax4.h, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_message, reason: not valid java name */
    public final String m3734deprecated_message() {
        return this.message;
    }

    @fb8(name = "-deprecated_networkResponse")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "networkResponse", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_networkResponse, reason: not valid java name */
    public final Response m3735deprecated_networkResponse() {
        return this.networkResponse;
    }

    @fb8(name = "-deprecated_priorResponse")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "priorResponse", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_priorResponse, reason: not valid java name */
    public final Response m3736deprecated_priorResponse() {
        return this.priorResponse;
    }

    @fb8(name = "-deprecated_protocol")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "protocol", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_protocol, reason: not valid java name */
    public final Protocol m3737deprecated_protocol() {
        return this.protocol;
    }

    @fb8(name = "-deprecated_receivedResponseAtMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "receivedResponseAtMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_receivedResponseAtMillis, reason: not valid java name */
    public final long m3738deprecated_receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @fb8(name = "-deprecated_request")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "request", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_request, reason: not valid java name */
    public final Request m3739deprecated_request() {
        return this.request;
    }

    @fb8(name = "-deprecated_sentRequestAtMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "sentRequestAtMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_sentRequestAtMillis, reason: not valid java name */
    public final long m3740deprecated_sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @fb8(name = "body")
    @k1b
    public final ResponseBody body() {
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

    @fb8(name = "cacheResponse")
    @k1b
    public final Response cacheResponse() {
        return this.cacheResponse;
    }

    @dza
    public final List<Challenge> challenges() {
        String str;
        Headers headers = this.headers;
        int i = this.code;
        if (i == 401) {
            str = mb7.O0;
        } else {
            if (i != 407) {
                return t82.emptyList();
            }
            str = mb7.y0;
        }
        return HttpHeaders.parseChallenges(headers, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody responseBody = this.body;
        if (responseBody == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        responseBody.close();
    }

    @fb8(name = ax4.e)
    public final int code() {
        return this.code;
    }

    @fb8(name = "exchange")
    @k1b
    public final Exchange exchange() {
        return this.exchange;
    }

    @fb8(name = "handshake")
    @k1b
    public final Handshake handshake() {
        return this.handshake;
    }

    @gb8
    @k1b
    public final String header(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return header$default(this, str, null, 2, null);
    }

    @fb8(name = "headers")
    @dza
    public final Headers headers() {
        return this.headers;
    }

    public final boolean isRedirect() {
        int i = this.code;
        if (i != 307 && i != 308) {
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final boolean isSuccessful() {
        int i = this.code;
        return 200 <= i && i < 300;
    }

    @fb8(name = ax4.h)
    @dza
    public final String message() {
        return this.message;
    }

    @fb8(name = "networkResponse")
    @k1b
    public final Response networkResponse() {
        return this.networkResponse;
    }

    @dza
    public final Builder newBuilder() {
        return new Builder(this);
    }

    @dza
    public final ResponseBody peekBody(long j) throws IOException {
        ResponseBody responseBody = this.body;
        t08.checkNotNull(responseBody);
        BufferedSource bufferedSourcePeek = responseBody.source().peek();
        Buffer buffer = new Buffer();
        bufferedSourcePeek.request(j);
        buffer.write((Source) bufferedSourcePeek, Math.min(j, bufferedSourcePeek.getBuffer().size()));
        return ResponseBody.Companion.create(buffer, this.body.contentType(), buffer.size());
    }

    @fb8(name = "priorResponse")
    @k1b
    public final Response priorResponse() {
        return this.priorResponse;
    }

    @fb8(name = "protocol")
    @dza
    public final Protocol protocol() {
        return this.protocol;
    }

    @fb8(name = "receivedResponseAtMillis")
    public final long receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @fb8(name = "request")
    @dza
    public final Request request() {
        return this.request;
    }

    @fb8(name = "sentRequestAtMillis")
    public final long sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @dza
    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.url() + '}';
    }

    @dza
    public final Headers trailers() throws IOException {
        Exchange exchange = this.exchange;
        if (exchange != null) {
            return exchange.trailers();
        }
        throw new IllegalStateException("trailers not available");
    }

    @gb8
    @k1b
    public final String header(@dza String str, @k1b String str2) {
        t08.checkNotNullParameter(str, "name");
        String str3 = this.headers.get(str);
        return str3 == null ? str2 : str3;
    }

    @dza
    public final List<String> headers(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return this.headers.values(str);
    }

    public static class Builder {

        @k1b
        private ResponseBody body;

        @k1b
        private Response cacheResponse;
        private int code;

        @k1b
        private Exchange exchange;

        @k1b
        private Handshake handshake;

        @dza
        private Headers.Builder headers;

        @k1b
        private String message;

        @k1b
        private Response networkResponse;

        @k1b
        private Response priorResponse;

        @k1b
        private Protocol protocol;
        private long receivedResponseAtMillis;

        @k1b
        private Request request;
        private long sentRequestAtMillis;

        public Builder() {
            this.code = -1;
            this.headers = new Headers.Builder();
        }

        private final void checkPriorResponse(Response response) {
            if (response != null && response.body() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void checkSupportResponse(String str, Response response) {
            if (response == null) {
                return;
            }
            if (response.body() != null) {
                throw new IllegalArgumentException(t08.stringPlus(str, ".body != null").toString());
            }
            if (response.networkResponse() != null) {
                throw new IllegalArgumentException(t08.stringPlus(str, ".networkResponse != null").toString());
            }
            if (response.cacheResponse() != null) {
                throw new IllegalArgumentException(t08.stringPlus(str, ".cacheResponse != null").toString());
            }
            if (response.priorResponse() != null) {
                throw new IllegalArgumentException(t08.stringPlus(str, ".priorResponse != null").toString());
            }
        }

        @dza
        public Builder addHeader(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            getHeaders$okhttp().add(str, str2);
            return this;
        }

        @dza
        public Builder body(@k1b ResponseBody responseBody) {
            setBody$okhttp(responseBody);
            return this;
        }

        @dza
        public Response build() {
            int i = this.code;
            if (i < 0) {
                throw new IllegalStateException(t08.stringPlus("code < 0: ", Integer.valueOf(getCode$okhttp())).toString());
            }
            Request request = this.request;
            if (request == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.protocol;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.message;
            if (str != null) {
                return new Response(request, protocol, str, i, this.handshake, this.headers.build(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
            }
            throw new IllegalStateException("message == null");
        }

        @dza
        public Builder cacheResponse(@k1b Response response) {
            checkSupportResponse("cacheResponse", response);
            setCacheResponse$okhttp(response);
            return this;
        }

        @dza
        public Builder code(int i) {
            setCode$okhttp(i);
            return this;
        }

        @k1b
        public final ResponseBody getBody$okhttp() {
            return this.body;
        }

        @k1b
        public final Response getCacheResponse$okhttp() {
            return this.cacheResponse;
        }

        public final int getCode$okhttp() {
            return this.code;
        }

        @k1b
        public final Exchange getExchange$okhttp() {
            return this.exchange;
        }

        @k1b
        public final Handshake getHandshake$okhttp() {
            return this.handshake;
        }

        @dza
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @k1b
        public final String getMessage$okhttp() {
            return this.message;
        }

        @k1b
        public final Response getNetworkResponse$okhttp() {
            return this.networkResponse;
        }

        @k1b
        public final Response getPriorResponse$okhttp() {
            return this.priorResponse;
        }

        @k1b
        public final Protocol getProtocol$okhttp() {
            return this.protocol;
        }

        public final long getReceivedResponseAtMillis$okhttp() {
            return this.receivedResponseAtMillis;
        }

        @k1b
        public final Request getRequest$okhttp() {
            return this.request;
        }

        public final long getSentRequestAtMillis$okhttp() {
            return this.sentRequestAtMillis;
        }

        @dza
        public Builder handshake(@k1b Handshake handshake) {
            setHandshake$okhttp(handshake);
            return this;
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

        public final void initExchange$okhttp(@dza Exchange exchange) {
            t08.checkNotNullParameter(exchange, "deferredTrailers");
            this.exchange = exchange;
        }

        @dza
        public Builder message(@dza String str) {
            t08.checkNotNullParameter(str, ax4.h);
            setMessage$okhttp(str);
            return this;
        }

        @dza
        public Builder networkResponse(@k1b Response response) {
            checkSupportResponse("networkResponse", response);
            setNetworkResponse$okhttp(response);
            return this;
        }

        @dza
        public Builder priorResponse(@k1b Response response) {
            checkPriorResponse(response);
            setPriorResponse$okhttp(response);
            return this;
        }

        @dza
        public Builder protocol(@dza Protocol protocol) {
            t08.checkNotNullParameter(protocol, "protocol");
            setProtocol$okhttp(protocol);
            return this;
        }

        @dza
        public Builder receivedResponseAtMillis(long j) {
            setReceivedResponseAtMillis$okhttp(j);
            return this;
        }

        @dza
        public Builder removeHeader(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            getHeaders$okhttp().removeAll(str);
            return this;
        }

        @dza
        public Builder request(@dza Request request) {
            t08.checkNotNullParameter(request, "request");
            setRequest$okhttp(request);
            return this;
        }

        @dza
        public Builder sentRequestAtMillis(long j) {
            setSentRequestAtMillis$okhttp(j);
            return this;
        }

        public final void setBody$okhttp(@k1b ResponseBody responseBody) {
            this.body = responseBody;
        }

        public final void setCacheResponse$okhttp(@k1b Response response) {
            this.cacheResponse = response;
        }

        public final void setCode$okhttp(int i) {
            this.code = i;
        }

        public final void setExchange$okhttp(@k1b Exchange exchange) {
            this.exchange = exchange;
        }

        public final void setHandshake$okhttp(@k1b Handshake handshake) {
            this.handshake = handshake;
        }

        public final void setHeaders$okhttp(@dza Headers.Builder builder) {
            t08.checkNotNullParameter(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMessage$okhttp(@k1b String str) {
            this.message = str;
        }

        public final void setNetworkResponse$okhttp(@k1b Response response) {
            this.networkResponse = response;
        }

        public final void setPriorResponse$okhttp(@k1b Response response) {
            this.priorResponse = response;
        }

        public final void setProtocol$okhttp(@k1b Protocol protocol) {
            this.protocol = protocol;
        }

        public final void setReceivedResponseAtMillis$okhttp(long j) {
            this.receivedResponseAtMillis = j;
        }

        public final void setRequest$okhttp(@k1b Request request) {
            this.request = request;
        }

        public final void setSentRequestAtMillis$okhttp(long j) {
            this.sentRequestAtMillis = j;
        }

        public Builder(@dza Response response) {
            t08.checkNotNullParameter(response, "response");
            this.code = -1;
            this.request = response.request();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.handshake = response.handshake();
            this.headers = response.headers().newBuilder();
            this.body = response.body();
            this.networkResponse = response.networkResponse();
            this.cacheResponse = response.cacheResponse();
            this.priorResponse = response.priorResponse();
            this.sentRequestAtMillis = response.sentRequestAtMillis();
            this.receivedResponseAtMillis = response.receivedResponseAtMillis();
            this.exchange = response.exchange();
        }
    }
}
