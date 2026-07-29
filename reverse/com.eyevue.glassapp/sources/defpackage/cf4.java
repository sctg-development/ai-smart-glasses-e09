package defpackage;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class cf4 {
    public static final int l = 100;
    public static cf4 m = null;
    public static final int n = 6;
    public static final int o = 1572864000;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    public static final int s = 4;
    public static final int t = 5;
    public static final String u = "DownloadManager";
    public final ExecutorService a;
    public final Object b;
    public final Queue<f> c;
    public final List<f> d;
    public final List<f> e;
    public List<f> f;
    public long g;
    public e h;
    public aib i;
    public boolean j;
    public boolean k;

    public class a extends TypeToken<List<f>> {
        public a() {
        }
    }

    public class b implements v64.b {
        public final /* synthetic */ File a;
        public final /* synthetic */ f b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public b(File file, f fVar) {
            this.a = file;
            this.b = fVar;
        }

        @Override // v64.b
        public void onCopyComplete() {
            StringBuilder sb = new StringBuilder();
            sb.append("copy base resource: copyDir ");
            sb.append(this.a);
            File file = this.a;
            if (file == null || !file.exists()) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("delete path: ");
            sb2.append(this.a);
            if (cf4.this.a != null) {
                cf4.this.a.submit(new a());
            }
        }

        @Override // v64.b
        public void onCopyError(String str) {
            aib aibVar = aib.getInstance();
            String str2 = aib.d + this.b.a;
            of4 of4Var = of4.FAILED;
            aibVar.putInt(str2, of4Var.ordinal());
            this.b.e = of4Var;
            aib.getInstance().putString(aib.e, nhb.toJson(cf4.this.f));
            if (cf4.this.h != null) {
                cf4.this.h.onError(this.b.a, 3, new IOException("复制失败: " + str));
            }
        }

        @Override // v64.b
        public void onCopyProgress(int i) {
        }

        @Override // v64.b
        public void onCopyStart() {
        }
    }

    public class c implements v64.b {
        public final /* synthetic */ File a;
        public final /* synthetic */ String b;
        public final /* synthetic */ f c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public c(File file, String str, f fVar) {
            this.a = file;
            this.b = str;
            this.c = fVar;
        }

        @Override // v64.b
        public void onCopyComplete() {
            StringBuilder sb = new StringBuilder();
            sb.append("copy LanguageEdPath: languageEdPath ");
            sb.append(this.a);
            if (this.a.exists()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("delete path: ");
                sb2.append(this.a);
                if (cf4.this.a != null) {
                    cf4.this.a.submit(new a());
                }
            }
            File file = new File(new File(bib.e + this.b + File.separator), bib.l);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(bib.a + bib.l + "resource/nmt_core/");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file.exists()) {
                cf4.this.doCopyLanguageItransPath(this.c, file, file2);
            } else {
                Log.e("DownloadManager", "languageItransPath not exist");
            }
        }

        @Override // v64.b
        public void onCopyError(String str) {
            Log.e("DownloadManager", "onCopyError: " + str);
            aib aibVar = aib.getInstance();
            String str2 = aib.d + this.c.a;
            of4 of4Var = of4.FAILED;
            aibVar.putInt(str2, of4Var.ordinal());
            this.c.e = of4Var;
            aib.getInstance().putString(aib.e, nhb.toJson(cf4.this.f));
            if (cf4.this.h != null) {
                cf4.this.h.onError(this.c.a, 3, new IOException("复制失败: " + str));
            }
        }

        @Override // v64.b
        public void onCopyProgress(int i) {
        }

        @Override // v64.b
        public void onCopyStart() {
        }
    }

    public class d implements v64.b {
        public final /* synthetic */ File a;
        public final /* synthetic */ f b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public d(File file, f fVar) {
            this.a = file;
            this.b = fVar;
        }

        @Override // v64.b
        public void onCopyComplete() {
            StringBuilder sb = new StringBuilder();
            sb.append("copy LanguageItransPath: languageItransPath ");
            sb.append(this.a);
            if (this.a.exists()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("delete path: ");
                sb2.append(this.a);
                if (cf4.this.a != null) {
                    cf4.this.a.submit(new a());
                }
            }
        }

        @Override // v64.b
        public void onCopyError(String str) {
            Log.e("DownloadManager", "onCopyError: " + str);
            aib aibVar = aib.getInstance();
            String str2 = aib.d + this.b.a;
            of4 of4Var = of4.FAILED;
            aibVar.putInt(str2, of4Var.ordinal());
            this.b.e = of4Var;
            aib.getInstance().putString(aib.e, nhb.toJson(cf4.this.f));
            if (cf4.this.h != null) {
                cf4.this.h.onError(this.b.a, 3, new IOException("复制失败: " + str));
            }
        }

        @Override // v64.b
        public void onCopyProgress(int i) {
        }

        @Override // v64.b
        public void onCopyStart() {
        }
    }

    public interface e {
        void onComplete(String str, File file);

        void onCopy(String str);

        void onError(String str, int i, Exception exc);

        void onPaused(String str);

        void onProgress(String str, int i);

        void onResumed(String str);

        void onStart(String str);

        void onUnzip(String str);

        void onWaiting(String str);
    }

    public class f implements Runnable {
        public volatile boolean C = false;
        public volatile boolean F = false;
        public String a;
        public final String b;
        public final String c;
        public int d;
        public of4 e;
        public e f;
        public boolean m;

        public f(String str, String str2, String str3, e eVar) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.f = eVar;
        }

        private void onDownloadPause(long j) {
            StringBuilder sb = new StringBuilder();
            sb.append("下载已暂停: ");
            sb.append(this.b);
            aib.getInstance().putLong(aib.c + this.a, j);
            aib aibVar = aib.getInstance();
            String str = aib.d + this.a;
            of4 of4Var = of4.PAUSED;
            aibVar.putInt(str, of4Var.ordinal());
            this.e = of4Var;
            e eVar = this.f;
            if (eVar != null) {
                eVar.onPaused(this.a);
            }
        }

        public void cancel() {
            this.C = true;
        }

        public void pause() {
            this.F = true;
        }

        public void resume() {
            this.F = false;
        }

        /* JADX WARN: Code duplicated, block: B:116:0x02f9 A[Catch: IOException -> 0x02f5, TRY_LEAVE, TryCatch #1 {IOException -> 0x02f5, blocks: (B:112:0x02f1, B:116:0x02f9), top: B:213:0x02f1 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x0337 A[Catch: IOException -> 0x0333, TRY_LEAVE, TryCatch #2 {IOException -> 0x0333, blocks: (B:130:0x032f, B:134:0x0337), top: B:215:0x032f }] */
        /* JADX WARN: Code duplicated, block: B:163:0x03ce A[Catch: IOException -> 0x03ca, TRY_LEAVE, TryCatch #9 {IOException -> 0x03ca, blocks: (B:159:0x03c6, B:163:0x03ce), top: B:225:0x03c6 }] */
        /* JADX WARN: Code duplicated, block: B:181:0x044e A[Catch: all -> 0x0455, TryCatch #20 {all -> 0x0455, blocks: (B:179:0x0412, B:181:0x044e, B:184:0x0459, B:186:0x0473, B:188:0x0479), top: B:237:0x0412 }] */
        /* JADX WARN: Code duplicated, block: B:186:0x0473 A[Catch: all -> 0x0455, TryCatch #20 {all -> 0x0455, blocks: (B:179:0x0412, B:181:0x044e, B:184:0x0459, B:186:0x0473, B:188:0x0479), top: B:237:0x0412 }] */
        /* JADX WARN: Code duplicated, block: B:193:0x0484 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:194:0x0486 A[Catch: IOException -> 0x0482, TRY_LEAVE, TryCatch #13 {IOException -> 0x0482, blocks: (B:190:0x047e, B:194:0x0486), top: B:230:0x047e }] */
        /* JADX WARN: Code duplicated, block: B:204:0x04ad A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:205:0x04af A[Catch: IOException -> 0x04ab, TRY_LEAVE, TryCatch #6 {IOException -> 0x04ab, blocks: (B:201:0x04a7, B:205:0x04af), top: B:221:0x04a7 }] */
        /* JADX WARN: Code duplicated, block: B:209:0x04cb  */
        /* JADX WARN: Code duplicated, block: B:221:0x04a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:230:0x047e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Throwable th;
            RandomAccessFile randomAccessFile;
            HttpURLConnection httpURLConnection;
            File file;
            RandomAccessFile randomAccessFile2;
            BufferedInputStream bufferedInputStream;
            e eVar;
            String str;
            String str2;
            String str3;
            String str4 = aib.e;
            String str5 = aib.d;
            Process.setThreadPriority(10);
            aib aibVar = aib.getInstance();
            StringBuilder sb = new StringBuilder();
            String str6 = aib.c;
            sb.append(aib.c);
            sb.append(this.a);
            long j = 0;
            long j2 = aibVar.getLong(sb.toString(), 0L);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("run: resumePosition ");
            sb2.append(j2);
            try {
                httpURLConnection = (HttpURLConnection) new URL(this.b).openConnection();
                try {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        if (this.m && j2 > 0) {
                            httpURLConnection.setRequestProperty("Range", "bytes=" + j2 + "-");
                        }
                        if (this.F) {
                            onDownloadPause(0L);
                            httpURLConnection.disconnect();
                            return;
                        }
                        httpURLConnection.connect();
                        if (httpURLConnection.getResponseCode() != 200) {
                            int responseCode = httpURLConnection.getResponseCode();
                            aib aibVar2 = aib.getInstance();
                            String str7 = aib.d + this.a;
                            of4 of4Var = of4.FAILED;
                            aibVar2.putInt(str7, of4Var.ordinal());
                            this.e = of4Var;
                            aib.getInstance().putString(aib.e, nhb.toJson(cf4.this.f));
                            e eVar2 = this.f;
                            if (eVar2 != null) {
                                eVar2.onError(this.a, 2, new IOException("服务器响应错误: " + responseCode));
                            }
                            throw new IOException("服务器响应错误: " + httpURLConnection.getResponseCode());
                        }
                        if (this.F) {
                            onDownloadPause(0L);
                            httpURLConnection.disconnect();
                            return;
                        }
                        int contentLength = httpURLConnection.getContentLength();
                        File file2 = new File(this.c);
                        try {
                            File parentFile = file2.getParentFile();
                            if (parentFile != null && !parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("download file: ");
                            sb3.append(file2.getAbsolutePath());
                            sb3.append(", fileLength ");
                            sb3.append(contentLength);
                            try {
                                try {
                                    try {
                                        try {
                                            if (file2.exists() && file2.length() == contentLength) {
                                                StringBuilder sb4 = new StringBuilder();
                                                sb4.append("文件已存在且大小匹配，跳过下载: ");
                                                sb4.append(file2.getAbsolutePath());
                                                e eVar3 = this.f;
                                                if (eVar3 != null) {
                                                    this.d = 100;
                                                    eVar3.onProgress(this.a, 100);
                                                }
                                                str = aib.e;
                                                str2 = aib.d;
                                                randomAccessFile = null;
                                                bufferedInputStream = null;
                                            } else {
                                                if (file2.exists()) {
                                                    file2.delete();
                                                }
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append("download file path: ");
                                                sb5.append(file2.getAbsolutePath());
                                                file2.createNewFile();
                                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                                                try {
                                                    randomAccessFile2 = new RandomAccessFile(file2, "rw");
                                                    try {
                                                        try {
                                                            if (this.m && j2 > 0) {
                                                                randomAccessFile2.seek(j2);
                                                            }
                                                            byte[] bArr = new byte[8192];
                                                            while (true) {
                                                                int i = bufferedInputStream2.read(bArr);
                                                                if (i == -1) {
                                                                    str = str4;
                                                                    str2 = str5;
                                                                    bufferedInputStream = bufferedInputStream2;
                                                                    randomAccessFile = randomAccessFile2;
                                                                    break;
                                                                }
                                                                try {
                                                                    if (this.F) {
                                                                        onDownloadPause(j);
                                                                        try {
                                                                            randomAccessFile2.close();
                                                                            bufferedInputStream2.close();
                                                                        } catch (IOException e) {
                                                                            Log.e("DownloadManager", "关闭流失败: " + e.getMessage());
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        return;
                                                                    }
                                                                    if (this.C) {
                                                                        StringBuilder sb6 = new StringBuilder();
                                                                        sb6.append("下载已取消: ");
                                                                        sb6.append(this.b);
                                                                        aib aibVar3 = aib.getInstance();
                                                                        String str8 = str5 + this.a;
                                                                        of4 of4Var2 = of4.FAILED;
                                                                        aibVar3.putInt(str8, of4Var2.ordinal());
                                                                        this.e = of4Var2;
                                                                        aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                                        e eVar4 = this.f;
                                                                        if (eVar4 != null) {
                                                                            eVar4.onError(this.a, 4, new IOException("下载已取消"));
                                                                        }
                                                                        try {
                                                                            randomAccessFile2.close();
                                                                            bufferedInputStream2.close();
                                                                        } catch (IOException e2) {
                                                                            Log.e("DownloadManager", "关闭流失败: " + e2.getMessage());
                                                                        }
                                                                        httpURLConnection.disconnect();
                                                                        return;
                                                                    }
                                                                    j += (long) i;
                                                                    if (contentLength > 0) {
                                                                        str = str4;
                                                                        str2 = str5;
                                                                        try {
                                                                            this.d = (int) ((100 * j) / ((long) contentLength));
                                                                            StringBuilder sb7 = new StringBuilder();
                                                                            sb7.append("progress: ");
                                                                            sb7.append(this.d);
                                                                            aib aibVar4 = aib.getInstance();
                                                                            StringBuilder sb8 = new StringBuilder();
                                                                            str3 = str6;
                                                                            sb8.append(str3);
                                                                            sb8.append(this.a);
                                                                            aibVar4.putLong(sb8.toString(), j);
                                                                            e eVar5 = this.f;
                                                                            if (eVar5 != null) {
                                                                                eVar5.onProgress(this.a, this.d);
                                                                            }
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            bufferedInputStream = bufferedInputStream2;
                                                                        }
                                                                    } else {
                                                                        str = str4;
                                                                        str2 = str5;
                                                                        str3 = str6;
                                                                    }
                                                                    randomAccessFile2.write(bArr, 0, i);
                                                                    str6 = str3;
                                                                    str4 = str;
                                                                    str5 = str2;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    str = str4;
                                                                    bufferedInputStream = bufferedInputStream2;
                                                                    file = file2;
                                                                    str4 = str;
                                                                    Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                                                    aib aibVar5 = aib.getInstance();
                                                                    String str9 = str5 + this.a;
                                                                    of4 of4Var3 = of4.FAILED;
                                                                    aibVar5.putInt(str9, of4Var3.ordinal());
                                                                    this.e = of4Var3;
                                                                    eVar = this.f;
                                                                    if (eVar != null) {
                                                                        eVar.onError(this.a, 5, e);
                                                                    }
                                                                    cf4.getInstance().finishDownload(this);
                                                                    aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                                    if (file != null) {
                                                                        file.delete();
                                                                    }
                                                                    if (randomAccessFile2 != null) {
                                                                        try {
                                                                            randomAccessFile2.close();
                                                                            if (bufferedInputStream != null) {
                                                                                bufferedInputStream.close();
                                                                            }
                                                                        } catch (IOException e5) {
                                                                            Log.e("DownloadManager", "关闭流失败: " + e5.getMessage());
                                                                        }
                                                                    } else if (bufferedInputStream != null) {
                                                                        bufferedInputStream.close();
                                                                    }
                                                                    if (httpURLConnection == null) {
                                                                        return;
                                                                    }
                                                                    httpURLConnection.disconnect();
                                                                    return;
                                                                }
                                                                file = file2;
                                                                str4 = str;
                                                                str5 = str2;
                                                                Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                                                aib aibVar6 = aib.getInstance();
                                                                String str10 = str5 + this.a;
                                                                of4 of4Var4 = of4.FAILED;
                                                                aibVar6.putInt(str10, of4Var4.ordinal());
                                                                this.e = of4Var4;
                                                                eVar = this.f;
                                                                if (eVar != null) {
                                                                    eVar.onError(this.a, 5, e);
                                                                }
                                                                cf4.getInstance().finishDownload(this);
                                                                aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                                if (file != null && file.exists()) {
                                                                    file.delete();
                                                                }
                                                                if (randomAccessFile2 != null) {
                                                                    randomAccessFile2.close();
                                                                    if (bufferedInputStream != null) {
                                                                        bufferedInputStream.close();
                                                                    }
                                                                } else if (bufferedInputStream != null) {
                                                                    bufferedInputStream.close();
                                                                }
                                                                if (httpURLConnection == null) {
                                                                    return;
                                                                }
                                                                httpURLConnection.disconnect();
                                                                return;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            bufferedInputStream = bufferedInputStream2;
                                                            randomAccessFile = randomAccessFile2;
                                                            if (randomAccessFile != null) {
                                                                try {
                                                                    randomAccessFile.close();
                                                                    if (bufferedInputStream != null) {
                                                                        bufferedInputStream.close();
                                                                    }
                                                                } catch (IOException e6) {
                                                                    Log.e("DownloadManager", "关闭流失败: " + e6.getMessage());
                                                                    if (httpURLConnection != null) {
                                                                        throw th;
                                                                    }
                                                                    httpURLConnection.disconnect();
                                                                    throw th;
                                                                }
                                                            } else if (bufferedInputStream != null) {
                                                                bufferedInputStream.close();
                                                            }
                                                            if (httpURLConnection != null) {
                                                                throw th;
                                                            }
                                                            httpURLConnection.disconnect();
                                                            throw th;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        str4 = aib.e;
                                                        bufferedInputStream = bufferedInputStream2;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    str4 = aib.e;
                                                    bufferedInputStream = bufferedInputStream2;
                                                    file = file2;
                                                    randomAccessFile2 = null;
                                                    Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                                    aib aibVar7 = aib.getInstance();
                                                    String str11 = str5 + this.a;
                                                    of4 of4Var5 = of4.FAILED;
                                                    aibVar7.putInt(str11, of4Var5.ordinal());
                                                    this.e = of4Var5;
                                                    eVar = this.f;
                                                    if (eVar != null) {
                                                        eVar.onError(this.a, 5, e);
                                                    }
                                                    cf4.getInstance().finishDownload(this);
                                                    aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                    if (file != null) {
                                                        file.delete();
                                                    }
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                        if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                    } else if (bufferedInputStream != null) {
                                                        bufferedInputStream.close();
                                                    }
                                                    if (httpURLConnection == null) {
                                                        return;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    bufferedInputStream = bufferedInputStream2;
                                                    randomAccessFile = null;
                                                    if (randomAccessFile != null) {
                                                        randomAccessFile.close();
                                                        if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                    } else if (bufferedInputStream != null) {
                                                        bufferedInputStream.close();
                                                    }
                                                    if (httpURLConnection != null) {
                                                        throw th;
                                                    }
                                                    httpURLConnection.disconnect();
                                                    throw th;
                                                }
                                            }
                                            if (this.F) {
                                                onDownloadPause(contentLength);
                                                if (randomAccessFile != null) {
                                                    try {
                                                        randomAccessFile.close();
                                                        if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                    } catch (IOException e9) {
                                                        Log.e("DownloadManager", "关闭流失败: " + e9.getMessage());
                                                    }
                                                } else if (bufferedInputStream != null) {
                                                    bufferedInputStream.close();
                                                }
                                                httpURLConnection.disconnect();
                                                return;
                                            }
                                            cf4.getInstance().doExtractFile(this, file2);
                                            if (this.F) {
                                                onDownloadPause(contentLength);
                                                if (randomAccessFile != null) {
                                                    try {
                                                        randomAccessFile.close();
                                                        if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                    } catch (IOException e10) {
                                                        Log.e("DownloadManager", "关闭流失败: " + e10.getMessage());
                                                    }
                                                } else if (bufferedInputStream != null) {
                                                    bufferedInputStream.close();
                                                }
                                                httpURLConnection.disconnect();
                                                return;
                                            }
                                            aib aibVar8 = aib.getInstance();
                                            StringBuilder sb9 = new StringBuilder();
                                            str5 = str2;
                                            try {
                                                sb9.append(str5);
                                                sb9.append(this.a);
                                                String string = sb9.toString();
                                                of4 of4Var6 = of4.SUCCESS;
                                                aibVar8.putInt(string, of4Var6.ordinal());
                                                this.e = of4Var6;
                                                List<f> list = cf4.getInstance().f;
                                                for (f fVar : list) {
                                                    try {
                                                        if (TextUtils.equals(fVar.a, this.a)) {
                                                            fVar.e = of4.SUCCESS;
                                                            break;
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        randomAccessFile2 = randomAccessFile;
                                                        file = file2;
                                                        str4 = str;
                                                        Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                                        aib aibVar9 = aib.getInstance();
                                                        String str12 = str5 + this.a;
                                                        of4 of4Var7 = of4.FAILED;
                                                        aibVar9.putInt(str12, of4Var7.ordinal());
                                                        this.e = of4Var7;
                                                        eVar = this.f;
                                                        if (eVar != null) {
                                                            eVar.onError(this.a, 5, e);
                                                        }
                                                        cf4.getInstance().finishDownload(this);
                                                        aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                        if (file != null) {
                                                            file.delete();
                                                        }
                                                        if (randomAccessFile2 != null) {
                                                            randomAccessFile2.close();
                                                            if (bufferedInputStream != null) {
                                                                bufferedInputStream.close();
                                                            }
                                                        } else if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                        if (httpURLConnection == null) {
                                                            return;
                                                        }
                                                    }
                                                }
                                                str4 = str;
                                                try {
                                                    aib.getInstance().putString(str4, nhb.toJson(list));
                                                    e eVar6 = this.f;
                                                    if (eVar6 != null) {
                                                        eVar6.onComplete(this.a, file2);
                                                    }
                                                    cf4.getInstance().finishDownload(this);
                                                    if (randomAccessFile != null) {
                                                        try {
                                                            randomAccessFile.close();
                                                            if (bufferedInputStream != null) {
                                                                bufferedInputStream.close();
                                                            }
                                                        } catch (IOException e12) {
                                                            Log.e("DownloadManager", "关闭流失败: " + e12.getMessage());
                                                        }
                                                    } else if (bufferedInputStream != null) {
                                                        bufferedInputStream.close();
                                                    }
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    randomAccessFile2 = randomAccessFile;
                                                    file = file2;
                                                    Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                                    aib aibVar10 = aib.getInstance();
                                                    String str13 = str5 + this.a;
                                                    of4 of4Var8 = of4.FAILED;
                                                    aibVar10.putInt(str13, of4Var8.ordinal());
                                                    this.e = of4Var8;
                                                    eVar = this.f;
                                                    if (eVar != null) {
                                                        eVar.onError(this.a, 5, e);
                                                    }
                                                    cf4.getInstance().finishDownload(this);
                                                    aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                                    if (file != null) {
                                                        file.delete();
                                                    }
                                                    if (randomAccessFile2 != null) {
                                                        randomAccessFile2.close();
                                                        if (bufferedInputStream != null) {
                                                            bufferedInputStream.close();
                                                        }
                                                    } else if (bufferedInputStream != null) {
                                                        bufferedInputStream.close();
                                                    }
                                                    if (httpURLConnection == null) {
                                                        return;
                                                    }
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                str4 = str;
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        } catch (Exception e15) {
                                            e = e15;
                                            randomAccessFile2 = randomAccessFile;
                                            file = file2;
                                            str4 = str;
                                            str5 = str2;
                                            Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                            aib aibVar11 = aib.getInstance();
                                            String str14 = str5 + this.a;
                                            of4 of4Var9 = of4.FAILED;
                                            aibVar11.putInt(str14, of4Var9.ordinal());
                                            this.e = of4Var9;
                                            eVar = this.f;
                                            if (eVar != null) {
                                                eVar.onError(this.a, 5, e);
                                            }
                                            cf4.getInstance().finishDownload(this);
                                            aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                            if (file != null) {
                                                file.delete();
                                            }
                                            if (randomAccessFile2 != null) {
                                                randomAccessFile2.close();
                                                if (bufferedInputStream != null) {
                                                    bufferedInputStream.close();
                                                }
                                            } else if (bufferedInputStream != null) {
                                                bufferedInputStream.close();
                                            }
                                            if (httpURLConnection == null) {
                                                return;
                                            }
                                        }
                                    } catch (Exception e16) {
                                        e = e16;
                                        str4 = str;
                                        str5 = str2;
                                    }
                                    httpURLConnection.disconnect();
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                    } else if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        throw th;
                                    }
                                    httpURLConnection.disconnect();
                                    throw th;
                                }
                                Log.e("DownloadManager", "下载失败: " + e.getMessage(), e);
                                aib aibVar12 = aib.getInstance();
                                String str15 = str5 + this.a;
                                of4 of4Var10 = of4.FAILED;
                                aibVar12.putInt(str15, of4Var10.ordinal());
                                this.e = of4Var10;
                                eVar = this.f;
                                if (eVar != null) {
                                    eVar.onError(this.a, 5, e);
                                }
                                cf4.getInstance().finishDownload(this);
                                aib.getInstance().putString(str4, nhb.toJson(cf4.this.f));
                                if (file != null) {
                                    file.delete();
                                }
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                } else if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (httpURLConnection == null) {
                                    return;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                randomAccessFile = randomAccessFile2;
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                } else if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    throw th;
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            randomAccessFile2 = randomAccessFile;
                            file = file2;
                        } catch (Exception e17) {
                            e = e17;
                            file = file2;
                            randomAccessFile2 = null;
                            bufferedInputStream = null;
                        }
                    } catch (Exception e18) {
                        e = e18;
                        file = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFile = null;
                    bufferedInputStream = null;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                    } else if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (httpURLConnection != null) {
                        throw th;
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                str4 = aib.e;
                file = null;
                randomAccessFile2 = null;
                httpURLConnection = null;
            } catch (Throwable th7) {
                th = th7;
                randomAccessFile = null;
                httpURLConnection = null;
            }
        }

        public void setDownloadListener(e eVar) {
            this.f = eVar;
        }

        public void setSupportDownloadResumption(boolean z) {
            this.m = z;
        }
    }

    public static class g {
        public static final cf4 a = new cf4(null);

        private g() {
        }
    }

    public /* synthetic */ cf4(a aVar) {
        this();
    }

    private synchronized void doCopyLanguageEdPath(f fVar, File file, File file2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("doCopyLanguageItransPath: languageEdPath ");
        sb.append(file);
        sb.append(", destEdPath ");
        sb.append(file2);
        sb.append(", language ");
        sb.append(str);
        new v64(file, file2, new c(file, str, fVar)).startCopy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doCopyLanguageItransPath(f fVar, File file, File file2) {
        StringBuilder sb = new StringBuilder();
        sb.append("doCopyLanguageItransPath: languageItransPath ");
        sb.append(file);
        sb.append(", destItransPath ");
        sb.append(file2);
        new v64(file, file2, new d(file, fVar)).startCopy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doExtractFile(f fVar, File file) {
        y0i y0iVar;
        v64 v64Var;
        try {
            String name = file.getName();
            boolean zIsBasicResourceZipFile = mhb.isBasicResourceZipFile(name);
            boolean zIsLanguageResourceZipFile = mhb.isLanguageResourceZipFile(name);
            if (zIsBasicResourceZipFile) {
                File file2 = new File(bib.d);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                y0iVar = new y0i(file, file2);
                v64Var = new v64(file2, new File(bib.a), new b(file2, fVar));
            } else {
                y0iVar = null;
                if (zIsLanguageResourceZipFile) {
                    File file3 = new File(bib.e);
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    y0i y0iVar2 = new y0i(file, file3);
                    v64Var = null;
                    y0iVar = y0iVar2;
                } else {
                    v64Var = null;
                }
            }
            aib aibVar = aib.getInstance();
            String str = aib.d + fVar.a;
            of4 of4Var = of4.UNZIPING;
            aibVar.putInt(str, of4Var.ordinal());
            fVar.e = of4Var;
            e eVar = this.h;
            if (eVar != null) {
                eVar.onUnzip(fVar.a);
            }
            if (y0iVar != null) {
                y0iVar.unzip();
            }
            if (zIsBasicResourceZipFile) {
                aib aibVar2 = aib.getInstance();
                String str2 = aib.d + fVar.a;
                of4 of4Var2 = of4.COPYING;
                aibVar2.putInt(str2, of4Var2.ordinal());
                fVar.e = of4Var2;
                e eVar2 = this.h;
                if (eVar2 != null) {
                    eVar2.onCopy(fVar.a);
                }
                v64Var.startCopy();
            } else {
                String languageFromZipFileName = mhb.getLanguageFromZipFileName(name);
                File file4 = new File(new File(bib.e + languageFromZipFileName + File.separator), bib.k);
                StringBuilder sb = new StringBuilder();
                sb.append(bib.a);
                sb.append(bib.k);
                File file5 = new File(sb.toString());
                if (!file4.getParentFile().exists()) {
                    file4.getParentFile().mkdirs();
                }
                if (!file4.exists()) {
                    file4.mkdirs();
                }
                if (!file5.getParentFile().exists()) {
                    file5.getParentFile().mkdirs();
                }
                if (!file5.exists()) {
                    file5.mkdirs();
                }
                if (file4.exists()) {
                    aib.getInstance().putInt(aib.d + fVar.a, of4.COPYING.ordinal());
                    doCopyLanguageEdPath(fVar, file4, file5, languageFromZipFileName);
                } else {
                    aib aibVar3 = aib.getInstance();
                    String str3 = aib.d + fVar.a;
                    of4 of4Var3 = of4.FAILED;
                    aibVar3.putInt(str3, of4Var3.ordinal());
                    Log.e("DownloadManager", "languageEdPath not exist");
                    fVar.e = of4Var3;
                    aib.getInstance().putString(aib.e, nhb.toJson(this.f));
                    e eVar3 = this.h;
                    if (eVar3 != null) {
                        eVar3.onError(fVar.a, 3, new IOException("拷贝失败: languageEdPath not exist"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private f findTask(String str) {
        for (f fVar : this.f) {
            if (TextUtils.equals(fVar.b, str)) {
                return fVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void finishDownload(f fVar) {
        f fVarPoll;
        try {
            this.d.remove(fVar);
            StringBuilder sb = new StringBuilder();
            sb.append("完成下载任务: ");
            sb.append(fVar.b);
            sb.append(", 活跃任务数: ");
            sb.append(this.d.size());
            if (!this.c.isEmpty() && (fVarPoll = this.c.poll()) != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("从等待队列取出任务: ");
                sb2.append(fVarPoll.b);
                fVarPoll.e = of4.DOWNLOADING;
                e eVar = this.h;
                if (eVar != null) {
                    eVar.onStart(fVar.a);
                }
                startDownload(fVarPoll);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized cf4 getInstance() {
        return g.a;
    }

    private boolean isTaskExist(String str) {
        Iterator<f> it = this.f.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().b, str)) {
                return true;
            }
        }
        return false;
    }

    private void startDownload(f fVar) {
        this.d.add(fVar);
        this.a.submit(fVar);
        StringBuilder sb = new StringBuilder();
        sb.append("开始下载任务: ");
        sb.append(fVar.b);
        sb.append(", 活跃任务数: ");
        sb.append(this.d.size());
    }

    public String addDownload(String str, String str2) {
        f fVar;
        String string;
        f fVarFindTask = findTask(str);
        if (fVarFindTask == null) {
            string = UUID.randomUUID().toString();
            fVar = new f(string, str, str2, this.h);
            this.f.add(fVar);
            aib.getInstance().putString(aib.e, nhb.toJson(this.f));
        } else {
            String str3 = fVarFindTask.a;
            fVarFindTask.setDownloadListener(this.h);
            if (isExistInActiveTasks(str3)) {
                fVarFindTask.e = of4.DOWNLOADING;
                aib.getInstance().putString(aib.e, nhb.toJson(this.f));
                return str3;
            }
            fVar = fVarFindTask;
            string = str3;
        }
        long availableSpace = mhb.getAvailableSpace(new File("/sdcard/"));
        StringBuilder sb = new StringBuilder();
        sb.append("addDownload: remainSpace ");
        sb.append(availableSpace);
        if (availableSpace >= 1572864000) {
            if (this.d.size() < 100) {
                fVar.e = of4.DOWNLOADING;
                aib.getInstance().putString(aib.e, nhb.toJson(this.f));
                e eVar = this.h;
                if (eVar != null) {
                    eVar.onStart(fVar.a);
                }
                startDownload(fVar);
            } else {
                this.c.offer(fVar);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("任务加入等待队列: ");
                sb2.append(str);
                fVar.e = of4.WAITING;
                e eVar2 = this.h;
                if (eVar2 != null) {
                    eVar2.onWaiting(string);
                }
            }
            return string;
        }
        Log.e("DownloadManager", "SD卡空间不足，无法下载: " + str);
        aib aibVar = aib.getInstance();
        String str4 = aib.d + string;
        of4 of4Var = of4.FAILED;
        aibVar.putInt(str4, of4Var.ordinal());
        fVar.e = of4Var;
        aib.getInstance().putString(aib.e, nhb.toJson(this.f));
        e eVar3 = this.h;
        if (eVar3 != null) {
            eVar3.onError(string, 1, new IOException("SD卡空间不足"));
        }
        return string;
    }

    public synchronized void cancelAll() {
        try {
            Iterator<f> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.d.clear();
            this.e.clear();
            this.c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void download(String str) {
        addDownload(str, bib.a + System.currentTimeMillis() + bib.h);
    }

    public String downloadOfflineBasicResource(String str) {
        return addDownload(str, bib.c + bib.j);
    }

    public String downloadOfflineLanguageResource(String str, String str2) {
        String str3 = bib.c + str + bib.h;
        StringBuilder sb = new StringBuilder();
        sb.append("downloadOfflineLanguageResource: destinationPath ");
        sb.append(str3);
        return addDownload(str2, str3);
    }

    public synchronized int getActiveTaskCount() {
        return this.d.size();
    }

    public List<ce4> getAllDownloadData() {
        ArrayList arrayList = new ArrayList();
        List<f> list = this.f;
        if (list != null) {
            for (f fVar : list) {
                ce4 ce4Var = new ce4();
                ce4Var.setUrl(fVar.b);
                ce4Var.setTaskId(fVar.a);
                ce4Var.setDownloadStatus(fVar.e);
                if ((fVar.e == of4.DOWNLOADING || fVar.e == of4.UNZIPING) && !isExistInActiveTasks(fVar.a)) {
                    ce4Var.setDownloadStatus(of4.NOT_START);
                }
                ce4Var.setProgress(fVar.d);
                arrayList.add(ce4Var);
            }
        }
        return arrayList;
    }

    public synchronized int getWaitingTaskCount() {
        return this.c.size();
    }

    public void init(Context context) {
        if (this.k) {
            return;
        }
        this.i.init(context);
        List list = (List) nhb.fromJson(aib.getInstance().getString(aib.e, ""), new a().getType());
        this.f.clear();
        if (list != null) {
            this.f.addAll(list);
        }
        this.k = true;
    }

    public boolean isExistInActiveTasks(String str) {
        Iterator<f> it = this.d.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().a, str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isExistInActiveTasksByUrl(String str) {
        Iterator<f> it = this.d.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().b, str)) {
                return true;
            }
        }
        return false;
    }

    public void pause(String str) {
        if (this.j) {
            for (f fVar : this.d) {
                if (TextUtils.equals(fVar.a, str)) {
                    this.e.add(fVar);
                    this.d.remove(fVar);
                    fVar.pause();
                    StringBuilder sb = new StringBuilder();
                    sb.append("暂停下载任务: ");
                    sb.append(str);
                    return;
                }
            }
        }
    }

    public void resume(String str) {
        if (this.j) {
            for (f fVar : this.e) {
                if (TextUtils.equals(fVar.a, str)) {
                    this.e.remove(fVar);
                    this.d.add(fVar);
                    fVar.resume();
                    this.a.submit(fVar);
                    StringBuilder sb = new StringBuilder();
                    sb.append("继续下载任务: ");
                    sb.append(str);
                    return;
                }
            }
        }
    }

    public void setDownloadListener(e eVar) {
        this.h = eVar;
        Iterator<f> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().setDownloadListener(this.h);
        }
    }

    private cf4() {
        this.b = new Object();
        this.c = new ConcurrentLinkedQueue();
        this.d = Collections.synchronizedList(new LinkedList());
        this.e = Collections.synchronizedList(new LinkedList());
        this.f = new ArrayList();
        this.a = Executors.newFixedThreadPool(6);
        this.i = aib.getInstance();
    }
}
