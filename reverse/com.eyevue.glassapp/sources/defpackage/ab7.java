package defpackage;

import android.net.Uri;
import android.net.http.HttpEngine;
import android.net.http.HttpException;
import android.net.http.UrlRequest;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlRequest$StatusListener;
import android.net.http.UrlResponseInfo;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@umd(extension = 31, version = 7)
@f4h
public final class ab7 extends yo0 implements ka7 {

    @f4h
    public static final int C = 8000;

    @f4h
    public static final int D = 8000;
    public static final int E = 32768;
    public boolean A;
    public volatile long B;
    public final HttpEngine f;
    public final Executor g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;

    @l1b
    public final String m;

    @l1b
    public final ka7.g n;
    public final ka7.g o;
    public final zp2 p;
    public final v22 q;

    @l1b
    public rqc<String> r;
    public final boolean s;
    public boolean t;
    public long u;

    @l1b
    public qg3 v;

    @l1b
    public d w;

    @l1b
    public ByteBuffer x;

    @l1b
    public UrlResponseInfo y;

    @l1b
    public IOException z;

    public static final class a implements ka7.c {
        public final HttpEngine a;
        public final Executor b;

        @l1b
        public rqc<String> d;

        @l1b
        public zmg e;

        @l1b
        public String f;
        public boolean j;
        public boolean k;
        public boolean l;
        public final ka7.g c = new ka7.g();
        public int g = 3;
        public int h = 8000;
        public int i = 8000;

        public a(HttpEngine httpEngine, Executor executor) {
            this.a = ua7.a(r80.checkNotNull(httpEngine));
            this.b = executor;
        }

        @vn1
        @f4h
        public a setConnectionTimeoutMs(int i) {
            this.h = i;
            return this;
        }

        @vn1
        @f4h
        public a setContentTypePredicate(@l1b rqc<String> rqcVar) {
            this.d = rqcVar;
            return this;
        }

        @Override // ka7.c
        @vn1
        @f4h
        public /* bridge */ /* synthetic */ ka7.c setDefaultRequestProperties(Map map) {
            return setDefaultRequestProperties((Map<String, String>) map);
        }

        @vn1
        @f4h
        public a setHandleSetCookieRequests(boolean z) {
            this.k = z;
            return this;
        }

        @vn1
        @f4h
        public a setKeepPostFor302Redirects(boolean z) {
            this.l = z;
            return this;
        }

        @vn1
        @f4h
        public a setReadTimeoutMs(int i) {
            this.i = i;
            return this;
        }

        @vn1
        @f4h
        public a setRequestPriority(int i) {
            this.g = i;
            return this;
        }

        @vn1
        @f4h
        public a setResetTimeoutOnRedirects(boolean z) {
            this.j = z;
            return this;
        }

        @vn1
        @f4h
        public a setTransferListener(@l1b zmg zmgVar) {
            this.e = zmgVar;
            return this;
        }

        @vn1
        public a setUserAgent(@l1b String str) {
            this.f = str;
            return this;
        }

        @Override // ka7.c, hg3.a
        @f4h
        public ka7 createDataSource() {
            ab7 ab7Var = new ab7(this.a, this.b, this.g, this.h, this.i, this.j, this.k, this.f, this.c, this.d, this.l);
            zmg zmgVar = this.e;
            if (zmgVar != null) {
                ab7Var.addTransferListener(zmgVar);
            }
            return ab7Var;
        }

        @Override // ka7.c
        @vn1
        @f4h
        public final a setDefaultRequestProperties(Map<String, String> map) {
            this.c.clearAndSet(map);
            return this;
        }
    }

    public final class c implements UrlRequest$Callback {
        public volatile boolean a = false;

        public c() {
        }

        public void close() {
            this.a = true;
        }

        public synchronized void onCanceled(UrlRequest urlRequest, @l1b UrlResponseInfo urlResponseInfo) {
        }

