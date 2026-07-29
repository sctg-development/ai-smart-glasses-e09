package androidx.compose.ui.input.key;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.sd8;
import defpackage.t08;
import defpackage.yw7;

/* JADX INFO: loaded from: classes.dex */
final class SoftKeyboardInterceptionElement extends gha<yw7> {

    @k1b
    public final gm6<sd8, Boolean> c;

    @k1b
    public final gm6<sd8, Boolean> d;

    /* JADX WARN: Multi-variable type inference failed */
    public SoftKeyboardInterceptionElement(@k1b gm6<? super sd8, Boolean> gm6Var, @k1b gm6<? super sd8, Boolean> gm6Var2) {
        this.c = gm6Var;
        this.d = gm6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SoftKeyboardInterceptionElement copy$default(SoftKeyboardInterceptionElement softKeyboardInterceptionElement, gm6 gm6Var, gm6 gm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = softKeyboardInterceptionElement.c;
        }
        if ((i & 2) != 0) {
            gm6Var2 = softKeyboardInterceptionElement.d;
        }
        return softKeyboardInterceptionElement.copy(gm6Var, gm6Var2);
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
    public final SoftKeyboardInterceptionElement copy(@k1b gm6<? super sd8, Boolean> gm6Var, @k1b gm6<? super sd8, Boolean> gm6Var2) {
        return new SoftKeyboardInterceptionElement(gm6Var, gm6Var2);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SoftKeyboardInterceptionElement)) {
            return false;
        }
        SoftKeyboardInterceptionElement softKeyboardInterceptionElement = (SoftKeyboardInterceptionElement) obj;
        return t08.areEqual(this.c, softKeyboardInterceptionElement.c) && t08.areEqual(this.d, softKeyboardInterceptionElement.d);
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
            ms7Var.setName("onKeyToSoftKeyboardInterceptedEvent");
            ms7Var.getProperties().set("onKeyToSoftKeyboardInterceptedEvent", gm6Var);
        }
        gm6<sd8, Boolean> gm6Var2 = this.d;
        if (gm6Var2 != null) {
            ms7Var.setName("onPreKeyToSoftKeyboardInterceptedEvent");
            ms7Var.getProperties().set("onPreKeyToSoftKeyboardInterceptedEvent", gm6Var2);
        }
    }

    @dza
    public String toString() {
        return "SoftKeyboardInterceptionElement(onKeyEvent=" + this.c + ", onPreKeyEvent=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public yw7 create() {
        return new yw7(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza yw7 yw7Var) {
        yw7Var.setOnEvent(this.c);
        yw7Var.setOnPreEvent(this.d);
    }
}
