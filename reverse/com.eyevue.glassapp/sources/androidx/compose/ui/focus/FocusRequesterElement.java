package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.pb6;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusRequesterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterElement\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,81:1\n735#2,2:82\n728#2,2:84\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterElement\n*L\n57#1:82,2\n59#1:84,2\n*E\n"})
final class FocusRequesterElement extends gha<pb6> {

    @dza
    public final l c;

    public FocusRequesterElement(@dza l lVar) {
        this.c = lVar;
    }

    public static /* synthetic */ FocusRequesterElement copy$default(FocusRequesterElement focusRequesterElement, l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = focusRequesterElement.c;
        }
        return focusRequesterElement.copy(lVar);
    }

    @dza
    public final l component1() {
        return this.c;
    }

    @dza
    public final FocusRequesterElement copy(@dza l lVar) {
        return new FocusRequesterElement(lVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && t08.areEqual(this.c, ((FocusRequesterElement) obj).c);
    }

    @dza
    public final l getFocusRequester() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("focusRequester");
        ms7Var.getProperties().set("focusRequester", this.c);
    }

    @dza
    public String toString() {
        return "FocusRequesterElement(focusRequester=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public pb6 create() {
        return new pb6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza pb6 pb6Var) {
        pb6Var.getFocusRequester().getFocusRequesterNodes$ui_release().remove(pb6Var);
        pb6Var.setFocusRequester(this.c);
        pb6Var.getFocusRequester().getFocusRequesterNodes$ui_release().add(pb6Var);
    }
}
