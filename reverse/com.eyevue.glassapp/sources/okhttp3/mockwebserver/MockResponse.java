package okhttp3.mockwebserver;

import com.blankj.utilcode.util.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.WebSocketListener;
import okhttp3.internal.Internal;
import okhttp3.internal.http2.Settings;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
public final class MockResponse implements Cloneable {
    private static final String CHUNKED_BODY_HEADER = "Transfer-encoding: chunked";
    private Buffer body;
    private TimeUnit bodyDelayUnit;
    private long headersDelayAmount;
    private TimeUnit headersDelayUnit;
    private List<PushPromise> promises;
    private Settings settings;
    private String status;
    private WebSocketListener webSocketListener;
    private Headers.Builder headers = new Headers.Builder();
    private long throttleBytesPerPeriod = Long.MAX_VALUE;
    private long throttlePeriodAmount = 1;
    private TimeUnit throttlePeriodUnit = TimeUnit.SECONDS;
    private SocketPolicy socketPolicy = SocketPolicy.KEEP_OPEN;
    private int http2ErrorCode = -1;
    private long bodyDelayAmount = 0;

    public MockResponse() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.bodyDelayUnit = timeUnit;
        this.headersDelayAmount = 0L;
        this.headersDelayUnit = timeUnit;
        this.promises = new ArrayList();
        setResponseCode(200);
        setHeader("Content-Length", 0);
    }

    public MockResponse addHeader(String str) {
        this.headers.add(str);
        return this;
    }

    public MockResponse addHeaderLenient(String str, Object obj) {
        Internal.instance.addLenient(this.headers, str, String.valueOf(obj));
        return this;
    }

    public MockResponse clearHeaders() {
        this.headers = new Headers.Builder();
        return this;
    }

    public Buffer getBody() {
        Buffer buffer = this.body;
        if (buffer != null) {
            return buffer.clone();
        }
        return null;
    }

    public long getBodyDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.bodyDelayAmount, this.bodyDelayUnit);
    }

    public Headers getHeaders() {
        return this.headers.build();
    }

    public long getHeadersDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.headersDelayAmount, this.headersDelayUnit);
    }

    public int getHttp2ErrorCode() {
        return this.http2ErrorCode;
    }

    public List<PushPromise> getPushPromises() {
        return this.promises;
    }

    public Settings getSettings() {
        return this.settings;
    }

    public SocketPolicy getSocketPolicy() {
        return this.socketPolicy;
    }

    public String getStatus() {
        return this.status;
    }

    public long getThrottleBytesPerPeriod() {
        return this.throttleBytesPerPeriod;
    }

    public long getThrottlePeriod(TimeUnit timeUnit) {
        return timeUnit.convert(this.throttlePeriodAmount, this.throttlePeriodUnit);
    }

    public WebSocketListener getWebSocketListener() {
        return this.webSocketListener;
    }

    public MockResponse removeHeader(String str) {
        this.headers.removeAll(str);
        return this;
    }

    public MockResponse setBody(Buffer buffer) {
        setHeader("Content-Length", Long.valueOf(buffer.size()));
        this.body = buffer.clone();
        return this;
    }

    public MockResponse setBodyDelay(long j, TimeUnit timeUnit) {
        this.bodyDelayAmount = j;
        this.bodyDelayUnit = timeUnit;
        return this;
    }

    public MockResponse setChunkedBody(Buffer buffer, int i) {
        removeHeader("Content-Length");
        this.headers.add(CHUNKED_BODY_HEADER);
        Buffer buffer2 = new Buffer();
        while (!buffer.exhausted()) {
            long jMin = Math.min(buffer.size(), i);
            buffer2.writeHexadecimalUnsignedLong(jMin);
            buffer2.writeUtf8("\r\n");
            buffer2.write(buffer, jMin);
            buffer2.writeUtf8("\r\n");
        }
        buffer2.writeUtf8("0\r\n\r\n");
        this.body = buffer2;
        return this;
    }

    public MockResponse setHeader(String str, Object obj) {
        removeHeader(str);
        return addHeader(str, obj);
    }

    public MockResponse setHeaders(Headers headers) {
        this.headers = headers.newBuilder();
        return this;
    }

    public MockResponse setHeadersDelay(long j, TimeUnit timeUnit) {
        this.headersDelayAmount = j;
        this.headersDelayUnit = timeUnit;
        return this;
    }

    public MockResponse setHttp2ErrorCode(int i) {
        this.http2ErrorCode = i;
        return this;
    }

    public MockResponse setResponseCode(int i) {
        String str;
        if (i >= 100 && i < 200) {
            str = "Informational";
        } else if (i >= 200 && i < 300) {
            str = "OK";
        } else if (i >= 300 && i < 400) {
            str = "Redirection";
        } else if (i < 400 || i >= 500) {
            str = (i < 500 || i >= 600) ? "Mock Response" : "Server Error";
        } else {
            str = "Client Error";
        }
        return setStatus("HTTP/1.1 " + i + f.z + str);
    }

    public MockResponse setSocketPolicy(SocketPolicy socketPolicy) {
        this.socketPolicy = socketPolicy;
        return this;
    }

    public MockResponse setStatus(String str) {
        this.status = str;
        return this;
    }

    public MockResponse throttleBody(long j, long j2, TimeUnit timeUnit) {
        this.throttleBytesPerPeriod = j;
        this.throttlePeriodAmount = j2;
        this.throttlePeriodUnit = timeUnit;
        return this;
    }

    public String toString() {
        return this.status;
    }

    public MockResponse withPush(PushPromise pushPromise) {
        this.promises.add(pushPromise);
        return this;
    }

    public MockResponse withSettings(Settings settings) {
        this.settings = settings;
        return this;
    }

    public MockResponse withWebSocketUpgrade(WebSocketListener webSocketListener) {
        setStatus("HTTP/1.1 101 Switching Protocols");
        setHeader("Connection", "Upgrade");
        setHeader("Upgrade", "websocket");
        this.body = null;
        this.webSocketListener = webSocketListener;
        return this;
    }

    public MockResponse addHeader(String str, Object obj) {
        this.headers.add(str, String.valueOf(obj));
        return this;
    }

    public MockResponse clone() {
        try {
            MockResponse mockResponse = (MockResponse) super.clone();
            mockResponse.headers = this.headers.build().newBuilder();
            mockResponse.promises = new ArrayList(this.promises);
            return mockResponse;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public MockResponse setBody(String str) {
        return setBody(new Buffer().writeUtf8(str));
    }

    public MockResponse setChunkedBody(String str, int i) {
        return setChunkedBody(new Buffer().writeUtf8(str), i);
    }
}
