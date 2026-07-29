package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class oaa implements qn7 {
    public final a a = new a();

    public static class a {
        public final HashMap<String, HashSet<iod>> a = new HashMap<>();

        public boolean a(iod iodVar) {
            n80.hardAssert(iodVar.length() % 2 == 1, "Expected a collection path.", new Object[0]);
            String lastSegment = iodVar.getLastSegment();
            iod iodVarPopLast = iodVar.popLast();
            HashSet<iod> hashSet = this.a.get(lastSegment);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.a.put(lastSegment, hashSet);
            }
            return hashSet.add(iodVarPopLast);
        }

        public List<iod> b(String str) {
            HashSet<iod> hashSet = this.a.get(str);
            return hashSet != null ? new ArrayList(hashSet) : Collections.emptyList();
        }
    }

    @Override // defpackage.qn7
    public void addFieldIndex(kg5 kg5Var) {
    }

    @Override // defpackage.qn7
    public void addToCollectionParentIndex(iod iodVar) {
        this.a.a(iodVar);
    }

    @Override // defpackage.qn7
    public void createTargetIndexes(lxf lxfVar) {
    }

    @Override // defpackage.qn7
    public void deleteAllFieldIndexes() {
    }

    @Override // defpackage.qn7
    public void deleteFieldIndex(kg5 kg5Var) {
    }

    @Override // defpackage.qn7
    public List<iod> getCollectionParents(String str) {
        return this.a.b(str);
    }

    @Override // defpackage.qn7
    @l1b
    public List<fb4> getDocumentsMatchingTarget(lxf lxfVar) {
        return null;
    }

    @Override // defpackage.qn7
    public Collection<kg5> getFieldIndexes(String str) {
        return Collections.emptyList();
    }

    @Override // defpackage.qn7
    public qn7.a getIndexType(lxf lxfVar) {
        return qn7.a.NONE;
    }

    @Override // defpackage.qn7
    public kg5.a getMinOffset(lxf lxfVar) {
        return kg5.a.a;
    }

    @Override // defpackage.qn7
    @l1b
    public String getNextCollectionGroupToUpdate() {
        return null;
    }

    @Override // defpackage.qn7
    public void start() {
    }

    @Override // defpackage.qn7
    public void updateCollectionGroup(String str, kg5.a aVar) {
    }

    @Override // defpackage.qn7
    public void updateIndexEntries(tl7<fb4, sa4> tl7Var) {
    }

    @Override // defpackage.qn7
    public Collection<kg5> getFieldIndexes() {
        return Collections.emptyList();
    }

    @Override // defpackage.qn7
    public kg5.a getMinOffset(String str) {
        return kg5.a.a;
    }
}
