package androidx.compose.ui.layout;

import defpackage.b99;
import defpackage.dza;
import defpackage.gud;
import defpackage.k1b;
import defpackage.ri8;
import defpackage.ti8;

/* JADX INFO: loaded from: classes.dex */
public final class j extends t.a {

    @dza
    public final b99 c;

    public j(@dza b99 b99Var) {
        this.c = b99Var;
    }

    @Override // androidx.compose.ui.layout.t.a
    @dza
    public ti8 a() {
        return this.c.getLayoutDirection();
    }

    @Override // androidx.compose.ui.layout.t.a
    public int b() {
        return this.c.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.t.a
    public float current(@dza gud gudVar, float f) {
        return this.c.findRulerValue(gudVar, f);
    }

    @Override // androidx.compose.ui.layout.t.a
    @k1b
    public ri8 getCoordinates() {
        ri8 coordinates = this.c.isPlacingForAlignment$ui_release() ? null : this.c.getCoordinates();
        if (coordinates == null) {
            this.c.getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
        }
        return coordinates;
    }
}
