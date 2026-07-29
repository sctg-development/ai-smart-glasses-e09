package androidx.compose.ui.input.key;

import defpackage.dza;
import defpackage.ge8;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.sd8;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends gha<ge8> {

    @k1b
    public final gm6<sd8, Boolean> c;

    @k1b
    public final gm6<sd8, Boolean> d;

    /* JADX WARN: Multi-variable type inference failed */
    public KeyInputElement(@k1b gm6<? super sd8, Boolean> gm6Var, @k1b gm6<? super sd8, Boolean> gm6Var2) {
        this.c = gm6Var;
        this.d = gm6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyInputElement copy$default(KeyInputElement keyInputElement, gm6 gm6Var, gm6 gm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = keyInputElement.c;
        }
        if ((i & 2) != 0) {
            gm6Var2 = keyInputElement.d;
        }
        return keyInputElement.copy(gm6Var, gm6Var2);
    }

    @k1b
    public final gm6<sd8, Boolean> component1() {
        return this.c;
    }

    @k1b
    public final gm6<sd8, Boolean> component2() {
        return this.d;
    }

    @dza
    public final KeyInputElement copy(@k1b gm6<? super sd8, Boolean> gm6Var, @k1b gm6<? super sd8, Boolean> gm6Var2) {
        return new KeyInputElement(gm6Var, gm6Var2);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return t08.areEqual(this.c, keyInputElement.c) && t08.areEqual(this.d, keyInputElement.d);
    }

    @k1b
    public final gm6<sd8, Boolean> getOnKeyEvent() {
        return this.c;
    }

    @k1b
    public final gm6<sd8, Boolean> getOnPreKeyEvent() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        gm6<sd8, Boolean> gm6Var = this.c;
        int iHashCode = (gm6Var == null ? 0 : gm6Var.hashCode()) * 31;
        gm6<sd8, Boolean> gm6Var2 = this.d;
        return iHashCode + (gm6Var2 != null ? gm6Var2.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        gm6<sd8, Boolean> gm6Var = this.c;
        if (gm6Var != null) {
            ms7Var.setName("onKeyEvent");
            ms7Var.getProperties().set("onKeyEvent", gm6Var);
        }
        gm6<sd8, Boolean> gm6Var2 = this.d;
        if (gm6Var2 != null) {
            ms7Var.setName("onPreviewKeyEvent");
            ms7Var.getProperties().set("onPreviewKeyEvent", gm6Var2);
        }
    }

    @dza
    public String toString() {
        return "KeyInputElement(onKeyEvent=" + this.c + ", onPreKeyEvent=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public ge8 create() {
        return new ge8(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza ge8 ge8Var) {
        ge8Var.setOnEvent(this.c);
        ge8Var.setOnPreEvent(this.d);
    }
}
