package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,785:1\n81#2:786\n107#2,2:787\n81#2:789\n107#2,2:790\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n*L\n59#1:786\n59#1:787,2\n65#1:789\n65#1:790,2\n*E\n"})
@edf
public final class lw implements ysh {
    public static final int f = 0;
    public final int b;

    @dza
    public final String c;

    @dza
    public final jqa d = o7f.mutableStateOf$default(yr7.e, null, 2, null);

    @dza
    public final jqa e = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    public lw(int i, @dza String str) {
        this.b = i;
        this.c = str;
    }

    private final void setVisible(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lw) && this.b == ((lw) obj).b;
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return getInsets$foundation_layout_release().d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final yr7 getInsets$foundation_layout_release() {
        return (yr7) this.d.getValue();
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getInsets$foundation_layout_release().a;
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getInsets$foundation_layout_release().c;
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return getInsets$foundation_layout_release().b;
    }

    public final int getType$foundation_layout_release() {
        return this.b;
    }

    public int hashCode() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isVisible() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final void setInsets$foundation_layout_release(@dza yr7 yr7Var) {
        this.d.setValue(yr7Var);
    }

    @dza
    public String toString() {
        return this.c + '(' + getInsets$foundation_layout_release().a + ", " + getInsets$foundation_layout_release().b + ", " + getInsets$foundation_layout_release().c + ", " + getInsets$foundation_layout_release().d + ')';
    }

    public final void update$foundation_layout_release(@dza vth vthVar, int i) {
        if (i == 0 || (i & this.b) != 0) {
            setInsets$foundation_layout_release(vthVar.getInsets(this.b));
            setVisible(vthVar.isVisible(this.b));
        }
    }
}
