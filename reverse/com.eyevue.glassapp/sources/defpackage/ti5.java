package defpackage;

import android.content.Context;
import android.os.Environment;
import android.os.MemoryFile;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class ti5 {
    public static String a = "";
    public static final String b = "wav";
    public static final String c = "pcm";
    public static final String d = "msc";
    public static final String e = "res";
    public static final String f = ".jet";

    public static String codeString(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            int i = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
            if (i == 4094) {
                return "Unicode";
            }
            if (i != 61371) {
                return i != 65279 ? "GBK" : "YTF-16BE";
            }
            return "UTF-8";
        } catch (FileNotFoundException | IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void copyAssetsFile(Context context, String str, String str2) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                makeDir(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str2, false);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            inputStreamOpen.close();
                            fileOutputStream2.close();
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean formatPcm(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || c.equals(str)) {
            return true;
        }
        if (b.equals(str)) {
            return pcm2Wav(str2, i);
        }
        p59.e("format not supported");
        return false;
    }

    public static String getResFilePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + "";
        }
        String absolutePath = ("mounted".equals(Environment.getExternalStorageState()) ? Environment.getExternalStorageDirectory() : context.getFilesDir()).getAbsolutePath();
        if (!absolutePath.endsWith(rc4.b)) {
            absolutePath = absolutePath + rc4.b;
        }
        String str2 = (absolutePath + "msc/") + "res/";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str3 = str2 + str;
        if (str3.endsWith(f)) {
            return str3;
        }
        return str3 + f;
    }

    public static String getUserPath(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith(rc4.b)) {
            absolutePath = absolutePath + rc4.b;
        }
        String str = absolutePath + "msclib/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        a = str;
        return str;
    }

    public static void makeDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!str.endsWith(rc4.b)) {
            file = file.getParentFile();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static boolean pcm2Wav(String str, int i) {
        try {
            r2i r2iVar = new r2i(new File(str), i);
            r2iVar.c();
            r2iVar.a();
            return true;
        } catch (IOException e2) {
            p59.e(e2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] readFile(String str) throws Throwable {
        Exception e2;
        byte[] bArr;
        FileInputStream fileInputStream;
        Throwable th;
        IOException e3;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        FileInputStream fileInputStream3 = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                bArr2 = new byte[fileInputStream.available()];
                fileInputStream.read(bArr2);
                try {
                    fileInputStream.close();
                    return bArr2;
                } catch (IOException e4) {
                    e3 = e4;
                    p59.e(e3);
                    return bArr2;
                }
            } catch (Exception e5) {
                e2 = e5;
                byte[] bArr3 = bArr2;
                fileInputStream3 = fileInputStream;
                bArr = bArr3;
                p59.e(e2);
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                    } catch (IOException e6) {
                        bArr2 = bArr;
                        e3 = e6;
                        p59.e(e3);
                        return bArr2;
                    }
                }
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                fileInputStream2 = fileInputStream;
                th = th3;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e7) {
                        p59.e(e7);
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            e2 = e8;
            bArr = null;
        } catch (Throwable th4) {
            th = th4;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
        try {
            p59.e(e2);
            if (fileInputStream3 != null) {
                fileInputStream3.close();
            }
            return bArr;
        } catch (Throwable th5) {
            FileInputStream fileInputStream4 = fileInputStream3;
            th = th5;
            fileInputStream = fileInputStream4;
            Throwable th6 = th;
            fileInputStream2 = fileInputStream;
            th = th6;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static byte[] readFileFromAssets(Context context, String str) throws Throwable {
        ?? r2;
        IOException e2;
        ?? r0 = 0;
        r0 = 0;
        ?? r1 = 0;
        try {
            try {
                ?? Open = context.getAssets().open(str);
                try {
                    r0 = new byte[Open.available()];
                    Open.read(r0);
                    try {
                        Open.close();
                        r0 = r0;
                    } catch (IOException e3) {
                        e2 = e3;
                        p59.e(e2);
                    }
                } catch (Exception e4) {
                    e = e4;
                    ?? r3 = r0;
                    r1 = Open;
                    r2 = r3;
                    p59.e(e);
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e5) {
                            r0 = r2;
                            e2 = e5;
                            p59.e(e2);
                        }
                    }
                    r0 = r2;
                } catch (Throwable th) {
                    th = th;
                    r0 = Open;
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException e6) {
                            p59.e(e6);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
            r2 = 0;
        }
        return r0;
    }

    public static boolean saveFile(MemoryFile memoryFile, long j, String str) throws Throwable {
        boolean z = false;
        if (memoryFile == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    deleteFile(str);
                    makeDir(str);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        byte[] bArr = new byte[65536];
                        int i = 0;
                        while (true) {
                            long j2 = i;
                            if (j2 >= j) {
                                break;
                            }
                            long j3 = j - j2;
                            if (j3 > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                j3 = 65536;
                            }
                            int i2 = (int) j3;
                            memoryFile.readBytes(bArr, i, 0, i2);
                            fileOutputStream2.write(bArr, 0, i2);
                            i += i2;
                        }
                        z = true;
                        fileOutputStream2.close();
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        p59.e(e);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return z;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception e3) {
                e = e3;
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean saveFile(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                makeDir(str);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    Iterator<byte[]> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        fileOutputStream2.write(it.next());
                    }
                    fileOutputStream2.close();
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    p59.e(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            p59.e(e3);
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            p59.e(e4);
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003c A[Catch: Exception -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003f, blocks: (B:23:0x0031, B:29:0x003c), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static boolean saveFile(byte[] bArr, String str, boolean z, int i) throws Throwable {
        Throwable th;
        Exception e2;
        RandomAccessFile randomAccessFile = null;
        try {
            if (!z) {
                try {
                    try {
                        deleteFile(str);
                    } catch (Exception e3) {
                        e2 = e3;
                        p59.e(e2);
                        bArr = 0;
                        bArr = 0;
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return bArr;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            }
            makeDir(str);
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
            try {
                if (z) {
                    randomAccessFile2.seek(i < 0 ? randomAccessFile2.length() : i);
                } else {
                    randomAccessFile2.setLength(0L);
                }
                randomAccessFile2.write(bArr);
                bArr = 1;
                randomAccessFile2.close();
            } catch (Exception e4) {
                e2 = e4;
                randomAccessFile = randomAccessFile2;
                p59.e(e2);
                bArr = 0;
                bArr = 0;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
        return bArr;
    }
}
