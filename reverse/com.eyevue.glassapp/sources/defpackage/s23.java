package defpackage;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class s23 {
    public static final String d = "aqs.";
    public static final FilenameFilter e = new FilenameFilter() { // from class: q23
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return s23.lambda$static$0(file, str);
        }
    };
    public static final Comparator<File> f = new Comparator() { // from class: r23
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return s23.lambda$static$1((File) obj, (File) obj2);
        }
    };
    public final mi5 a;

    @l1b
    public String b = null;

    @l1b
    public String c = null;

    public s23(mi5 mi5Var) {
        this.a = mi5Var;
    }

    @l1b
    @mkh
    public static String c(mi5 mi5Var, @kya String str) {
        List<File> sessionFiles = mi5Var.getSessionFiles(str, e);
        if (!sessionFiles.isEmpty()) {
            return ((File) Collections.min(sessionFiles, f)).getName().substring(4);
        }
        w59.getLogger().w("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(File file, String str) {
        return str.startsWith(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$1(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    private static void persist(mi5 mi5Var, @l1b String str, @l1b String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            mi5Var.getSessionFile(str, d + str2).createNewFile();
        } catch (IOException e2) {
            w59.getLogger().w("Failed to persist App Quality Sessions session id.", e2);
        }
    }

    @l1b
    public synchronized String getAppQualitySessionId(@kya String str) {
        if (Objects.equals(this.b, str)) {
            return this.c;
        }
        return c(this.a, str);
    }

    public synchronized void rotateAppQualitySessionId(@kya String str) {
        if (!Objects.equals(this.c, str)) {
            persist(this.a, this.b, str);
            this.c = str;
        }
    }

    public synchronized void rotateSessionId(@l1b String str) {
        if (!Objects.equals(this.b, str)) {
            persist(this.a, str, this.c);
            this.b = str;
        }
    }
}
