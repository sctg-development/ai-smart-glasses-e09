package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class u33 {
    public static final Map<String, Integer> g;
    public static final String h;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 3;
    public static final String l = "0";
    public final Context a;
    public final le7 b;
    public final a30 c;
    public final ldf d;
    public final poe e;
    public final evc f = evc.a;

    static {
        HashMap map = new HashMap();
        g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        h = String.format(Locale.US, w23.z, "20.0.3");
    }

    public u33(Context context, le7 le7Var, a30 a30Var, ldf ldfVar, poe poeVar) {
        this.a = context;
        this.b = le7Var;
        this.c = a30Var;
        this.d = ldfVar;
        this.e = poeVar;
    }

    private t33.a addBuildIdInfo(t33.a aVar) {
        List<t33.a.AbstractC0664a> listUnmodifiableList;
        if (!this.e.getSettingsSync().b.c || this.c.c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (ye1 ye1Var : this.c.c) {
                arrayList.add(t33.a.AbstractC0664a.builder().setLibraryName(ye1Var.getLibraryName()).setArch(ye1Var.getArch()).setBuildId(ye1Var.getBuildId()).build());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return t33.a.builder().setImportance(aVar.getImportance()).setProcessName(aVar.getProcessName()).setReasonCode(aVar.getReasonCode()).setTimestamp(aVar.getTimestamp()).setPid(aVar.getPid()).setPss(aVar.getPss()).setRss(aVar.getRss()).setTraceFile(aVar.getTraceFile()).setBuildIdMappingForArch(listUnmodifiableList).build();
    }

    private t33.c buildReportData() {
        return t33.builder().setSdkVersion("20.0.3").setGmpAppId(this.c.a).setInstallationUuid(this.b.getInstallIds().getCrashlyticsInstallId()).setFirebaseInstallationId(this.b.getInstallIds().getFirebaseInstallationId()).setFirebaseAuthenticationToken(this.b.getInstallIds().getFirebaseAuthenticationToken()).setBuildVersion(this.c.f).setDisplayVersion(this.c.g).setPlatform(4);
    }

    private static long ensureNonNegative(long j2) {
        if (j2 > 0) {
            return j2;
        }
        return 0L;
    }

    private static int getDeviceArchitecture() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private t33.f.d.a.b.AbstractC0669a populateBinaryImageData() {
        return t33.f.d.a.b.AbstractC0669a.builder().setBaseAddress(0L).setSize(0L).setName(this.c.e).setUuid(this.c.b).build();
    }

    private List<t33.f.d.a.b.AbstractC0669a> populateBinaryImagesList() {
        return Collections.singletonList(populateBinaryImageData());
    }

    private t33.f.d.a populateEventApplicationData(int i2, jsg jsgVar, Thread thread, int i3, int i4, boolean z) {
        Boolean boolValueOf;
        t33.f.d.a.c currentProcessDetails = this.f.getCurrentProcessDetails(this.a);
        if (currentProcessDetails.getImportance() > 0) {
            boolValueOf = Boolean.valueOf(currentProcessDetails.getImportance() != 100);
        } else {
            boolValueOf = null;
        }
        return t33.f.d.a.builder().setBackground(boolValueOf).setCurrentProcessDetails(currentProcessDetails).setAppProcessDetails(this.f.getAppProcessDetails(this.a)).setUiOrientation(i2).setExecution(populateExecutionData(jsgVar, thread, i3, i4, z)).build();
    }

    private t33.f.d.c populateEventDeviceData(int i2) {
        cv0 cv0Var = cv0.get(this.a);
        Float batteryLevel = cv0Var.getBatteryLevel();
        Double dValueOf = batteryLevel != null ? Double.valueOf(batteryLevel.doubleValue()) : null;
        int batteryVelocity = cv0Var.getBatteryVelocity();
        boolean proximitySensorEnabled = pc2.getProximitySensorEnabled(this.a);
        return t33.f.d.c.builder().setBatteryLevel(dValueOf).setBatteryVelocity(batteryVelocity).setProximityOn(proximitySensorEnabled).setOrientation(i2).setRamUsed(ensureNonNegative(pc2.calculateTotalRamInBytes(this.a) - pc2.calculateFreeRamInBytes(this.a))).setDiskUsed(pc2.calculateUsedDiskSpaceInBytes(Environment.getDataDirectory().getPath())).build();
    }

    private t33.f.d.a.b.c populateExceptionData(jsg jsgVar, int i2, int i3) {
        return populateExceptionData(jsgVar, i2, i3, 0);
    }

    private t33.f.d.a.b populateExecutionData(jsg jsgVar, Thread thread, int i2, int i3, boolean z) {
        return t33.f.d.a.b.builder().setThreads(populateThreadsList(jsgVar, thread, i2, z)).setException(populateExceptionData(jsgVar, i2, i3)).setSignal(populateSignalData()).setBinaries(populateBinaryImagesList()).build();
    }

    private t33.f.d.a.b.e.AbstractC0676b populateFrameData(StackTraceElement stackTraceElement, t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a abstractC0677a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0677a.setPc(jMax).setSymbol(str).setFile(fileName).setOffset(lineNumber).build();
    }

    private List<t33.f.d.a.b.e.AbstractC0676b> populateFramesList(StackTraceElement[] stackTraceElementArr, int i2) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(populateFrameData(stackTraceElement, t33.f.d.a.b.e.AbstractC0676b.builder().setImportance(i2)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private t33.f.a populateSessionApplicationData() {
        return t33.f.a.builder().setIdentifier(this.b.getAppIdentifier()).setVersion(this.c.f).setDisplayVersion(this.c.g).setInstallationUuid(this.b.getInstallIds().getCrashlyticsInstallId()).setDevelopmentPlatform(this.c.h.getDevelopmentPlatform()).setDevelopmentPlatformVersion(this.c.h.getDevelopmentPlatformVersion()).build();
    }

    private t33.f populateSessionData(String str, long j2) {
        return t33.f.builder().setStartedAt(j2).setIdentifier(str).setGenerator(h).setApp(populateSessionApplicationData()).setOs(populateSessionOperatingSystemData()).setDevice(populateSessionDeviceData()).setGeneratorType(3).build();
    }

    private t33.f.c populateSessionDeviceData() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int deviceArchitecture = getDeviceArchitecture();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jCalculateTotalRamInBytes = pc2.calculateTotalRamInBytes(this.a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zIsEmulator = pc2.isEmulator();
        int deviceState = pc2.getDeviceState();
        String str = Build.MANUFACTURER;
        return t33.f.c.builder().setArch(deviceArchitecture).setModel(Build.MODEL).setCores(iAvailableProcessors).setRam(jCalculateTotalRamInBytes).setDiskSpace(blockCount).setSimulator(zIsEmulator).setState(deviceState).setManufacturer(str).setModelClass(Build.PRODUCT).build();
    }

    private t33.f.e populateSessionOperatingSystemData() {
        return t33.f.e.builder().setPlatform(3).setVersion(Build.VERSION.RELEASE).setBuildVersion(Build.VERSION.CODENAME).setJailbroken(pc2.isRooted()).build();
    }

    private t33.f.d.a.b.AbstractC0673d populateSignalData() {
        return t33.f.d.a.b.AbstractC0673d.builder().setName(l).setCode(l).setAddress(0L).build();
    }

    private t33.f.d.a.b.e populateThreadData(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return populateThreadData(thread, stackTraceElementArr, 0);
    }

    private List<t33.f.d.a.b.e> populateThreadsList(jsg jsgVar, Thread thread, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(populateThreadData(thread, jsgVar.c, i2));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(populateThreadData(key, this.d.getTrimmedStackTrace(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private t33.f.d.a.c processDetailsFromApplicationExitInfo(t33.a aVar) {
        return this.f.buildProcessDetails(aVar.getProcessName(), aVar.getPid(), aVar.getImportance());
    }

    public t33.f.d captureAnrEventData(t33.a aVar) {
        int i2 = this.a.getResources().getConfiguration().orientation;
        return t33.f.d.builder().setType("anr").setTimestamp(aVar.getTimestamp()).setApp(populateEventApplicationData(i2, addBuildIdInfo(aVar))).setDevice(populateEventDeviceData(i2)).build();
    }

    public t33.f.d captureEventData(Throwable th, Thread thread, String str, long j2, int i2, int i3, boolean z) {
        int i4 = this.a.getResources().getConfiguration().orientation;
        return t33.f.d.builder().setType(str).setTimestamp(j2).setApp(populateEventApplicationData(i4, jsg.makeTrimmedThrowableData(th, this.d), thread, i2, i3, z)).setDevice(populateEventDeviceData(i4)).build();
    }

    public t33 captureReportData(String str, long j2) {
        return buildReportData().setSession(populateSessionData(str, j2)).build();
    }

    private t33.f.d.a.b.c populateExceptionData(jsg jsgVar, int i2, int i3, int i4) {
        String str = jsgVar.b;
        String str2 = jsgVar.a;
        StackTraceElement[] stackTraceElementArr = jsgVar.c;
        int i5 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        jsg jsgVar2 = jsgVar.d;
        if (i4 >= i3) {
            jsg jsgVar3 = jsgVar2;
            while (jsgVar3 != null) {
                jsgVar3 = jsgVar3.d;
                i5++;
            }
        }
        t33.f.d.a.b.c.AbstractC0672a overflowCount = t33.f.d.a.b.c.builder().setType(str).setReason(str2).setFrames(populateFramesList(stackTraceElementArr, i2)).setOverflowCount(i5);
        if (jsgVar2 != null && i5 == 0) {
            overflowCount.setCausedBy(populateExceptionData(jsgVar2, i2, i3, i4 + 1));
        }
        return overflowCount.build();
    }

    private t33.f.d.a.b.e populateThreadData(Thread thread, StackTraceElement[] stackTraceElementArr, int i2) {
        return t33.f.d.a.b.e.builder().setName(thread.getName()).setImportance(i2).setFrames(populateFramesList(stackTraceElementArr, i2)).build();
    }

    private t33.f.d.a.b populateExecutionData(t33.a aVar) {
        return t33.f.d.a.b.builder().setAppExitInfo(aVar).setSignal(populateSignalData()).setBinaries(populateBinaryImagesList()).build();
    }

    private t33.f.d.a populateEventApplicationData(int i2, t33.a aVar) {
        return t33.f.d.a.builder().setBackground(Boolean.valueOf(aVar.getImportance() != 100)).setCurrentProcessDetails(processDetailsFromApplicationExitInfo(aVar)).setUiOrientation(i2).setExecution(populateExecutionData(aVar)).build();
    }
}
