package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface qn7 {

    public enum a {
        NONE,
        PARTIAL,
        FULL
    }

    void addFieldIndex(kg5 kg5Var);

    void addToCollectionParentIndex(iod iodVar);

    void createTargetIndexes(lxf lxfVar);

    void deleteAllFieldIndexes();

    void deleteFieldIndex(kg5 kg5Var);

    List<iod> getCollectionParents(String str);

    List<fb4> getDocumentsMatchingTarget(lxf lxfVar);

    Collection<kg5> getFieldIndexes();

    Collection<kg5> getFieldIndexes(String str);

    a getIndexType(lxf lxfVar);

    kg5.a getMinOffset(String str);

    kg5.a getMinOffset(lxf lxfVar);

    @l1b
    String getNextCollectionGroupToUpdate();

    void start();

    void updateCollectionGroup(String str, kg5.a aVar);

    void updateIndexEntries(tl7<fb4, sa4> tl7Var);
}
