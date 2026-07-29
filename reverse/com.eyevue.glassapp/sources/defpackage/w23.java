package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class w23 {
    public static final String A = "com.crashlytics.version-control-info";
    public static final String B = "version-control-info.textproto";
    public static final String C = "META-INF/";
    public static final String t = "fatal";
    public static final String u = "timestamp";
    public static final String v = "_ae";
    public static final String w = ".ae";
    public static final int y = 1;
    public static final String z = "Crashlytics Android SDK/%s";
    public final Context a;
    public final df3 b;
    public final k33 c;
    public final p7h d;
    public final a53 e;
    public final le7 f;
    public final mi5 g;
    public final a30 h;
    public final y49 i;
    public final l33 j;
    public final wn k;
    public final t23 l;
    public final ane m;
    public o43 n;
    public poe o = null;
    public final TaskCompletionSource<Boolean> p = new TaskCompletionSource<>();
    public final TaskCompletionSource<Boolean> q = new TaskCompletionSource<>();
    public final TaskCompletionSource<Void> r = new TaskCompletionSource<>();
    public final AtomicBoolean s = new AtomicBoolean(false);
    public static final FilenameFilter x = new FilenameFilter() { // from class: v23
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return w23.lambda$static$0(file, str);
        }
    };
    public static final Charset D = Charset.forName("UTF-8");

    public class a implements o43.a {
        public a() {
        }

        @Override // o43.a
        public void onUncaughtException(@kya poe poeVar, @kya Thread thread, @kya Throwable th) {
            w23.this.w(poeVar, thread, th);
        }
    }

    public class b implements Callable<Task<Void>> {
        public final /* synthetic */ long a;
        public final /* synthetic */ Throwable b;
        public final /* synthetic */ Thread c;
        public final /* synthetic */ poe d;
        public final /* synthetic */ boolean e;

        public class a implements SuccessContinuation<zne, Void> {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            @kya
            public Task<Void> then(@l1b zne zneVar) throws Exception {
                if (zneVar != null) {
                    return Tasks.whenAll((Task<?>[]) new Task[]{w23.this.logAnalyticsAppExceptionEvents(), w23.this.m.sendReports(w23.this.e.a, b.this.e ? this.a : null)});
                }
                w59.getLogger().w("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }
        }

        public b(long j, Throwable th, Thread thread, poe poeVar, boolean z) {
            this.a = j;
            this.b = th;
            this.c = thread;
            this.d = poeVar;
            this.e = z;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Task<Void> call() throws Exception {
            long timestampSeconds = w23.getTimestampSeconds(this.a);
            String currentSessionId = w23.this.getCurrentSessionId();
            if (currentSessionId == null) {
                w59.getLogger().e("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            w23.this.c.create();
            w23.this.m.persistFatalEvent(this.b, this.c, currentSessionId, timestampSeconds);
            w23.this.doWriteAppExceptionMarker(this.a);
            w23.this.q(this.d);
            w23.this.doOpenSession(new vj1().getSessionId(), Boolean.valueOf(this.e));
            return !w23.this.b.isAutomaticDataCollectionEnabled() ? Tasks.forResult(null) : this.d.getSettingsAsync().onSuccessTask(w23.this.e.a, new a(currentSessionId));
        }
    }

    public class c implements SuccessContinuation<Void, Boolean> {
        public c() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @kya
        public Task<Boolean> then(@l1b Void r1) throws Exception {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    public class d implements SuccessContinuation<Boolean, Void> {
        public final /* synthetic */ Task a;

        public class a implements SuccessContinuation<zne, Void> {
            public a() {
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            @kya
            public Task<Void> then(@l1b zne zneVar) throws Exception {
                if (zneVar == null) {
                    w59.getLogger().w("Received null app settings at app startup. Cannot send cached reports");
                    return Tasks.forResult(null);
                }
                w23.this.logAnalyticsAppExceptionEvents();
                w23.this.m.sendReports(w23.this.e.a);
                w23.this.r.trySetResult(null);
                return Tasks.forResult(null);
            }
        }

        public d(Task task) {
            this.a = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @kya
        public Task<Void> then(@l1b Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                w59.getLogger().d("Sending cached crash reports...");
                w23.this.b.grantDataCollectionPermission(bool.booleanValue());
                return this.a.onSuccessTask(w23.this.e.a, new a());
            }
            w59.getLogger().v("Deleting cached crash reports...");
            w23.deleteFiles(w23.this.z());
            w23.this.m.removeAllReports();
            w23.this.r.trySetResult(null);
            return Tasks.forResult(null);
        }
    }

    public class e implements Callable<Void> {
        public final /* synthetic */ long a;

        public e(long j) {
            this.a = j;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt(w23.t, 1);
            bundle.putLong("timestamp", this.a);
            w23.this.k.logEvent("_ae", bundle);
            return null;
        }
    }

    public w23(Context context, le7 le7Var, df3 df3Var, mi5 mi5Var, k33 k33Var, a30 a30Var, p7h p7hVar, y49 y49Var, ane aneVar, l33 l33Var, wn wnVar, t23 t23Var, a53 a53Var) {
        this.a = context;
        this.f = le7Var;
        this.b = df3Var;
        this.g = mi5Var;
        this.c = k33Var;
        this.h = a30Var;
        this.d = p7hVar;
        this.i = y49Var;
        this.j = l33Var;
        this.k = wnVar;
        this.l = t23Var;
        this.m = aneVar;
        this.e = a53Var;
    }

    private static sgf.a createAppData(le7 le7Var, a30 a30Var) {
        return sgf.a.create(le7Var.getAppIdentifier(), a30Var.f, a30Var.g, le7Var.getInstallIds().getCrashlyticsInstallId(), zy3.determineFrom(a30Var.d).getId(), a30Var.h);
    }

    private static sgf.b createDeviceData(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return sgf.b.create(pc2.getCpuArchitectureInt(), Build.MODEL, Runtime.getRuntime().availableProcessors(), pc2.calculateTotalRamInBytes(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), pc2.isEmulator(), pc2.getDeviceState(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static sgf.c createOsData() {
        return sgf.c.create(Build.VERSION.RELEASE, Build.VERSION.CODENAME, pc2.isRooted());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteFiles(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void doCloseSessions(boolean z2, poe poeVar, boolean z3) {
        String str;
        a53.checkBackgroundThread();
        ArrayList arrayList = new ArrayList(this.m.listSortedOpenSessionIds());
        if (arrayList.size() <= z2) {
            w59.getLogger().v("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z2 ? 1 : 0);
        if (z3 && poeVar.getSettingsSync().b.b) {
            writeApplicationExitInfoEventIfRelevant(str2);
        } else {
            w59.getLogger().v("ANR feature disabled.");
        }
        if (z3 && this.j.hasCrashDataForSession(str2)) {
            finalizePreviousNativeSession(str2);
        }
        if (z2 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.l.setSessionId(null);
            str = null;
        }
        this.m.finalizeSessions(getCurrentTimestampSeconds(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doOpenSession(String str, Boolean bool) {
        long currentTimestampSeconds = getCurrentTimestampSeconds();
        w59.getLogger().d("Opening a new session with ID " + str);
        this.j.prepareNativeSession(str, String.format(Locale.US, z, j33.getVersion()), currentTimestampSeconds, sgf.create(createAppData(this.f, this.h), createOsData(), createDeviceData(this.a)));
        if (bool.booleanValue() && str != null) {
            this.d.setNewSession(str);
        }
        this.i.setCurrentSession(str);
        this.l.setSessionId(str);
        this.m.onBeginSession(str, currentTimestampSeconds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteAppExceptionMarker(long j) {
        try {
            if (this.g.getCommonFile(w + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            w59.getLogger().w("Could not create app exception marker file.", e2);
        }
    }

    private void finalizePreviousNativeSession(String str) {
        w59.getLogger().v("Finalizing native report for session " + str);
        ysa sessionFileProvider = this.j.getSessionFileProvider(str);
        File minidumpFile = sessionFileProvider.getMinidumpFile();
        t33.a applicationExitInto = sessionFileProvider.getApplicationExitInto();
        if (nativeCoreAbsent(str, minidumpFile, applicationExitInto)) {
            w59.getLogger().w("No native core present");
            return;
        }
        long jLastModified = minidumpFile.lastModified();
        y49 y49Var = new y49(this.g, str);
        File nativeSessionDir = this.g.getNativeSessionDir(str);
        if (!nativeSessionDir.isDirectory()) {
            w59.getLogger().w("Couldn't create directory to store native session files, aborting.");
            return;
        }
        doWriteAppExceptionMarker(jLastModified);
        List<wsa> listT = t(sessionFileProvider, str, this.g, y49Var.getBytesForLog());
        xsa.a(nativeSessionDir, listT);
        w59.getLogger().d("CrashlyticsController#finalizePreviousNativeSession");
        this.m.finalizeSessionWithNativeEvent(str, listT, applicationExitInto);
        y49Var.clearLog();
    }

    private static boolean firebaseCrashExists() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public String getCurrentSessionId() {
        SortedSet<String> sortedSetListSortedOpenSessionIds = this.m.listSortedOpenSessionIds();
        if (sortedSetListSortedOpenSessionIds.isEmpty()) {
            return null;
        }
        return sortedSetListSortedOpenSessionIds.first();
    }

    private static long getCurrentTimestampSeconds() {
        return getTimestampSeconds(System.currentTimeMillis());
    }

    private InputStream getResourceAsStream(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        w59.getLogger().w("Couldn't get Class Loader");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getTimestampSeconds(long j) {
        return j / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openSession$1(String str) {
        doOpenSession(str, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(File file, String str) {
        return str.startsWith(w);
    }

    private Task<Void> logAnalyticsAppExceptionEvent(long j) {
        if (firebaseCrashExists()) {
            w59.getLogger().w("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        w59.getLogger().d("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new e(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> logAnalyticsAppExceptionEvents() {
        ArrayList arrayList = new ArrayList();
        for (File file : z()) {
            try {
                arrayList.add(logAnalyticsAppExceptionEvent(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                w59.getLogger().w("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    private static boolean nativeCoreAbsent(String str, File file, t33.a aVar) {
        if (file == null || !file.exists()) {
            w59.getLogger().w("No minidump data found for session " + str);
        }
        if (aVar == null) {
            w59.getLogger().i("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    private static wsa nativeCoreFile(ysa ysaVar) {
        File minidumpFile = ysaVar.getMinidumpFile();
        return (minidumpFile == null || !minidumpFile.exists()) ? new cj1("minidump_file", "minidump", new byte[]{0}) : new kh5("minidump_file", "minidump", minidumpFile);
    }

    private static byte[] readResource(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @kya
    public static List<wsa> t(ysa ysaVar, String str, mi5 mi5Var, byte[] bArr) {
        File sessionFile = mi5Var.getSessionFile(str, p7h.h);
        File sessionFile2 = mi5Var.getSessionFile(str, "keys");
        File sessionFile3 = mi5Var.getSessionFile(str, p7h.k);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cj1("logs_file", "logs", bArr));
        arrayList.add(new kh5("crash_meta_file", "metadata", ysaVar.getMetadataFile()));
        arrayList.add(new kh5("session_meta_file", hoe.b, ysaVar.getSessionFile()));
        arrayList.add(new kh5("app_meta_file", "app", ysaVar.getAppFile()));
        arrayList.add(new kh5("device_meta_file", dr1.w, ysaVar.getDeviceFile()));
        arrayList.add(new kh5("os_meta_file", "os", ysaVar.getOsFile()));
        arrayList.add(nativeCoreFile(ysaVar));
        arrayList.add(new kh5("user_meta_file", "user", sessionFile));
        arrayList.add(new kh5("keys_file", "keys", sessionFile2));
        arrayList.add(new kh5("rollouts_file", "rollouts", sessionFile3));
        return arrayList;
    }

    private Task<Boolean> waitForReportAction() {
        if (this.b.isAutomaticDataCollectionEnabled()) {
            w59.getLogger().d("Automatic data collection is enabled. Allowing upload.");
            this.p.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        w59.getLogger().d("Automatic data collection is disabled.");
        w59.getLogger().v("Notifying that unsent reports are available.");
        this.p.trySetResult(Boolean.TRUE);
        Task<TContinuationResult> taskOnSuccessTask = this.b.waitForAutomaticDataCollectionEnabled().onSuccessTask(new c());
        w59.getLogger().d("Waiting for send/deleteUnsentReports to be called.");
        return n43.race(taskOnSuccessTask, this.q.getTask());
    }

    private void writeApplicationExitInfoEventIfRelevant(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            w59.getLogger().v("ANR feature enabled, but device is API " + i);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.m.persistRelevantAppExitInfoEvent(str, historicalProcessExitReasons, new y49(this.g, str), p7h.loadFromExistingSession(str, this.g, this.e));
        } else {
            w59.getLogger().v("No ApplicationExitInfo available. Session: " + str);
        }
    }

    public void A(Thread thread, Throwable th) {
        poe poeVar = this.o;
        if (poeVar == null) {
            w59.getLogger().w("settingsProvider not set");
        } else {
            x(poeVar, thread, th, true);
        }
    }

    public void B(final String str) {
        this.e.a.submit(new Runnable() { // from class: u23
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$openSession$1(str);
            }
        });
    }

    public void C() {
        try {
            String strV = v();
            if (strV != null) {
                G(A, strV);
                w59.getLogger().i("Saved version control info");
            }
        } catch (IOException e2) {
            w59.getLogger().w("Unable to save version control info", e2);
        }
    }

    public Task<Void> D() {
        this.q.trySetResult(Boolean.TRUE);
        return this.r.getTask();
    }

    public void E(String str, String str2) {
        try {
            this.d.setCustomKey(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && pc2.isAppDebuggable(context)) {
                throw e2;
            }
            w59.getLogger().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void F(Map<String, String> map) {
        this.d.setCustomKeys(map);
    }

    public void G(String str, String str2) {
        try {
            this.d.setInternalKey(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && pc2.isAppDebuggable(context)) {
                throw e2;
            }
            w59.getLogger().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void H(String str) {
        this.d.setUserId(str);
    }

    public void I(Task<zne> task) {
        if (this.m.hasReportsToSend()) {
            w59.getLogger().v("Crash reports are available to be sent.");
            waitForReportAction().onSuccessTask(this.e.a, new d(task));
        } else {
            w59.getLogger().v("No crash reports are available to be sent.");
            this.p.trySetResult(Boolean.FALSE);
        }
    }

    public void J(@kya Thread thread, @kya Throwable th, @kya Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (y()) {
            return;
        }
        long timestampSeconds = getTimestampSeconds(jCurrentTimeMillis);
        String currentSessionId = getCurrentSessionId();
        if (currentSessionId == null) {
            w59.getLogger().w("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.m.persistNonFatalEvent(th, thread, new gy4(currentSessionId, timestampSeconds, map));
        }
    }

    public void K(long j, String str) {
        if (y()) {
            return;
        }
        this.i.writeToLog(j, str);
    }

    @kya
    public Task<Boolean> n() {
        if (this.s.compareAndSet(false, true)) {
            return this.p.getTask();
        }
        w59.getLogger().w("checkForUnsentReports should only be called once per execution.");
        return Tasks.forResult(Boolean.FALSE);
    }

    public Task<Void> o() {
        this.q.trySetResult(Boolean.FALSE);
        return this.r.getTask();
    }

    public boolean p() {
        a53.checkBackgroundThread();
        if (!this.c.isPresent()) {
            String currentSessionId = getCurrentSessionId();
            return currentSessionId != null && this.j.hasCrashDataForSession(currentSessionId);
        }
        w59.getLogger().v("Found previous crash marker.");
        this.c.remove();
        return true;
    }

    public void q(poe poeVar) {
        doCloseSessions(false, poeVar, false);
    }

    public void r(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, poe poeVar) {
        this.o = poeVar;
        B(str);
        o43 o43Var = new o43(new a(), poeVar, uncaughtExceptionHandler, this.j);
        this.n = o43Var;
        Thread.setDefaultUncaughtExceptionHandler(o43Var);
    }

    public boolean s(poe poeVar) {
        a53.checkBackgroundThread();
        if (y()) {
            w59.getLogger().w("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        w59.getLogger().v("Finalizing previously open sessions.");
        try {
            doCloseSessions(true, poeVar, true);
            w59.getLogger().v("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            w59.getLogger().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }

    public p7h u() {
        return this.d;
    }

    public String v() throws IOException {
        String versionControlInfo = pc2.getVersionControlInfo(this.a);
        if (versionControlInfo != null) {
            w59.getLogger().d("Read version control info from string resource");
            return Base64.encodeToString(versionControlInfo.getBytes(D), 0);
        }
        InputStream resourceAsStream = getResourceAsStream("META-INF/version-control-info.textproto");
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            w59.getLogger().i("No version control information found");
            return null;
        }
        try {
            w59.getLogger().d("Read version control info from file");
            String strEncodeToString = Base64.encodeToString(readResource(resourceAsStream), 0);
            resourceAsStream.close();
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                resourceAsStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void w(@kya poe poeVar, @kya Thread thread, @kya Throwable th) {
        x(poeVar, thread, th, false);
    }

    public synchronized void x(@kya poe poeVar, @kya Thread thread, @kya Throwable th, boolean z2) {
        try {
            w59.getLogger().d("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            if (!z2) {
                o23.notifyCrashOccurred();
            }
            Task taskSubmitTask = this.e.a.submitTask(new b(System.currentTimeMillis(), th, thread, poeVar, z2));
            if (!z2) {
                try {
                    i9h.awaitEvenIfOnMainThread(taskSubmitTask);
                } catch (TimeoutException unused) {
                    w59.getLogger().e("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e2) {
                    w59.getLogger().e("Error handling uncaught exception", e2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean y() {
        o43 o43Var = this.n;
        return o43Var != null && o43Var.a();
    }

    public List<File> z() {
        return this.g.getCommonFiles(x);
    }
}
