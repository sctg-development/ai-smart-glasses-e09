package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a7f {
    public static final long getValue(@dza u89 u89Var, @k1b Object obj, @dza pc8<?> pc8Var) {
        return u89Var.getLongValue();
    }

    @dff
    @dza
    public static final gpa mutableLongStateOf(long j) {
        return de.createSnapshotMutableLongState(j);
    }

    public static final void setValue(@dza gpa gpaVar, @k1b Object obj, @dza pc8<?> pc8Var, long j) {
        gpaVar.setLongValue(j);
    }
}
