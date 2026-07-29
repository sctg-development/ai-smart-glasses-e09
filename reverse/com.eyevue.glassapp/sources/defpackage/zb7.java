package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class zb7 implements lf3<InputStream> {
    public static final int C = 5;

    @mkh
    public static final String F = "Location";

    @mkh
    public static final b H = new a();

    @mkh
    public static final int L = -1;
    public static final String m = "HttpUrlFetcher";
    public final yu6 a;
    public final int b;
    public final b c;
    public HttpURLConnection d;
    public InputStream e;
    public volatile boolean f;

    public static class a implements b {
        @Override // zb7.b
        public HttpURLConnection build(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public interface b {
        HttpURLConnection build(URL url) throws IOException;
    }

    public zb7(yu6 yu6Var, int i) {
        this(yu6Var, i, H);
    }

    private HttpURLConnection buildAndConfigureConnection(URL url, Map<String, String> map) throws jb7 {
        try {
            HttpURLConnection httpURLConnectionBuild = this.c.build(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionBuild.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionBuild.setConnectTimeout(this.b);
            httpURLConnectionBuild.setReadTimeout(this.b);
            httpURLConnectionBuild.setUseCaches(false);
            httpURLConnectionBuild.setDoInput(true);
            httpURLConnectionBuild.setInstanceFollowRedirects(false);
            return httpURLConnectionBuild;
        } catch (IOException e) {
            throw new jb7("URL.openConnection threw", 0, e);
        }
    }

    private static int getHttpStatusCodeOrInvalid(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable(m, 3);
            return -1;
        }
    }

    private InputStream getStreamForSuccessfulRequest(HttpURLConnection httpURLConnection) throws jb7 {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.e = gw2.obtain(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(m, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got non empty content encoding: ");
                    sb.append(httpURLConnection.getContentEncoding());
                }
                this.e = httpURLConnection.getInputStream();
            }
            return this.e;
        } catch (IOException e) {
            throw new jb7("Failed to obtain InputStream", getHttpStatusCodeOrInvalid(httpURLConnection), e);
        }
    }

    private static boolean isHttpOk(int i) {
        return i / 100 == 2;
    }

    private static boolean isHttpRedirect(int i) {
        return i / 100 == 3;
    }

    private InputStream loadDataWithRedirects(URL url, int i, URL url2, Map<String, String> map) throws jb7 {
        if (i >= 5) {
            throw new jb7("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new jb7("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionBuildAndConfigureConnection = buildAndConfigureConnection(url, map);
        this.d = httpURLConnectionBuildAndConfigureConnection;
        try {
            httpURLConnectionBuildAndConfigureConnection.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int httpStatusCodeOrInvalid = getHttpStatusCodeOrInvalid(this.d);
            if (isHttpOk(httpStatusCodeOrInvalid)) {
                return getStreamForSuccessfulRequest(this.d);
            }
            if (!isHttpRedirect(httpStatusCodeOrInvalid)) {
                if (httpStatusCodeOrInvalid == -1) {
                    throw new jb7(httpStatusCodeOrInvalid);
                }
                try {
                    throw new jb7(this.d.getResponseMessage(), httpStatusCodeOrInvalid);
                } catch (IOException e) {
                    throw new jb7("Failed to get a response message", httpStatusCodeOrInvalid, e);
                }
            }
            String headerField = this.d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new jb7("Received empty or null redirect url", httpStatusCodeOrInvalid);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return loadDataWithRedirects(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new jb7("Bad redirect url: " + headerField, httpStatusCodeOrInvalid, e2);
            }
        } catch (IOException e3) {
            throw new jb7("Failed to connect or obtain data", getHttpStatusCodeOrInvalid(this.d), e3);
        }
    }

    @Override // defpackage.lf3
    public void cancel() {
        this.f = true;
    }

    @Override // defpackage.lf3
    public void cleanup() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // defpackage.lf3
    @kya
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // defpackage.lf3
    @kya
    public ig3 getDataSource() {
        return ig3.REMOTE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lf3
    public void loadData(@kya Priority priority, @kya lf3.a<? super InputStream> aVar) {
        StringBuilder sb;
        String str = m;
        long logTime = k59.getLogTime();
        try {
            try {
                aVar.onDataReady(loadDataWithRedirects(this.a.toURL(), 0, null, this.a.getHeaders()));
                str = str;
                if (Log.isLoggable(m, 2)) {
                    sb = new StringBuilder();
                    sb.append("Finished http url fetcher fetch in ");
                    double elapsedMillis = k59.getElapsedMillis(logTime);
                    sb.append(elapsedMillis);
                    str = elapsedMillis;
                }
            } catch (IOException e) {
                Log.isLoggable(m, 3);
                aVar.onLoadFailed(e);
                str = str;
                if (Log.isLoggable(m, 2)) {
                    sb = new StringBuilder();
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable(str, 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(k59.getElapsedMillis(logTime));
            }
            throw th;
        }
    }

    @mkh
    public zb7(yu6 yu6Var, int i, b bVar) {
        this.a = yu6Var;
        this.b = i;
        this.c = bVar;
    }
}
