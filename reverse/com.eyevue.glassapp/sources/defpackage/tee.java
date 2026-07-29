package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,234:1\n33#2,6:235\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n*L\n53#1:235,6\n*E\n"})
public final class tee {
    public static final int c = 8;

    @dza
    public final mee a;

    @dza
    public final toa b = wu7.mutableIntSetOf();

    public tee(@dza see seeVar, @dza eu7<vee> eu7Var) {
        this.a = seeVar.getUnmergedConfig$ui_release();
        List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
        int size = replacedChildren$ui_release.size();
        for (int i = 0; i < size; i++) {
            see seeVar2 = replacedChildren$ui_release.get(i);
            if (eu7Var.contains(seeVar2.getId())) {
                this.b.add(seeVar2.getId());
            }
        }
    }

    @dza
    public final toa getChildren() {
        return this.b;
    }

    @dza
    public final mee getUnmergedConfig() {
        return this.a;
    }
}
