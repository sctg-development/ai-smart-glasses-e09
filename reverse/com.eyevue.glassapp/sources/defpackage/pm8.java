package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class pm8 extends e.d implements i0c {
    public static final int g1 = 8;

    @k1b
    public dl5<Float> X;

    @k1b
    public dl5<gu7> Y;

    @k1b
    public dl5<Float> Z;

    public pm8(@k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        this.X = dl5Var;
        this.Y = dl5Var2;
        this.Z = dl5Var3;
    }

    @k1b
    public final dl5<Float> getFadeInSpec() {
        return this.X;
    }

    @k1b
    public final dl5<Float> getFadeOutSpec() {
        return this.Z;
    }

    @k1b
    public final dl5<gu7> getPlacementSpec() {
        return this.Y;
    }

    @Override // defpackage.i0c
    @dza
    public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        return this;
    }

    public final void setFadeInSpec(@k1b dl5<Float> dl5Var) {
        this.X = dl5Var;
    }

    public final void setFadeOutSpec(@k1b dl5<Float> dl5Var) {
        this.Z = dl5Var;
    }

    public final void setPlacementSpec(@k1b dl5<gu7> dl5Var) {
        this.Y = dl5Var;
    }
}
