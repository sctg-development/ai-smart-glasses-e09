package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class kgd {
    public final v7f a;
    public final Map<Integer, uxf> b;
    public final Map<Integer, f4d> c;
    public final Map<fb4, doa> d;
    public final Set<fb4> e;

    public kgd(v7f v7fVar, Map<Integer, uxf> map, Map<Integer, f4d> map2, Map<fb4, doa> map3, Set<fb4> set) {
        this.a = v7fVar;
        this.b = map;
        this.c = map2;
        this.d = map3;
        this.e = set;
    }

    public Map<fb4, doa> getDocumentUpdates() {
        return this.d;
    }

    public Set<fb4> getResolvedLimboDocuments() {
        return this.e;
    }

    public v7f getSnapshotVersion() {
        return this.a;
    }

    public Map<Integer, uxf> getTargetChanges() {
        return this.b;
    }

    public Map<Integer, f4d> getTargetMismatches() {
        return this.c;
    }

    public String toString() {
        return "RemoteEvent{snapshotVersion=" + this.a + ", targetChanges=" + this.b + ", targetMismatches=" + this.c + ", documentUpdates=" + this.d + ", resolvedLimboDocuments=" + this.e + '}';
    }
}
