package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDrawCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n+ 2 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,113:1\n546#2,17:114\n42#3,7:131\n*S KotlinDebug\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n*L\n82#1:114,17\n98#1:131,7\n*E\n"})
public final class nh4 {
    public static final int h = 8;

    @k1b
    public uf7 a;

    @k1b
    public cp1 b;

    @k1b
    public cz3 c;

    @dza
    public ti8 d = ti8.Ltr;
    public long e = xu7.b.m5253getZeroYbymL2g();
    public int f = vf7.b.m4855getArgb8888_sVssgQ();

    @dza
    public final up1 g = new up1();

    private final void clear(wh4 wh4Var) {
        wh4.m5070drawRectnJ9OG0$default(wh4Var, e92.b.m1610getBlack0d7_KjU(), 0L, 0L, 0.0f, null, null, u31.b.m4595getClear0nO6VwU(), 62, null);
    }

    public static /* synthetic */ void drawInto$default(nh4 nh4Var, wh4 wh4Var, float f, j92 j92Var, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            j92Var = null;
        }
        nh4Var.drawInto(wh4Var, f, j92Var);
    }

    @o1d
    public static /* synthetic */ void getMCachedImage$annotations() {
    }

    /* JADX INFO: renamed from: drawCachedImage-FqjB98A, reason: not valid java name */
    public final void m3418drawCachedImageFqjB98A(int i, long j, @dza cz3 cz3Var, @dza ti8 ti8Var, @dza gm6<? super wh4, u1h> gm6Var) {
        this.c = cz3Var;
        this.d = ti8Var;
        uf7 uf7VarM5033ImageBitmapx__hDU$default = this.a;
        cp1 cp1VarCanvas = this.b;
        if (uf7VarM5033ImageBitmapx__hDU$default == null || cp1VarCanvas == null || xu7.m5248getWidthimpl(j) > uf7VarM5033ImageBitmapx__hDU$default.getWidth() || xu7.m5247getHeightimpl(j) > uf7VarM5033ImageBitmapx__hDU$default.getHeight() || !vf7.m4850equalsimpl0(this.f, i)) {
            uf7VarM5033ImageBitmapx__hDU$default = wf7.m5033ImageBitmapx__hDU$default(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j), i, false, null, 24, null);
            cp1VarCanvas = yp1.Canvas(uf7VarM5033ImageBitmapx__hDU$default);
            this.a = uf7VarM5033ImageBitmapx__hDU$default;
            this.b = cp1VarCanvas;
            this.f = i;
        }
        this.e = j;
        up1 up1Var = this.g;
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(j);
        up1.a drawParams = up1Var.getDrawParams();
        cz3 cz3VarComponent1 = drawParams.component1();
        ti8 ti8VarComponent2 = drawParams.component2();
        cp1 cp1VarComponent3 = drawParams.component3();
        long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
        up1.a drawParams2 = up1Var.getDrawParams();
        drawParams2.setDensity(cz3Var);
        drawParams2.setLayoutDirection(ti8Var);
        drawParams2.setCanvas(cp1VarCanvas);
        drawParams2.m4691setSizeuvyYCjk(jM5556toSizeozmzZPI);
        cp1VarCanvas.save();
        clear(up1Var);
        gm6Var.invoke(up1Var);
        cp1VarCanvas.restore();
        up1.a drawParams3 = up1Var.getDrawParams();
        drawParams3.setDensity(cz3VarComponent1);
        drawParams3.setLayoutDirection(ti8VarComponent2);
        drawParams3.setCanvas(cp1VarComponent3);
        drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
        uf7VarM5033ImageBitmapx__hDU$default.prepareToDraw();
    }

    public final void drawInto(@dza wh4 wh4Var, float f, @k1b j92 j92Var) {
        uf7 uf7Var = this.a;
        if (!(uf7Var != null)) {
            op7.throwIllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        wh4.m5059drawImageAZ2fEMs$default(wh4Var, uf7Var, 0L, this.e, 0L, 0L, f, null, j92Var, 0, 0, 858, null);
    }

    @k1b
    public final uf7 getMCachedImage() {
        return this.a;
    }

    public final void setMCachedImage(@k1b uf7 uf7Var) {
        this.a = uf7Var;
    }
}
