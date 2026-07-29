package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public enum b2d {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    public static final SparseArray<b2d> C;
    public final int a;

    static {
        b2d b2dVar = DEFAULT;
        b2d b2dVar2 = UNMETERED_ONLY;
        b2d b2dVar3 = UNMETERED_OR_DAILY;
        b2d b2dVar4 = FAST_IF_RADIO_AWAKE;
        b2d b2dVar5 = NEVER;
        b2d b2dVar6 = UNRECOGNIZED;
        SparseArray<b2d> sparseArray = new SparseArray<>();
        C = sparseArray;
        sparseArray.put(0, b2dVar);
        sparseArray.put(1, b2dVar2);
        sparseArray.put(2, b2dVar3);
        sparseArray.put(3, b2dVar4);
        sparseArray.put(4, b2dVar5);
        sparseArray.put(-1, b2dVar6);
    }

    b2d(int i) {
        this.a = i;
    }

    @l1b
    public static b2d forNumber(int i) {
        if (i == 0) {
            return DEFAULT;
        }
        if (i == 1) {
            return UNMETERED_ONLY;
        }
        if (i == 2) {
            return UNMETERED_OR_DAILY;
        }
        if (i == 3) {
            return FAST_IF_RADIO_AWAKE;
        }
        if (i != 4) {
            return null;
        }
        return NEVER;
    }

    public final int getNumber() {
        return this.a;
    }
}
