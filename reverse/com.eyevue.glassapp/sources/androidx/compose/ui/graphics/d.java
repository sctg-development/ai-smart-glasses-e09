package androidx.compose.ui.graphics;

import defpackage.cz3;
import defpackage.ddf;
import defpackage.dza;
import defpackage.e92;
import defpackage.ez3;
import defpackage.k1b;
import defpackage.kx6;
import defpackage.lpe;
import defpackage.mhd;
import defpackage.mkh;
import defpackage.t08;
import defpackage.ti8;
import defpackage.v3f;
import defpackage.vrb;
import defpackage.zcd;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class d implements c {
    public static final int l1 = 0;
    public float H;
    public float L;
    public float M;
    public boolean Y;
    public int a;
    public float e;
    public float f;

    @k1b
    public mhd j1;

    @k1b
    public vrb k1;
    public float m;
    public float b = 1.0f;
    public float c = 1.0f;
    public float d = 1.0f;
    public long C = kx6.getDefaultShadowColor();
    public long F = kx6.getDefaultShadowColor();
    public float N = 8.0f;
    public long Q = f.b.m627getCenterSzJe1aQ();

    @dza
    public lpe X = zcd.getRectangleShape();
    public int Z = a.b.m547getAutoNrFUSI();
    public long g1 = v3f.b.m4826getUnspecifiedNHjbRc();

    @dza
    public cz3 h1 = ez3.Density$default(1.0f, 0.0f, 2, null);

    @dza
    public ti8 i1 = ti8.Ltr;

    @Override // androidx.compose.ui.graphics.c
    public float getAlpha() {
        return this.d;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo577getAmbientShadowColor0d7_KjU() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getCameraDistance() {
        return this.N;
    }

    @Override // androidx.compose.ui.graphics.c
    public boolean getClip() {
        return this.Y;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI */
    public int mo578getCompositingStrategyNrFUSI() {
        return this.Z;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.h1.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.h1.getFontScale();
    }

    @dza
    public final cz3 getGraphicsDensity$ui_release() {
        return this.h1;
    }

    @dza
    public final ti8 getLayoutDirection$ui_release() {
        return this.i1;
    }

    public final int getMutatedFields$ui_release() {
        return this.a;
    }

    @k1b
    public final vrb getOutline$ui_release() {
        return this.k1;
    }

    @Override // androidx.compose.ui.graphics.c
    @k1b
    public mhd getRenderEffect() {
        return this.j1;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getRotationX() {
        return this.H;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getRotationY() {
        return this.L;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getRotationZ() {
        return this.M;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getScaleX() {
        return this.b;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getScaleY() {
        return this.c;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getShadowElevation() {
        return this.m;
    }

    @Override // androidx.compose.ui.graphics.c
    @dza
    public lpe getShape() {
        return this.X;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo579getSizeNHjbRc() {
        return this.g1;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU */
    public long mo580getSpotShadowColor0d7_KjU() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ */
    public long mo581getTransformOriginSzJe1aQ() {
        return this.Q;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getTranslationX() {
        return this.e;
    }

    @Override // androidx.compose.ui.graphics.c
    public float getTranslationY() {
        return this.f;
    }

    public final void reset() {
        setScaleX(1.0f);
        setScaleY(1.0f);
        setAlpha(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setShadowElevation(0.0f);
        mo582setAmbientShadowColor8_81llA(kx6.getDefaultShadowColor());
        mo584setSpotShadowColor8_81llA(kx6.getDefaultShadowColor());
        setRotationX(0.0f);
        setRotationY(0.0f);
        setRotationZ(0.0f);
        setCameraDistance(8.0f);
        mo585setTransformOrigin__ExYCQ(f.b.m627getCenterSzJe1aQ());
        setShape(zcd.getRectangleShape());
        setClip(false);
        setRenderEffect(null);
        mo583setCompositingStrategyaDBOjCE(a.b.m547getAutoNrFUSI());
        m605setSizeuvyYCjk(v3f.b.m4826getUnspecifiedNHjbRc());
        this.k1 = null;
        this.a = 0;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setAlpha(float f) {
        if (this.d == f) {
            return;
        }
        this.a |= 4;
        this.d = f;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA */
    public void mo582setAmbientShadowColor8_81llA(long j) {
        if (e92.m1585equalsimpl0(this.C, j)) {
            return;
        }
        this.a |= 64;
        this.C = j;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setCameraDistance(float f) {
        if (this.N == f) {
            return;
        }
        this.a |= 2048;
        this.N = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setClip(boolean z) {
        if (this.Y != z) {
            this.a |= 16384;
            this.Y = z;
        }
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE */
    public void mo583setCompositingStrategyaDBOjCE(int i) {
        if (a.m543equalsimpl0(this.Z, i)) {
            return;
        }
        this.a |= 32768;
        this.Z = i;
    }

    public final void setGraphicsDensity$ui_release(@dza cz3 cz3Var) {
        this.h1 = cz3Var;
    }

    public final void setLayoutDirection$ui_release(@dza ti8 ti8Var) {
        this.i1 = ti8Var;
    }

    public final void setMutatedFields$ui_release(int i) {
        this.a = i;
    }

    @mkh
    public final void setOutline$ui_release(@k1b vrb vrbVar) {
        this.k1 = vrbVar;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setRenderEffect(@k1b mhd mhdVar) {
        if (t08.areEqual(this.j1, mhdVar)) {
            return;
        }
        this.a |= 131072;
        this.j1 = mhdVar;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setRotationX(float f) {
        if (this.H == f) {
            return;
        }
        this.a |= 256;
        this.H = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setRotationY(float f) {
        if (this.L == f) {
            return;
        }
        this.a |= 512;
        this.L = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setRotationZ(float f) {
        if (this.M == f) {
            return;
        }
        this.a |= 1024;
        this.M = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setScaleX(float f) {
        if (this.b == f) {
            return;
        }
        this.a |= 1;
        this.b = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setScaleY(float f) {
        if (this.c == f) {
            return;
        }
        this.a |= 2;
        this.c = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setShadowElevation(float f) {
        if (this.m == f) {
            return;
        }
        this.a |= 32;
        this.m = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setShape(@dza lpe lpeVar) {
        if (t08.areEqual(this.X, lpeVar)) {
            return;
        }
        this.a |= 8192;
        this.X = lpeVar;
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public void m605setSizeuvyYCjk(long j) {
        this.g1 = j;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA */
    public void mo584setSpotShadowColor8_81llA(long j) {
        if (e92.m1585equalsimpl0(this.F, j)) {
            return;
        }
        this.a |= 128;
        this.F = j;
    }

    @Override // androidx.compose.ui.graphics.c
    /* JADX INFO: renamed from: setTransformOrigin-__ExYCQ */
    public void mo585setTransformOrigin__ExYCQ(long j) {
        if (f.m621equalsimpl0(this.Q, j)) {
            return;
        }
        this.a |= 4096;
        this.Q = j;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setTranslationX(float f) {
        if (this.e == f) {
            return;
        }
        this.a |= 8;
        this.e = f;
    }

    @Override // androidx.compose.ui.graphics.c
    public void setTranslationY(float f) {
        if (this.f == f) {
            return;
        }
        this.a |= 16;
        this.f = f;
    }

    public final void updateOutline$ui_release() {
        this.k1 = getShape().mo3047createOutlinePq9zytI(mo579getSizeNHjbRc(), this.i1, this.h1);
    }
}
