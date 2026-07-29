package defpackage;

import java.io.IOException;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public class ckb {
    public static final long c = 10000;
    public static volatile ckb d;
    public OkHttpClient a;
    public tfc b;

    public class a implements Callback {
        public final /* synthetic */ nm1 a;
        public final /* synthetic */ int b;

        public a(nm1 nm1Var, int i) {
            this.a = nm1Var;
            this.b = i;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            ckb.this.sendFailResultCallback(call, iOException, this.a, this.b);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            try {
                if (call.isCanceled()) {
                    ckb.this.sendFailResultCallback(call, new IOException("Canceled!"), this.a, this.b);
                    if (responseBodyBody != null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (this.a.validateReponse(response, this.b)) {
                    ckb.this.sendSuccessResultCallback(this.a.parseNetworkResponse(response, this.b), this.a, this.b);
                } else {
                    ckb.this.sendFailResultCallback(call, new IOException("request failed , reponse's code is : " + response.code()), this.a, this.b);
                }
            } catch (Exception e) {
                ckb.this.sendFailResultCallback(call, e, this.a, this.b);
            } finally {
                if (response.body() != null) {
                    response.body().close();
                }
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ nm1 a;
        public final /* synthetic */ Call b;
        public final /* synthetic */ Exception c;
        public final /* synthetic */ int d;

        public b(nm1 nm1Var, Call call, Exception exc, int i) {
            this.a = nm1Var;
            this.b = call;
            this.c = exc;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onError(this.b, this.c, this.d);
            this.a.onAfter(this.d);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ nm1 a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ int c;

        public c(nm1 nm1Var, Object obj, int i) {
            this.a = nm1Var;
            this.b = obj;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onResponse(this.b, this.c);
            this.a.onAfter(this.c);
        }
    }

    public static class d {
        public static final String a = "HEAD";
        public static final String b = "DELETE";
        public static final String c = "PUT";
        public static final String d = "PATCH";
    }

    public ckb(OkHttpClient okHttpClient) {
        if (okHttpClient == null) {
            this.a = new OkHttpClient();
        } else {
            this.a = okHttpClient;
        }
        this.b = tfc.get();
    }

    public static orb delete() {
        return new orb(d.b);
    }

    public static jr6 get() {
        return new jr6();
    }

    public static ckb getInstance() {
        return initClient(null);
    }

    public static v57 head() {
        return new v57();
    }

    public static ckb initClient(OkHttpClient okHttpClient) {
        if (d == null) {
            synchronized (ckb.class) {
                try {
                    if (d == null) {
                        d = new ckb(okHttpClient);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static orb patch() {
        return new orb(d.d);
    }

    public static qnc post() {
        return new qnc();
    }

    public static onc postFile() {
        return new onc();
    }

    public static vnc postString() {
        return new vnc();
    }

    public static orb put() {
        return new orb(d.c);
    }

    public void cancelTag(Object obj) {
        for (Call call : this.a.dispatcher().queuedCalls()) {
            if (obj.equals(call.request().tag())) {
                call.cancel();
            }
        }
        for (Call call2 : this.a.dispatcher().runningCalls()) {
            if (obj.equals(call2.request().tag())) {
                call2.cancel();
            }
        }
    }

    public void execute(nld nldVar, nm1 nm1Var) {
        if (nm1Var == null) {
            nm1Var = nm1.a;
        }
        nldVar.getCall().enqueue(new a(nm1Var, nldVar.getOkHttpRequest().getId()));
    }

    public Executor getDelivery() {
        return this.b.defaultCallbackExecutor();
    }

    public OkHttpClient getOkHttpClient() {
        return this.a;
    }

    public void sendFailResultCallback(Call call, Exception exc, nm1 nm1Var, int i) {
        if (nm1Var == null) {
            return;
        }
        this.b.execute(new b(nm1Var, call, exc, i));
    }

    public void sendSuccessResultCallback(Object obj, nm1 nm1Var, int i) {
        if (nm1Var == null) {
            return;
        }
        this.b.execute(new c(nm1Var, obj, i));
    }
}
