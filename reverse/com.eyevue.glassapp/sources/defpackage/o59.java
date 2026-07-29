package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class o59 {
    public static final String a = "LogUploader";
    public static final long b = 33554432;
    public static final String d = "Bearer tokenData-33fcfj4cdeaa4e3gd511b4a0a3d8";
    public static final String e = "Basic d2F0Y2hmdW46bG9nZnVuQDIwMjUwNg==";
    public static final OkHttpClient i;
    public static final Gson j;
    public static e k;
    public static d l;
    public static d m;
    public static final ExecutorService c = Executors.newFixedThreadPool(3);
    public static final MediaType f = MediaType.parse("application/json; charset=utf-8");
    public static final MediaType g = MediaType.parse("application/octet-stream");
    public static final MediaType h = MediaType.parse("text/plain");

    public class a implements Callback {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            Log.e(o59.a, "上传日志文件失败", iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            try {
                try {
                    String strString = response.body() != null ? response.body().string() : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("上传日志文件成功: ");
                    sb.append(strString);
                    JsonObject jsonObject = (JsonObject) o59.j.fromJson(strString, JsonObject.class);
                    if (jsonObject == null || !jsonObject.has("url")) {
                        Log.w(o59.a, "响应中未找到URL字段");
                    } else {
                        String asString = jsonObject.get("url").getAsString();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("获取到文件URL: ");
                        sb2.append(asString);
                        o59.uploadLogFileData(asString, this.a);
                    }
                    response.close();
                } catch (Throwable th) {
                    if (response != null) {
                        try {
                            response.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                Log.e(o59.a, "解析响应JSON失败", e);
            }
        }
    }

    public class b implements Callback {
        public final /* synthetic */ File a;

        public b(File file) {
            this.a = file;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            Log.e(o59.a, "上传URL到第二个接口失败", iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            try {
                try {
                    String strString = response.body() != null ? response.body().string() : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("上传URL到第二个接口成功: ");
                    sb.append(strString);
                    File file = this.a;
                    if (file != null && file.exists()) {
                        boolean zDelete = this.a.delete();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("日志文件删除结果: ");
                        sb2.append(zDelete);
                    }
                    response.close();
                } catch (Throwable th) {
                    if (response != null) {
                        try {
                            response.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                Log.e(o59.a, "处理第二个接口响应失败", e);
            }
        }
    }

    public class c implements Callback {
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            Log.e(o59.a, "上传埋点失败", iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            try {
                try {
                    String strString = response.body() != null ? response.body().string() : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("上传埋点成功: ");
                    sb.append(strString);
                    response.close();
                } catch (Throwable th) {
                    if (response != null) {
                        try {
                            response.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                Log.e(o59.a, "处理埋点响应失败", e);
            }
        }
    }

    public static class d {
        public e a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        private d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public enum e {
        LOG,
        EVENT
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        i = builder.connectTimeout(10L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).retryOnConnectionFailure(true).build();
        j = new Gson();
        k = e.LOG;
    }

    public static String getValueEncoded(String str) {
        if (str == null) {
            return "null";
        }
        try {
            return URLEncoder.encode(str, StandardCharsets.UTF_8.name()).replace("+", "%20");
        } catch (UnsupportedEncodingException e2) {
            Log.e(a, "编码参数失败", e2);
            return str;
        }
    }

    public static void initEventConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e(a, "initEventConfig: baseFileUrl or uploadUrl is empty");
            return;
        }
        d dVar = new d(null);
        m = dVar;
        dVar.a = e.EVENT;
        d dVar2 = m;
        dVar2.b = str;
        dVar2.c = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = r59.a;
        }
        dVar2.d = str3;
        d dVar3 = m;
        dVar3.e = str4;
        dVar3.f = str5;
        dVar3.g = str6;
        if (TextUtils.isEmpty(str7)) {
            str7 = "deviceName";
        }
        dVar3.h = str7;
        m.i = str8;
    }

    public static void initLogConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e(a, "initLogConfig: baseFileUrl or uploadUrl is empty");
            return;
        }
        d dVar = new d(null);
        l = dVar;
        dVar.a = e.LOG;
        d dVar2 = l;
        dVar2.b = str;
        dVar2.c = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = r59.a;
        }
        dVar2.d = str3;
        d dVar3 = l;
        dVar3.e = str4;
        dVar3.f = str5;
        dVar3.g = str6;
        if (TextUtils.isEmpty(str7)) {
            str7 = "deviceName";
        }
        dVar3.h = str7;
        l.i = str8;
    }

    private static byte[] readFileBytesByChunk(File file) throws IOException {
        return readFileBytesByChunk(file, b);
    }

    private static byte[] readFirstNBytes(File file, long j2) throws IOException {
        return readFileBytesByChunk(file, j2);
    }

    public static void release() {
        ExecutorService executorService = c;
        executorService.shutdown();
        try {
            if (executorService.awaitTermination(5L, TimeUnit.SECONDS)) {
                return;
            }
            executorService.shutdownNow();
        } catch (InterruptedException unused) {
            c.shutdownNow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uploadEvent(String str) {
        try {
            if (m == null) {
                Log.e(a, "eventConfig is null");
                return;
            }
            String str2 = Build.VERSION.RELEASE;
            String valueEncoded = getValueEncoded(m.d);
            String valueEncoded2 = getValueEncoded(m.h);
            HashMap map = new HashMap();
            map.put(ax4.h, "content :" + str);
            i.newCall(new Request.Builder().url(m.c).addHeader(mb7.n, e).addHeader("appname", valueEncoded).addHeader("ostype", "android").addHeader("appversion", m.i).addHeader("os", str2).addHeader("phonebrand", Build.BRAND).addHeader("phonemodel", Build.MODEL).addHeader("uid", m.e).addHeader("mac", m.g).addHeader("devicename", valueEncoded2).addHeader("accept_language", m.f).post(RequestBody.create(j.toJson(map), f)).build()).enqueue(new c());
        } catch (Exception e2) {
            Log.e(a, "构建埋点上传请求失败", e2);
        }
    }

    public static void uploadEventAsync(final String str) {
        if (TextUtils.isEmpty(str)) {
            Log.w(a, "埋点内容为空，跳过上传");
        } else {
            c.execute(new Runnable() { // from class: n59
                @Override // java.lang.Runnable
                public final void run() {
                    o59.uploadEvent(str);
                }
            });
        }
    }

    public static void uploadLogFileAsync(final File file) {
        StringBuilder sb = new StringBuilder();
        sb.append("准备异步上传日志文件: logConfig=");
        sb.append(l != null);
        sb.append(", logFile=");
        sb.append(file);
        if (l == null || file == null || !file.exists()) {
            Log.w(a, "上传条件不满足：配置为空或文件不存在");
        } else {
            c.execute(new Runnable() { // from class: m59
                @Override // java.lang.Runnable
                public final void run() {
                    o59.uploadLogFileDirect(file);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uploadLogFileData(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            Log.w(a, "文件URL为空，跳过上传");
            return;
        }
        String str2 = Build.VERSION.RELEASE;
        String valueEncoded = getValueEncoded(l.d);
        String valueEncoded2 = getValueEncoded(l.h);
        HashMap map = new HashMap();
        map.put(ax4.h, "content :" + str);
        i.newCall(new Request.Builder().url(l.c).addHeader(mb7.n, e).addHeader("http_accept", "*/*").addHeader("ostype", "android").addHeader("appname", valueEncoded).addHeader("os", str2).addHeader("uid", l.e).addHeader("mac", l.g).addHeader("devicename", valueEncoded2).addHeader("phonebrand", Build.BRAND).addHeader("phonemodel", Build.MODEL).addHeader("appversion", l.i).addHeader("accept_language", l.f).post(RequestBody.create(j.toJson(map), f)).build()).enqueue(new b(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uploadLogFileDirect(File file) {
        byte[] fileBytesByChunk;
        StringBuilder sb = new StringBuilder();
        sb.append("开始上传日志文件（带大小限制）: ");
        sb.append(file.getAbsolutePath());
        if (!file.canRead() || file.length() == 0) {
            Log.w(a, "文件不可读或为空: " + file.getAbsolutePath());
            return;
        }
        try {
            if (file.length() > b) {
                Log.w(a, "文件超过32M限制，截取前32M上传：原大小=" + ((file.length() / 1024) / 1024) + "M");
                fileBytesByChunk = readFirstNBytes(file, b);
            } else {
                fileBytesByChunk = readFileBytesByChunk(file);
            }
            try {
                i.newCall(new Request.Builder().url(l.b).addHeader(mb7.n, d).addHeader("http_accept", "*/*").addHeader("ostype", "android").addHeader("appname", getValueEncoded(l.d)).addHeader("os", Build.VERSION.RELEASE).addHeader("uid", l.e).addHeader("mac", l.g).addHeader("devicename", getValueEncoded(l.h)).addHeader("phonebrand", Build.BRAND).addHeader("phonemodel", Build.MODEL).addHeader("appversion", l.i).addHeader("accept_language", l.f).post(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("logFile", file.getName(), RequestBody.create(fileBytesByChunk, g)).build()).build()).enqueue(new a(file));
            } catch (Exception e2) {
                Log.e(a, "构建上传请求失败", e2);
            }
        } catch (IOException e3) {
            Log.e(a, "读取文件内容失败", e3);
        } catch (Exception e4) {
            Log.e(a, "读取文件内容异常", e4);
        }
    }

    private static byte[] readFileBytesByChunk(File file, long j2) throws IOException {
        int i2;
        long jMin = Math.min(Math.max(j2, 0L), file.length());
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.min(jMin, 4194304L));
            try {
                byte[] bArr = new byte[4194304];
                while (jMin > 0 && (i2 = fileInputStream.read(bArr, 0, (int) Math.min(4194304, jMin))) != -1) {
                    byteArrayOutputStream.write(bArr, 0, i2);
                    jMin -= (long) i2;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                fileInputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                fileInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
