package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,425:1\n88#2:426\n66#3,9:427\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n245#1:426\n290#1:427,9\n*E\n"})
public final class mk1 extends e.d implements lk1, zgb, xe1 {

    @dza
    public final nk1 X;
    public boolean Y;

    @k1b
    public j8e Z;

    @dza
    public gm6<? super nk1, vh4> g1;

    public static final class a extends ah8 implements dm6<ex6> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final ex6 invoke() {
            return mk1.this.getGraphicsContext();
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ nk1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(nk1 nk1Var) {
            super(0);
            this.b = nk1Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            mk1.this.getBlock().invoke(this.b);
        }
    }

    public mk1(@dza nk1 nk1Var, @dza gm6<? super nk1, vh4> gm6Var) {
        this.X = nk1Var;
        this.g1 = gm6Var;
        nk1Var.setCacheParams$ui_release(this);
        nk1Var.setGraphicsContextProvider$ui_release(new a());
    }

    private final vh4 getOrBuildCachedDrawBlock(lv2 lv2Var) {
        if (!this.Y) {
            nk1 nk1Var = this.X;
            nk1Var.setDrawResult$ui_release(null);
            nk1Var.setContentDrawScope$ui_release(lv2Var);
            ahb.observeReads(this, new b(nk1Var));
            if (nk1Var.getDrawResult$ui_release() == null) {
                op7.throwIllegalStateExceptionForNullCheck("DrawResult not defined, did you forget to call onDraw?");
                throw new bg8();
            }
            this.Y = true;
        }
        vh4 drawResult$ui_release = this.X.getDrawResult$ui_release();
        t08.checkNotNull(drawResult$ui_release);
        return drawResult$ui_release;
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        getOrBuildCachedDrawBlock(lv2Var).getBlock$ui_release().invoke(lv2Var);
    }

    @dza
    public final gm6<nk1, vh4> getBlock() {
        return this.g1;
    }

    @Override // defpackage.xe1
    @dza
    public cz3 getDensity() {
        return xw3.requireDensity(this);
    }

    @dza
    public final ex6 getGraphicsContext() {
        j8e j8eVar = this.Z;
        if (j8eVar == null) {
            j8eVar = new j8e();
            this.Z = j8eVar;
        }
        if (j8eVar.getGraphicsContext() == null) {
            j8eVar.setGraphicsContext(xw3.requireGraphicsContext(this));
        }
        return j8eVar;
    }

    @Override // defpackage.xe1
    @dza
    public ti8 getLayoutDirection() {
        return xw3.requireLayoutDirection(this);
    }

    @Override // defpackage.xe1
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo2294getSizeNHjbRc() {
        return yu7.m5556toSizeozmzZPI(xw3.m5280requireCoordinator64DMado(this, qxa.m4014constructorimpl(128)).mo1626getSizeYbymL2g());
    }

    @Override // defpackage.lk1
    public void invalidateDrawCache() {
        j8e j8eVar = this.Z;
        if (j8eVar != null) {
            j8eVar.releaseGraphicsLayers();
        }
        this.Y = false;
        this.X.setDrawResult$ui_release(null);
        uh4.invalidateDraw(this);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        super.onDetach();
        j8e j8eVar = this.Z;
        if (j8eVar != null) {
            j8eVar.releaseGraphicsLayers();
        }
    }

    @Override // defpackage.th4
    public void onMeasureResultChanged() {
        invalidateDrawCache();
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        invalidateDrawCache();
    }

    public final void setBlock(@dza gm6<? super nk1, vh4> gm6Var) {
        this.g1 = gm6Var;
        invalidateDrawCache();
    }
}
