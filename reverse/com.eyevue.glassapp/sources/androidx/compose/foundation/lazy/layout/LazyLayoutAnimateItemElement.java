package androidx.compose.foundation.lazy.layout;

import defpackage.ddf;
import defpackage.dl5;
import defpackage.dza;
import defpackage.gha;
import defpackage.gu7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.pm8;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class LazyLayoutAnimateItemElement extends gha<pm8> {
    public static final int f = 0;

    @k1b
    public final dl5<Float> c;

    @k1b
    public final dl5<gu7> d;

    @k1b
    public final dl5<Float> e;

    public LazyLayoutAnimateItemElement(@k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        this.c = dl5Var;
        this.d = dl5Var2;
        this.e = dl5Var3;
    }

    private final dl5<Float> component1() {
        return this.c;
    }

    private final dl5<gu7> component2() {
        return this.d;
    }

    private final dl5<Float> component3() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LazyLayoutAnimateItemElement copy$default(LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement, dl5 dl5Var, dl5 dl5Var2, dl5 dl5Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            dl5Var = lazyLayoutAnimateItemElement.c;
        }
        if ((i & 2) != 0) {
            dl5Var2 = lazyLayoutAnimateItemElement.d;
        }
        if ((i & 4) != 0) {
            dl5Var3 = lazyLayoutAnimateItemElement.e;
        }
        return lazyLayoutAnimateItemElement.copy(dl5Var, dl5Var2, dl5Var3);
    }

    @dza
    public final LazyLayoutAnimateItemElement copy(@k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        return new LazyLayoutAnimateItemElement(dl5Var, dl5Var2, dl5Var3);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = (LazyLayoutAnimateItemElement) obj;
        return t08.areEqual(this.c, lazyLayoutAnimateItemElement.c) && t08.areEqual(this.d, lazyLayoutAnimateItemElement.d) && t08.areEqual(this.e, lazyLayoutAnimateItemElement.e);
    }

    @Override // defpackage.gha
    public int hashCode() {
        dl5<Float> dl5Var = this.c;
        int iHashCode = (dl5Var == null ? 0 : dl5Var.hashCode()) * 31;
        dl5<gu7> dl5Var2 = this.d;
        int iHashCode2 = (iHashCode + (dl5Var2 == null ? 0 : dl5Var2.hashCode())) * 31;
        dl5<Float> dl5Var3 = this.e;
        return iHashCode2 + (dl5Var3 != null ? dl5Var3.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("animateItem");
        ms7Var.getProperties().set("fadeInSpec", this.c);
        ms7Var.getProperties().set("placementSpec", this.d);
        ms7Var.getProperties().set("fadeOutSpec", this.e);
    }

    @dza
    public String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.c + ", placementSpec=" + this.d + ", fadeOutSpec=" + this.e + ')';
    }

    @Override // defpackage.gha
    @dza
    public pm8 create() {
        return new pm8(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza pm8 pm8Var) {
        pm8Var.setFadeInSpec(this.c);
        pm8Var.setPlacementSpec(this.d);
        pm8Var.setFadeOutSpec(this.e);
    }
}
