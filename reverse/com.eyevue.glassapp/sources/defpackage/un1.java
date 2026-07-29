package defpackage;

import androidx.compose.ui.focus.i;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,357:1\n66#2,9:358\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n*L\n340#1:358,9\n*E\n"})
public final class un1 implements i {

    @dza
    public static final un1 a = new un1();

    @k1b
    public static Boolean b;

    private un1() {
    }

    @Override // androidx.compose.ui.focus.i
    public boolean getCanFocus() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        op7.throwIllegalStateExceptionForNullCheck("canFocus is read before it is written");
        throw new bg8();
    }

    public final boolean isCanFocusSet() {
        return b != null;
    }

    public final void reset() {
        b = null;
    }

    @Override // androidx.compose.ui.focus.i
    public void setCanFocus(boolean z) {
        b = Boolean.valueOf(z);
    }
}
