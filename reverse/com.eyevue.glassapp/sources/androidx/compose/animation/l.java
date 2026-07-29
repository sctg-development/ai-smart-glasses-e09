package androidx.compose.animation;

import defpackage.ah8;
import defpackage.cgd;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fi8;
import defpackage.gx6;
import defpackage.ix6;
import defpackage.jo7;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.kib;
import defpackage.loa;
import defpackage.m22;
import defpackage.o7f;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.ph4;
import defpackage.ri8;
import defpackage.sa1;
import defpackage.sqe;
import defpackage.t08;
import defpackage.u1h;
import defpackage.vtc;
import defpackage.w1c;
import defpackage.wh4;
import defpackage.yu7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElementInternalState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,254:1\n76#2:255\n109#2,2:256\n81#3:258\n107#3,2:259\n81#3:261\n107#3,2:262\n81#3:264\n107#3,2:265\n81#3:267\n107#3,2:268\n81#3:270\n107#3,2:271\n81#3:273\n107#3,2:274\n81#3:276\n107#3,2:277\n81#3:315\n107#3,2:316\n70#4,4:279\n244#5,5:283\n272#5,9:288\n128#5,7:297\n282#5,4:304\n128#5,7:308\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElementInternalState\n*L\n180#1:255\n180#1:256,2\n182#1:258\n182#1:259,2\n183#1:261\n183#1:262,2\n184#1:264\n184#1:265,2\n185#1:267\n185#1:268,2\n186#1:270\n186#1:271,2\n187#1:273\n187#1:274,2\n188#1:276\n188#1:277,2\n230#1:315\n230#1:316,2\n199#1:279,4\n201#1:283,5\n201#1:288,9\n202#1:297,7\n201#1:304,4\n206#1:308,7\n*E\n"})
public final class l implements fi8, cgd {
    public static final int N = 8;

    @dza
    public final jqa C;

    @k1b
    public w1c F;

    @k1b
    public l L;

    @dza
    public final loa a;

    @dza
    public final jqa b;

    @dza
    public final jqa c;

    @dza
    public final jqa d;

    @dza
    public final jqa e;

    @dza
    public final jqa f;

    @dza
    public final jqa m;

    @dza
    public dm6<? extends ri8> H = a.a;

    @dza
    public final jqa M = o7f.mutableStateOf$default(null, null, 2, null);

