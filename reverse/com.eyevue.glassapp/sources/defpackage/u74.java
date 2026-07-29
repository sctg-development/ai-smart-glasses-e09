package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class u74 implements o74 {
    public static final String f = "DiskLruCacheWrapper";
    public static final int g = 1;
    public static final int h = 1;
    public static u74 i;
    public final File b;
    public final long c;
    public s74 e;
    public final r74 d = new r74();
    public final h2e a = new h2e();

    @Deprecated
    public u74(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static o74 create(File file, long j) {
        return new u74(file, j);
    }

    @Deprecated
    public static synchronized o74 get(File file, long j) {
        try {
            if (i == null) {
                i = new u74(file, j);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    private synchronized s74 getDiskCache() throws IOException {
        try {
            if (this.e == null) {
                this.e = s74.open(this.b, 1, 1, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    private synchronized void resetDiskCache() {
        this.e = null;
    }

    @Override // defpackage.o74
    public synchronized void clear() {
        try {
            try {
                getDiskCache().delete();
            } catch (IOException e) {
                if (Log.isLoggable(f, 5)) {
                    Log.w(f, "Unable to clear disk cache or disk cache cleared externally", e);
                }
            }
            resetDiskCache();
        } catch (Throwable th) {
            resetDiskCache();
            throw th;
        }
    }

    @Override // defpackage.o74
    public void delete(md8 md8Var) {
        try {
            getDiskCache().remove(this.a.getSafeKey(md8Var));
        } catch (IOException e) {
            if (Log.isLoggable(f, 5)) {
                Log.w(f, "Unable to delete from disk cache", e);
            }
        }
    }

    @Override // defpackage.o74
    public void put(md8 md8Var, o74.b bVar) {
        String safeKey = this.a.getSafeKey(md8Var);
        this.d.a(safeKey);
        try {
            if (Log.isLoggable(f, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Put: Obtained: ");
                sb.append(safeKey);
                sb.append(" for for Key: ");
                sb.append(md8Var);
            }
            try {
                s74 diskCache = getDiskCache();
                if (diskCache.get(safeKey) != null) {
                    this.d.b(safeKey);
                    return;
                }
                s74.c cVarEdit = diskCache.edit(safeKey);
                if (cVarEdit == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + safeKey);
                }
                try {
                    if (bVar.write(cVarEdit.getFile(0))) {
                        cVarEdit.commit();
                    }
                    cVarEdit.abortUnlessCommitted();
                    this.d.b(safeKey);
                } catch (Throwable th) {
                    cVarEdit.abortUnlessCommitted();
                    throw th;
                }
            } catch (IOException e) {
                if (Log.isLoggable(f, 5)) {
                    Log.w(f, "Unable to put to disk cache", e);
                }
            }
        } catch (Throwable th2) {
            this.d.b(safeKey);
            throw th2;
        }
    }

    @Override // defpackage.o74
    public File get(md8 md8Var) {
        String safeKey = this.a.getSafeKey(md8Var);
        if (Log.isLoggable(f, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get: Obtained: ");
            sb.append(safeKey);
            sb.append(" for for Key: ");
            sb.append(md8Var);
        }
        try {
            s74.e eVar = getDiskCache().get(safeKey);
            if (eVar != null) {
                return eVar.getFile(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable(f, 5)) {
                return null;
            }
            Log.w(f, "Unable to get from disk cache", e);
            return null;
        }
    }
}
