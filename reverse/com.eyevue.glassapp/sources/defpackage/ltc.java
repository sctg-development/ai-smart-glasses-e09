package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public abstract class ltc<Array> {
    public static /* synthetic */ void ensureCapacity$kotlinx_serialization_core$default(ltc ltcVar, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
        }
        if ((i2 & 1) != 0) {
            i = ltcVar.getPosition$kotlinx_serialization_core() + 1;
        }
        ltcVar.ensureCapacity$kotlinx_serialization_core(i);
    }

    public abstract Array build$kotlinx_serialization_core();

    public abstract void ensureCapacity$kotlinx_serialization_core(int i);

    public abstract int getPosition$kotlinx_serialization_core();
}
