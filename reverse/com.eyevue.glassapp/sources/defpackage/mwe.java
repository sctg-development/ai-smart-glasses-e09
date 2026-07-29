package defpackage;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mwe implements zj1 {
    public static final String m = "SimpleCache";
    public static final int n = 10;
    public static final String o = ".uid";
    public static final HashSet<File> p = new HashSet<>();
    public final File b;
    public final rk1 c;
    public final gl1 d;

    @l1b
    public final tk1 e;
    public final HashMap<String, ArrayList<zj1.b>> f;
    public final Random g;
    public final boolean h;
    public long i;
    public long j;
    public boolean k;
    public zj1.a l;

    public class a extends Thread {
        public final /* synthetic */ ConditionVariable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (mwe.this) {
                this.a.open();
                mwe.this.initialize();
                mwe.this.c.onCacheInitialized();
            }
        }
    }

    @Deprecated
    public mwe(File file, rk1 rk1Var) {
        this(file, rk1Var, null, null, false, true);
    }

    private void addSpan(nwe nweVar) {
        this.d.getOrAdd(nweVar.a).addSpan(nweVar);
        this.j += nweVar.c;
        notifySpanAdded(nweVar);
    }

    private static void createCacheDirectories(File file) throws zj1.a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        q49.e(m, str);
        throw new zj1.a(str);
    }

    private static long createUid(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + o);
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    @ayh
    public static void delete(File file, @l1b jh3 jh3Var) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (jh3Var != null) {
                long jLoadUid = loadUid(fileArrListFiles);
                if (jLoadUid != -1) {
                    try {
                        tk1.delete(jh3Var, jLoadUid);
                    } catch (gh3 unused) {
                        q49.w(m, "Failed to delete file metadata: " + jLoadUid);
                    }
                    try {
                        gl1.delete(jh3Var, jLoadUid);
                    } catch (gh3 unused2) {
                        q49.w(m, "Failed to delete file metadata: " + jLoadUid);
                    }
                }
            }
            x8h.recursiveDelete(file);
        }
    }

    private nwe getSpan(String str, long j, long j2) {
        nwe span;
        fl1 fl1Var = this.d.get(str);
        if (fl1Var == null) {
            return nwe.createHole(str, j, j2);
        }
        while (true) {
            span = fl1Var.getSpan(j, j2);
            if (!span.d || ((File) r80.checkNotNull(span.e)).length() == span.c) {
                break;
            }
            removeStaleSpans();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        if (!this.b.exists()) {
            try {
                createCacheDirectories(this.b);
            } catch (zj1.a e) {
                this.l = e;
                return;
            }
        }
        File[] fileArrListFiles = this.b.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.b;
            q49.e(m, str);
            this.l = new zj1.a(str);
            return;
        }
        long jLoadUid = loadUid(fileArrListFiles);
        this.i = jLoadUid;
        if (jLoadUid == -1) {
            try {
                this.i = createUid(this.b);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + this.b;
                q49.e(m, str2, e2);
                this.l = new zj1.a(str2, e2);
                return;
            }
        }
        try {
            this.d.initialize(this.i);
            tk1 tk1Var = this.e;
            if (tk1Var != null) {
                tk1Var.initialize(this.i);
                Map<String, sk1> all = this.e.getAll();
                loadDirectory(this.b, true, fileArrListFiles, all);
                this.e.removeAll(all.keySet());
            } else {
                loadDirectory(this.b, true, fileArrListFiles, null);
            }
            this.d.removeEmpty();
            try {
                this.d.store();
            } catch (IOException e3) {
                q49.e(m, "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + this.b;
            q49.e(m, str3, e4);
            this.l = new zj1.a(str3, e4);
        }
    }

    public static synchronized boolean isCacheFolderLocked(File file) {
        return p.contains(file.getAbsoluteFile());
    }

    private void loadDirectory(File file, boolean z, @l1b File[] fileArr, @l1b Map<String, sk1> map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                loadDirectory(file2, false, file2.listFiles(), map);
            } else if (!z || (!gl1.isIndexFile(name) && !name.endsWith(o))) {
                sk1 sk1VarRemove = map != null ? map.remove(name) : null;
                if (sk1VarRemove != null) {
                    j2 = sk1VarRemove.a;
                    j = sk1VarRemove.b;
                } else {
                    j = -9223372036854775807L;
                    j2 = -1;
                }
                nwe nweVarCreateCacheEntry = nwe.createCacheEntry(file2, j2, j, this.d);
                if (nweVarCreateCacheEntry != null) {
                    addSpan(nweVarCreateCacheEntry);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long loadUid(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(o)) {
                try {
                    return parseUid(name);
                } catch (NumberFormatException unused) {
                    q49.e(m, "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean lockFolder(File file) {
        return p.add(file.getAbsoluteFile());
    }

    private void notifySpanAdded(nwe nweVar) {
        ArrayList<zj1.b> arrayList = this.f.get(nweVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanAdded(this, nweVar);
            }
        }
        this.c.onSpanAdded(this, nweVar);
    }

    private void notifySpanRemoved(bl1 bl1Var) {
        ArrayList<zj1.b> arrayList = this.f.get(bl1Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanRemoved(this, bl1Var);
            }
        }
        this.c.onSpanRemoved(this, bl1Var);
    }

    private void notifySpanTouched(nwe nweVar, bl1 bl1Var) {
        ArrayList<zj1.b> arrayList = this.f.get(nweVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanTouched(this, nweVar, bl1Var);
            }
        }
        this.c.onSpanTouched(this, nweVar, bl1Var);
    }

    private static long parseUid(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void removeSpanInternal(bl1 bl1Var) {
        fl1 fl1Var = this.d.get(bl1Var.a);
        if (fl1Var == null || !fl1Var.removeSpan(bl1Var)) {
            return;
        }
        this.j -= bl1Var.c;
        if (this.e != null) {
            String name = ((File) r80.checkNotNull(bl1Var.e)).getName();
            try {
                this.e.remove(name);
            } catch (IOException unused) {
                q49.w(m, "Failed to remove file index entry for: " + name);
            }
        }
        this.d.maybeRemove(fl1Var.b);
        notifySpanRemoved(bl1Var);
    }

    private void removeStaleSpans() {
        ArrayList arrayList = new ArrayList();
        Iterator<fl1> it = this.d.getAll().iterator();
        while (it.hasNext()) {
            for (nwe nweVar : it.next().getSpans()) {
                if (((File) r80.checkNotNull(nweVar.e)).length() != nweVar.c) {
                    arrayList.add(nweVar);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            removeSpanInternal((bl1) arrayList.get(i));
        }
    }

    private nwe touchSpan(String str, nwe nweVar) {
        boolean z;
        if (!this.h) {
            return nweVar;
        }
        String name = ((File) r80.checkNotNull(nweVar.e)).getName();
        long j = nweVar.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tk1 tk1Var = this.e;
        if (tk1Var != null) {
            try {
                tk1Var.set(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                q49.w(m, "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        nwe lastTouchTimestamp = ((fl1) r80.checkNotNull(this.d.get(str))).setLastTouchTimestamp(nweVar, jCurrentTimeMillis, z);
        notifySpanTouched(nweVar, lastTouchTimestamp);
        return lastTouchTimestamp;
    }

    private static synchronized void unlockFolder(File file) {
        p.remove(file.getAbsoluteFile());
    }

    @Override // defpackage.zj1
    public synchronized NavigableSet<bl1> addListener(String str, zj1.b bVar) {
        try {
            r80.checkState(!this.k);
            r80.checkNotNull(str);
            r80.checkNotNull(bVar);
            ArrayList<zj1.b> arrayList = this.f.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f.put(str, arrayList);
            }
            arrayList.add(bVar);
        } catch (Throwable th) {
            throw th;
        }
        return getCachedSpans(str);
    }

    @Override // defpackage.zj1
    public synchronized void applyContentMetadataMutations(String str, mw2 mw2Var) throws zj1.a {
        r80.checkState(!this.k);
        checkInitialization();
        this.d.applyContentMetadataMutations(str, mw2Var);
        try {
            this.d.store();
        } catch (IOException e) {
            throw new zj1.a(e);
        }
    }

    public synchronized void checkInitialization() throws zj1.a {
        zj1.a aVar = this.l;
        if (aVar != null) {
            throw aVar;
        }
    }

    @Override // defpackage.zj1
    public synchronized void commitFile(File file, long j) throws zj1.a {
        r80.checkState(!this.k);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            nwe nweVar = (nwe) r80.checkNotNull(nwe.createCacheEntry(file, j, this.d));
            fl1 fl1Var = (fl1) r80.checkNotNull(this.d.get(nweVar.a));
            r80.checkState(fl1Var.isFullyLocked(nweVar.b, nweVar.c));
            long contentLength = lw2.getContentLength(fl1Var.getMetadata());
            if (contentLength != -1) {
                r80.checkState(nweVar.b + nweVar.c <= contentLength);
            }
            if (this.e == null) {
                addSpan(nweVar);
                this.d.store();
                notifyAll();
                return;
            }
            try {
                this.e.set(file.getName(), nweVar.c, nweVar.f);
                addSpan(nweVar);
                try {
                    this.d.store();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new zj1.a(e);
                }
            } catch (IOException e2) {
                throw new zj1.a(e2);
            }
            throw th;
        }
    }

    @Override // defpackage.zj1
    public synchronized long getCacheSpace() {
        r80.checkState(!this.k);
        return this.j;
    }

    @Override // defpackage.zj1
    public synchronized long getCachedBytes(String str, long j, long j2) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
        long j5 = j4 < 0 ? Long.MAX_VALUE : j4;
        long j6 = j;
        j3 = 0;
        while (j6 < j5) {
            long cachedLength = getCachedLength(str, j6, j5 - j6);
            if (cachedLength > 0) {
                j3 += cachedLength;
            } else {
                cachedLength = -cachedLength;
            }
            j6 += cachedLength;
        }
        return j3;
    }

    @Override // defpackage.zj1
    public synchronized long getCachedLength(String str, long j, long j2) {
        fl1 fl1Var;
        r80.checkState(!this.k);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        fl1Var = this.d.get(str);
        return fl1Var != null ? fl1Var.getCachedBytesLength(j, j2) : -j2;
    }

    @Override // defpackage.zj1
    public synchronized NavigableSet<bl1> getCachedSpans(String str) {
        fl1 fl1Var;
        try {
            r80.checkState(!this.k);
            fl1Var = this.d.get(str);
        } catch (Throwable th) {
            throw th;
        }
        return (fl1Var == null || fl1Var.isEmpty()) ? new TreeSet() : new TreeSet((Collection) fl1Var.getSpans());
    }

    @Override // defpackage.zj1
    public synchronized lw2 getContentMetadata(String str) {
        r80.checkState(!this.k);
        return this.d.getContentMetadata(str);
    }

    @Override // defpackage.zj1
    public synchronized Set<String> getKeys() {
        r80.checkState(!this.k);
        return new HashSet(this.d.getKeys());
    }

    @Override // defpackage.zj1
    public synchronized long getUid() {
        return this.i;
    }

    @Override // defpackage.zj1
    public synchronized boolean isCached(String str, long j, long j2) {
        boolean z;
        z = false;
        r80.checkState(!this.k);
        fl1 fl1Var = this.d.get(str);
        if (fl1Var != null && fl1Var.getCachedBytesLength(j, j2) >= j2) {
            z = true;
        }
        return z;
    }

    @Override // defpackage.zj1
    public synchronized void release() {
        if (this.k) {
            return;
        }
        this.f.clear();
        removeStaleSpans();
        try {
            try {
                this.d.store();
                unlockFolder(this.b);
            } catch (IOException e) {
                q49.e(m, "Storing index file failed", e);
                unlockFolder(this.b);
            }
            this.k = true;
        } catch (Throwable th) {
            unlockFolder(this.b);
            this.k = true;
            throw th;
        }
    }

    @Override // defpackage.zj1
    public synchronized void releaseHoleSpan(bl1 bl1Var) {
        r80.checkState(!this.k);
        fl1 fl1Var = (fl1) r80.checkNotNull(this.d.get(bl1Var.a));
        fl1Var.unlockRange(bl1Var.b);
        this.d.maybeRemove(fl1Var.b);
        notifyAll();
    }

    @Override // defpackage.zj1
    public synchronized void removeListener(String str, zj1.b bVar) {
        if (this.k) {
            return;
        }
        ArrayList<zj1.b> arrayList = this.f.get(str);
        if (arrayList != null) {
            arrayList.remove(bVar);
            if (arrayList.isEmpty()) {
                this.f.remove(str);
            }
        }
    }

    @Override // defpackage.zj1
    public synchronized void removeResource(String str) {
        r80.checkState(!this.k);
        Iterator<bl1> it = getCachedSpans(str).iterator();
        while (it.hasNext()) {
            removeSpanInternal(it.next());
        }
    }

    @Override // defpackage.zj1
    public synchronized void removeSpan(bl1 bl1Var) {
        r80.checkState(!this.k);
        removeSpanInternal(bl1Var);
    }

    @Override // defpackage.zj1
    public synchronized File startFile(String str, long j, long j2) throws zj1.a {
        fl1 fl1Var;
        File file;
        try {
            r80.checkState(!this.k);
            checkInitialization();
            fl1Var = this.d.get(str);
            r80.checkNotNull(fl1Var);
            r80.checkState(fl1Var.isFullyLocked(j, j2));
            if (!this.b.exists()) {
                createCacheDirectories(this.b);
                removeStaleSpans();
            }
            this.c.onStartFile(this, str, j, j2);
            file = new File(this.b, Integer.toString(this.g.nextInt(10)));
            if (!file.exists()) {
                createCacheDirectories(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return nwe.getCacheFile(file, fl1Var.a, j, System.currentTimeMillis());
    }

    @Override // defpackage.zj1
    public synchronized bl1 startReadWrite(String str, long j, long j2) throws InterruptedException, zj1.a {
        bl1 bl1VarStartReadWriteNonBlocking;
        r80.checkState(!this.k);
        checkInitialization();
        while (true) {
            bl1VarStartReadWriteNonBlocking = startReadWriteNonBlocking(str, j, j2);
            if (bl1VarStartReadWriteNonBlocking == null) {
                wait();
            }
        }
        return bl1VarStartReadWriteNonBlocking;
    }

    @Override // defpackage.zj1
    @l1b
    public synchronized bl1 startReadWriteNonBlocking(String str, long j, long j2) throws zj1.a {
        r80.checkState(!this.k);
        checkInitialization();
        nwe span = getSpan(str, j, j2);
        if (span.d) {
            return touchSpan(str, span);
        }
        if (this.d.getOrAdd(str).lockRange(j, span.c)) {
            return span;
        }
        return null;
    }

    public mwe(File file, rk1 rk1Var, jh3 jh3Var) {
        this(file, rk1Var, jh3Var, null, false, false);
    }

    public mwe(File file, rk1 rk1Var, @l1b jh3 jh3Var, @l1b byte[] bArr, boolean z, boolean z2) {
        this(file, rk1Var, new gl1(jh3Var, file, bArr, z, z2), (jh3Var == null || z2) ? null : new tk1(jh3Var));
    }

    public mwe(File file, rk1 rk1Var, gl1 gl1Var, @l1b tk1 tk1Var) {
        if (lockFolder(file)) {
            this.b = file;
            this.c = rk1Var;
            this.d = gl1Var;
            this.e = tk1Var;
            this.f = new HashMap<>();
            this.g = new Random();
            this.h = rk1Var.requiresCacheSpanTouches();
            this.i = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
