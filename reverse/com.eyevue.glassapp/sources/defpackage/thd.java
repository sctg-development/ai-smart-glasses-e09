package defpackage;

import androidx.compose.animation.l;
import androidx.compose.animation.n;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,157:1\n76#2:158\n109#2,2:159\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n*L\n91#1:158\n91#1:159,2\n*E\n"})
public final class thd extends e.d implements th4, aha {
    public static final int i1 = 8;

    @dza
    public n X;

    @dza
    public dm6<Boolean> Y;

    @dza
    public wm6<? super ti8, ? super cz3, ? extends w1c> Z;

    @dza
    public final loa g1;

    @k1b
    public a h1;

    @p9f({"SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,157:1\n70#2,4:158\n244#3,5:162\n272#3,9:167\n128#3,7:176\n282#3,4:183\n128#3,7:187\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n*L\n106#1:158,4\n111#1:162,5\n111#1:167,9\n112#1:176,7\n111#1:183,4\n117#1:187,7\n*E\n"})
    public final class a implements fi8 {

        @dza
        public final gx6 a;

        public a(gx6 gx6Var) {
            this.a = gx6Var;
        }

        @Override // defpackage.fi8
        public void drawInOverlay(@dza wh4 wh4Var) {
            if (thd.this.getRenderInOverlay().invoke().booleanValue()) {
                thd thdVar = thd.this;
                long jMo1627localPositionOfR5De75A = thdVar.getSharedScope().getRoot$animation_release().mo1627localPositionOfR5De75A(xw3.requireLayoutCoordinates(thdVar), kib.b.m2915getZeroF1C5BW0());
                float fM2899getXimpl = kib.m2899getXimpl(jMo1627localPositionOfR5De75A);
                float fM2900getYimpl = kib.m2900getYimpl(jMo1627localPositionOfR5De75A);
                w1c w1cVarInvoke = thdVar.getClipInOverlay().invoke(wh4Var.getLayoutDirection(), xw3.requireDensity(thdVar));
                if (w1cVarInvoke == null) {
                    wh4Var.getDrawContext().getTransform().translate(fM2899getXimpl, fM2900getYimpl);
                    try {
                        ix6.drawLayer(wh4Var, this.a);
                        return;
                    } finally {
                        wh4Var.getDrawContext().getTransform().translate(-fM2899getXimpl, -fM2900getYimpl);
                    }
                }
                int iM3211getIntersectrtfAjoo = m22.b.m3211getIntersectrtfAjoo();
                ph4 drawContext = wh4Var.getDrawContext();
                long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    drawContext.getTransform().mo2188clipPathmtrdDE(w1cVarInvoke, iM3211getIntersectrtfAjoo);
                    wh4Var.getDrawContext().getTransform().translate(fM2899getXimpl, fM2900getYimpl);
                    try {
                        ix6.drawLayer(wh4Var, this.a);
                        wh4Var.getDrawContext().getTransform().translate(-fM2899getXimpl, -fM2900getYimpl);
                        drawContext.getCanvas().restore();
                        drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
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
        }

        @dza
        public final gx6 getLayer() {
            return this.a;
        }

        @Override // defpackage.fi8
        @k1b
        public l getParentState() {
            return thd.this.getParentState();
        }

        @Override // defpackage.fi8
        public float getZIndex() {
            return thd.this.getZIndexInOverlay();
        }
    }

    public static final class b extends ah8 implements gm6<wh4, u1h> {
        public final /* synthetic */ lv2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(lv2 lv2Var) {
            super(1);
            this.a = lv2Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            this.a.drawContent();
        }
    }

    public thd(@dza n nVar, @dza dm6<Boolean> dm6Var, float f, @dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var) {
        this.X = nVar;
        this.Y = dm6Var;
        this.Z = wm6Var;
        this.g1 = vtc.mutableFloatStateOf(f);
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        gx6 layer = getLayer();
        if (layer == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        wh4.m5074recordJVtK1S4$default(lv2Var, layer, 0L, new b(lv2Var), 1, null);
        if (this.Y.invoke().booleanValue()) {
            return;
        }
        ix6.drawLayer(lv2Var, layer);
    }

    @dza
    public final wm6<ti8, cz3, w1c> getClipInOverlay() {
        return this.Z;
    }

    @k1b
    public final gx6 getLayer() {
        a aVar = this.h1;
        if (aVar != null) {
            return aVar.getLayer();
        }
        return null;
    }

    @k1b
    public final l getParentState() {
        return (l) getCurrent(qqe.getModifierLocalSharedElementInternalState());
    }

    @dza
    public final dm6<Boolean> getRenderInOverlay() {
        return this.Y;
    }

    @dza
    public final n getSharedScope() {
        return this.X;
    }

    public final float getZIndexInOverlay() {
        return this.g1.getFloatValue();
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        a aVar = new a(xw3.requireGraphicsContext(this).createGraphicsLayer());
        this.X.onLayerRendererCreated$animation_release(aVar);
        this.h1 = aVar;
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        a aVar = this.h1;
        if (aVar != null) {
            this.X.onLayerRendererRemoved$animation_release(aVar);
            xw3.requireGraphicsContext(this).releaseGraphicsLayer(aVar.getLayer());
        }
    }

    public final void setClipInOverlay(@dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var) {
        this.Z = wm6Var;
    }

    public final void setRenderInOverlay(@dza dm6<Boolean> dm6Var) {
        this.Y = dm6Var;
    }

    public final void setSharedScope(@dza n nVar) {
        this.X = nVar;
    }

    public final void setZIndexInOverlay(float f) {
        this.g1.setFloatValue(f);
    }
}
