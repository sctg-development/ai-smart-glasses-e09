package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nIntrinsicsPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,80:1\n81#2:81\n107#2,2:82\n*S KotlinDebug\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n*L\n30#1:81\n30#1:82,2\n*E\n"})
public final class x08 {
    public static final int c = 8;

    @dza
    public final qj8 a;

    @dza
    public final jqa b;

    public x08(@dza qj8 qj8Var, @dza iy9 iy9Var) {
        this.a = qj8Var;
        this.b = o7f.mutableStateOf$default(iy9Var, null, 2, null);
    }

    private final iy9 getMeasurePolicyState() {
        return (iy9) this.b.getValue();
    }

    private final void setMeasurePolicyState(iy9 iy9Var) {
        this.b.setValue(iy9Var);
    }

    @dza
    public final qj8 getLayoutNode() {
        return this.a;
    }

    public final int maxIntrinsicHeight(int i) {
        return getMeasurePolicyState().maxIntrinsicHeight(this.a.getOuterCoordinator$ui_release(), this.a.getChildMeasurables$ui_release(), i);
    }

    public final int maxIntrinsicWidth(int i) {
        return getMeasurePolicyState().maxIntrinsicWidth(this.a.getOuterCoordinator$ui_release(), this.a.getChildMeasurables$ui_release(), i);
    }

    public final int maxLookaheadIntrinsicHeight(int i) {
        return getMeasurePolicyState().maxIntrinsicHeight(this.a.getOuterCoordinator$ui_release(), this.a.getChildLookaheadMeasurables$ui_release(), i);
    }

    public final int maxLookaheadIntrinsicWidth(int i) {
        return getMeasurePolicyState().maxIntrinsicWidth(this.a.getOuterCoordinator$ui_release(), this.a.getChildLookaheadMeasurables$ui_release(), i);
    }

    public final int minIntrinsicHeight(int i) {
        return getMeasurePolicyState().minIntrinsicHeight(this.a.getOuterCoordinator$ui_release(), this.a.getChildMeasurables$ui_release(), i);
    }

    public final int minIntrinsicWidth(int i) {
        return getMeasurePolicyState().minIntrinsicWidth(this.a.getOuterCoordinator$ui_release(), this.a.getChildMeasurables$ui_release(), i);
    }

    public final int minLookaheadIntrinsicHeight(int i) {
        return getMeasurePolicyState().minIntrinsicHeight(this.a.getOuterCoordinator$ui_release(), this.a.getChildLookaheadMeasurables$ui_release(), i);
    }

    public final int minLookaheadIntrinsicWidth(int i) {
        return getMeasurePolicyState().minIntrinsicWidth(this.a.getOuterCoordinator$ui_release(), this.a.getChildLookaheadMeasurables$ui_release(), i);
    }

    public final void updateFrom(@dza iy9 iy9Var) {
        setMeasurePolicyState(iy9Var);
    }
}