        public synchronized void onFailed(UrlRequest urlRequest, @l1b UrlResponseInfo urlResponseInfo, HttpException httpException) {
            try {
                if (this.a) {
                    return;
                }
                if (bb7.a(httpException) && cb7.a(httpException).getErrorCode() == 1) {
                    ab7.this.z = new UnknownHostException();
                } else {
                    ab7.this.z = httpException;
                }
                ab7.this.p.open();
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            if (this.a) {
                return;
            }
            ab7.this.p.open();
        }

        public synchronized void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            if (this.a) {
                return;
            }
            qg3 qg3Var = (qg3) r80.checkNotNull(ab7.this.v);
            int httpStatusCode = urlResponseInfo.getHttpStatusCode();
            if (qg3Var.c == 2 && (httpStatusCode == 307 || httpStatusCode == 308)) {
                ab7.this.z = new ka7.f(httpStatusCode, urlResponseInfo.getHttpStatusText(), null, urlResponseInfo.getHeaders().getAsMap(), qg3Var, x8h.f);
                ab7.this.p.open();
                return;
            }
            if (ab7.this.k) {
                ab7.this.resetConnectTimeout();
            }
            CookieHandler cookieManager = CookieHandler.getDefault();
            if (cookieManager == null && ab7.this.l) {
                cookieManager = new CookieManager();
            }
            String url = urlResponseInfo.getUrl();
            Map asMap = urlResponseInfo.getHeaders().getAsMap();
            bc7.storeCookiesFromHeaders(url, asMap, cookieManager);
            String cookieHeader = bc7.getCookieHeader(url, asMap, cookieManager);
            boolean z = ab7.this.s && qg3Var.c == 2 && httpStatusCode == 302;
            if (!z && (!ab7.this.l || TextUtils.isEmpty(cookieHeader))) {
                urlRequest.followRedirect();
                return;
            }
            urlRequest.cancel();
            qg3 qg3VarWithUri = (z || qg3Var.c != 2) ? qg3Var.withUri(Uri.parse(str)) : qg3Var.buildUpon().setUri(str).setHttpMethod(1).setHttpBody(null).build();
            if (!TextUtils.isEmpty(cookieHeader)) {
                HashMap map = new HashMap();
                map.putAll(qg3Var.e);
                map.put(mb7.p, cookieHeader);
                qg3VarWithUri = qg3VarWithUri.buildUpon().setHttpRequestHeaders(map).build();
            }
            try {
                d dVarBuildRequestWrapper = ab7.this.buildRequestWrapper(qg3VarWithUri);
                if (ab7.this.w != null) {
                    ab7.this.w.close();
                }
                ab7.this.w = dVarBuildRequestWrapper;
                ab7.this.w.start();
            } catch (IOException e) {
                ab7.this.z = e;
            }
        }

