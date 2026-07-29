package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class on7 implements Comparable<on7> {
    public static on7 create(int i, fb4 fb4Var, byte[] bArr, byte[] bArr2) {
        return new lj0(i, fb4Var, bArr, bArr2);
    }

    public abstract byte[] getArrayValue();

    public abstract byte[] getDirectionalValue();

    public abstract fb4 getDocumentKey();

    public abstract int getIndexId();

    @Override // java.lang.Comparable
    public int compareTo(on7 on7Var) {
        int iCompare = Integer.compare(getIndexId(), on7Var.getIndexId());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = getDocumentKey().compareTo(on7Var.getDocumentKey());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareByteArrays = v8h.compareByteArrays(getArrayValue(), on7Var.getArrayValue());
        return iCompareByteArrays != 0 ? iCompareByteArrays : v8h.compareByteArrays(getDirectionalValue(), on7Var.getDirectionalValue());
    }
}
