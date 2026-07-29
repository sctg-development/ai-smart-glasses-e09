package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class qf9 implements of9 {
    private static <K, V> int getSerializedSizeLite(int fieldNumber, Object mapField, Object defaultEntry) {
        mf9 mf9Var = (mf9) mapField;
        gf9 gf9Var = (gf9) defaultEntry;
        int iComputeMessageSize = 0;
        if (mf9Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : mf9Var.entrySet()) {
            iComputeMessageSize += gf9Var.computeMessageSize(fieldNumber, entry.getKey(), entry.getValue());
        }
        return iComputeMessageSize;
    }

    private static <K, V> mf9<K, V> mergeFromLite(Object destMapField, Object srcMapField) {
        mf9<K, V> mf9VarMutableCopy = (mf9) destMapField;
        mf9<K, V> mf9Var = (mf9) srcMapField;
        if (!mf9Var.isEmpty()) {
            if (!mf9VarMutableCopy.isMutable()) {
                mf9VarMutableCopy = mf9VarMutableCopy.mutableCopy();
            }
            mf9VarMutableCopy.mergeFrom(mf9Var);
        }
        return mf9VarMutableCopy;
    }

    @Override // defpackage.of9
    public Map<?, ?> forMapData(Object mapField) {
        return (mf9) mapField;
    }

    @Override // defpackage.of9
    public gf9.b<?, ?> forMapMetadata(Object mapDefaultEntry) {
        return ((gf9) mapDefaultEntry).b();
    }

    @Override // defpackage.of9
    public Map<?, ?> forMutableMapData(Object mapField) {
        return (mf9) mapField;
    }

    @Override // defpackage.of9
    public int getSerializedSize(int fieldNumber, Object mapField, Object mapDefaultEntry) {
        return getSerializedSizeLite(fieldNumber, mapField, mapDefaultEntry);
    }

    @Override // defpackage.of9
    public boolean isImmutable(Object mapField) {
        return !((mf9) mapField).isMutable();
    }

    @Override // defpackage.of9
    public Object mergeFrom(Object destMapField, Object srcMapField) {
        return mergeFromLite(destMapField, srcMapField);
    }

    @Override // defpackage.of9
    public Object newMapField(Object unused) {
        return mf9.emptyMapField().mutableCopy();
    }

    @Override // defpackage.of9
    public Object toImmutable(Object mapField) {
        ((mf9) mapField).makeImmutable();
        return mapField;
    }
}
