package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class iq3 extends yo0 implements ka7 {
    public static final int A = 308;

    @f4h
    public static final int v = 8000;

    @f4h
    public static final int w = 8000;
    public static final String x = "DefaultHttpDataSource";
    public static final int y = 20;
    public static final int z = 307;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;

    @l1b
    public final String j;

    @l1b
    public final ka7.g k;
    public final ka7.g l;

    @l1b
    public final rqc<String> m;
    public final boolean n;

    @l1b
    public qg3 o;

    @l1b
    public HttpURLConnection p;

    @l1b
    public InputStream q;
    public boolean r;
    public int s;
    public long t;
    public long u;

    public static final class b implements ka7.c {

        @l1b
        public zmg b;

        @l1b
        public rqc<String> c;

        @l1b
        public String d;
        public boolean g;
        public boolean h;
        public boolean i;
        public final ka7.g a = new ka7.g();
        public int e = 8000;
        public int f = 8000;

        @vn1
        @f4h
        public b setAllowCrossProtocolRedirects(boolean z) {
            this.g = z;
            return this;
        }

        @vn1
        @f4h
        public b setConnectTimeoutMs(int i) {
            this.e = i;
            return this;
        }

        @vn1
        @f4h
        public b setContentTypePredicate(@l1b rqc<String> rqcVar) {
            this.c = rqcVar;
            return this;
        }

        @vn1
        @f4h
        public b setCrossProtocolRedirectsForceOriginal(boolean z) {
            this.h = z;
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
        public b setKeepPostFor302Redirects(boolean z) {
            this.i = z;
            return this;
        }

        @vn1
        @f4h
        public b setReadTimeoutMs(int i) {
            this.f = i;
            return this;
        }

        @vn1
        @f4h
        public b setTransferListener(@l1b zmg zmgVar) {
            this.b = zmgVar;
            return this;
        }

        @vn1
        public b setUserAgent(@l1b String str) {
            this.d = str;
            return this;
        }

        @Override // ka7.c
        @vn1
        @f4h
        public b setDefaultRequestProperties(Map<String, String> map) {
            this.a.clearAndSet(map);
            return this;
        }

        @Override // ka7.c, hg3.a
        @f4h
        public iq3 createDataSource() {
            iq3 iq3Var = new iq3(this.d, this.e, this.f, this.g, this.h, this.a, this.c, this.i);
            zmg zmgVar = this.b;
            if (zmgVar != null) {
                iq3Var.addTransferListener(zmgVar);
            }
            return iq3Var;
        }
    }

    public static class c extends tg6<String, List<String>> {
        public final Map<String, List<String>> a;

        public c(Map<String, List<String>> map) {
            this.a = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$entrySet$1(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$keySet$0(String str) {
            return str != null;
        }

        @Override // defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Map<String, List<String>> m() {
            return this.a;
        }

        @Override // defpackage.tg6, java.util.Map
        public boolean containsKey(@l1b Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // defpackage.tg6, java.util.Map
        public boolean containsValue(@l1b Object obj) {
            return super.d(obj);
        }

        @Override // defpackage.tg6, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return sne.filter(super.entrySet(), new rqc() { // from class: jq3
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return iq3.c.lambda$entrySet$1((Map.Entry) obj);
                }
            });
        }

        @Override // defpackage.tg6, java.util.Map
        public boolean equals(@l1b Object obj) {
            return obj != null && super.e(obj);
        }

        @Override // defpackage.tg6, java.util.Map
        public int hashCode() {
            return super.f();
        }

        @Override // defpackage.tg6, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // defpackage.tg6, java.util.Map
        public Set<String> keySet() {
            return sne.filter(super.keySet(), new rqc() { // from class: kq3
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return iq3.c.lambda$keySet$0((String) obj);
                }
            });
        }

        @Override // defpackage.tg6, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // defpackage.tg6, java.util.Map
        @l1b
        public List<String> get(@l1b Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    private void closeConnectionQuietly() {
        HttpURLConnection httpURLConnection = this.p;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                q49.e(x, "Unexpected error while disconnecting", e);
            }
        }
    }

    private URL handleRedirect(URL url, @l1b String str, qg3 qg3Var) throws ka7.d {
        if (str == null) {
            throw new ka7.d("Null location redirect", qg3Var, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new ka7.d("Unsupported protocol redirect: " + protocol, qg3Var, 2001, 1);
            }
            if (this.f || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.g) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e) {
                    throw new ka7.d(e, qg3Var, 2001, 1);
                }
            }
            throw new ka7.d("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + wja.d, qg3Var, 2001, 1);
        } catch (MalformedURLException e2) {
            throw new ka7.d(e2, qg3Var, 2001, 1);
        }
    }

    private static boolean isCompressed(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection makeConnection(qg3 qg3Var) throws IOException {
        URL url = new URL(qg3Var.a.toString());
        int i = qg3Var.c;
        byte[] bArr = qg3Var.d;
        long j = qg3Var.g;
        long j2 = qg3Var.h;
        boolean zIsFlagSet = qg3Var.isFlagSet(1);
        if (!this.f && !this.g && !this.n) {
            return makeConnection(url, i, bArr, j, j2, zIsFlagSet, true, qg3Var.e);
        }
        int i2 = 0;
        URL urlHandleRedirect = url;
        int i3 = i;
        byte[] bArr2 = bArr;
        while (true) {
            int i4 = i2 + 1;
            if (i2 > 20) {
                throw new ka7.d(new NoRouteToHostException("Too many redirects: " + i4), qg3Var, 2001, 1);
            }
            long j3 = j;
            long j4 = j;
            int i5 = i3;
            URL url2 = urlHandleRedirect;
            long j5 = j2;
            HttpURLConnection httpURLConnectionMakeConnection = makeConnection(urlHandleRedirect, i3, bArr2, j3, j2, zIsFlagSet, false, qg3Var.e);
            int responseCode = httpURLConnectionMakeConnection.getResponseCode();
            String headerField = httpURLConnectionMakeConnection.getHeaderField("Location");
            if ((i5 == 1 || i5 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionMakeConnection.disconnect();
                urlHandleRedirect = handleRedirect(url2, headerField, qg3Var);
                i3 = i5;
            } else {
                if (i5 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionMakeConnection;
                }
                httpURLConnectionMakeConnection.disconnect();
                if (this.n && responseCode == 302) {
                    i3 = i5;
                } else {
                    bArr2 = null;
                    i3 = 1;
                }
                urlHandleRedirect = handleRedirect(url2, headerField, qg3Var);
            }
            i2 = i4;
            j = j4;
            j2 = j5;
        }
    }

    private int readInternal(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.t;
        if (j != -1) {
            long j2 = j - this.u;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) x8h.castNonNull(this.q)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.u += (long) i3;
        b(i3);
        return i3;
    }

    private void skipFully(long j, qg3 qg3Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int i = ((InputStream) x8h.castNonNull(this.q)).read(bArr, 0, (int) Math.min(j, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new ka7.d(new InterruptedIOException(), qg3Var, 2000, 1);
            }
            if (i == -1) {
                throw new ka7.d(qg3Var, 2008, 1);
            }
            j -= (long) i;
            b(i);
        }
    }

    @Override // defpackage.ka7
    @f4h
    public void clearAllRequestProperties() {
        this.l.clear();
    }

    @Override // defpackage.ka7
    @f4h
    public void clearRequestProperty(String str) {
        r80.checkNotNull(str);
        this.l.remove(str);
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public void close() throws ka7.d {
        try {
            InputStream inputStream = this.q;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new ka7.d(e, (qg3) x8h.castNonNull(this.o), 2000, 3);
                }
            }
            this.q = null;
            closeConnectionQuietly();
            if (this.r) {
                this.r = false;
                c();
            }
            this.p = null;
            this.o = null;
        } catch (Throwable th) {
            this.q = null;
            closeConnectionQuietly();
            if (this.r) {
                this.r = false;
                c();
            }
            this.p = null;
            this.o = null;
            throw th;
        }
    }

    @mkh
    public HttpURLConnection f(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // defpackage.ka7
    @f4h
    public int getResponseCode() {
        int i;
        if (this.p == null || (i = this.s) <= 0) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.p;
        return httpURLConnection == null ? uk7.of() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // defpackage.hg3
    @l1b
    @f4h
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.p;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        qg3 qg3Var = this.o;
        if (qg3Var != null) {
            return qg3Var.a;
        }
        return null;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public long open(qg3 qg3Var) throws ka7.d {
        byte[] byteArray;
        this.o = qg3Var;
        long j = 0;
        this.u = 0L;
        this.t = 0L;
        d(qg3Var);
        try {
            HttpURLConnection httpURLConnectionMakeConnection = makeConnection(qg3Var);
            this.p = httpURLConnectionMakeConnection;
            this.s = httpURLConnectionMakeConnection.getResponseCode();
            String responseMessage = httpURLConnectionMakeConnection.getResponseMessage();
            int i = this.s;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionMakeConnection.getHeaderFields();
                if (this.s == 416) {
                    if (qg3Var.g == bc7.getDocumentSize(httpURLConnectionMakeConnection.getHeaderField("Content-Range"))) {
                        this.r = true;
                        e(qg3Var);
                        long j2 = qg3Var.h;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionMakeConnection.getErrorStream();
                try {
                    byteArray = errorStream != null ? si1.toByteArray(errorStream) : x8h.f;
                } catch (IOException unused) {
                    byteArray = x8h.f;
                }
                byte[] bArr = byteArray;
                closeConnectionQuietly();
                throw new ka7.f(this.s, responseMessage, this.s == 416 ? new ng3(2008) : null, headerFields, qg3Var, bArr);
            }
            String contentType = httpURLConnectionMakeConnection.getContentType();
            rqc<String> rqcVar = this.m;
            if (rqcVar != null && !rqcVar.apply(contentType)) {
                closeConnectionQuietly();
                throw new ka7.e(contentType, qg3Var);
            }
            if (this.s == 200) {
                long j3 = qg3Var.g;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zIsCompressed = isCompressed(httpURLConnectionMakeConnection);
            if (zIsCompressed) {
                this.t = qg3Var.h;
            } else {
                long j4 = qg3Var.h;
                if (j4 != -1) {
                    this.t = j4;
                } else {
                    long contentLength = bc7.getContentLength(httpURLConnectionMakeConnection.getHeaderField("Content-Length"), httpURLConnectionMakeConnection.getHeaderField("Content-Range"));
                    this.t = contentLength != -1 ? contentLength - j : -1L;
                }
            }
            try {
                this.q = httpURLConnectionMakeConnection.getInputStream();
                if (zIsCompressed) {
                    this.q = new GZIPInputStream(this.q);
                }
                this.r = true;
                e(qg3Var);
                try {
                    skipFully(j, qg3Var);
                    return this.t;
                } catch (IOException e) {
                    closeConnectionQuietly();
                    if (e instanceof ka7.d) {
                        throw ((ka7.d) e);
                    }
                    throw new ka7.d(e, qg3Var, 2000, 1);
                }
            } catch (IOException e2) {
                closeConnectionQuietly();
                throw new ka7.d(e2, qg3Var, 2000, 1);
            }
        } catch (IOException e3) {
            closeConnectionQuietly();
            throw ka7.d.createForIOException(e3, qg3Var, 1);
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    @f4h
    public int read(byte[] bArr, int i, int i2) throws ka7.d {
        try {
            return readInternal(bArr, i, i2);
        } catch (IOException e) {
            throw ka7.d.createForIOException(e, (qg3) x8h.castNonNull(this.o), 2);
        }
    }

    @Override // defpackage.ka7
    @f4h
    public void setRequestProperty(String str, String str2) {
        r80.checkNotNull(str);
        r80.checkNotNull(str2);
        this.l.set(str, str2);
    }

    private iq3(@l1b String str, int i, int i2, boolean z2, boolean z3, @l1b ka7.g gVar, @l1b rqc<String> rqcVar, boolean z4) {
        super(true);
        this.j = str;
        this.h = i;
        this.i = i2;
        this.f = z2;
        this.g = z3;
        if (z2 && z3) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.k = gVar;
        this.m = rqcVar;
        this.l = new ka7.g();
        this.n = z4;
    }

    private HttpURLConnection makeConnection(URL url, int i, @l1b byte[] bArr, long j, long j2, boolean z2, boolean z3, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionF = f(url);
        httpURLConnectionF.setConnectTimeout(this.h);
        httpURLConnectionF.setReadTimeout(this.i);
        HashMap map2 = new HashMap();
        ka7.g gVar = this.k;
        if (gVar != null) {
            map2.putAll(gVar.getSnapshot());
        }
        map2.putAll(this.l.getSnapshot());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionF.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuildRangeRequestHeader = bc7.buildRangeRequestHeader(j, j2);
        if (strBuildRangeRequestHeader != null) {
            httpURLConnectionF.setRequestProperty("Range", strBuildRangeRequestHeader);
        }
        String str = this.j;
        if (str != null) {
            httpURLConnectionF.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionF.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnectionF.setInstanceFollowRedirects(z3);
        httpURLConnectionF.setDoOutput(bArr != null);
        httpURLConnectionF.setRequestMethod(qg3.getStringForHttpMethod(i));
        if (bArr != null) {
            httpURLConnectionF.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionF.connect();
            OutputStream outputStream = httpURLConnectionF.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionF.connect();
        }
        return httpURLConnectionF;
    }
}
