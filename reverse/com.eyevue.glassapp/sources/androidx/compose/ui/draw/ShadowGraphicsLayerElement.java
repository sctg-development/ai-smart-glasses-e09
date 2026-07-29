package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.c;
import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.e92;
import defpackage.gha;
import defpackage.gm6;
import defpackage.j41;
import defpackage.k1b;
import defpackage.lpe;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ShadowGraphicsLayerElement extends gha<j41> {
    public static final int C = 0;
    public final float c;

    @dza
    public final lpe d;
    public final boolean e;
    public final long f;
    public final long m;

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
            cVar.setShadowElevation(cVar.mo648toPx0680j_4(ShadowGraphicsLayerElement.this.m470getElevationD9Ej5fM()));
            cVar.setShape(ShadowGraphicsLayerElement.this.getShape());
            cVar.setClip(ShadowGraphicsLayerElement.this.getClip());
            cVar.mo582setAmbientShadowColor8_81llA(ShadowGraphicsLayerElement.this.m469getAmbientColor0d7_KjU());
            cVar.mo584setSpotShadowColor8_81llA(ShadowGraphicsLayerElement.this.m471getSpotColor0d7_KjU());
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f, lpe lpeVar, boolean z, long j, long j2, oo3 oo3Var) {
        this(f, lpeVar, z, j, j2);
    }

    /* JADX INFO: renamed from: copy-gNMxBKI$default, reason: not valid java name */
    public static /* synthetic */ ShadowGraphicsLayerElement m464copygNMxBKI$default(ShadowGraphicsLayerElement shadowGraphicsLayerElement, float f, lpe lpeVar, boolean z, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = shadowGraphicsLayerElement.c;
        }
        if ((i & 2) != 0) {
            lpeVar = shadowGraphicsLayerElement.d;
        }
        lpe lpeVar2 = lpeVar;
        if ((i & 4) != 0) {
            z = shadowGraphicsLayerElement.e;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            j = shadowGraphicsLayerElement.f;
        }
        long j3 = j;
        if ((i & 16) != 0) {
            j2 = shadowGraphicsLayerElement.m;
        }
        return shadowGraphicsLayerElement.m468copygNMxBKI(f, lpeVar2, z2, j3, j2);
    }

    private final gm6<c, u1h> createBlock() {
        return new a();
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m465component1D9Ej5fM() {
        return this.c;
    }

    @dza
    public final lpe component2() {
        return this.d;
    }

    public final boolean component3() {
        return this.e;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name */
    public final long m466component40d7_KjU() {
        return this.f;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    public final long m467component50d7_KjU() {
        return this.m;
    }

    @dza
    /* JADX INFO: renamed from: copy-gNMxBKI, reason: not valid java name */
    public final ShadowGraphicsLayerElement m468copygNMxBKI(float f, @dza lpe lpeVar, boolean z, long j, long j2) {
        return new ShadowGraphicsLayerElement(f, lpeVar, z, j, j2, null);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return yf4.m5431equalsimpl0(this.c, shadowGraphicsLayerElement.c) && t08.areEqual(this.d, shadowGraphicsLayerElement.d) && this.e == shadowGraphicsLayerElement.e && e92.m1585equalsimpl0(this.f, shadowGraphicsLayerElement.f) && e92.m1585equalsimpl0(this.m, shadowGraphicsLayerElement.m);
    }

    /* JADX INFO: renamed from: getAmbientColor-0d7_KjU, reason: not valid java name */
    public final long m469getAmbientColor0d7_KjU() {
        return this.f;
    }

    public final boolean getClip() {
        return this.e;
    }

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m470getElevationD9Ej5fM() {
        return this.c;
    }

    @dza
    public final lpe getShape() {
        return this.d;
    }

    /* JADX INFO: renamed from: getSpotColor-0d7_KjU, reason: not valid java name */
    public final long m471getSpotColor0d7_KjU() {
        return this.m;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((yf4.m5432hashCodeimpl(this.c) * 31) + this.d.hashCode()) * 31) + Boolean.hashCode(this.e)) * 31) + e92.m1591hashCodeimpl(this.f)) * 31) + e92.m1591hashCodeimpl(this.m);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("shadow");
        ms7Var.getProperties().set("elevation", yf4.m5424boximpl(this.c));
        ms7Var.getProperties().set("shape", this.d);
        ms7Var.getProperties().set("clip", Boolean.valueOf(this.e));
        ms7Var.getProperties().set("ambientColor", e92.m1574boximpl(this.f));
        ms7Var.getProperties().set("spotColor", e92.m1574boximpl(this.m));
    }

    @dza
    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", shape=" + this.d + ", clip=" + this.e + ", ambientColor=" + ((Object) e92.m1592toStringimpl(this.f)) + ", spotColor=" + ((Object) e92.m1592toStringimpl(this.m)) + ')';
    }

    private ShadowGraphicsLayerElement(float f, lpe lpeVar, boolean z, long j, long j2) {
        this.c = f;
        this.d = lpeVar;
        this.e = z;
        this.f = j;
        this.m = j2;
    }

    @Override // defpackage.gha
    @dza
    public j41 create() {
        return new j41(createBlock());
    }

    @Override // defpackage.gha
    public void update(@dza j41 j41Var) {
        j41Var.setLayerBlock(createBlock());
        j41Var.invalidateLayerBlock();
    }
}
