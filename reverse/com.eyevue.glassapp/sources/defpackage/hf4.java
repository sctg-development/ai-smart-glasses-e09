package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes5.dex */
public class hf4 implements ge4, ge4.a {

    @kya
    public final OkHttpClient b;

    @kya
    public final Request.Builder c;
    public Request d;
    public Response e;

    public static class a implements ge4.b {
        public OkHttpClient.Builder a;
        public volatile OkHttpClient b;

        @kya
        public OkHttpClient.Builder builder() {
            if (this.a == null) {
                this.a = new OkHttpClient.Builder();
            }
            return this.a;
        }

        @Override // ge4.b
        public ge4 create(String str) throws IOException {
            if (this.b == null) {
                synchronized (a.class) {
                    try {
                        if (this.b == null) {
                            OkHttpClient.Builder builder = this.a;
                            this.b = builder != null ? builder.build() : new OkHttpClient();
                            this.a = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return new hf4(this.b, str);
        }

        public a setBuilder(@kya OkHttpClient.Builder builder) {
            this.a = builder;
            return this;
        }
    }

    public hf4(@kya OkHttpClient okHttpClient, @kya Request.Builder builder) {
        this.b = okHttpClient;
        this.c = builder;
    }

    @Override // defpackage.ge4
    public void addHeader(String str, String str2) {
        this.c.addHeader(str, str2);
    }

    @Override // defpackage.ge4
    public ge4.a execute() throws IOException {
        Request requestBuild = this.c.build();
        this.d = requestBuild;
        this.e = this.b.newCall(requestBuild).execute();
        return this;
    }

    @Override // ge4.a
    public InputStream getInputStream() throws IOException {
        Response response = this.e;
        if (response == null) {
            throw new IOException("Please invoke execute first!");
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody.byteStream();
        }
        throw new IOException("no body found on response!");
    }

    @Override // ge4.a
    public String getRedirectLocation() {
        Response responsePriorResponse = this.e.priorResponse();
        if (responsePriorResponse != null && this.e.isSuccessful() && fdd.isRedirect(responsePriorResponse.code())) {
            return this.e.request().url().toString();
        }
        return null;
    }

    @Override // defpackage.ge4
    public Map<String, List<String>> getRequestProperties() {
        Request request = this.d;
        return request != null ? request.headers().toMultimap() : this.c.build().headers().toMultimap();
    }

    @Override // defpackage.ge4
    public String getRequestProperty(String str) {
        Request request = this.d;
        return request != null ? request.header(str) : this.c.build().header(str);
    }

    @Override // ge4.a
    public int getResponseCode() throws IOException {
        Response response = this.e;
        if (response != null) {
            return response.code();
        }
        throw new IOException("Please invoke execute first!");
    }

    @Override // ge4.a
    public String getResponseHeaderField(String str) {
        Response response = this.e;
        if (response == null) {
            return null;
        }
        return response.header(str);
    }

    @Override // ge4.a
    public Map<String, List<String>> getResponseHeaderFields() {
        Response response = this.e;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // defpackage.ge4
    public void release() {
        this.d = null;
        Response response = this.e;
        if (response != null) {
            response.close();
        }
        this.e = null;
    }

    @Override // defpackage.ge4
    public boolean setRequestMethod(@kya String str) throws ProtocolException {
        this.c.method(str, null);
        return true;
    }

    public hf4(@kya OkHttpClient okHttpClient, @kya String str) {
        this(okHttpClient, new Request.Builder().url(str));
    }
}
