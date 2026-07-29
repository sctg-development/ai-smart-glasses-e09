package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s6f {
    public static final double getValue(@dza pd4 pd4Var, @k1b Object obj, @dza pc8<?> pc8Var) {
        return pd4Var.getDoubleValue();
    }

    @dff
    @dza
    public static final eoa mutableDoubleStateOf(double d) {
        return de.createSnapshotMutableDoubleState(d);
    }

    public static final void setValue(@dza eoa eoaVar, @k1b Object obj, @dza pc8<?> pc8Var, double d) {
        eoaVar.setDoubleValue(d);
    }
}
