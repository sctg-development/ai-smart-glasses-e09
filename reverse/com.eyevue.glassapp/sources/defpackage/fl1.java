package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class fl1 {
    public static final String f = "CachedContent";
    public final int a;
    public final String b;
    public final TreeSet<nwe> c;
    public final ArrayList<a> d;
    public po3 e;

    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean contains(long j, long j2) {
            long j3 = this.b;
            if (j3 == -1) {
                return j >= this.a;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.a;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        public boolean intersects(long j, long j2) {
            long j3 = this.a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public fl1(int i, String str) {
        this(i, str, po3.f);
    }

    public void addSpan(nwe nweVar) {
        this.c.add(nweVar);
    }

    public boolean applyMetadataMutations(mw2 mw2Var) {
        po3 po3Var = this.e;
        po3 po3VarCopyWithMutationsApplied = po3Var.copyWithMutationsApplied(mw2Var);
        this.e = po3VarCopyWithMutationsApplied;
        return !po3VarCopyWithMutationsApplied.equals(po3Var);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fl1.class != obj.getClass()) {
            return false;
        }
        fl1 fl1Var = (fl1) obj;
        return this.a == fl1Var.a && this.b.equals(fl1Var.b) && this.c.equals(fl1Var.c) && this.e.equals(fl1Var.e);
    }

    public long getCachedBytesLength(long j, long j2) {
        r80.checkArgument(j >= 0);
        r80.checkArgument(j2 >= 0);
        nwe span = getSpan(j, j2);
        if (span.isHoleSpan()) {
            return -Math.min(span.isOpenEnded() ? Long.MAX_VALUE : span.c, j2);
        }
        long j3 = j + j2;
        long j4 = j3 >= 0 ? j3 : Long.MAX_VALUE;
        long jMax = span.b + span.c;
        if (jMax < j4) {
            for (nwe nweVar : this.c.tailSet(span, false)) {
                long j5 = nweVar.b;
                if (j5 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j5 + nweVar.c);
                if (jMax >= j4) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public po3 getMetadata() {
        return this.e;
    }

    public nwe getSpan(long j, long j2) {
        nwe nweVarCreateLookup = nwe.createLookup(this.b, j);
        nwe nweVarFloor = this.c.floor(nweVarCreateLookup);
        if (nweVarFloor != null && nweVarFloor.b + nweVarFloor.c > j) {
            return nweVarFloor;
        }
        nwe nweVarCeiling = this.c.ceiling(nweVarCreateLookup);
        if (nweVarCeiling != null) {
            long j3 = nweVarCeiling.b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return nwe.createHole(this.b, j, j2);
    }

    public TreeSet<nwe> getSpans() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.e.hashCode();
    }

    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    public boolean isFullyLocked(long j, long j2) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).contains(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isFullyUnlocked() {
        return this.d.isEmpty();
    }

    public boolean lockRange(long j, long j2) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).intersects(j, j2)) {
                return false;
            }
        }
        this.d.add(new a(j, j2));
        return true;
    }

    public boolean removeSpan(bl1 bl1Var) {
        if (!this.c.remove(bl1Var)) {
            return false;
        }
        File file = bl1Var.e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public nwe setLastTouchTimestamp(nwe nweVar, long j, boolean z) {
        r80.checkState(this.c.remove(nweVar));
        File file = (File) r80.checkNotNull(nweVar.e);
        if (z) {
            File cacheFile = nwe.getCacheFile((File) r80.checkNotNull(file.getParentFile()), this.a, nweVar.b, j);
            if (file.renameTo(cacheFile)) {
                file = cacheFile;
            } else {
                q49.w(f, "Failed to rename " + file + " to " + cacheFile);
            }
        }
        nwe nweVarCopyWithFileAndLastTouchTimestamp = nweVar.copyWithFileAndLastTouchTimestamp(file, j);
        this.c.add(nweVarCopyWithFileAndLastTouchTimestamp);
        return nweVarCopyWithFileAndLastTouchTimestamp;
    }

    public void unlockRange(long j) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).a == j) {
                this.d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public fl1(int i, String str, po3 po3Var) {
        this.a = i;
        this.b = str;
        this.e = po3Var;
        this.c = new TreeSet<>();
        this.d = new ArrayList<>();
    }
}
