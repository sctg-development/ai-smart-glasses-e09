package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w6f {
    public static final int getValue(@dza cv7 cv7Var, @k1b Object obj, @dza pc8<?> pc8Var) {
        return cv7Var.getIntValue();
    }

    @dff
    @dza
    public static final uoa mutableIntStateOf(int i) {
        return de.createSnapshotMutableIntState(i);
    }

    public static final void setValue(@dza uoa uoaVar, @k1b Object obj, @dza pc8<?> pc8Var, int i) {
        uoaVar.setIntValue(i);
    }
}
