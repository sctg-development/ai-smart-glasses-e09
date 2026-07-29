package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1834:1\n1645#1:1835\n1645#1:1836\n1645#1:1837\n1699#1:1838\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1664#1:1835\n1666#1:1836\n1669#1:1837\n1705#1:1838\n*E\n"})
public final class n5e {
    public static final long a = -9187201950435737472L;
    public static final long b = 128;
    public static final long c = 254;
    public static final long d = 255;
    public static final int f = 8;
    public static final int g = 7;
    public static final int h = 6;
    public static final int j = -862048943;
    public static final long k = 72340172838076673L;
    public static final long l = -9187201950435737472L;

    @dza
    @cb8
    public static final long[] e = {-9187201950435737345L, -1};

    @dza
    public static final cqa i = new cqa(0);

    @dza
    public static final <K, V> m5e<K, V> emptyScatterMap() {
        cqa cqaVar = i;
        t08.checkNotNull(cqaVar, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
        return cqaVar;
    }

    public static final int get(long j2) {
        return Long.numberOfTrailingZeros(j2) >> 3;
    }

    @o1d
    public static /* synthetic */ void getBitmaskLsb$annotations() {
    }

    @o1d
    public static /* synthetic */ void getBitmaskMsb$annotations() {
    }

    @o1d
    public static /* synthetic */ void getSentinel$annotations() {
    }

    public static final long group(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "metadata");
        int i3 = i2 >> 3;
        int i4 = (i2 & 7) << 3;
        return (((-i4) >> 63) & (jArr[i3 + 1] << (64 - i4))) | (jArr[i3] >>> i4);
    }

    public static final int h1(int i2) {
        return i2 >>> 7;
    }

    public static final int h2(int i2) {
        return i2 & 127;
    }

    public static final boolean hasNext(long j2) {
        return j2 != 0;
    }

    public static final int hash(@k1b Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        return iHashCode ^ (iHashCode << 16);
    }

    public static final boolean isDeleted(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "metadata");
        return ((jArr[i2 >> 3] >> ((i2 & 7) << 3)) & 255) == 254;
    }

    public static final boolean isEmpty(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "metadata");
        return ((jArr[i2 >> 3] >> ((i2 & 7) << 3)) & 255) == 128;
    }

    @o1d
    public static final boolean isFull(long j2) {
        return j2 < 128;
    }

    public static final int loadedCapacity(int i2) {
        if (i2 == 7) {
            return 6;
        }
        return i2 - (i2 / 8);
    }

    @o1d
    public static final int lowestBitSet(long j2) {
        return Long.numberOfTrailingZeros(j2) >> 3;
    }

    public static final long maskEmpty(long j2) {
        return j2 & ((~j2) << 6) & (-9187201950435737472L);
    }

    @o1d
    public static final long maskEmptyOrDeleted(long j2) {
        return j2 & ((~j2) << 7) & (-9187201950435737472L);
    }

    @o1d
    public static final long match(long j2, int i2) {
        long j3 = j2 ^ (((long) i2) * k);
        return (~j3) & (j3 - k) & (-9187201950435737472L);
    }

    @dza
    public static final <K, V> cqa<K, V> mutableScatterMapOf() {
        return new cqa<>(0, 1, null);
    }

    public static final long next(long j2) {
        return j2 & (j2 - 1);
    }

    public static final int nextCapacity(int i2) {
        if (i2 == 0) {
            return 6;
        }
        return (i2 * 2) + 1;
    }

    public static final int normalizeCapacity(int i2) {
        if (i2 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i2);
        }
        return 0;
    }

    @o1d
    public static final long readRawMetadata(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "data");
        return (jArr[i2 >> 3] >> ((i2 & 7) << 3)) & 255;
    }

    public static final int unloadedCapacity(int i2) {
        if (i2 == 7) {
            return 8;
        }
        return i2 + ((i2 - 1) / 7);
    }

    public static final void writeRawMetadata(@dza long[] jArr, int i2, long j2) {
        t08.checkNotNullParameter(jArr, "data");
        int i3 = i2 >> 3;
        int i4 = (i2 & 7) << 3;
        jArr[i3] = (j2 << i4) | (jArr[i3] & (~(255 << i4)));
    }

    public static final boolean isFull(@dza long[] jArr, int i2) {
        t08.checkNotNullParameter(jArr, "metadata");
        return ((jArr[i2 >> 3] >> ((i2 & 7) << 3)) & 255) < 128;
    }

    @dza
    public static final <K, V> cqa<K, V> mutableScatterMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        cqa<K, V> cqaVar = new cqa<>(zvbVarArr.length);
        cqaVar.putAll(zvbVarArr);
        return cqaVar;
    }
}
