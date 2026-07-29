package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class tf4 implements ge4, ge4.a {
    public static final String f = "DownloadUrlConnection";
    public URLConnection b;
    public a c;
    public URL d;
    public pd7 e;

    public static class a {
        public Proxy a;
        public Integer b;
        public Integer c;

        public a connectTimeout(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        public a proxy(Proxy proxy) {
            this.a = proxy;
            return this;
        }

        public a readTimeout(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }
    }

    public static class b implements ge4.b {
        public final a a;

        public b() {
            this(null);
        }

        public ge4 a(URL url) throws IOException {
            return new tf4(url, this.a);
        }

        @Override // ge4.b
        public ge4 create(String str) throws IOException {
            return new tf4(str, this.a);
        }

        public b(a aVar) {
            this.a = aVar;
        }
    }

    public static final class c implements pd7 {
        public String a;

        @Override // defpackage.pd7
        @l1b
        public String getRedirectLocation() {
            return this.a;
        }

        @Override // defpackage.pd7
        public void handleRedirect(ge4 ge4Var, ge4.a aVar, Map<String, List<String>> map) throws IOException {
            tf4 tf4Var = (tf4) ge4Var;
            int i = 0;
            for (int responseCode = aVar.getResponseCode(); fdd.isRedirect(responseCode); responseCode = tf4Var.getResponseCode()) {
                tf4Var.release();
                i++;
                if (i > 10) {
                    throw new ProtocolException("Too many redirect requests: " + i);
                }
                this.a = fdd.getRedirectedUrl(aVar, responseCode);
                tf4Var.d = new URL(this.a);
                tf4Var.b();
                u8h.addRequestHeaderFields(map, tf4Var);
                tf4Var.b.connect();
            }
        }
    }

    public tf4(URLConnection uRLConnection) {
        this(uRLConnection, new c());
    }

    @Override // defpackage.ge4
    public void addHeader(String str, String str2) {
        this.b.addRequestProperty(str, str2);
    }

    public void b() throws IOException {
        u8h.d(f, "config connection for " + this.d);
        a aVar = this.c;
        if (aVar == null || aVar.a == null) {
            this.b = this.d.openConnection();
        } else {
            this.b = this.d.openConnection(this.c.a);
        }
        URLConnection uRLConnection = this.b;
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setInstanceFollowRedirects(false);
        }
        a aVar2 = this.c;
        if (aVar2 != null) {
            if (aVar2.b != null) {
                this.b.setReadTimeout(this.c.b.intValue());
            }
            if (this.c.c != null) {
                this.b.setConnectTimeout(this.c.c.intValue());
            }
        }
    }

    @Override // defpackage.ge4
    public ge4.a execute() throws IOException {
        Map<String, List<String>> requestProperties = getRequestProperties();
        this.b.connect();
        this.e.handleRedirect(this, this, requestProperties);
        return this;
    }

    @Override // ge4.a
    public InputStream getInputStream() throws IOException {
        return this.b.getInputStream();
    }

    @Override // ge4.a
    public String getRedirectLocation() {
        return this.e.getRedirectLocation();
    }

    @Override // defpackage.ge4
    public Map<String, List<String>> getRequestProperties() {
        return this.b.getRequestProperties();
    }

    @Override // defpackage.ge4
    public String getRequestProperty(String str) {
        return this.b.getRequestProperty(str);
    }

    @Override // ge4.a
    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.b;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // ge4.a
    public String getResponseHeaderField(String str) {
        return this.b.getHeaderField(str);
    }

    @Override // ge4.a
    public Map<String, List<String>> getResponseHeaderFields() {
        return this.b.getHeaderFields();
    }

    @Override // defpackage.ge4
    public void release() {
        try {
            InputStream inputStream = this.b.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.ge4
    public boolean setRequestMethod(@kya String str) throws ProtocolException {
        URLConnection uRLConnection = this.b;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    public tf4(URLConnection uRLConnection, pd7 pd7Var) {
        this.b = uRLConnection;
        this.d = uRLConnection.getURL();
        this.e = pd7Var;
    }

    public tf4(String str, a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public tf4(URL url, a aVar) throws IOException {
        this(url, aVar, new c());
    }

    public tf4(URL url, a aVar, pd7 pd7Var) throws IOException {
        this.c = aVar;
        this.d = url;
        this.e = pd7Var;
        b();
    }

    public tf4(String str) throws IOException {
        this(str, (a) null);
    }
}
