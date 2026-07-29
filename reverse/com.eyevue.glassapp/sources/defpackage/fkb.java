package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class fkb {
    public static volatile fkb d;
    public OkHttpClient a;
    public Handler b;
    public Call c;

    public class a implements Callback {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: fkb$a$a, reason: collision with other inner class name */
        public class RunnableC0365a implements Runnable {
            public RunnableC0365a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                fkb.this.showFailTip(aVar.a);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                fkb.this.showFailTip(aVar.a);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                fkb.this.showFailTip(aVar.a);
                File file = new File(a.this.b);
                if (file.exists()) {
                    file.delete();
                }
            }
        }

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            fkb.this.b.post(new RunnableC0365a());
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            InputStream inputStreamByteStream = response.body().byteStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.b));
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStreamByteStream.read(bArr);
                    if (i == -1 || call.isCanceled()) {
                        break;
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
            } catch (IOException e) {
                e.printStackTrace();
                fkb.this.b.post(new c());
            }
        }
    }

    public class b implements Callback {
        public final /* synthetic */ npd a;

        public class a implements Runnable {
            public final /* synthetic */ npd a;
            public final /* synthetic */ String b;

            public a(npd npdVar, String str) {
                this.a = npdVar;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                npd npdVar = this.a;
                if (npdVar != null) {
                    try {
                        npdVar.onResponse(this.b);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: fkb$b$b, reason: collision with other inner class name */
        public class RunnableC0366b implements Runnable {
            public final /* synthetic */ npd a;
            public final /* synthetic */ Request b;
            public final /* synthetic */ Exception c;

            public RunnableC0366b(npd npdVar, Request request, Exception exc) {
                this.a = npdVar;
                this.b = request;
                this.c = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                npd npdVar = this.a;
                if (npdVar != null) {
                    npdVar.onError(this.b, this.c);
                }
            }
        }

        public b(npd npdVar) {
            this.a = npdVar;
        }

        private void sendFailedCallback(Request request, Exception exc, npd npdVar) {
            fkb.this.b.post(new RunnableC0366b(npdVar, request, exc));
        }

        private void sendSuccessCallback(String str, npd npdVar) {
            fkb.this.b.post(new a(npdVar, str));
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            sendFailedCallback(call.request(), iOException, this.a);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            sendSuccessCallback(response.body().string(), this.a);
        }
    }

    private fkb(Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = builder.connectTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).readTimeout(60L, timeUnit).addInterceptor(new pwc()).build();
        this.b = new Handler(Looper.getMainLooper());
    }

    private void dealResult(Call call, npd npdVar) {
        call.enqueue(new b(npdVar));
    }

    public static fkb getInstance(Context context) {
        if (d == null) {
            synchronized (fkb.class) {
                try {
                    if (d == null) {
                        d = new fkb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFailTip(Context context) {
    }

    public void cancelRequest() {
        Call call = this.c;
        if (call == null || call.isCanceled()) {
            return;
        }
        this.c.cancel();
    }

    public void downFile(String str, String str2, Context context, String str3, String str4) {
        Call callNewCall = this.a.newCall(new Request.Builder().url(str).build());
        this.c = callNewCall;
        callNewCall.enqueue(new a(context, str2));
    }

    public void getAsynHttp(String str, npd npdVar) {
        dealResult(this.a.newCall(new Request.Builder().url(str).build()), npdVar);
    }
}
