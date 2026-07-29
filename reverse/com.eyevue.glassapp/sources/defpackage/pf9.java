package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public class pf9 implements nf9 {
    private static <K, V> int getSerializedSizeLite(int fieldNumber, Object mapField, Object defaultEntry) {
        lf9 lf9Var = (lf9) mapField;
        hf9 hf9Var = (hf9) defaultEntry;
        int iComputeMessageSize = 0;
        if (lf9Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : lf9Var.entrySet()) {
            iComputeMessageSize += hf9Var.computeMessageSize(fieldNumber, entry.getKey(), entry.getValue());
        }
        return iComputeMessageSize;
    }

    private static <K, V> lf9<K, V> mergeFromLite(Object destMapField, Object srcMapField) {
        lf9<K, V> lf9VarMutableCopy = (lf9) destMapField;
        lf9<K, V> lf9Var = (lf9) srcMapField;
        if (!lf9Var.isEmpty()) {
            if (!lf9VarMutableCopy.isMutable()) {
                lf9VarMutableCopy = lf9VarMutableCopy.mutableCopy();
            }
            lf9VarMutableCopy.mergeFrom(lf9Var);
        }
        return lf9VarMutableCopy;
    }

    @Override // defpackage.nf9
    public Map<?, ?> forMapData(Object mapField) {
        return (lf9) mapField;
    }

    @Override // defpackage.nf9
    public hf9.b<?, ?> forMapMetadata(Object mapDefaultEntry) {
        return ((hf9) mapDefaultEntry).b();
    }

    @Override // defpackage.nf9
    public Map<?, ?> forMutableMapData(Object mapField) {
        return (lf9) mapField;
    }

    @Override // defpackage.nf9
    public int getSerializedSize(int fieldNumber, Object mapField, Object mapDefaultEntry) {
        return getSerializedSizeLite(fieldNumber, mapField, mapDefaultEntry);
    }

    @Override // defpackage.nf9
    public boolean isImmutable(Object mapField) {
        return !((lf9) mapField).isMutable();
    }

    @Override // defpackage.nf9
    public Object mergeFrom(Object destMapField, Object srcMapField) {
        return mergeFromLite(destMapField, srcMapField);
    }

    @Override // defpackage.nf9
    public Object newMapField(Object unused) {
        return lf9.emptyMapField().mutableCopy();
    }

    @Override // defpackage.nf9
    public Object toImmutable(Object mapField) {
        ((lf9) mapField).makeImmutable();
        return mapField;
    }
}
