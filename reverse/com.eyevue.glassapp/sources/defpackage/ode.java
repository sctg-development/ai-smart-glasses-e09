package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,350:1\n225#2,8:351\n272#2,14:359\n*S KotlinDebug\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n*L\n158#1:351,8\n158#1:359,14\n*E\n"})
public final class ode implements cgd {
    public static final int m = 8;
    public final long a;

    @dza
    public final cee b;
    public final long c;

    @dza
    public tgf d;

    @k1b
    public bde e;

    @dza
    public final e f;

    public static final class a extends ah8 implements dm6<ri8> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final ri8 invoke() {
            return ode.this.d.getLayoutCoordinates();
        }
    }

    public static final class b extends ah8 implements dm6<ri8> {
        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final ri8 invoke() {
            return ode.this.d.getLayoutCoordinates();
        }
    }

    public static final class c extends ah8 implements dm6<d5g> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final d5g invoke() {
            return ode.this.d.getTextLayoutResult();
        }
    }

    public /* synthetic */ ode(long j, cee ceeVar, long j2, tgf tgfVar, oo3 oo3Var) {
        this(j, ceeVar, j2, tgfVar);
    }

    public final void draw(@dza wh4 wh4Var) {
        fde fdeVar = this.b.getSubselections().get(this.a);
        if (fdeVar == null) {
            return;
        }
        int offset = !fdeVar.getHandlesCrossed() ? fdeVar.getStart().getOffset() : fdeVar.getEnd().getOffset();
        int offset2 = !fdeVar.getHandlesCrossed() ? fdeVar.getEnd().getOffset() : fdeVar.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        bde bdeVar = this.e;
        int lastVisibleOffset = bdeVar != null ? bdeVar.getLastVisibleOffset() : 0;
        w1c pathForRange = this.d.getPathForRange(y6d.coerceAtMost(offset, lastVisibleOffset), y6d.coerceAtMost(offset2, lastVisibleOffset));
        if (pathForRange == null) {
            return;
        }
        if (!this.d.getShouldClip()) {
            wh4.m5066drawPathLG529CI$default(wh4Var, pathForRange, this.c, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fM4818getWidthimpl = v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc());
        float fM4815getHeightimpl = v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc());
        int iM3211getIntersectrtfAjoo = m22.b.m3211getIntersectrtfAjoo();
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2189clipRectN_I0leg(0.0f, 0.0f, fM4818getWidthimpl, fM4815getHeightimpl, iM3211getIntersectrtfAjoo);
            wh4.m5066drawPathLG529CI$default(wh4Var, pathForRange, this.c, 0.0f, null, null, 0, 60, null);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    @dza
    public final e getModifier() {
        return this.f;
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
        bde bdeVar = this.e;
        if (bdeVar != null) {
            this.b.unsubscribe(bdeVar);
            this.e = null;
        }
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        bde bdeVar = this.e;
        if (bdeVar != null) {
            this.b.unsubscribe(bdeVar);
            this.e = null;
        }
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        this.e = this.b.subscribe(new wma(this.a, new b(), new c()));
    }

    public final void updateGlobalPosition(@dza ri8 ri8Var) {
        this.d = tgf.copy$default(this.d, ri8Var, null, 2, null);
        this.b.notifyPositionChange(this.a);
    }

    public final void updateTextLayout(@dza d5g d5gVar) {
        d5g textLayoutResult = this.d.getTextLayoutResult();
        if (textLayoutResult != null && !t08.areEqual(textLayoutResult.getLayoutInput().getText(), d5gVar.getLayoutInput().getText())) {
            this.b.notifySelectableChange(this.a);
        }
        this.d = tgf.copy$default(this.d, null, d5gVar, 1, null);
    }

    private ode(long j, cee ceeVar, long j2, tgf tgfVar) {
        this.a = j;
        this.b = ceeVar;
        this.c = j2;
        this.d = tgfVar;
        this.f = jkc.pointerHoverIcon$default(pde.makeSelectionModifier(ceeVar, j, new a()), a6g.getTextPointerIcon(), false, 2, null);
    }

    public /* synthetic */ ode(long j, cee ceeVar, long j2, tgf tgfVar, int i, oo3 oo3Var) {
        this(j, ceeVar, j2, (i & 8) != 0 ? tgf.c.getEmpty() : tgfVar, null);
    }
}
