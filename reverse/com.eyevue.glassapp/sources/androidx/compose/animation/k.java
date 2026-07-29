package androidx.compose.animation;

import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.aha;
import defpackage.bha;
import defpackage.c4f;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.gx6;
import defpackage.ix6;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ku2;
import defpackage.lv2;
import defpackage.ocd;
import defpackage.p40;
import defpackage.p9f;
import defpackage.qqe;
import defpackage.ri8;
import defpackage.rtg;
import defpackage.sa1;
import defpackage.sqe;
import defpackage.t08;
import defpackage.th4;
import defpackage.u1h;
import defpackage.ucd;
import defpackage.wh4;
import defpackage.xu7;
import defpackage.xw3;
import defpackage.y6d;
import defpackage.yu7;
import defpackage.zga;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,276:1\n1#2:277\n56#3,4:278\n56#3,4:282\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode\n*L\n168#1:278,4\n224#1:282,4\n*E\n"})
public final class k extends androidx.compose.ui.e.d implements androidx.compose.ui.layout.b, th4, aha {
    public static final int g1 = 8;

    @dza
    public l X;

    @k1b
    public gx6 Y;

    @dza
    public final zga Z;

    public static final class a extends ah8 implements gm6<wh4, u1h> {
        public final /* synthetic */ lv2 a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(lv2 lv2Var, k kVar) {
            super(1);
            this.a = lv2Var;
            this.b = kVar;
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

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ k b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar, k kVar, long j) {
            super(1);
            this.a = tVar;
            this.b = kVar;
            this.c = j;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            kib kibVarM2888boximpl;
            ri8 coordinates = aVar.getCoordinates();
            if (coordinates != null) {
                k kVar = this.b;
                long j = this.c;
                long jMo1627localPositionOfR5De75A = kVar.getRootLookaheadCoords().mo1627localPositionOfR5De75A(coordinates, kib.b.m2915getZeroF1C5BW0());
                if (kVar.getSharedElement().getCurrentBounds() == null) {
                    kVar.getSharedElement().setCurrentBounds(ucd.m4651Recttz77jQw(jMo1627localPositionOfR5De75A, j));
                }
                kibVarM2888boximpl = kib.m2888boximpl(jMo1627localPositionOfR5De75A);
            } else {
                kibVarM2888boximpl = null;
            }
            t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
            if (kibVarM2888boximpl != null) {
                k kVar2 = this.b;
                kVar2.getSharedElement().m4425onLookaheadResultv_w8tDc(kVar2.getState(), this.c, kibVarM2888boximpl.m2909unboximpl());
            }
        }
    }

    public static final class c extends ah8 implements dm6<ri8> {
        public c() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final ri8 invoke() {
            return k.this.requireLookaheadLayoutCoordinates();
        }
    }

