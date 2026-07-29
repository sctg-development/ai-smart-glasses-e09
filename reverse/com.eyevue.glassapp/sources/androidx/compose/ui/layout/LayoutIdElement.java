package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.xi8;

/* JADX INFO: loaded from: classes.dex */
final class LayoutIdElement extends gha<xi8> {

    @dza
    public final Object c;

    public LayoutIdElement(@dza Object obj) {
        this.c = obj;
    }

    private final Object component1() {
        return this.c;
    }

    public static /* synthetic */ LayoutIdElement copy$default(LayoutIdElement layoutIdElement, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = layoutIdElement.c;
        }
        return layoutIdElement.copy(obj);
    }

    @dza
    public final LayoutIdElement copy(@dza Object obj) {
        return new LayoutIdElement(obj);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && t08.areEqual(this.c, ((LayoutIdElement) obj).c);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("layoutId");
        ms7Var.setValue(this.c);
    }

    @dza
    public String toString() {
        return "LayoutIdElement(layoutId=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public xi8 create() {
        return new xi8(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza xi8 xi8Var) {
        xi8Var.setLayoutId$ui_release(this.c);
    }
}
