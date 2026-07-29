package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,218:1\n68#2,3:219\n256#2:222\n72#2,3:230\n111#3,7:223\n*S KotlinDebug\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n*L\n195#1:219,3\n206#1:222\n195#1:230,3\n207#1:223,7\n*E\n"})
public abstract class vvb {

    @k1b
    public pvb a;
    public boolean b;

    @k1b
    public j92 c;
    public float d = 1.0f;

    @dza
    public ti8 e = ti8.Ltr;

    @dza
    public final gm6<wh4, u1h> f = new a();

    public static final class a extends ah8 implements gm6<wh4, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            vvb.this.d(wh4Var);
        }
    }

    private final void configureAlpha(float f) {
        if (this.d == f) {
            return;
        }
        if (!a(f)) {
            if (f == 1.0f) {
                pvb pvbVar = this.a;
                if (pvbVar != null) {
                    pvbVar.setAlpha(f);
                }
                this.b = false;
            } else {
                obtainPaint().setAlpha(f);
                this.b = true;
            }
        }
        this.d = f;
    }

    private final void configureColorFilter(j92 j92Var) {
        if (t08.areEqual(this.c, j92Var)) {
            return;
        }
        if (!b(j92Var)) {
            if (j92Var == null) {
                pvb pvbVar = this.a;
                if (pvbVar != null) {
                    pvbVar.setColorFilter(null);
                }
                this.b = false;
            } else {
                obtainPaint().setColorFilter(j92Var);
                this.b = true;
            }
        }
        this.c = j92Var;
    }

    private final void configureLayoutDirection(ti8 ti8Var) {
        if (this.e != ti8Var) {
            c(ti8Var);
            this.e = ti8Var;
        }
    }

    /* JADX INFO: renamed from: draw-x_KDEd0$default, reason: not valid java name */
    public static /* synthetic */ void m4973drawx_KDEd0$default(vvb vvbVar, wh4 wh4Var, long j, float f, j92 j92Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw-x_KDEd0");
        }
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 4) != 0) {
            j92Var = null;
        }
        vvbVar.m4974drawx_KDEd0(wh4Var, j, f2, j92Var);
    }

    private final pvb obtainPaint() {
        pvb pvbVar = this.a;
        if (pvbVar != null) {
            return pvbVar;
        }
        pvb pvbVarPaint = tt.Paint();
        this.a = pvbVarPaint;
        return pvbVarPaint;
    }

    public boolean a(float f) {
        return false;
    }

    public boolean b(@k1b j92 j92Var) {
        return false;
    }

    public boolean c(@dza ti8 ti8Var) {
        return false;
    }

    public abstract void d(@dza wh4 wh4Var);

    /* JADX INFO: renamed from: draw-x_KDEd0, reason: not valid java name */
    public final void m4974drawx_KDEd0(@dza wh4 wh4Var, long j, float f, @k1b j92 j92Var) {
        configureAlpha(f);
        configureColorFilter(j92Var);
        configureLayoutDirection(wh4Var.getLayoutDirection());
        float fM4818getWidthimpl = v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc()) - v3f.m4818getWidthimpl(j);
        float fM4815getHeightimpl = v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()) - v3f.m4815getHeightimpl(j);
        wh4Var.getDrawContext().getTransform().inset(0.0f, 0.0f, fM4818getWidthimpl, fM4815getHeightimpl);
        if (f > 0.0f) {
            try {
                if (v3f.m4818getWidthimpl(j) > 0.0f && v3f.m4815getHeightimpl(j) > 0.0f) {
                    if (this.b) {
                        ocd ocdVarM4651Recttz77jQw = ucd.m4651Recttz77jQw(kib.b.m2915getZeroF1C5BW0(), c4f.Size(v3f.m4818getWidthimpl(j), v3f.m4815getHeightimpl(j)));
                        cp1 canvas = wh4Var.getDrawContext().getCanvas();
                        try {
                            canvas.saveLayer(ocdVarM4651Recttz77jQw, obtainPaint());
                            d(wh4Var);
                            canvas.restore();
                        } catch (Throwable th) {
                            canvas.restore();
                            throw th;
                        }
                    } else {
                        d(wh4Var);
                    }
                }
            } catch (Throwable th2) {
                wh4Var.getDrawContext().getTransform().inset(-0.0f, -0.0f, -fM4818getWidthimpl, -fM4815getHeightimpl);
                throw th2;
            }
        }
        wh4Var.getDrawContext().getTransform().inset(-0.0f, -0.0f, -fM4818getWidthimpl, -fM4815getHeightimpl);
    }

    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public abstract long mo3843getIntrinsicSizeNHjbRc();
}
