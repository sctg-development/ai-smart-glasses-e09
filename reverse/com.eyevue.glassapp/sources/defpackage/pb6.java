package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.l;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusRequesterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,81:1\n728#2,2:82\n735#2,2:84\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n*L\n73#1:82,2\n77#1:84,2\n*E\n"})
public final class pb6 extends e.d implements ob6 {

    @dza
    public l X;

    public pb6(@dza l lVar) {
        this.X = lVar;
    }

    @dza
    public final l getFocusRequester() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        super.onAttach();
        this.X.getFocusRequesterNodes$ui_release().add(this);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        this.X.getFocusRequesterNodes$ui_release().remove(this);
        super.onDetach();
    }

    public final void setFocusRequester(@dza l lVar) {
        this.X = lVar;
    }
}
