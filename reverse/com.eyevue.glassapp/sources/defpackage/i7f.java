package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i7f {
    @dza
    @edf
    public static final pd4 asDoubleState(@dza bff<Double> bffVar) {
        return bffVar instanceof pd4 ? (pd4) bffVar : new c0h(bffVar);
    }

    @dza
    @edf
    public static final pt5 asFloatState(@dza bff<Float> bffVar) {
        return bffVar instanceof pt5 ? (pt5) bffVar : new d0h(bffVar);
    }

    @dza
    @edf
    public static final cv7 asIntState(@dza bff<Integer> bffVar) {
        return bffVar instanceof cv7 ? (cv7) bffVar : new e0h(bffVar);
    }

    @dza
    @edf
    public static final u89 asLongState(@dza bff<Long> bffVar) {
        return bffVar instanceof u89 ? (u89) bffVar : new f0h(bffVar);
    }
}
