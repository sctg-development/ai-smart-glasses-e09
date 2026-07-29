package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.gtb;
import defpackage.ri8;
import defpackage.ti8;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t.a {

    @dza
    public final gtb c;

    public s(@dza gtb gtbVar) {
        this.c = gtbVar;
    }

    @Override // androidx.compose.ui.layout.t.a
    @dza
    public ti8 a() {
        return this.c.getLayoutDirection();
    }

    @Override // androidx.compose.ui.layout.t.a
    public int b() {
        return this.c.getRoot().getWidth();
    }

    @Override // androidx.compose.ui.layout.t.a
    @dza
    public ri8 getCoordinates() {
        return this.c.getRoot().getOuterCoordinator$ui_release();
    }

    @dza
    public final gtb getOwner() {
        return this.c;
    }
}
