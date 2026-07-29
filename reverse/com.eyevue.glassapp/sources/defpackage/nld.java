package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class nld {
    public jjb a;
    public Request b;
    public Call c;
    public long d;
    public long e;
    public long f;
    public OkHttpClient g;

    public nld(jjb jjbVar) {
        this.a = jjbVar;
    }

    private Request generateRequest(nm1 nm1Var) {
        return this.a.generateRequest(nm1Var);
    }

    public Call buildCall(nm1 nm1Var) {
        this.b = generateRequest(nm1Var);
        long j = this.d;
        if (j > 0 || this.e > 0 || this.f > 0) {
            if (j <= 0) {
                j = 10000;
            }
            this.d = j;
            long j2 = this.e;
            if (j2 <= 0) {
                j2 = 10000;
            }
            this.e = j2;
            long j3 = this.f;
            this.f = j3 > 0 ? j3 : 10000L;
            OkHttpClient.Builder builderNewBuilder = ckb.getInstance().getOkHttpClient().newBuilder();
            long j4 = this.d;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient okHttpClientBuild = builderNewBuilder.readTimeout(j4, timeUnit).writeTimeout(this.e, timeUnit).connectTimeout(this.f, timeUnit).build();
            this.g = okHttpClientBuild;
            this.c = okHttpClientBuild.newCall(this.b);
        } else {
            this.c = ckb.getInstance().getOkHttpClient().newCall(this.b);
        }
        return this.c;
    }

    public void cancel() {
        Call call = this.c;
        if (call != null) {
            call.cancel();
        }
    }

    public nld connTimeOut(long j) {
        this.f = j;
        return this;
    }

    public void execute(nm1 nm1Var) {
        buildCall(nm1Var);
        if (nm1Var != null) {
            nm1Var.onBefore(this.b, getOkHttpRequest().getId());
        }
        ckb.getInstance().execute(this, nm1Var);
    }

    public Call getCall() {
        return this.c;
    }

    public jjb getOkHttpRequest() {
        return this.a;
    }

    public Request getRequest() {
        return this.b;
    }

    public nld readTimeOut(long j) {
        this.d = j;
        return this;
    }

    public nld writeTimeOut(long j) {
        this.e = j;
        return this;
    }

    public Response execute() throws IOException {
        buildCall(null);
        return this.c.execute();
    }
}
