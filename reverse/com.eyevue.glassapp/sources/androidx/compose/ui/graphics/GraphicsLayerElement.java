package androidx.compose.ui.graphics;

import defpackage.dza;
import defpackage.e92;
import defpackage.gha;
import defpackage.k1b;
import defpackage.lpe;
import defpackage.mhd;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends gha<e> {
    public final float C;
    public final float F;
    public final float H;
    public final float L;
    public final float M;
    public final long N;

    @dza
    public final lpe Q;
    public final boolean X;

    @k1b
    public final mhd Y;
    public final long Z;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g1;
    public final int h1;
    public final float m;

    public /* synthetic */ GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i, oo3 oo3Var) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, i);
    }

    public final float component1() {
        return this.c;
    }

    public final float component10() {
        return this.M;
    }

    /* JADX INFO: renamed from: component11-SzJe1aQ, reason: not valid java name */
    public final long m531component11SzJe1aQ() {
        return this.N;
    }

    @dza
    public final lpe component12() {
        return this.Q;
    }

    public final boolean component13() {
        return this.X;
    }

    @k1b
    public final mhd component14() {
        return this.Y;
    }

    /* JADX INFO: renamed from: component15-0d7_KjU, reason: not valid java name */
    public final long m532component150d7_KjU() {
        return this.Z;
    }

    /* JADX INFO: renamed from: component16-0d7_KjU, reason: not valid java name */
    public final long m533component160d7_KjU() {
        return this.g1;
    }

    /* JADX INFO: renamed from: component17--NrFUSI, reason: not valid java name */
    public final int m534component17NrFUSI() {
        return this.h1;
    }

    public final float component2() {
        return this.d;
    }

    public final float component3() {
        return this.e;
    }

    public final float component4() {
        return this.f;
    }

    public final float component5() {
        return this.m;
    }

    public final float component6() {
        return this.C;
    }

    public final float component7() {
        return this.F;
    }

    public final float component8() {
        return this.H;
    }

    public final float component9() {
        return this.L;
    }

    @dza
    /* JADX INFO: renamed from: copy-JVvOYNQ, reason: not valid java name */
    public final GraphicsLayerElement m535copyJVvOYNQ(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, @dza lpe lpeVar, boolean z, @k1b mhd mhdVar, long j2, long j3, int i) {
        return new GraphicsLayerElement(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, i, null);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.c, graphicsLayerElement.c) == 0 && Float.compare(this.d, graphicsLayerElement.d) == 0 && Float.compare(this.e, graphicsLayerElement.e) == 0 && Float.compare(this.f, graphicsLayerElement.f) == 0 && Float.compare(this.m, graphicsLayerElement.m) == 0 && Float.compare(this.C, graphicsLayerElement.C) == 0 && Float.compare(this.F, graphicsLayerElement.F) == 0 && Float.compare(this.H, graphicsLayerElement.H) == 0 && Float.compare(this.L, graphicsLayerElement.L) == 0 && Float.compare(this.M, graphicsLayerElement.M) == 0 && f.m621equalsimpl0(this.N, graphicsLayerElement.N) && t08.areEqual(this.Q, graphicsLayerElement.Q) && this.X == graphicsLayerElement.X && t08.areEqual(this.Y, graphicsLayerElement.Y) && e92.m1585equalsimpl0(this.Z, graphicsLayerElement.Z) && e92.m1585equalsimpl0(this.g1, graphicsLayerElement.g1) && a.m543equalsimpl0(this.h1, graphicsLayerElement.h1);
    }

    public final float getAlpha() {
        return this.e;
    }

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    public final long m536getAmbientShadowColor0d7_KjU() {
        return this.Z;
    }

    public final float getCameraDistance() {
        return this.M;
    }

    public final boolean getClip() {
        return this.X;
    }

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    public final int m537getCompositingStrategyNrFUSI() {
        return this.h1;
    }

    @k1b
    public final mhd getRenderEffect() {
        return this.Y;
    }

    public final float getRotationX() {
        return this.F;
    }

    public final float getRotationY() {
        return this.H;
    }

    public final float getRotationZ() {
        return this.L;
    }

    public final float getScaleX() {
        return this.c;
    }

    public final float getScaleY() {
        return this.d;
    }

    public final float getShadowElevation() {
        return this.C;
    }

    @dza
    public final lpe getShape() {
        return this.Q;
    }

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    public final long m538getSpotShadowColor0d7_KjU() {
        return this.g1;
    }

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    public final long m539getTransformOriginSzJe1aQ() {
        return this.N;
    }

    public final float getTranslationX() {
        return this.f;
    }

    public final float getTranslationY() {
        return this.m;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Float.hashCode(this.c) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + Float.hashCode(this.m)) * 31) + Float.hashCode(this.C)) * 31) + Float.hashCode(this.F)) * 31) + Float.hashCode(this.H)) * 31) + Float.hashCode(this.L)) * 31) + Float.hashCode(this.M)) * 31) + f.m624hashCodeimpl(this.N)) * 31) + this.Q.hashCode()) * 31) + Boolean.hashCode(this.X)) * 31;
        mhd mhdVar = this.Y;
        return ((((((iHashCode + (mhdVar == null ? 0 : mhdVar.hashCode())) * 31) + e92.m1591hashCodeimpl(this.Z)) * 31) + e92.m1591hashCodeimpl(this.g1)) * 31) + a.m544hashCodeimpl(this.h1);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("graphicsLayer");
        ms7Var.getProperties().set("scaleX", Float.valueOf(this.c));
        ms7Var.getProperties().set("scaleY", Float.valueOf(this.d));
        ms7Var.getProperties().set("alpha", Float.valueOf(this.e));
        ms7Var.getProperties().set("translationX", Float.valueOf(this.f));
        ms7Var.getProperties().set("translationY", Float.valueOf(this.m));
        ms7Var.getProperties().set("shadowElevation", Float.valueOf(this.C));
        ms7Var.getProperties().set("rotationX", Float.valueOf(this.F));
        ms7Var.getProperties().set("rotationY", Float.valueOf(this.H));
        ms7Var.getProperties().set("rotationZ", Float.valueOf(this.L));
        ms7Var.getProperties().set("cameraDistance", Float.valueOf(this.M));
        ms7Var.getProperties().set("transformOrigin", f.m614boximpl(this.N));
        ms7Var.getProperties().set("shape", this.Q);
        ms7Var.getProperties().set("clip", Boolean.valueOf(this.X));
        ms7Var.getProperties().set("renderEffect", this.Y);
        ms7Var.getProperties().set("ambientShadowColor", e92.m1574boximpl(this.Z));
        ms7Var.getProperties().set("spotShadowColor", e92.m1574boximpl(this.g1));
        ms7Var.getProperties().set("compositingStrategy", a.m540boximpl(this.h1));
    }

    @dza
    public String toString() {
        return "GraphicsLayerElement(scaleX=" + this.c + ", scaleY=" + this.d + ", alpha=" + this.e + ", translationX=" + this.f + ", translationY=" + this.m + ", shadowElevation=" + this.C + ", rotationX=" + this.F + ", rotationY=" + this.H + ", rotationZ=" + this.L + ", cameraDistance=" + this.M + ", transformOrigin=" + ((Object) f.m625toStringimpl(this.N)) + ", shape=" + this.Q + ", clip=" + this.X + ", renderEffect=" + this.Y + ", ambientShadowColor=" + ((Object) e92.m1592toStringimpl(this.Z)) + ", spotShadowColor=" + ((Object) e92.m1592toStringimpl(this.g1)) + ", compositingStrategy=" + ((Object) a.m545toStringimpl(this.h1)) + ')';
    }

    private GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.m = f5;
        this.C = f6;
        this.F = f7;
        this.H = f8;
        this.L = f9;
        this.M = f10;
        this.N = j;
        this.Q = lpeVar;
        this.X = z;
        this.Y = mhdVar;
        this.Z = j2;
        this.g1 = j3;
        this.h1 = i;
    }

    @Override // defpackage.gha
    @dza
    public e create() {
        return new e(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, this.X, this.Y, this.Z, this.g1, this.h1, null);
    }

    @Override // defpackage.gha
    public void update(@dza e eVar) {
        eVar.setScaleX(this.c);
        eVar.setScaleY(this.d);
        eVar.setAlpha(this.e);
        eVar.setTranslationX(this.f);
        eVar.setTranslationY(this.m);
        eVar.setShadowElevation(this.C);
        eVar.setRotationX(this.F);
        eVar.setRotationY(this.H);
        eVar.setRotationZ(this.L);
        eVar.setCameraDistance(this.M);
        eVar.m613setTransformOrigin__ExYCQ(this.N);
        eVar.setShape(this.Q);
        eVar.setClip(this.X);
        eVar.setRenderEffect(this.Y);
        eVar.m610setAmbientShadowColor8_81llA(this.Z);
        eVar.m612setSpotShadowColor8_81llA(this.g1);
        eVar.m611setCompositingStrategyaDBOjCE(this.h1);
        eVar.invalidateLayerBlock();
    }
}