    public static final class d extends ah8 implements dm6 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final Void invoke() {
            return null;
        }
    }

    @p9f({"SMAP\nSharedContentNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode$place$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,276:1\n1#2:277\n70#3,4:278\n26#4:282\n*S KotlinDebug\n*F\n+ 1 SharedContentNode.kt\nandroidx/compose/animation/SharedBoundsNode$place$1\n*L\n204#1:278,4\n205#1:282\n*E\n"})
    public static final class e extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(t tVar) {
            super(1);
            this.b = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            long jM3562getTopLeftF1C5BW0;
            ri8 coordinates;
            if (!k.this.getSharedElement().getFoundMatch()) {
                ri8 coordinates2 = aVar.getCoordinates();
                if (coordinates2 != null) {
                    k.this.updateCurrentBounds(coordinates2);
                }
                t.a.place$default(aVar, this.b, 0, 0, 0.0f, 4, null);
                return;
            }
            if (k.this.getSharedElement().getTargetBounds() != null) {
                sa1 boundsAnimation = k.this.getBoundsAnimation();
                ocd currentBounds = k.this.getSharedElement().getCurrentBounds();
                t08.checkNotNull(currentBounds);
                ocd targetBounds = k.this.getSharedElement().getTargetBounds();
                t08.checkNotNull(targetBounds);
                boundsAnimation.animate(currentBounds, targetBounds);
            }
            ocd value = k.this.getBoundsAnimation().getValue();
            ri8 coordinates3 = aVar.getCoordinates();
            kib kibVarM2888boximpl = coordinates3 != null ? kib.m2888boximpl(k.this.getRootCoords().mo1627localPositionOfR5De75A(coordinates3, kib.b.m2915getZeroF1C5BW0())) : null;
            if (value != null) {
                if (k.this.getBoundsAnimation().getTarget()) {
                    k.this.getSharedElement().setCurrentBounds(value);
                }
                jM3562getTopLeftF1C5BW0 = value.m3562getTopLeftF1C5BW0();
            } else {
                if (k.this.getBoundsAnimation().getTarget() && (coordinates = aVar.getCoordinates()) != null) {
                    k.this.updateCurrentBounds(coordinates);
                }
                ocd currentBounds2 = k.this.getSharedElement().getCurrentBounds();
                t08.checkNotNull(currentBounds2);
                jM3562getTopLeftF1C5BW0 = currentBounds2.m3562getTopLeftF1C5BW0();
            }
            long jM2903minusMKHz9U = kibVarM2888boximpl != null ? kib.m2903minusMKHz9U(jM3562getTopLeftF1C5BW0, kibVarM2888boximpl.m2909unboximpl()) : kib.b.m2915getZeroF1C5BW0();
            t.a.place$default(aVar, this.b, Math.round(kib.m2899getXimpl(jM2903minusMKHz9U)), Math.round(kib.m2900getYimpl(jM2903minusMKHz9U)), 0.0f, 4, null);
        }
    }

    public static final class f extends ah8 implements dm6<ri8> {
        public f() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final ri8 invoke() {
            return k.this.requireLookaheadLayoutCoordinates();
        }
    }

    public k(@dza l lVar) {
        this.X = lVar;
        this.Y = lVar.getLayer();
        this.Z = bha.modifierLocalMapOf(rtg.to(qqe.getModifierLocalSharedElementInternalState(), lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sa1 getBoundsAnimation() {
        return this.X.getBoundsAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 getRootCoords() {
        return getSharedElement().getScope().getRoot$animation_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 getRootLookaheadCoords() {
        return getSharedElement().getScope().getLookaheadRoot$animation_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sqe getSharedElement() {
        return this.X.getSharedElement();
    }

    private final jy9 place(androidx.compose.ui.layout.n nVar, t tVar) {
        long jMo239calculateSizeJyjRU_E = this.X.getPlaceHolderSize().mo239calculateSizeJyjRU_E(requireLookaheadLayoutCoordinates().mo1626getSizeYbymL2g(), yu7.IntSize(tVar.getWidth(), tVar.getHeight()));
        return androidx.compose.ui.layout.n.layout$default(nVar, xu7.m5248getWidthimpl(jMo239calculateSizeJyjRU_E), xu7.m5247getHeightimpl(jMo239calculateSizeJyjRU_E), null, new e(tVar), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 requireLookaheadLayoutCoordinates() {
        return this.X.getSharedElement().getScope().toLookaheadCoordinates(xw3.requireLayoutCoordinates(this));
    }

    private final void setLayer(gx6 gx6Var) {
        if (gx6Var == null) {
            gx6 gx6Var2 = this.Y;
            if (gx6Var2 != null) {
                xw3.requireGraphicsContext(this).releaseGraphicsLayer(gx6Var2);
            }
        } else {
            this.X.setLayer(gx6Var);
        }
        this.Y = gx6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCurrentBounds(ri8 ri8Var) {
        getSharedElement().setCurrentBounds(ucd.m4651Recttz77jQw(getRootCoords().mo1627localPositionOfR5De75A(ri8Var, kib.b.m2915getZeroF1C5BW0()), c4f.Size(xu7.m5248getWidthimpl(ri8Var.mo1626getSizeYbymL2g()), xu7.m5247getHeightimpl(ri8Var.mo1626getSizeYbymL2g()))));
    }

    @Override // androidx.compose.ui.layout.b
    @dza
    /* JADX INFO: renamed from: approachMeasure-3p2s80s, reason: not valid java name */
    public jy9 mo234approachMeasure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
        if (getSharedElement().getFoundMatch()) {
            ocd value = getBoundsAnimation().getValue();
            if (value == null) {
                value = getSharedElement().getCurrentBounds();
            }
            if (value != null) {
                long jM5552roundToIntSizeuvyYCjk = yu7.m5552roundToIntSizeuvyYCjk(value.m3560getSizeNHjbRc());
                int iM5248getWidthimpl = xu7.m5248getWidthimpl(jM5552roundToIntSizeuvyYCjk);
                int iM5247getHeightimpl = xu7.m5247getHeightimpl(jM5552roundToIntSizeuvyYCjk);
                if (iM5248getWidthimpl == Integer.MAX_VALUE || iM5247getHeightimpl == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + getBoundsAnimation().getValue() + ", current bounds: " + getSharedElement().getCurrentBounds()).toString());
                }
                j = ku2.b.m2972fixedJhjzzOo(y6d.coerceAtLeast(iM5248getWidthimpl, 0), y6d.coerceAtLeast(iM5247getHeightimpl, 0));
            }
        }
        return place(p40Var, fy9Var.mo1911measureBRTryo0(j));
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        l lVar = this.X;
        m.a overlayClip = lVar.getOverlayClip();
        m.d userState = this.X.getUserState();
        ocd currentBounds = getSharedElement().getCurrentBounds();
        t08.checkNotNull(currentBounds);
        lVar.setClipPathInOverlay$animation_release(overlayClip.getClipPath(userState, currentBounds, lv2Var.getLayoutDirection(), xw3.requireDensity(this)));
        gx6 layer = this.X.getLayer();
        if (layer != null) {
            wh4.m5074recordJVtK1S4$default(lv2Var, layer, 0L, new a(lv2Var, this), 1, null);
            if (this.X.getShouldRenderInPlace()) {
                ix6.drawLayer(lv2Var, layer);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + getSharedElement().getKey() + ",target: " + this.X.getBoundsAnimation().getTarget() + ", is attached: " + isAttached()).toString());
    }

    @Override // defpackage.aha
    @dza
    public zga getProvidedValues() {
        return this.Z;
    }

    @dza
    public final l getState() {
        return this.X;
    }

    @Override // androidx.compose.ui.layout.b
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI, reason: not valid java name */
    public boolean mo235isMeasurementApproachInProgressozmzZPI(long j) {
        return getSharedElement().getFoundMatch() && this.X.getSharedElement().getScope().isTransitionActive();
    }

    @Override // androidx.compose.ui.layout.b, defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public jy9 mo236measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return androidx.compose.ui.layout.n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new b(tVarMo1911measureBRTryo0, this, c4f.Size(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight())), 4, null);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        super.onAttach();
        provide(qqe.getModifierLocalSharedElementInternalState(), this.X);
        this.X.setParentState((l) getCurrent(qqe.getModifierLocalSharedElementInternalState()));
        setLayer(xw3.requireGraphicsContext(this).createGraphicsLayer());
        this.X.setLookaheadCoords(new c());
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        super.onDetach();
        setLayer(null);
        this.X.setParentState(null);
        this.X.setLookaheadCoords(d.a);
    }

    @Override // androidx.compose.ui.e.d
    public void onReset() {
        super.onReset();
        gx6 gx6Var = this.Y;
        if (gx6Var != null) {
            xw3.requireGraphicsContext(this).releaseGraphicsLayer(gx6Var);
        }
        setLayer(xw3.requireGraphicsContext(this).createGraphicsLayer());
    }

    public final void setState$animation_release(@dza l lVar) {
        if (t08.areEqual(lVar, this.X)) {
            return;
        }
        this.X = lVar;
        if (isAttached()) {
            provide(qqe.getModifierLocalSharedElementInternalState(), lVar);
            this.X.setParentState((l) getCurrent(qqe.getModifierLocalSharedElementInternalState()));
            this.X.setLayer(this.Y);
            this.X.setLookaheadCoords(new f());
        }
    }
}