    public static final class a extends ah8 implements dm6 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final Void invoke() {
            return null;
        }
    }

    public l(@dza sqe sqeVar, @dza sa1 sa1Var, @dza m.b bVar, boolean z, @dza m.a aVar, boolean z2, @dza m.d dVar, float f) {
        this.a = vtc.mutableFloatStateOf(f);
        this.b = o7f.mutableStateOf$default(Boolean.valueOf(z2), null, 2, null);
        this.c = o7f.mutableStateOf$default(sqeVar, null, 2, null);
        this.d = o7f.mutableStateOf$default(sa1Var, null, 2, null);
        this.e = o7f.mutableStateOf$default(bVar, null, 2, null);
        this.f = o7f.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
        this.m = o7f.mutableStateOf$default(aVar, null, 2, null);
        this.C = o7f.mutableStateOf$default(dVar, null, 2, null);
    }

    private final boolean getShouldRenderBasedOnTarget() {
        return t08.areEqual(getSharedElement().getTargetBoundsProvider$animation_release(), this) || !getRenderOnlyWhenVisible();
    }

    /* JADX INFO: renamed from: calculateLookaheadOffset-F1C5BW0, reason: not valid java name */
    public final long m237calculateLookaheadOffsetF1C5BW0() {
        ri8 ri8VarInvoke = this.H.invoke();
        if (ri8VarInvoke == null) {
            throw new IllegalArgumentException("Error: lookahead coordinates is null.");
        }
        return getSharedElement().getScope().getLookaheadRoot$animation_release().mo1627localPositionOfR5De75A(ri8VarInvoke, kib.b.m2915getZeroF1C5BW0());
    }

    @Override // defpackage.fi8
    public void drawInOverlay(@dza wh4 wh4Var) {
        gx6 layer = getLayer();
        if (layer != null && getShouldRenderInOverlay$animation_release()) {
            if (getSharedElement().getCurrentBounds() == null) {
                throw new IllegalArgumentException("Error: current bounds not set yet.");
            }
            ocd currentBounds = getSharedElement().getCurrentBounds();
            u1h u1hVar = null;
            kib kibVarM2888boximpl = currentBounds != null ? kib.m2888boximpl(currentBounds.m3562getTopLeftF1C5BW0()) : null;
            t08.checkNotNull(kibVarM2888boximpl);
            long jM2909unboximpl = kibVarM2888boximpl.m2909unboximpl();
            float fM2899getXimpl = kib.m2899getXimpl(jM2909unboximpl);
            float fM2900getYimpl = kib.m2900getYimpl(jM2909unboximpl);
            w1c w1cVar = this.F;
            if (w1cVar != null) {
                int iM3211getIntersectrtfAjoo = m22.b.m3211getIntersectrtfAjoo();
                ph4 drawContext = wh4Var.getDrawContext();
                long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    drawContext.getTransform().mo2188clipPathmtrdDE(w1cVar, iM3211getIntersectrtfAjoo);
                    wh4Var.getDrawContext().getTransform().translate(fM2899getXimpl, fM2900getYimpl);
                    try {
                        ix6.drawLayer(wh4Var, layer);
                        wh4Var.getDrawContext().getTransform().translate(-fM2899getXimpl, -fM2900getYimpl);
                        drawContext.getCanvas().restore();
                        drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                        u1hVar = u1h.a;
                    } catch (Throwable th) {
                        wh4Var.getDrawContext().getTransform().translate(-fM2899getXimpl, -fM2900getYimpl);
                        throw th;
                    }
                } catch (Throwable th2) {
                    drawContext.getCanvas().restore();
                    drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                    throw th2;
                }
            }
            if (u1hVar == null) {
                wh4Var.getDrawContext().getTransform().translate(fM2899getXimpl, fM2900getYimpl);
                try {
                    ix6.drawLayer(wh4Var, layer);
                } finally {
                    wh4Var.getDrawContext().getTransform().translate(-fM2899getXimpl, -fM2900getYimpl);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final sa1 getBoundsAnimation() {
        return (sa1) this.d.getValue();
    }

    @k1b
    public final w1c getClipPathInOverlay$animation_release() {
        return this.F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final gx6 getLayer() {
        return (gx6) this.M.getValue();
    }

    @dza
    public final dm6<ri8> getLookaheadCoords() {
        return this.H;
    }

    /* JADX INFO: renamed from: getNonNullLookaheadSize-NH-jbRc, reason: not valid java name */
    public final long m238getNonNullLookaheadSizeNHjbRc() {
        ri8 ri8VarInvoke = this.H.invoke();
        if (ri8VarInvoke != null) {
            return yu7.m5556toSizeozmzZPI(ri8VarInvoke.mo1626getSizeYbymL2g());
        }
        throw new IllegalArgumentException(("Error: lookahead coordinates is null for " + getSharedElement().getKey() + jo7.c).toString());
    }

    @dza
    public final m.a getOverlayClip() {
        return (m.a) this.m.getValue();
    }

    @Override // defpackage.fi8
    @k1b
    public l getParentState() {
        return this.L;
    }

    @dza
    public final m.b getPlaceHolderSize() {
        return (m.b) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getRenderInOverlayDuringTransition() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getRenderOnlyWhenVisible() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final sqe getSharedElement() {
        return (sqe) this.c.getValue();
    }

    public final boolean getShouldRenderInOverlay$animation_release() {
        return getShouldRenderBasedOnTarget() && getSharedElement().getFoundMatch() && getRenderInOverlayDuringTransition();
    }

    public final boolean getShouldRenderInPlace() {
        return !getSharedElement().getFoundMatch() || (!getShouldRenderInOverlay$animation_release() && getShouldRenderBasedOnTarget());
    }

    public final boolean getTarget() {
        return getBoundsAnimation().getTarget();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final m.d getUserState() {
        return (m.d) this.C.getValue();
    }

    @Override // defpackage.fi8
    public float getZIndex() {
        return this.a.getFloatValue();
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        getSharedElement().getScope().onStateRemoved$animation_release(this);
        getSharedElement().updateTargetBoundsProvider();
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        getSharedElement().getScope().onStateAdded$animation_release(this);
        getSharedElement().updateTargetBoundsProvider();
    }

    public final void setBoundsAnimation(@dza sa1 sa1Var) {
        this.d.setValue(sa1Var);
    }

    public final void setClipPathInOverlay$animation_release(@k1b w1c w1cVar) {
        this.F = w1cVar;
    }

    public final void setLayer(@k1b gx6 gx6Var) {
        this.M.setValue(gx6Var);
    }

    public final void setLookaheadCoords(@dza dm6<? extends ri8> dm6Var) {
        this.H = dm6Var;
    }

    public final void setOverlayClip(@dza m.a aVar) {
        this.m.setValue(aVar);
    }

    public void setParentState(@k1b l lVar) {
        this.L = lVar;
    }

    public final void setPlaceHolderSize(@dza m.b bVar) {
        this.e.setValue(bVar);
    }

    public final void setRenderInOverlayDuringTransition(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void setRenderOnlyWhenVisible(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void setSharedElement(@dza sqe sqeVar) {
        this.c.setValue(sqeVar);
    }

    public final void setUserState(@dza m.d dVar) {
        this.C.setValue(dVar);
    }

    public void setZIndex(float f) {
        this.a.setFloatValue(f);
    }
}
