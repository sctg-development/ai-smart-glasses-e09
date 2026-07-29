package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class mi5 {
    public static final String h = ".com.google.firebase.crashlytics.files.v1";
    public static final String i = ".com.google.firebase.crashlytics.files.v2";
    public static final String j = ".crashlytics.v3";
    public static final String k = "open-sessions";
    public static final String l = "native";
    public static final String m = "reports";
    public static final String n = "priority-reports";
    public static final String o = "native-reports";
    public final String a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final File f;
    public final File g;

    public mi5(Context context) {
        String str;
        String processName = evc.a.getCurrentProcessDetails(context).getProcessName();
        this.a = processName;
        File filesDir = context.getFilesDir();
        this.b = filesDir;
        if (useV3FileSystem()) {
            str = j + File.separator + c(processName);
        } else {
            str = h;
        }
        File filePrepareBaseDir = prepareBaseDir(new File(filesDir, str));
        this.c = filePrepareBaseDir;
        this.d = prepareBaseDir(new File(filePrepareBaseDir, k));
        this.e = prepareBaseDir(new File(filePrepareBaseDir, m));
        this.f = prepareBaseDir(new File(filePrepareBaseDir, n));
        this.g = prepareBaseDir(new File(filePrepareBaseDir, o));
    }

    public static boolean b(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                b(file2);
            }
        }
        return file.delete();
    }

    @mkh
    public static String c(String str) {
        return str.length() > 40 ? pc2.sha1(str) : str.replaceAll("[^a-zA-Z0-9.]", j43.m);
    }

    private void cleanupFileSystemDir(String str) {
        File file = new File(this.b, str);
        if (file.exists() && b(file)) {
            w59.getLogger().d("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private void cleanupFileSystemDirs(final String str) {
        String[] list;
        if (!this.b.exists() || (list = this.b.list(new FilenameFilter() { // from class: li5
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return mi5.lambda$cleanupFileSystemDirs$0(str, file, str2);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            cleanupFileSystemDir(str2);
        }
    }

    private File getSessionDir(String str) {
        return prepareDir(new File(this.d, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$cleanupFileSystemDirs$0(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    private static synchronized File prepareBaseDir(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                w59.getLogger().d("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                w59.getLogger().e("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static File prepareDir(File file) {
        file.mkdirs();
        return file;
    }

    private static <T> List<T> safeArrayToList(@l1b T[] tArr) {
        return tArr == null ? Collections.emptyList() : Arrays.asList(tArr);
    }

    private boolean useV3FileSystem() {
        return !this.a.isEmpty();
    }

    public void cleanupPreviousFileSystems() {
        cleanupFileSystemDir(".com.google.firebase.crashlytics");
        cleanupFileSystemDir(".com.google.firebase.crashlytics-ndk");
        if (useV3FileSystem()) {
            cleanupFileSystemDir(h);
            cleanupFileSystemDirs(i + File.pathSeparator);
        }
    }

    @mkh
    public void deleteAllCrashlyticsFiles() {
        b(this.c);
    }

    public boolean deleteSessionFiles(String str) {
        return b(new File(this.d, str));
    }

    public List<String> getAllOpenSessionIds() {
        return safeArrayToList(this.d.list());
    }

    public File getCommonFile(String str) {
        return new File(this.c, str);
    }

    public List<File> getCommonFiles(FilenameFilter filenameFilter) {
        return safeArrayToList(this.c.listFiles(filenameFilter));
    }

    public File getNativeReport(String str) {
        return new File(this.g, str);
    }

    public List<File> getNativeReports() {
        return safeArrayToList(this.g.listFiles());
    }

    public File getNativeSessionDir(String str) {
        return prepareDir(new File(getSessionDir(str), l));
    }

    public File getPriorityReport(String str) {
        return new File(this.f, str);
    }

    public List<File> getPriorityReports() {
        return safeArrayToList(this.f.listFiles());
    }

    public File getReport(String str) {
        return new File(this.e, str);
    }

    public List<File> getReports() {
        return safeArrayToList(this.e.listFiles());
    }

    public File getSessionFile(String str, String str2) {
        return new File(getSessionDir(str), str2);
    }

    public List<File> getSessionFiles(String str, FilenameFilter filenameFilter) {
        return safeArrayToList(getSessionDir(str).listFiles(filenameFilter));
    }
}
