package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.dza;
import defpackage.e92;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jj8;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.lpe;
import defpackage.mhd;
import defpackage.nxa;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.qxa;
import defpackage.u1h;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsLayerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/SimpleGraphicsLayerModifier\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,672:1\n76#2:673\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/SimpleGraphicsLayerModifier\n*L\n636#1:673\n*E\n"})
public final class e extends androidx.compose.ui.e.d implements jj8 {
    public float X;
    public float Y;
    public float Z;
    public float g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public float m1;
    public long n1;

    @dza
    public lpe o1;
    public boolean p1;

    @k1b
    public mhd q1;
    public long r1;
    public long s1;
    public int t1;

    @dza
    public gm6<? super c, u1h> u1;

    public static final class a extends ah8 implements gm6<c, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(c cVar) {
            invoke2(cVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza c cVar) {
            cVar.setScaleX(e.this.getScaleX());
            cVar.setScaleY(e.this.getScaleY());
            cVar.setAlpha(e.this.getAlpha());
            cVar.setTranslationX(e.this.getTranslationX());
            cVar.setTranslationY(e.this.getTranslationY());
            cVar.setShadowElevation(e.this.getShadowElevation());
            cVar.setRotationX(e.this.getRotationX());
            cVar.setRotationY(e.this.getRotationY());
            cVar.setRotationZ(e.this.getRotationZ());
            cVar.setCameraDistance(e.this.getCameraDistance());
            cVar.mo585setTransformOrigin__ExYCQ(e.this.m609getTransformOriginSzJe1aQ());
            cVar.setShape(e.this.getShape());
            cVar.setClip(e.this.getClip());
            cVar.setRenderEffect(e.this.getRenderEffect());
            cVar.mo582setAmbientShadowColor8_81llA(e.this.m606getAmbientShadowColor0d7_KjU());
            cVar.mo584setSpotShadowColor8_81llA(e.this.m608getSpotShadowColor0d7_KjU());
            cVar.mo583setCompositingStrategyaDBOjCE(e.this.m607getCompositingStrategyNrFUSI());
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar, e eVar) {
            super(1);
            this.a = tVar;
            this.b = eVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeWithLayer$default(aVar, this.a, 0, 0, 0.0f, this.b.u1, 4, (Object) null);
        }
    }

    public /* synthetic */ e(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i, oo3 oo3Var) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, i);
    }

    public final float getAlpha() {
        return this.Z;
    }

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    public final long m606getAmbientShadowColor0d7_KjU() {
        return this.r1;
    }

    public final float getCameraDistance() {
        return this.m1;
    }

    public final boolean getClip() {
        return this.p1;
    }

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    public final int m607getCompositingStrategyNrFUSI() {
        return this.t1;
    }

    @k1b
    public final mhd getRenderEffect() {
        return this.q1;
    }

    public final float getRotationX() {
        return this.j1;
    }

    public final float getRotationY() {
        return this.k1;
    }

    public final float getRotationZ() {
        return this.l1;
    }

    public final float getScaleX() {
        return this.X;
    }

    public final float getScaleY() {
        return this.Y;
    }

    public final float getShadowElevation() {
        return this.i1;
    }

    @dza
    public final lpe getShape() {
        return this.o1;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    public final long m608getSpotShadowColor0d7_KjU() {
        return this.s1;
    }

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    public final long m609getTransformOriginSzJe1aQ() {
        return this.n1;
    }

    public final float getTranslationX() {
        return this.g1;
    }

    public final float getTranslationY() {
        return this.h1;
    }

    public final void invalidateLayerBlock() {
        nxa wrapped$ui_release = xw3.m5280requireCoordinator64DMado(this, qxa.m4014constructorimpl(2)).getWrapped$ui_release();
        if (wrapped$ui_release != null) {
            wrapped$ui_release.updateLayerBlock(this.u1, true);
        }
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new b(tVarMo1911measureBRTryo0, this), 4, null);
    }

    public final void setAlpha(float f) {
        this.Z = f;
    }

    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    public final void m610setAmbientShadowColor8_81llA(long j) {
        this.r1 = j;
    }

    public final void setCameraDistance(float f) {
        this.m1 = f;
    }

    public final void setClip(boolean z) {
        this.p1 = z;
    }

    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
    public final void m611setCompositingStrategyaDBOjCE(int i) {
        this.t1 = i;
    }

    public final void setRenderEffect(@k1b mhd mhdVar) {
        this.q1 = mhdVar;
    }

    public final void setRotationX(float f) {
        this.j1 = f;
    }

    public final void setRotationY(float f) {
        this.k1 = f;
    }

    public final void setRotationZ(float f) {
        this.l1 = f;
    }

    public final void setScaleX(float f) {
        this.X = f;
    }

    public final void setScaleY(float f) {
        this.Y = f;
    }

    public final void setShadowElevation(float f) {
        this.i1 = f;
    }

    public final void setShape(@dza lpe lpeVar) {
        this.o1 = lpeVar;
    }

    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    public final void m612setSpotShadowColor8_81llA(long j) {
        this.s1 = j;
    }

    /* JADX INFO: renamed from: setTransformOrigin-__ExYCQ, reason: not valid java name */
    public final void m613setTransformOrigin__ExYCQ(long j) {
        this.n1 = j;
    }

    public final void setTranslationX(float f) {
        this.g1 = f;
    }

    public final void setTranslationY(float f) {
        this.h1 = f;
    }

    @dza
    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.X + ", scaleY=" + this.Y + ", alpha = " + this.Z + ", translationX=" + this.g1 + ", translationY=" + this.h1 + ", shadowElevation=" + this.i1 + ", rotationX=" + this.j1 + ", rotationY=" + this.k1 + ", rotationZ=" + this.l1 + ", cameraDistance=" + this.m1 + ", transformOrigin=" + ((Object) f.m625toStringimpl(this.n1)) + ", shape=" + this.o1 + ", clip=" + this.p1 + ", renderEffect=" + this.q1 + ", ambientShadowColor=" + ((Object) e92.m1592toStringimpl(this.r1)) + ", spotShadowColor=" + ((Object) e92.m1592toStringimpl(this.s1)) + ", compositingStrategy=" + ((Object) androidx.compose.ui.graphics.a.m545toStringimpl(this.t1)) + ')';
    }

    public /* synthetic */ e(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i, int i2, oo3 oo3Var) {
        this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, lpeVar, z, mhdVar, j2, j3, (i2 & 65536) != 0 ? androidx.compose.ui.graphics.a.b.m547getAutoNrFUSI() : i, null);
    }

    private e(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, lpe lpeVar, boolean z, mhd mhdVar, long j2, long j3, int i) {
        this.X = f;
        this.Y = f2;
        this.Z = f3;
        this.g1 = f4;
        this.h1 = f5;
        this.i1 = f6;
        this.j1 = f7;
        this.k1 = f8;
        this.l1 = f9;
        this.m1 = f10;
        this.n1 = j;
        this.o1 = lpeVar;
        this.p1 = z;
        this.q1 = mhdVar;
        this.r1 = j2;
        this.s1 = j3;
        this.t1 = i;
        this.u1 = new a();
    }
}
