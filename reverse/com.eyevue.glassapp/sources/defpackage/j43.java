package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class j43 {
    public static final int f = 8;
    public static final String g = "report";
    public static final String h = "start-time";
    public static final String i = "event";
    public static final int j = 10;
    public static final String k = "%010d";
    public static final String m = "_";
    public static final String n = "";
    public final AtomicInteger a = new AtomicInteger(0);
    public final mi5 b;
    public final poe c;
    public final t23 d;
    public static final Charset e = Charset.forName("UTF-8");
    public static final int l = 15;
    public static final e43 o = new e43();
    public static final Comparator<? super File> p = new Comparator() { // from class: f43
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j43.lambda$static$0((File) obj, (File) obj2);
        }
    };
    public static final FilenameFilter q = new FilenameFilter() { // from class: g43
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return j43.lambda$static$1(file, str);
        }
    };

    public j43(mi5 mi5Var, poe poeVar, t23 t23Var) {
        this.b = mi5Var;
        this.c = poeVar;
        this.d = t23Var;
    }

    private SortedSet<String> capAndGetOpenSessions(@l1b String str) {
        this.b.cleanupPreviousFileSystems();
        SortedSet<String> openSessionIds = getOpenSessionIds();
        if (str != null) {
            openSessionIds.remove(str);
        }
        if (openSessionIds.size() <= 8) {
            return openSessionIds;
        }
        while (openSessionIds.size() > 8) {
            String strLast = openSessionIds.last();
            w59.getLogger().d("Removing session over cap: " + strLast);
            this.b.deleteSessionFiles(strLast);
            openSessionIds.remove(strLast);
        }
        return openSessionIds;
    }

    private static int capFilesCount(List<File> list, int i2) {
        int size = list.size();
        for (File file : list) {
            if (size <= i2) {
                return size;
            }
            mi5.b(file);
            size--;
        }
        return size;
    }

    private void capFinalizedReports() {
        int i2 = this.c.getSettingsSync().a.b;
        List<File> allFinalizedReportFiles = getAllFinalizedReportFiles();
        int size = allFinalizedReportFiles.size();
        if (size <= i2) {
            return;
        }
        Iterator<File> it = allFinalizedReportFiles.subList(i2, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static long convertTimestampFromSecondsToMs(long j2) {
        return j2 * 1000;
    }

    private void deleteFiles(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    @kya
    private static String generateEventFilename(int i2, boolean z) {
        return "event" + String.format(Locale.US, k, Integer.valueOf(i2)) + (z ? m : "");
    }

    private List<File> getAllFinalizedReportFiles() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.getPriorityReports());
        arrayList.addAll(this.b.getNativeReports());
        Comparator<? super File> comparator = p;
        Collections.sort(arrayList, comparator);
        List<File> reports = this.b.getReports();
        Collections.sort(reports, comparator);
        arrayList.addAll(reports);
        return arrayList;
    }

    @kya
    private static String getEventNameWithoutPriority(@kya String str) {
        return str.substring(0, l);
    }

    private static boolean isHighPriorityEventFile(@kya String str) {
        return str.startsWith("event") && str.endsWith(m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNormalPriorityEventFile(@kya File file, @kya String str) {
        return str.startsWith("event") && !str.endsWith(m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$1(File file, String str) {
        return str.startsWith("event");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int oldestEventFileFirst(@kya File file, @kya File file2) {
        return getEventNameWithoutPriority(file.getName()).compareTo(getEventNameWithoutPriority(file2.getName()));
    }

    @kya
    private static String readTextFile(@kya File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void synthesizeNativeReportFile(@kya File file, @kya t33.e eVar, @kya String str, t33.a aVar) {
        String appQualitySessionId = this.d.getAppQualitySessionId(str);
        try {
            e43 e43Var = o;
            writeTextFile(this.b.getNativeReport(str), e43Var.reportToJson(e43Var.reportFromJson(readTextFile(file)).withNdkPayload(eVar).withApplicationExitInfo(aVar).withAppQualitySessionId(appQualitySessionId)));
        } catch (IOException e2) {
            w59.getLogger().w("Could not synthesize final native report file for " + file, e2);
        }
    }

    private void synthesizeReport(String str, long j2) {
        boolean z;
        List<File> sessionFiles = this.b.getSessionFiles(str, q);
        if (sessionFiles.isEmpty()) {
            w59.getLogger().v("Session " + str + " has no events.");
            return;
        }
        Collections.sort(sessionFiles);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = sessionFiles.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(o.eventFromJson(readTextFile(next)));
                    if (z || isHighPriorityEventFile(next.getName())) {
                        z = true;
                    }
                } catch (IOException e2) {
                    w59.getLogger().w("Could not add event to report for " + next, e2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            synthesizeReportFile(this.b.getSessionFile(str, g), arrayList, j2, z, p7h.readUserId(str, this.b), this.d.getAppQualitySessionId(str));
        } else {
            w59.getLogger().w("Could not parse event files for session " + str);
        }
    }

    private void synthesizeReportFile(@kya File file, @kya List<t33.f.d> list, long j2, boolean z, @l1b String str, @l1b String str2) {
        try {
            e43 e43Var = o;
            t33 t33VarWithEvents = e43Var.reportFromJson(readTextFile(file)).withSessionEndFields(j2, z, str).withAppQualitySessionId(str2).withEvents(list);
            t33.f session = t33VarWithEvents.getSession();
            if (session == null) {
                return;
            }
            w59.getLogger().d("appQualitySessionId: " + str2);
            writeTextFile(z ? this.b.getPriorityReport(session.getIdentifier()) : this.b.getReport(session.getIdentifier()), e43Var.reportToJson(t33VarWithEvents));
        } catch (IOException e2) {
            w59.getLogger().w("Could not synthesize final report file for " + file, e2);
        }
    }

    private int trimEvents(String str, int i2) {
        List<File> sessionFiles = this.b.getSessionFiles(str, new FilenameFilter() { // from class: h43
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return j43.isNormalPriorityEventFile(file, str2);
            }
        });
        Collections.sort(sessionFiles, new Comparator() { // from class: i43
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return j43.oldestEventFileFirst((File) obj, (File) obj2);
            }
        });
        return capFilesCount(sessionFiles, i2);
    }

    private static void writeTextFile(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void deleteAllReports() {
        deleteFiles(this.b.getReports());
        deleteFiles(this.b.getPriorityReports());
        deleteFiles(this.b.getNativeReports());
    }

    public void finalizeReports(@l1b String str, long j2) {
        for (String str2 : capAndGetOpenSessions(str)) {
            w59.getLogger().v("Finalizing report for session " + str2);
            synthesizeReport(str2, j2);
            this.b.deleteSessionFiles(str2);
        }
        capFinalizedReports();
    }

    public void finalizeSessionWithNativeEvent(String str, t33.e eVar, t33.a aVar) {
        File sessionFile = this.b.getSessionFile(str, g);
        w59.getLogger().d("Writing native session report for " + str + " to file: " + sessionFile);
        synthesizeNativeReportFile(sessionFile, eVar, str, aVar);
    }

    public SortedSet<String> getOpenSessionIds() {
        return new TreeSet(this.b.getAllOpenSessionIds()).descendingSet();
    }

    public long getStartTimestampMillis(String str) {
        return this.b.getSessionFile(str, "start-time").lastModified();
    }

    public boolean hasFinalizedReports() {
        return (this.b.getReports().isEmpty() && this.b.getPriorityReports().isEmpty() && this.b.getNativeReports().isEmpty()) ? false : true;
    }

    @kya
    public List<k43> loadFinalizedReports() {
        List<File> allFinalizedReportFiles = getAllFinalizedReportFiles();
        ArrayList arrayList = new ArrayList();
        for (File file : allFinalizedReportFiles) {
            try {
                arrayList.add(k43.create(o.reportFromJson(readTextFile(file)), file.getName(), file));
            } catch (IOException e2) {
                w59.getLogger().w("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void persistEvent(@kya t33.f.d dVar, @kya String str) {
        persistEvent(dVar, str, false);
    }

    public void persistReport(@kya t33 t33Var) {
        t33.f session = t33Var.getSession();
        if (session == null) {
            w59.getLogger().d("Could not get session for report");
            return;
        }
        String identifier = session.getIdentifier();
        try {
            writeTextFile(this.b.getSessionFile(identifier, g), o.reportToJson(t33Var));
            writeTextFile(this.b.getSessionFile(identifier, "start-time"), "", session.getStartedAt());
        } catch (IOException e2) {
            w59.getLogger().d("Could not persist report for session " + identifier, e2);
        }
    }

    public void persistEvent(@kya t33.f.d dVar, @kya String str, boolean z) {
        int i2 = this.c.getSettingsSync().a.a;
        try {
            writeTextFile(this.b.getSessionFile(str, generateEventFilename(this.a.getAndIncrement(), z)), o.eventToJson(dVar));
        } catch (IOException e2) {
            w59.getLogger().w("Could not persist event for session " + str, e2);
        }
        trimEvents(str, i2);
    }

    private static void writeTextFile(File file, String str, long j2) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(convertTimestampFromSecondsToMs(j2));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
