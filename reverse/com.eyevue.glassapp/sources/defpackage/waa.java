package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class waa implements sxf {
    public int c;
    public final taa f;
    public final Map<lxf, wxf> a = new HashMap();
    public final odd b = new odd();
    public v7f d = v7f.b;
    public long e = 0;

    public waa(taa taaVar) {
        this.f = taaVar;
    }

    public long a(n09 n09Var) {
        Iterator<Map.Entry<lxf, wxf>> it = this.a.entrySet().iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) n09Var.f(it.next().getValue()).getSerializedSize();
        }
        return serializedSize;
    }

    @Override // defpackage.sxf
    public void addMatchingKeys(cm7<fb4> cm7Var, int i) {
        this.b.addReferences(cm7Var, i);
        kdd referenceDelegate = this.f.getReferenceDelegate();
        Iterator<fb4> it = cm7Var.iterator();
        while (it.hasNext()) {
            referenceDelegate.addReference(it.next());
        }
    }

    @Override // defpackage.sxf
    public void addTargetData(wxf wxfVar) {
        this.a.put(wxfVar.getTarget(), wxfVar);
        int targetId = wxfVar.getTargetId();
        if (targetId > this.c) {
            this.c = targetId;
        }
        if (wxfVar.getSequenceNumber() > this.e) {
            this.e = wxfVar.getSequenceNumber();
        }
    }

    public int b(long j, SparseArray<?> sparseArray) {
        Iterator<Map.Entry<lxf, wxf>> it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry<lxf, wxf> next = it.next();
            int targetId = next.getValue().getTargetId();
            if (next.getValue().getSequenceNumber() <= j && sparseArray.get(targetId) == null) {
                it.remove();
                removeMatchingKeysForTargetId(targetId);
                i++;
            }
        }
        return i;
    }

    @Override // defpackage.sxf
    public boolean containsKey(fb4 fb4Var) {
        return this.b.containsKey(fb4Var);
    }

    @Override // defpackage.sxf
    public void forEachTarget(ru2<wxf> ru2Var) {
        Iterator<wxf> it = this.a.values().iterator();
        while (it.hasNext()) {
            ru2Var.accept(it.next());
        }
    }

    @Override // defpackage.sxf
    public long getHighestListenSequenceNumber() {
        return this.e;
    }

    @Override // defpackage.sxf
    public int getHighestTargetId() {
        return this.c;
    }

    @Override // defpackage.sxf
    public v7f getLastRemoteSnapshotVersion() {
        return this.d;
    }

    @Override // defpackage.sxf
    public cm7<fb4> getMatchingKeysForTargetId(int i) {
        return this.b.referencesForId(i);
    }

    @Override // defpackage.sxf
    public long getTargetCount() {
        return this.a.size();
    }

    @Override // defpackage.sxf
    @l1b
    public wxf getTargetData(lxf lxfVar) {
        return this.a.get(lxfVar);
    }

    @Override // defpackage.sxf
    public void removeMatchingKeys(cm7<fb4> cm7Var, int i) {
        this.b.removeReferences(cm7Var, i);
        kdd referenceDelegate = this.f.getReferenceDelegate();
        Iterator<fb4> it = cm7Var.iterator();
        while (it.hasNext()) {
            referenceDelegate.removeReference(it.next());
        }
    }

    @Override // defpackage.sxf
    public void removeMatchingKeysForTargetId(int i) {
        this.b.removeReferencesForId(i);
    }

    @Override // defpackage.sxf
    public void removeTargetData(wxf wxfVar) {
        this.a.remove(wxfVar.getTarget());
        this.b.removeReferencesForId(wxfVar.getTargetId());
    }

    @Override // defpackage.sxf
    public void setLastRemoteSnapshotVersion(v7f v7fVar) {
        this.d = v7fVar;
    }

    @Override // defpackage.sxf
    public void updateTargetData(wxf wxfVar) {
        addTargetData(wxfVar);
    }
}
