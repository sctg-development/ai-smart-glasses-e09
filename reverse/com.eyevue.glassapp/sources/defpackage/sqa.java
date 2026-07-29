package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/MutableWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,748:1\n81#2:749\n107#2,2:750\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/MutableWindowInsets\n*L\n83#1:749\n83#1:750,2\n*E\n"})
@b65
public final class sqa implements ysh {
    public static final int c = 0;

    @dza
    public final jqa b;

    /* JADX WARN: Multi-variable type inference failed */
    public sqa() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return getInsets().getBottom(cz3Var);
    }

    @dza
    public final ysh getInsets() {
        return (ysh) this.b.getValue();
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getInsets().getLeft(cz3Var, ti8Var);
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getInsets().getRight(cz3Var, ti8Var);
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return getInsets().getTop(cz3Var);
    }

    public final void setInsets(@dza ysh yshVar) {
        this.b.setValue(yshVar);
    }

    public sqa(@dza ysh yshVar) {
        this.b = o7f.mutableStateOf$default(yshVar, null, 2, null);
    }

    public /* synthetic */ sqa(ysh yshVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? jvh.WindowInsets(0, 0, 0, 0) : yshVar);
    }
}
