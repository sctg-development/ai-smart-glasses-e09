package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class sih {
    public final d3d a;
    public final bc4 b;
    public final bc4 c;
    public final List<fc4> d;
    public final boolean e;
    public final cm7<fb4> f;
    public final boolean g;
    public boolean h;
    public boolean i;

    public enum a {
        NONE,
        LOCAL,
        SYNCED
    }

    public sih(d3d d3dVar, bc4 bc4Var, bc4 bc4Var2, List<fc4> list, boolean z, cm7<fb4> cm7Var, boolean z2, boolean z3, boolean z4) {
        this.a = d3dVar;
        this.b = bc4Var;
        this.c = bc4Var2;
        this.d = list;
        this.e = z;
        this.f = cm7Var;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public static sih fromInitialDocuments(d3d d3dVar, bc4 bc4Var, cm7<fb4> cm7Var, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList = new ArrayList();
        Iterator<sa4> it = bc4Var.iterator();
        while (it.hasNext()) {
            arrayList.add(fc4.create(fc4.a.ADDED, it.next()));
        }
        return new sih(d3dVar, bc4Var, bc4.emptySet(d3dVar.comparator()), arrayList, z, cm7Var, true, z2, z3);
    }

    public boolean didSyncStateChange() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sih)) {
            return false;
        }
        sih sihVar = (sih) obj;
        if (this.e == sihVar.e && this.g == sihVar.g && this.h == sihVar.h && this.a.equals(sihVar.a) && this.f.equals(sihVar.f) && this.b.equals(sihVar.b) && this.c.equals(sihVar.c) && this.i == sihVar.i) {
            return this.d.equals(sihVar.d);
        }
        return false;
    }

    public boolean excludesMetadataChanges() {
        return this.h;
    }

    public List<fc4> getChanges() {
        return this.d;
    }

    public bc4 getDocuments() {
        return this.b;
    }

    public cm7<fb4> getMutatedKeys() {
        return this.f;
    }

    public bc4 getOldDocuments() {
        return this.c;
    }

    public d3d getQuery() {
        return this.a;
    }

    public boolean hasCachedResults() {
        return this.i;
    }

    public boolean hasPendingWrites() {
        return !this.f.isEmpty();
    }

    public int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31) + (this.e ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }

    public boolean isFromCache() {
        return this.e;
    }

    public String toString() {
        return "ViewSnapshot(" + this.a + ", " + this.b + ", " + this.c + ", " + this.d + ", isFromCache=" + this.e + ", mutatedKeys=" + this.f.size() + ", didSyncStateChange=" + this.g + ", excludesMetadataChanges=" + this.h + ", hasCachedResults=" + this.i + wja.d;
    }
}
