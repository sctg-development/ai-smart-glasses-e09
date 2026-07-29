package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lyc {
    @bq7
    @nxe(version = "1.4")
    private static final <V> V getValue(qc8<? extends V> qc8Var, Object obj, pc8<?> pc8Var) {
        t08.checkNotNullParameter(qc8Var, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        return qc8Var.get();
    }

    @bq7
    @nxe(version = "1.4")
    private static final <V> void setValue(kc8<V> kc8Var, Object obj, pc8<?> pc8Var, V v) {
        t08.checkNotNullParameter(kc8Var, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        kc8Var.set(v);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T, V> V getValue(rc8<T, ? extends V> rc8Var, T t, pc8<?> pc8Var) {
        t08.checkNotNullParameter(rc8Var, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        return rc8Var.get(t);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T, V> void setValue(lc8<T, V> lc8Var, T t, pc8<?> pc8Var, V v) {
        t08.checkNotNullParameter(lc8Var, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        lc8Var.set(t, v);
    }
}
