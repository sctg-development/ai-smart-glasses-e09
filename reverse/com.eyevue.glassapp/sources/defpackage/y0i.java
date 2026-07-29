package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public class y0i {
    public static final int f = 8192;
    public static final String g = "ZipExtractor";
    public final File a;
    public final File b;
    public a d;
    public boolean e = false;
    public final Handler c = new Handler(Looper.getMainLooper());

    public interface a {
        void onError(String str);

        void onFinish();

        void onProgress(int i);

        void onStart();
    }

    public y0i(File file, File file2) {
        this.a = file;
        this.b = file2;
    }

    private boolean isPathSafe(File file, String str) {
        try {
            return new File(file, str).getCanonicalPath().startsWith(file.getAbsolutePath());
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$0() {
        this.d.onStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$1() {
        this.d.onError("无法创建目标目录: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$2() {
        this.d.onError("解压被中断: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$3() {
        this.d.onError("无法创建目录");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$4() {
        this.d.onError("无法创建父目录");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$5(int i) {
        this.d.onProgress(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$6() {
        this.d.onFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$7(IOException iOException) {
        this.d.onError("解压失败: " + iOException.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unzip$8() {
        this.d.onError("无法创建父目录");
    }

    @Deprecated
    public void extract() {
        this.e = true;
        try {
            try {
                if (this.d != null) {
                    this.c.post(new Runnable() { // from class: q0i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$extract$0();
                        }
                    });
                }
                if (!this.b.exists() && !this.b.mkdirs()) {
                    Log.e(g, "extract: 无法创建目标目录: " + this.b.getAbsolutePath());
                    if (this.d != null) {
                        this.c.post(new Runnable() { // from class: r0i
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$extract$1();
                            }
                        });
                    }
                    throw new IOException("无法创建目标目录: " + this.b.getAbsolutePath());
                }
                long length = this.a.length();
                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(this.a)));
                try {
                    long j = 0;
                    for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                        if (Thread.currentThread().isInterrupted()) {
                            Log.e(g, "extract: 解压被中断");
                            if (this.d != null) {
                                this.c.post(new Runnable() { // from class: s0i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.lambda$extract$2();
                                    }
                                });
                            }
                            throw new IOException("解压被中断");
                        }
                        File file = new File(this.b, nextEntry.getName());
                        StringBuilder sb = new StringBuilder();
                        sb.append("extract: entry ");
                        sb.append(nextEntry.getName());
                        if (!nextEntry.isDirectory()) {
                            File parentFile = file.getParentFile();
                            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                                Log.e(g, "extract: 无法创建父目录: " + parentFile.getAbsolutePath());
                                if (this.d != null) {
                                    this.c.post(new Runnable() { // from class: u0i
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.a.lambda$extract$4();
                                        }
                                    });
                                }
                                throw new IOException("无法创建父目录: " + parentFile.getAbsolutePath());
                            }
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    bufferedOutputStream.write(bArr, 0, i);
                                    j += (long) i;
                                    final int i2 = (int) ((100 * j) / length);
                                    if (this.d != null) {
                                        this.c.post(new Runnable() { // from class: v0i
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.a.lambda$extract$5(i2);
                                            }
                                        });
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("extract: finish ");
                                sb2.append(file.getAbsolutePath());
                                bufferedOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (!file.exists() && !file.mkdirs()) {
                            Log.e(g, "extract: 无法创建目录: " + file.getAbsolutePath());
                            if (this.d != null) {
                                this.c.post(new Runnable() { // from class: t0i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.lambda$extract$3();
                                    }
                                });
                            }
                            throw new IOException("无法创建目录: " + file.getAbsolutePath());
                        }
                        zipInputStream.closeEntry();
                    }
                    zipInputStream.close();
                    if (this.d != null) {
                        this.c.post(new Runnable() { // from class: w0i
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$extract$6();
                            }
                        });
                    }
                    this.e = false;
                } catch (Throwable th3) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e) {
                Log.e(g, "解压失败: " + e.getMessage(), e);
                if (this.d != null) {
                    this.c.post(new Runnable() { // from class: x0i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$extract$7(e);
                        }
                    });
                }
            }
        } catch (Throwable th5) {
            this.e = false;
            throw th5;
        }
    }

    public boolean isExtracting() {
        return this.e;
    }

    public void setListener(a aVar) {
        this.d = aVar;
    }

    public void unzip() {
        if (!this.b.exists()) {
            this.b.mkdirs();
        }
        File file = this.a;
        if (file == null || !file.exists()) {
            Log.e(g, "unzip: zipFile is null or not exist");
            return;
        }
        try {
            ZipFile zipFile = new ZipFile(this.a);
            try {
                Enumeration<ZipArchiveEntry> entries = zipFile.getEntries();
                while (entries.hasMoreElements()) {
                    ZipArchiveEntry zipArchiveEntryNextElement = entries.nextElement();
                    File file2 = new File(this.b, zipArchiveEntryNextElement.getName());
                    if (!zipArchiveEntryNextElement.isDirectory()) {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                            Log.e(g, "extract: 无法创建父目录: " + parentFile.getAbsolutePath());
                            if (this.d != null) {
                                this.c.post(new Runnable() { // from class: p0i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.lambda$unzip$8();
                                    }
                                });
                            }
                            throw new IOException("无法创建父目录: " + parentFile.getAbsolutePath());
                        }
                        InputStream inputStream = zipFile.getInputStream(zipArchiveEntryNextElement);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        IOUtils.copy(inputStream, fileOutputStream);
                        inputStream.close();
                        fileOutputStream.close();
                        Log.e(g, "unzip: " + e.toString());
                    }
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                }
                zipFile.close();
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            Log.e(g, "unzip: " + e.toString());
        }
    }
}
