package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class i8d {
    public static final String g = "lib";
    public final Set<String> a;
    public final h8d.b b;
    public final h8d.a c;
    public boolean d;
    public boolean e;
    public h8d.d f;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ h8d.c d;

        public a(final Context val$context, final String val$library, final String val$version, final h8d.c val$listener) {
            this.a = val$context;
            this.b = val$library;
            this.c = val$version;
            this.d = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                i8d.this.loadLibraryInternal(this.a, this.b, this.c);
                this.d.success();
            } catch (UnsatisfiedLinkError e) {
                this.d.failure(e);
            } catch (ufa e2) {
                this.d.failure(e2);
            }
        }
    }

    public class b implements FilenameFilter {
        public final /* synthetic */ String a;

        public b(final String val$mappedLibraryName) {
            this.a = val$mappedLibraryName;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String filename) {
            return filename.startsWith(this.a);
        }
    }

    public i8d() {
        this(new ruf(), new n10());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLibraryInternal(final Context context, final String library, final String version) throws Throwable {
        if (this.a.contains(library) && !this.d) {
            log("%s already loaded previously!", library);
            return;
        }
        try {
            this.b.loadLibrary(library);
            this.a.add(library);
            log("%s (%s) was loaded normally!", library, version);
        } catch (UnsatisfiedLinkError e) {
            log("Loading the library normally failed: %s", Log.getStackTraceString(e));
            log("%s (%s) was not loaded normally, re-linking...", library, version);
            File fileD = d(context, library, version);
            if (!fileD.exists() || this.d) {
                if (this.d) {
                    log("Forcing a re-link of %s (%s)...", library, version);
                }
                b(context, library, version);
                this.c.installLibrary(context, this.b.supportedAbis(), this.b.mapLibraryName(library), fileD, this);
            }
            try {
                if (this.e) {
                    cq4 cq4Var = null;
                    try {
                        cq4 cq4Var2 = new cq4(fileD);
                        try {
                            List<String> neededDependencies = cq4Var2.parseNeededDependencies();
                            cq4Var2.close();
                            Iterator<String> it = neededDependencies.iterator();
                            while (it.hasNext()) {
                                loadLibrary(context, this.b.unmapLibraryName(it.next()));
                            }
                        } catch (Throwable th) {
                            th = th;
                            cq4Var = cq4Var2;
                            if (cq4Var != null) {
                                cq4Var.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (IOException unused) {
            }
            this.b.loadPath(fileD.getAbsolutePath());
            this.a.add(library);
            log("%s (%s) was re-linked!", library, version);
        }
    }

    public void b(final Context context, final String library, final String currentVersion) {
        File fileC = c(context);
        File fileD = d(context, library, currentVersion);
        File[] fileArrListFiles = fileC.listFiles(new b(this.b.mapLibraryName(library)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public File c(final Context context) {
        return context.getDir(g, 0);
    }

    public File d(final Context context, final String library, final String version) {
        String strMapLibraryName = this.b.mapLibraryName(library);
        if (g7g.isEmpty(version)) {
            return new File(c(context), strMapLibraryName);
        }
        return new File(c(context), strMapLibraryName + "." + version);
    }

    public i8d force() {
        this.d = true;
        return this;
    }

    public void loadLibrary(final Context context, final String library) {
        loadLibrary(context, library, null, null);
    }

    public i8d log(final h8d.d logger) {
        this.f = logger;
        return this;
    }

    public i8d recursively() {
        this.e = true;
        return this;
    }

    public i8d(final h8d.b libraryLoader, final h8d.a libraryInstaller) {
        this.a = new HashSet();
        if (libraryLoader == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (libraryInstaller == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.b = libraryLoader;
        this.c = libraryInstaller;
    }

    public void loadLibrary(final Context context, final String library, final String version) {
        loadLibrary(context, library, version, null);
    }

    public void log(final String format, final Object... args) {
        log(String.format(Locale.US, format, args));
    }

    public void loadLibrary(final Context context, final String library, final h8d.c listener) {
        loadLibrary(context, library, null, listener);
    }

    public void log(final String message) {
        h8d.d dVar = this.f;
        if (dVar != null) {
            dVar.log(message);
        }
    }

    public void loadLibrary(final Context context, final String library, final String version, final h8d.c listener) {
        if (context != null) {
            if (!g7g.isEmpty(library)) {
                log("Beginning load of %s...", library);
                if (listener == null) {
                    loadLibraryInternal(context, library, version);
                    return;
                } else {
                    new Thread(new a(context, library, version, listener)).start();
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }
}
