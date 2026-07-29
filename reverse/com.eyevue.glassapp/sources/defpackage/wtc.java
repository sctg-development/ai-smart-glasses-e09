package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wtc {
    public static final float getValue(@dza pt5 pt5Var, @k1b Object obj, @dza pc8<?> pc8Var) {
        return pt5Var.getFloatValue();
    }

    @dff
    @dza
    public static final loa mutableFloatStateOf(float f) {
        return de.createSnapshotMutableFloatState(f);
    }

    public static final void setValue(@dza loa loaVar, @k1b Object obj, @dza pc8<?> pc8Var, float f) {
        loaVar.setFloatValue(f);
    }
}
