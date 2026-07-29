package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public class ri5 {
    public static final String g = "FileUploadManager";
    public static final int h = 10;
    public static volatile ri5 i;
    public final ConcurrentHashMap<String, h> a = new ConcurrentHashMap<>();
    public final List<f> b = new ArrayList();
    public final ExecutorService c = new ThreadPoolExecutor(10, 10, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new b());
    public final OkHttpClient d;
    public final ob1 e;
    public final Context f;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("upload-thread-" + new AtomicInteger().incrementAndGet());
            thread.setDaemon(true);
            return thread;
        }
    }

    public class b extends ThreadPoolExecutor.DiscardPolicy {
        public b() {
        }

        @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Log.e(ri5.g, "任务被拒绝，线程池已满");
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ h a;

        public class a implements Callback {
            public a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                c cVar = c.this;
                h hVar = cVar.a;
                e eVar = hVar.c;
                if (eVar == e.CANCELLED || eVar == e.PAUSED) {
                    return;
                }
                hVar.c = e.FAILED;
                for (f fVar : ri5.this.b) {
                    if (fVar != null) {
                        fVar.onError(c.this.a.a, iOException.getMessage() != null ? iOException.getMessage() : "Unknown error", c.this.a.b);
                    }
                }
                Log.e(ri5.g, "Upload failed: " + iOException.getMessage(), iOException);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful() && response.code() == 200) {
                    String strString = response.body() != null ? response.body().string() : "";
                    c cVar = c.this;
                    cVar.a.c = e.COMPLETED;
                    for (f fVar : ri5.this.b) {
                        if (fVar != null) {
                            h hVar = c.this.a;
                            fVar.onSuccess(hVar.a, strString, hVar.b);
                        }
                    }
                    c cVar2 = c.this;
                    if (cVar2.a.b.e) {
                        ri5.this.e.clear(c.this.a.b.a.getAbsolutePath());
                    }
                } else {
                    c cVar3 = c.this;
                    cVar3.a.c = e.FAILED;
                    for (f fVar2 : ri5.this.b) {
                        if (fVar2 != null) {
                            fVar2.onError(c.this.a.a, "Server error: " + response.code(), c.this.a.b);
                        }
                    }
                }
                response.close();
            }
        }

        public c(h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Call callNewCall = ri5.this.d.newCall(ri5.this.createUploadRequest(this.a));
                this.a.g = callNewCall;
                callNewCall.enqueue(new a());
            } catch (Exception e) {
                this.a.c = e.FAILED;
                for (f fVar : ri5.this.b) {
                    if (fVar != null) {
                        fVar.onError(this.a.a, e.getMessage() != null ? e.getMessage() : "Unknown error", this.a.b);
                    }
                }
                Log.e(ri5.g, "Error preparing upload: " + e.getMessage(), e);
            }
        }
    }

    public class d extends rwc {
        public final /* synthetic */ h f;
        public final /* synthetic */ File g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file, String str, long j, boolean z, h hVar, File file2) {
            super(file, str, j, z);
            this.f = hVar;
            this.g = file2;
        }

        @Override // defpackage.rwc
        public void onProgress(long j, long j2) {
            h hVar = this.f;
            if (hVar.c != e.UPLOADING) {
                return;
            }
            int i = (int) ((100 * j) / j2);
            long j3 = hVar.e + j;
            hVar.d = i;
            hVar.e = j3;
            for (f fVar : ri5.this.b) {
                if (fVar != null) {
                    fVar.onProgress(this.f.a, i);
                }
            }
            if (this.f.b.e) {
                ri5.this.e.saveUploadedSize(this.g.getAbsolutePath(), j3);
            }
        }
    }

    public enum e {
        PENDING,
        UPLOADING,
        PAUSED,
        COMPLETED,
        FAILED,
        CANCELLED
    }

    public interface f {
        void onCancelled(String str);

        void onError(String str, String str2, g gVar);

        void onPaused(String str);

        void onProgress(String str, int i);

        void onResumed(String str);

        void onSuccess(String str, String str2, g gVar);
    }

    public static class g {
        public final File a;
        public final String b;
        public final Map<String, String> c;
        public final f d;
        public final boolean e;

        public g(File file, String str, Map<String, String> map, f fVar, boolean z) {
            this.a = file;
            this.b = str;
            this.c = map;
            this.d = fVar;
            this.e = z;
        }
    }

    public static class h {
        public final String a;
        public final g b;
        public e c = e.PENDING;
        public int d = 0;
        public long e = 0;
        public long f = 0;
        public Call g = null;

        public h(String str, g gVar) {
            this.a = str;
            this.b = gVar;
        }
    }

    private ri5(Context context) {
        this.f = context;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.d = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(60L, timeUnit).addInterceptor(new hua(context, true, true)).addInterceptor(new kqd(3)).hostnameVerifier(new HostnameVerifier() { // from class: qi5
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return ri5.lambda$new$0(str, sSLSession);
            }
        }).build();
        this.e = new ob1(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Request createUploadRequest(h hVar) {
        File file = hVar.b.a;
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        Map<String, String> map = hVar.b.c;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                type.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        type.addFormDataPart("audioFile", file.getName(), new d(file, "application/octet-stream", hVar.e, hVar.b.e, hVar, file));
        Request.Builder builderPost = new Request.Builder().url(hVar.b.b).header("Connection", "keep-alive").post(type.build());
        if (hVar.b.e && hVar.e > 0) {
            builderPost.addHeader("Range", "bytes=" + hVar.e + "-");
        }
        return builderPost.build();
    }

    private void executeTask(h hVar) {
        e eVar = hVar.c;
        if (eVar == e.PENDING || eVar == e.PAUSED) {
            e eVar2 = e.UPLOADING;
            hVar.c = eVar2;
            if (eVar2 == e.PAUSED) {
                for (f fVar : this.b) {
                    if (fVar != null) {
                        fVar.onResumed(hVar.a);
                    }
                }
            }
            this.c.execute(new c(hVar));
        }
    }

    public static ri5 getInstance(Context context) {
        if (i == null) {
            synchronized (ri5.class) {
                try {
                    if (i == null) {
                        i = new ri5(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(String str, SSLSession sSLSession) {
        return true;
    }

    public void addListener(f fVar) {
        if (this.b.contains(fVar)) {
            return;
        }
        this.b.add(fVar);
    }

    public String addUploadTask(g gVar) {
        String string = UUID.randomUUID().toString();
        long length = gVar.a.length();
        long uploadedSize = gVar.e ? this.e.getUploadedSize(gVar.a.getAbsolutePath()) : 0L;
        h hVar = new h(string, gVar);
        hVar.f = length;
        hVar.e = uploadedSize;
        hVar.d = length > 0 ? (int) ((100 * uploadedSize) / length) : 0;
        this.a.put(string, hVar);
        if (uploadedSize < length || length <= 0) {
            executeTask(hVar);
            return string;
        }
        for (f fVar : this.b) {
            if (fVar != null) {
                fVar.onSuccess(string, "Already uploaded", gVar);
            }
        }
        hVar.c = e.COMPLETED;
        return string;
    }

    public void cancelAllTasks() {
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            cancelTask(it.next());
        }
        this.a.clear();
    }

    public boolean cancelTask(String str) {
        e eVar;
        e eVar2;
        h hVar = this.a.get(str);
        if (hVar == null || (eVar = hVar.c) == e.COMPLETED || eVar == (eVar2 = e.CANCELLED)) {
            return false;
        }
        Call call = hVar.g;
        if (call != null) {
            call.cancel();
        }
        hVar.c = eVar2;
        for (f fVar : this.b) {
            if (fVar != null) {
                fVar.onCancelled(str);
            }
        }
        g gVar = hVar.b;
        if (gVar.e) {
            this.e.clear(gVar.a.getAbsolutePath());
        }
        this.a.remove(str);
        return true;
    }

    public int getTaskProgress(String str) {
        h hVar = this.a.get(str);
        if (hVar != null) {
            return hVar.d;
        }
        return 0;
    }

    public e getTaskStatus(String str) {
        h hVar = this.a.get(str);
        return hVar != null ? hVar.c : e.PENDING;
    }

    public boolean pauseTask(String str) {
        h hVar = this.a.get(str);
        if (hVar == null || hVar.c != e.UPLOADING) {
            return false;
        }
        Call call = hVar.g;
        if (call != null) {
            call.cancel();
        }
        hVar.c = e.PAUSED;
        for (f fVar : this.b) {
            if (fVar != null) {
                fVar.onPaused(str);
            }
        }
        return true;
    }

    public void removeListener(f fVar) {
        this.b.remove(fVar);
    }

    public boolean resumeTask(String str) {
        h hVar = this.a.get(str);
        if (hVar == null || hVar.c != e.PAUSED) {
            return false;
        }
        executeTask(hVar);
        return true;
    }
}
