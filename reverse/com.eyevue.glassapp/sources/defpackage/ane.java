package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class ane {
    public static final String h = "crash";
    public static final String i = "error";
    public static final int j = 4;
    public static final int k = 8;
    public static final int l = 8192;
    public final u33 a;
    public final j43 b;
    public final bh3 c;
    public final y49 d;
    public final p7h e;
    public final le7 f;
    public final a53 g;

    public ane(u33 u33Var, j43 j43Var, bh3 bh3Var, y49 y49Var, p7h p7hVar, le7 le7Var, a53 a53Var) {
        this.a = u33Var;
        this.b = j43Var;
        this.c = bh3Var;
        this.d = y49Var;
        this.e = p7hVar;
        this.f = le7Var;
        this.g = a53Var;
    }

    private t33.f.d addLogsAndCustomKeysToEvent(t33.f.d dVar, y49 y49Var, p7h p7hVar) {
        return addLogsCustomKeysAndEventKeysToEvent(dVar, y49Var, p7hVar, Collections.emptyMap());
    }

    private t33.f.d addLogsCustomKeysAndEventKeysToEvent(t33.f.d dVar, y49 y49Var, p7h p7hVar, Map<String, String> map) {
        t33.f.d.b builder = dVar.toBuilder();
        String logString = y49Var.getLogString();
        if (logString != null) {
            builder.setLog(t33.f.d.AbstractC0679d.builder().setContent(logString).build());
        } else {
            w59.getLogger().v("No log data to include with this event.");
        }
        List<t33.d> sortedCustomAttributes = getSortedCustomAttributes(p7hVar.getCustomKeys(map));
        List<t33.d> sortedCustomAttributes2 = getSortedCustomAttributes(p7hVar.getInternalKeys());
        if (!sortedCustomAttributes.isEmpty() || !sortedCustomAttributes2.isEmpty()) {
            builder.setApp(dVar.getApp().toBuilder().setCustomAttributes(sortedCustomAttributes).setInternalKeys(sortedCustomAttributes2).build());
        }
        return builder.build();
    }

    private t33.f.d addMetaDataToEvent(t33.f.d dVar, Map<String, String> map) {
        return addRolloutsStateToEvent(addLogsCustomKeysAndEventKeysToEvent(dVar, this.d, this.e, map), this.e);
    }

    private t33.f.d addRolloutsStateToEvent(t33.f.d dVar, p7h p7hVar) {
        List<t33.f.d.e> rolloutsState = p7hVar.getRolloutsState();
        if (rolloutsState.isEmpty()) {
            return dVar;
        }
        t33.f.d.b builder = dVar.toBuilder();
        builder.setRollouts(t33.f.d.AbstractC0680f.builder().setRolloutAssignments(rolloutsState).build());
        return builder.build();
    }

    @smd(api = 30)
    private static t33.a convertApplicationExitInfo(ApplicationExitInfo applicationExitInfo) {
        String strConvertInputStreamToString = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strConvertInputStreamToString = convertInputStreamToString(traceInputStream);
            }
        } catch (IOException e) {
            w59.getLogger().w("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return t33.a.builder().setImportance(applicationExitInfo.getImportance()).setProcessName(applicationExitInfo.getProcessName()).setReasonCode(applicationExitInfo.getReason()).setTimestamp(applicationExitInfo.getTimestamp()).setPid(applicationExitInfo.getPid()).setPss(applicationExitInfo.getPss()).setRss(applicationExitInfo.getRss()).setTraceFile(strConvertInputStreamToString).build();
    }

    @smd(api = 19)
    @mkh
    public static String convertInputStreamToString(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            bufferedInputStream.close();
            throw th4;
        }
    }

    public static ane create(Context context, le7 le7Var, mi5 mi5Var, a30 a30Var, y49 y49Var, p7h p7hVar, ldf ldfVar, poe poeVar, plb plbVar, t23 t23Var, a53 a53Var) {
        return new ane(new u33(context, le7Var, a30Var, ldfVar, poeVar), new j43(mi5Var, poeVar, t23Var), bh3.create(context, poeVar, plbVar), y49Var, p7hVar, le7Var, a53Var);
    }

    private k43 ensureHasFid(k43 k43Var) {
        if (k43Var.getReport().getFirebaseInstallationId() != null && k43Var.getReport().getFirebaseAuthenticationToken() != null) {
            return k43Var;
        }
        kn5 kn5VarFetchTrueFid = this.f.fetchTrueFid(true);
        return k43.create(k43Var.getReport().withFirebaseInstallationId(kn5VarFetchTrueFid.getFid()).withFirebaseAuthenticationToken(kn5VarFetchTrueFid.getAuthToken()), k43Var.getSessionId(), k43Var.getReportFile());
    }

    @smd(api = 30)
    @l1b
    private ApplicationExitInfo findRelevantApplicationExitInfo(String str, List<ApplicationExitInfo> list) {
        long startTimestampMillis = this.b.getStartTimestampMillis(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = he6.a(it.next());
            if (applicationExitInfoA.getTimestamp() < startTimestampMillis) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    @kya
    private static List<t33.d> getSortedCustomAttributes(@kya Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(t33.d.builder().setKey(entry.getKey()).setValue(entry.getValue()).build());
        }
        Collections.sort(arrayList, new Comparator() { // from class: zme
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ane.lambda$getSortedCustomAttributes$1((t33.d) obj, (t33.d) obj2);
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getSortedCustomAttributes$1(t33.d dVar, t33.d dVar2) {
        return dVar.getKey().compareTo(dVar2.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$persistEvent$0(t33.f.d dVar, gy4 gy4Var, boolean z) {
        w59.getLogger().d("disk worker: log non-fatal event to persistence");
        this.b.persistEvent(dVar, gy4Var.getSessionId(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onReportSendComplete(@kya Task<k43> task) {
        if (!task.isSuccessful()) {
            w59.getLogger().w("Crashlytics report could not be enqueued to DataTransport", task.getException());
            return false;
        }
        k43 result = task.getResult();
        w59.getLogger().d("Crashlytics report successfully enqueued to DataTransport: " + result.getSessionId());
        File reportFile = result.getReportFile();
        if (reportFile.delete()) {
            w59.getLogger().d("Deleted report file: " + reportFile.getPath());
            return true;
        }
        w59.getLogger().w("Crashlytics could not delete report file: " + reportFile.getPath());
        return true;
    }

    private void persistEvent(@kya Throwable th, @kya Thread thread, @kya String str, @kya final gy4 gy4Var, boolean z) {
        final boolean zEquals = str.equals("crash");
        final t33.f.d dVarAddMetaDataToEvent = addMetaDataToEvent(this.a.captureEventData(th, thread, str, gy4Var.getTimestamp(), 4, 8, z), gy4Var.getAdditionalCustomKeys());
        if (z) {
            this.b.persistEvent(dVarAddMetaDataToEvent, gy4Var.getSessionId(), zEquals);
        } else {
            this.g.b.submit(new Runnable() { // from class: yme
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$persistEvent$0(dVarAddMetaDataToEvent, gy4Var, zEquals);
                }
            });
        }
    }

    public void finalizeSessionWithNativeEvent(@kya String str, @kya List<wsa> list, t33.a aVar) {
        w59.getLogger().d("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<wsa> it = list.iterator();
        while (it.hasNext()) {
            t33.e.b bVarAsFilePayload = it.next().asFilePayload();
            if (bVarAsFilePayload != null) {
                arrayList.add(bVarAsFilePayload);
            }
        }
        this.b.finalizeSessionWithNativeEvent(str, t33.e.builder().setFiles(Collections.unmodifiableList(arrayList)).build(), aVar);
    }

    public void finalizeSessions(long j2, @l1b String str) {
        this.b.finalizeReports(str, j2);
    }

    public boolean hasReportsToSend() {
        return this.b.hasFinalizedReports();
    }

    public SortedSet<String> listSortedOpenSessionIds() {
        return this.b.getOpenSessionIds();
    }

    public void onBeginSession(@kya String str, long j2) {
        this.b.persistReport(this.a.captureReportData(str, j2));
    }

    public void persistFatalEvent(@kya Throwable th, @kya Thread thread, @kya String str, long j2) {
        w59.getLogger().v("Persisting fatal event for session " + str);
        persistEvent(th, thread, "crash", new gy4(str, j2), true);
    }

    public void persistNonFatalEvent(@kya Throwable th, @kya Thread thread, @kya gy4 gy4Var) {
        w59.getLogger().v("Persisting non-fatal event for session " + gy4Var.getSessionId());
        persistEvent(th, thread, "error", gy4Var, false);
    }

    @smd(api = 30)
    public void persistRelevantAppExitInfoEvent(String str, List<ApplicationExitInfo> list, y49 y49Var, p7h p7hVar) {
        ApplicationExitInfo applicationExitInfoFindRelevantApplicationExitInfo = findRelevantApplicationExitInfo(str, list);
        if (applicationExitInfoFindRelevantApplicationExitInfo == null) {
            w59.getLogger().v("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        t33.f.d dVarCaptureAnrEventData = this.a.captureAnrEventData(convertApplicationExitInfo(applicationExitInfoFindRelevantApplicationExitInfo));
        w59.getLogger().d("Persisting anr for session " + str);
        this.b.persistEvent(addRolloutsStateToEvent(addLogsAndCustomKeysToEvent(dVarCaptureAnrEventData, y49Var, p7hVar), p7hVar), str, true);
    }

    public void removeAllReports() {
        this.b.deleteAllReports();
    }

    public Task<Void> sendReports(@kya Executor executor) {
        return sendReports(executor, null);
    }

    public Task<Void> sendReports(@kya Executor executor, @l1b String str) {
        List<k43> listLoadFinalizedReports = this.b.loadFinalizedReports();
        ArrayList arrayList = new ArrayList();
        for (k43 k43Var : listLoadFinalizedReports) {
            if (str == null || str.equals(k43Var.getSessionId())) {
                arrayList.add(this.c.enqueueReport(ensureHasFid(k43Var), str != null).continueWith(executor, new Continuation() { // from class: xme
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.a.onReportSendComplete(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }
}