        public synchronized void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.a) {
                return;
            }
            bc7.storeCookiesFromHeaders(urlResponseInfo.getUrl(), urlResponseInfo.getHeaders().getAsMap(), CookieHandler.getDefault());
            ab7.this.y = urlResponseInfo;
            ab7.this.p.open();
        }

        public synchronized void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.a) {
                return;
            }
            ab7.this.A = true;
            ab7.this.p.open();
        }
    }

    public static final class d {
        public final UrlRequest a;
        public final c b;

        public class a implements UrlRequest$StatusListener {
            public final /* synthetic */ int[] a;
            public final /* synthetic */ zp2 b;

            public a(int[] iArr, zp2 zp2Var) {
                this.a = iArr;
                this.b = zp2Var;
            }

            public void onStatus(int i) {
                this.a[0] = i;
                this.b.open();
            }
        }

        public d(UrlRequest urlRequest, c cVar) {
            this.a = urlRequest;
            this.b = cVar;
        }

        public void close() {
            this.b.close();
            this.a.cancel();
        }

        public int getStatus() throws InterruptedException {
            zp2 zp2Var = new zp2();
            int[] iArr = new int[1];
            this.a.getStatus(new a(iArr, zp2Var));
            zp2Var.block();
            return iArr[0];
        }

        public c getUrlRequestCallback() {
            return this.b;
        }

        public void read(ByteBuffer byteBuffer) {
            this.a.read(byteBuffer);
        }

        public void start() {
            this.a.start();
        }
    }

    @f4h
    public ab7(HttpEngine httpEngine, Executor executor, int i, int i2, int i3, boolean z, boolean z2, @l1b String str, @l1b ka7.g gVar, @l1b rqc<String> rqcVar, boolean z3) {
        super(true);
        this.f = ua7.a(r80.checkNotNull(httpEngine));
        this.g = (Executor) r80.checkNotNull(executor);
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = z;
        this.l = z2;
        this.m = str;
        this.n = gVar;
        this.r = rqcVar;
        this.s = z3;
        this.q = v22.a;
        this.o = new ka7.g();
        this.p = new zp2();
    }

    private boolean blockUntilConnectTimeout() throws InterruptedException {
        long jElapsedRealtime = this.q.elapsedRealtime();
        boolean zBlock = false;
        while (!zBlock && jElapsedRealtime < this.B) {
            zBlock = this.p.block((this.B - jElapsedRealtime) + 5);
            jElapsedRealtime = this.q.elapsedRealtime();
        }
        return zBlock;
    }

    private UrlRequest.Builder buildRequestBuilder(qg3 qg3Var, UrlRequest$Callback urlRequest$Callback) throws IOException {
        UrlRequest.Builder directExecutorAllowed = this.f.newUrlRequestBuilder(qg3Var.a.toString(), this.g, urlRequest$Callback).setPriority(this.h).setDirectExecutorAllowed(true);
        HashMap map = new HashMap();
        ka7.g gVar = this.n;
        if (gVar != null) {
            map.putAll(gVar.getSnapshot());
        }
        map.putAll(this.o.getSnapshot());
        map.putAll(qg3Var.e);
        for (Map.Entry entry : map.entrySet()) {
            directExecutorAllowed.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        if (qg3Var.d != null && !map.containsKey("Content-Type")) {
            throw new b("HTTP request with non-empty body must set Content-Type", qg3Var, 1004, 0);
        }
        String strBuildRangeRequestHeader = bc7.buildRangeRequestHeader(qg3Var.g, qg3Var.h);
        if (strBuildRangeRequestHeader != null) {
            directExecutorAllowed.addHeader("Range", strBuildRangeRequestHeader);
        }
        String str = this.m;
        if (str != null) {
            directExecutorAllowed.addHeader("User-Agent", str);
        }
        directExecutorAllowed.setHttpMethod(qg3Var.getHttpMethodString());
        if (qg3Var.d != null) {
            directExecutorAllowed.setUploadDataProvider(new oh1(qg3Var.d), this.g);
        }
        return directExecutorAllowed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d buildRequestWrapper(qg3 qg3Var) throws IOException {
        c cVar = new c();
        return new d(buildRequestBuilder(qg3Var, cVar).build(), cVar);
    }

    private static int copyByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer2.put(byteBuffer);
        byteBuffer.limit(iLimit);
        return iMin;
    }

    @l1b
    private static String getFirstHeader(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private ByteBuffer getOrCreateReadBuffer() {
        if (this.x == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32768);
            this.x = byteBufferAllocateDirect;
            byteBufferAllocateDirect.limit(0);
        }
        return this.x;
    }

    private static boolean isCompressed(UrlResponseInfo urlResponseInfo) {
        for (Map.Entry entry : urlResponseInfo.getHeaders().getAsList()) {
            if (((String) entry.getKey()).equalsIgnoreCase("Content-Encoding")) {
                return !((String) entry.getValue()).equalsIgnoreCase("identity");
            }
        }
        return false;
    }

    private void readInternal(ByteBuffer byteBuffer, qg3 qg3Var) throws ka7.d {
        ((d) x8h.castNonNull(this.w)).read(byteBuffer);
        try {
            if (!this.p.block(this.j)) {
                throw new SocketTimeoutException();
            }
        } catch (InterruptedException unused) {
            if (byteBuffer == this.x) {
                this.x = null;
            }
            Thread.currentThread().interrupt();
            this.z = new InterruptedIOException();
        } catch (SocketTimeoutException e) {
            if (byteBuffer == this.x) {
                this.x = null;
            }
            this.z = new ka7.d(e, qg3Var, hhc.n1, 2);
        }
        IOException iOException = this.z;
        if (iOException != null) {
            if (!(iOException instanceof ka7.d)) {
                throw ka7.d.createForIOException(iOException, qg3Var, 2);
            }
            throw ((ka7.d) iOException);
        }
    }

    private byte[] readResponseBody() throws IOException {
        byte[] bArrCopyOf = x8h.f;
        ByteBuffer orCreateReadBuffer = getOrCreateReadBuffer();
        while (!this.A) {
            this.p.close();
            orCreateReadBuffer.clear();
            readInternal(orCreateReadBuffer, (qg3) x8h.castNonNull(this.v));
            orCreateReadBuffer.flip();
            if (orCreateReadBuffer.remaining() > 0) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + orCreateReadBuffer.remaining());
                orCreateReadBuffer.get(bArrCopyOf, length, orCreateReadBuffer.remaining());
            }
        }
        return bArrCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetConnectTimeout() {
        this.B = this.q.elapsedRealtime() + ((long) this.i);
    }

    private void skipFully(long j, qg3 qg3Var) throws ka7.d {
        if (j == 0) {
            return;
        }
        ByteBuffer orCreateReadBuffer = getOrCreateReadBuffer();
        while (j > 0) {
            try {
                this.p.close();
                orCreateReadBuffer.clear();
                readInternal(orCreateReadBuffer, qg3Var);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (this.A) {
                    throw new b(qg3Var, 2008, 14);
                }
                orCreateReadBuffer.flip();
                r80.checkState(orCreateReadBuffer.hasRemaining());
                int iMin = (int) Math.min(orCreateReadBuffer.remaining(), j);
                orCreateReadBuffer.position(orCreateReadBuffer.position() + iMin);
                j -= (long) iMin;
            } catch (IOException e) {
                if (e instanceof ka7.d) {
                    throw ((ka7.d) e);
                }
                throw new b(e, qg3Var, e instanceof SocketTimeoutException ? hhc.n1 : 2001, 14);
            }
        }
    }

    @Override // defpackage.ka7
    @f4h
    public void clearAllRequestProperties() {
        this.o.clear();
    }

    @Override // defpackage.ka7
    @f4h
    public void clearRequestProperty(String str) {
        this.o.remove(str);
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public synchronized void close() {
        try {
            d dVar = this.w;
            if (dVar != null) {
                dVar.close();
                this.w = null;
            }
            ByteBuffer byteBuffer = this.x;
            if (byteBuffer != null) {
                byteBuffer.limit(0);
            }
            this.v = null;
            this.y = null;
            this.z = null;
            this.A = false;
            if (this.t) {
                this.t = false;
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ka7
    @f4h
    public int getResponseCode() {
        UrlResponseInfo urlResponseInfo = this.y;
        if (urlResponseInfo == null || urlResponseInfo.getHttpStatusCode() <= 0) {
            return -1;
        }
        return this.y.getHttpStatusCode();
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public Map<String, List<String>> getResponseHeaders() {
        UrlResponseInfo urlResponseInfo = this.y;
        return urlResponseInfo == null ? Collections.emptyMap() : urlResponseInfo.getHeaders().getAsMap();
    }

    @Override // defpackage.hg3
    @l1b
    @f4h
    public Uri getUri() {
        UrlResponseInfo urlResponseInfo = this.y;
        if (urlResponseInfo != null) {
            return Uri.parse(urlResponseInfo.getUrl());
        }
        qg3 qg3Var = this.v;
        if (qg3Var != null) {
            return qg3Var.a;
        }
        return null;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public long open(qg3 qg3Var) throws ka7.d {
        byte[] responseBody;
        String firstHeader;
        r80.checkNotNull(qg3Var);
        r80.checkState(!this.t);
        this.p.close();
        resetConnectTimeout();
        this.v = qg3Var;
        try {
            d dVarBuildRequestWrapper = buildRequestWrapper(qg3Var);
            this.w = dVarBuildRequestWrapper;
            dVarBuildRequestWrapper.start();
            d(qg3Var);
            try {
                boolean zBlockUntilConnectTimeout = blockUntilConnectTimeout();
                IOException iOException = this.z;
                if (iOException != null) {
                    String message = iOException.getMessage();
                    if (message == null || !e80.toLowerCase(message).contains("err_cleartext_not_permitted")) {
                        throw new b(iOException, qg3Var, 2001, dVarBuildRequestWrapper.getStatus());
                    }
                    throw new ka7.b(iOException, qg3Var);
                }
                if (!zBlockUntilConnectTimeout) {
                    throw new b(new SocketTimeoutException(), qg3Var, hhc.n1, dVarBuildRequestWrapper.getStatus());
                }
                UrlResponseInfo urlResponseInfoA = pa7.a(r80.checkNotNull(this.y));
                int httpStatusCode = urlResponseInfoA.getHttpStatusCode();
                Map asMap = urlResponseInfoA.getHeaders().getAsMap();
                long j = 0;
                if (httpStatusCode < 200 || httpStatusCode > 299) {
                    if (httpStatusCode == 416) {
                        if (qg3Var.g == bc7.getDocumentSize(getFirstHeader(asMap, "Content-Range"))) {
                            this.t = true;
                            e(qg3Var);
                            long j2 = qg3Var.h;
                            if (j2 != -1) {
                                return j2;
                            }
                            return 0L;
                        }
                    }
                    try {
                        responseBody = readResponseBody();
                    } catch (IOException unused) {
                        responseBody = x8h.f;
                    }
                    throw new ka7.f(httpStatusCode, urlResponseInfoA.getHttpStatusText(), httpStatusCode == 416 ? new ng3(2008) : null, asMap, qg3Var, responseBody);
                }
                rqc<String> rqcVar = this.r;
                if (rqcVar != null && (firstHeader = getFirstHeader(asMap, "Content-Type")) != null && !rqcVar.apply(firstHeader)) {
                    throw new ka7.e(firstHeader, qg3Var);
                }
                if (httpStatusCode == 200) {
                    long j3 = qg3Var.g;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
                if (isCompressed(urlResponseInfoA)) {
                    this.u = qg3Var.h;
                } else {
                    long j4 = qg3Var.h;
                    if (j4 != -1) {
                        this.u = j4;
                    } else {
                        long contentLength = bc7.getContentLength(getFirstHeader(asMap, "Content-Length"), getFirstHeader(asMap, "Content-Range"));
                        this.u = contentLength != -1 ? contentLength - j : -1L;
                    }
                }
                this.t = true;
                e(qg3Var);
                skipFully(j, qg3Var);
                return this.u;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                throw new b(new InterruptedIOException(), qg3Var, 1004, -1);
            }
        } catch (IOException e) {
            if (e instanceof ka7.d) {
                throw ((ka7.d) e);
            }
            throw new b(e, qg3Var, 2000, 0);
        }
    }

    @l1b
    @f4h
    @mkh
    public c r() {
        d dVar = this.w;
        if (dVar == null) {
            return null;
        }
        return dVar.getUrlRequestCallback();
    }

    @Override // defpackage.eg3, defpackage.ka7
    @f4h
    public int read(byte[] bArr, int i, int i2) throws ka7.d {
        r80.checkState(this.t);
        if (i2 == 0) {
            return 0;
        }
        if (this.u == 0) {
            return -1;
        }
        ByteBuffer orCreateReadBuffer = getOrCreateReadBuffer();
        if (!orCreateReadBuffer.hasRemaining()) {
            this.p.close();
            orCreateReadBuffer.clear();
            readInternal(orCreateReadBuffer, (qg3) x8h.castNonNull(this.v));
            if (this.A) {
                this.u = 0L;
                return -1;
            }
            orCreateReadBuffer.flip();
            r80.checkState(orCreateReadBuffer.hasRemaining());
        }
        long j = this.u;
        if (j == -1) {
            j = Long.MAX_VALUE;
        }
        int iMin = (int) z89.min(j, orCreateReadBuffer.remaining(), i2);
        orCreateReadBuffer.get(bArr, i, iMin);
        long j2 = this.u;
        if (j2 != -1) {
            this.u = j2 - ((long) iMin);
        }
        b(iMin);
        return iMin;
    }

    @Override // defpackage.ka7
    @f4h
    public void setRequestProperty(String str, String str2) {
        this.o.set(str, str2);
    }

    @f4h
    public static final class b extends ka7.d {
        public final int C;

        public b(IOException iOException, qg3 qg3Var, int i, int i2) {
            super(iOException, qg3Var, i, 1);
            this.C = i2;
        }

        public b(String str, qg3 qg3Var, int i, int i2) {
            super(str, qg3Var, i, 1);
            this.C = i2;
        }

        public b(qg3 qg3Var, int i, int i2) {
            super(qg3Var, i, 1);
            this.C = i2;
        }
    }

    @f4h
    public int read(ByteBuffer byteBuffer) throws ka7.d {
        int iCopyByteBuffer;
        r80.checkState(this.t);
        if (byteBuffer.isDirect()) {
            if (!byteBuffer.hasRemaining()) {
                return 0;
            }
            if (this.u == 0) {
                return -1;
            }
            int iRemaining = byteBuffer.remaining();
            ByteBuffer byteBuffer2 = this.x;
            if (byteBuffer2 != null && (iCopyByteBuffer = copyByteBuffer(byteBuffer2, byteBuffer)) != 0) {
                long j = this.u;
                if (j != -1) {
                    this.u = j - ((long) iCopyByteBuffer);
                }
                b(iCopyByteBuffer);
                return iCopyByteBuffer;
            }
            this.p.close();
            readInternal(byteBuffer, (qg3) x8h.castNonNull(this.v));
            if (this.A) {
                this.u = 0L;
                return -1;
            }
            r80.checkState(iRemaining > byteBuffer.remaining());
            int iRemaining2 = iRemaining - byteBuffer.remaining();
            long j2 = this.u;
            if (j2 != -1) {
                this.u = j2 - ((long) iRemaining2);
            }
            b(iRemaining2);
            return iRemaining2;
        }
        throw new IllegalArgumentException("Passed buffer is not a direct ByteBuffer");
    }
}
