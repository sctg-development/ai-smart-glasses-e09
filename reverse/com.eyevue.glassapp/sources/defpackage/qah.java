package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/ValueInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,748:1\n81#2:749\n107#2,2:750\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/ValueInsets\n*L\n367#1:749\n367#1:750,2\n*E\n"})
@edf
public final class qah implements ysh {
    public static final int d = 0;

    @dza
    public final String b;

    @dza
    public final jqa c;

    public qah(@dza es7 es7Var, @dza String str) {
        this.b = str;
        this.c = o7f.mutableStateOf$default(es7Var, null, 2, null);
    }

    public boolean equals(@k1b Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qah) {
            return t08.areEqual(getValue$foundation_layout_release(), ((qah) obj).getValue$foundation_layout_release());
        }
        return false;
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return getValue$foundation_layout_release().getBottom();
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getValue$foundation_layout_release().getLeft();
    }

    @dza
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return getValue$foundation_layout_release().getRight();
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return getValue$foundation_layout_release().getTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final es7 getValue$foundation_layout_release() {
        return (es7) this.c.getValue();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public final void setValue$foundation_layout_release(@dza es7 es7Var) {
        this.c.setValue(es7Var);
    }

    @dza
    public String toString() {
        return this.b + "(left=" + getValue$foundation_layout_release().getLeft() + ", top=" + getValue$foundation_layout_release().getTop() + ", right=" + getValue$foundation_layout_release().getRight() + ", bottom=" + getValue$foundation_layout_release().getBottom() + ')';
    }
}
