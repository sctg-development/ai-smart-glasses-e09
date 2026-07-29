package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public enum hi5 {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    public final long a;

    hi5(long j) {
        this.a = j;
    }

    public static hi5 a(long j) {
        hi5[] hi5VarArrValues = values();
        for (int i = 0; i < hi5VarArrValues.length; i++) {
            if (hi5VarArrValues[i].getValue() == j) {
                return hi5VarArrValues[i];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j);
    }

    public long getValue() {
        return this.a;
    }
}
