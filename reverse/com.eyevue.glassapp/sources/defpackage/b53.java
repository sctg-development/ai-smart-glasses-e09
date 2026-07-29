package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class b53 {
    public static final Charset d = Charset.forName("UTF-8");
    public static final String e = "start-time";
    public static final String f = "session.json";
    public static final String g = "app.json";
    public static final String h = "device.json";
    public static final String i = "os.json";
    public final Context a;
    public final ssa b;
    public final mi5 c;

    public b53(Context context, ssa ssaVar, mi5 mi5Var) {
        this.a = context;
        this.b = ssaVar;
        this.c = mi5Var;
    }

    @smd(api = 31)
    private static t33.a convertApplicationExitInfoToModel(ApplicationExitInfo applicationExitInfo) {
        return t33.a.builder().setImportance(applicationExitInfo.getImportance()).setProcessName(applicationExitInfo.getProcessName()).setReasonCode(applicationExitInfo.getReason()).setTimestamp(applicationExitInfo.getTimestamp()).setPid(applicationExitInfo.getPid()).setPss(applicationExitInfo.getPss()).setRss(applicationExitInfo.getRss()).setTraceFile(getTraceFileFromApplicationExitInfo(applicationExitInfo)).build();
    }

    @smd(api = 31)
    @mkh
    public static String convertInputStreamToString(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return zipAndEncode(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    private t33.a getApplicationExitInfo(String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return getNativeCrashApplicationExitInfo(str);
        }
        return null;
    }

    private fme.c getNativeCore(String str, File file) {
        return new fme.c(getSingleFileWithExtension(file, ".dmp"), getApplicationExitInfo(str));
    }

    @smd(api = 31)
    private t33.a getNativeCrashApplicationExitInfo(String str) {
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        File sessionFile = this.c.getSessionFile(str, "start-time");
        return getRelevantApplicationExitInfo(sessionFile == null ? System.currentTimeMillis() : sessionFile.lastModified(), historicalProcessExitReasons);
    }

    @smd(api = 31)
    private t33.a getRelevantApplicationExitInfo(long j, List<ApplicationExitInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = he6.a(it.next());
            if (applicationExitInfoA.getReason() == 5 && applicationExitInfoA.getTimestamp() >= j) {
                arrayList.add(applicationExitInfoA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return convertApplicationExitInfoToModel(he6.a(arrayList.get(0)));
    }

    @l1b
    private static File getSingleFileWithExtension(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    @smd(api = 31)
    private static String getTraceFileFromApplicationExitInfo(ApplicationExitInfo applicationExitInfo) {
        try {
            return convertInputStreamToString(applicationExitInfo.getTraceInputStream());
        } catch (IOException unused) {
            w59.getLogger().w("Failed to get input stream from ApplicationExitInfo");
            return null;
        }
    }

    private static void writeSessionJsonFile(mi5 mi5Var, String str, String str2, String str3) throws Throwable {
        writeTextFile(new File(mi5Var.getNativeSessionDir(str), str3), str2);
    }

    private static void writeTextFile(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
            try {
                bufferedWriter2.write(str);
                pc2.closeOrLog(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                pc2.closeOrLog(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                pc2.closeOrLog(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @smd(api = 31)
    private static String zipAndEncode(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.finish();
                String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                return strEncodeToString;
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @kya
    public fme getFilesForSession(String str) {
        File nativeSessionDir = this.c.getNativeSessionDir(str);
        File file = new File(nativeSessionDir, "pending");
        w59.getLogger().v("Minidump directory: " + file.getAbsolutePath());
        File singleFileWithExtension = getSingleFileWithExtension(file, ".dmp");
        w59 logger = w59.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append("Minidump file ");
        sb.append((singleFileWithExtension == null || !singleFileWithExtension.exists()) ? "does not exist" : "exists");
        logger.v(sb.toString());
        fme.b bVar = new fme.b();
        if (nativeSessionDir != null && nativeSessionDir.exists() && file.exists()) {
            bVar.m(getNativeCore(str, file)).l(getSingleFileWithExtension(nativeSessionDir, ".device_info")).o(new File(nativeSessionDir, f)).h(new File(nativeSessionDir, g)).k(new File(nativeSessionDir, h)).n(new File(nativeSessionDir, i));
        }
        return bVar.j();
    }

    public boolean hasCrashDataForSession(String str) {
        fme.c cVar = getFilesForSession(str).a;
        return cVar != null && cVar.a();
    }

    public boolean initialize(String str, String str2, long j, sgf sgfVar) throws Throwable {
        File nativeSessionDir = this.c.getNativeSessionDir(str);
        if (nativeSessionDir == null) {
            return false;
        }
        try {
            if (!this.b.initialize(nativeSessionDir.getCanonicalPath(), this.a.getAssets())) {
                return false;
            }
            writeBeginSession(str, str2, j);
            writeSessionApp(str, sgfVar.appData());
            writeSessionOs(str, sgfVar.osData());
            writeSessionDevice(str, sgfVar.deviceData());
            return true;
        } catch (IOException e2) {
            w59.getLogger().e("Error initializing Crashlytics NDK", e2);
            return false;
        }
    }

    public void writeBeginSession(String str, String str2, long j) throws Throwable {
        writeSessionJsonFile(this.c, str, nme.a(str, str2, j), f);
    }

    public void writeSessionApp(String str, sgf.a aVar) throws Throwable {
        writeSessionJsonFile(this.c, str, nme.b(aVar.appIdentifier(), aVar.versionCode(), aVar.versionName(), aVar.installUuid(), aVar.deliveryMechanism(), aVar.developmentPlatformProvider().getDevelopmentPlatform(), aVar.developmentPlatformProvider().getDevelopmentPlatformVersion()), g);
    }

    public void writeSessionDevice(String str, sgf.b bVar) throws Throwable {
        writeSessionJsonFile(this.c, str, nme.c(bVar.arch(), bVar.model(), bVar.availableProcessors(), bVar.totalRam(), bVar.diskSpace(), bVar.isEmulator(), bVar.state(), bVar.manufacturer(), bVar.modelClass()), h);
    }

    public void writeSessionOs(String str, sgf.c cVar) throws Throwable {
        writeSessionJsonFile(this.c, str, nme.d(cVar.osRelease(), cVar.osCodeName(), cVar.isRooted()), i);
    }
}
