package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,516:1\n1#2:517\n546#3,17:518\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n*L\n413#1:518,17\n*E\n"})
public final class p91 {

    @k1b
    public uf7 a;

    @k1b
    public cp1 b;

    @k1b
    public up1 c;

    @k1b
    public w1c d;

    public p91() {
        this(null, null, null, null, 15, null);
    }

    private final uf7 component1() {
        return this.a;
    }

    private final cp1 component2() {
        return this.b;
    }

    private final up1 component3() {
        return this.c;
    }

    private final w1c component4() {
        return this.d;
    }

    public static /* synthetic */ p91 copy$default(p91 p91Var, uf7 uf7Var, cp1 cp1Var, up1 up1Var, w1c w1cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            uf7Var = p91Var.a;
        }
        if ((i & 2) != 0) {
            cp1Var = p91Var.b;
        }
        if ((i & 4) != 0) {
            up1Var = p91Var.c;
        }
        if ((i & 8) != 0) {
            w1cVar = p91Var.d;
        }
        return p91Var.copy(uf7Var, cp1Var, up1Var, w1cVar);
    }

    @dza
    public final p91 copy(@k1b uf7 uf7Var, @k1b cp1 cp1Var, @k1b up1 up1Var, @k1b w1c w1cVar) {
        return new p91(uf7Var, cp1Var, up1Var, w1cVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    @dza
    /* JADX INFO: renamed from: drawBorderCache-EMwLDEs, reason: not valid java name */
    public final uf7 m3829drawBorderCacheEMwLDEs(@dza nk1 nk1Var, long j, int i, @dza gm6<? super wh4, u1h> gm6Var) {
        up1 up1Var;
        uf7 uf7VarM5033ImageBitmapx__hDU$default = this.a;
        cp1 cp1VarCanvas = this.b;
        vf7 vf7VarM4847boximpl = uf7VarM5033ImageBitmapx__hDU$default != null ? vf7.m4847boximpl(uf7VarM5033ImageBitmapx__hDU$default.mo778getConfig_sVssgQ()) : null;
        boolean z = false;
        if (!(vf7VarM4847boximpl == null ? false : vf7.m4850equalsimpl0(vf7VarM4847boximpl.m4853unboximpl(), vf7.b.m4855getArgb8888_sVssgQ()))) {
            if (vf7.m4849equalsimpl(i, uf7VarM5033ImageBitmapx__hDU$default != null ? vf7.m4847boximpl(uf7VarM5033ImageBitmapx__hDU$default.mo778getConfig_sVssgQ()) : null)) {
            }
            if (uf7VarM5033ImageBitmapx__hDU$default != null || cp1VarCanvas == null || v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()) > uf7VarM5033ImageBitmapx__hDU$default.getWidth() || v3f.m4815getHeightimpl(nk1Var.m3422getSizeNHjbRc()) > uf7VarM5033ImageBitmapx__hDU$default.getHeight() || !z) {
                uf7VarM5033ImageBitmapx__hDU$default = wf7.m5033ImageBitmapx__hDU$default(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j), i, false, null, 24, null);
                this.a = uf7VarM5033ImageBitmapx__hDU$default;
                cp1VarCanvas = yp1.Canvas(uf7VarM5033ImageBitmapx__hDU$default);
                this.b = cp1VarCanvas;
            }
            up1Var = this.c;
            if (up1Var == null) {
                up1Var = new up1();
                this.c = up1Var;
            }
            long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(j);
            ti8 layoutDirection = nk1Var.getLayoutDirection();
            up1.a drawParams = up1Var.getDrawParams();
            cz3 cz3VarComponent1 = drawParams.component1();
            ti8 ti8VarComponent2 = drawParams.component2();
            cp1 cp1VarComponent3 = drawParams.component3();
            long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
            up1.a drawParams2 = up1Var.getDrawParams();
            drawParams2.setDensity(nk1Var);
            drawParams2.setLayoutDirection(layoutDirection);
            drawParams2.setCanvas(cp1VarCanvas);
            drawParams2.m4691setSizeuvyYCjk(jM5556toSizeozmzZPI);
            cp1VarCanvas.save();
            wh4.m5070drawRectnJ9OG0$default(up1Var, e92.b.m1610getBlack0d7_KjU(), 0L, jM5556toSizeozmzZPI, 0.0f, null, null, u31.b.m4595getClear0nO6VwU(), 58, null);
            gm6Var.invoke(up1Var);
            cp1VarCanvas.restore();
            up1.a drawParams3 = up1Var.getDrawParams();
            drawParams3.setDensity(cz3VarComponent1);
            drawParams3.setLayoutDirection(ti8VarComponent2);
            drawParams3.setCanvas(cp1VarComponent3);
            drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
            uf7VarM5033ImageBitmapx__hDU$default.prepareToDraw();
            return uf7VarM5033ImageBitmapx__hDU$default;
        }
        z = true;
        if (uf7VarM5033ImageBitmapx__hDU$default != null) {
            uf7VarM5033ImageBitmapx__hDU$default = wf7.m5033ImageBitmapx__hDU$default(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j), i, false, null, 24, null);
            this.a = uf7VarM5033ImageBitmapx__hDU$default;
            cp1VarCanvas = yp1.Canvas(uf7VarM5033ImageBitmapx__hDU$default);
            this.b = cp1VarCanvas;
        } else {
            uf7VarM5033ImageBitmapx__hDU$default = wf7.m5033ImageBitmapx__hDU$default(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j), i, false, null, 24, null);
            this.a = uf7VarM5033ImageBitmapx__hDU$default;
            cp1VarCanvas = yp1.Canvas(uf7VarM5033ImageBitmapx__hDU$default);
            this.b = cp1VarCanvas;
        }
        up1Var = this.c;
        if (up1Var == null) {
            up1Var = new up1();
            this.c = up1Var;
        }
        long jM5556toSizeozmzZPI2 = yu7.m5556toSizeozmzZPI(j);
        ti8 layoutDirection2 = nk1Var.getLayoutDirection();
        up1.a drawParams4 = up1Var.getDrawParams();
        cz3 cz3VarComponent2 = drawParams4.component1();
        ti8 ti8VarComponent3 = drawParams4.component2();
        cp1 cp1VarComponent4 = drawParams4.component3();
        long jM4688component4NHjbRc2 = drawParams4.m4688component4NHjbRc();
        up1.a drawParams5 = up1Var.getDrawParams();
        drawParams5.setDensity(nk1Var);
        drawParams5.setLayoutDirection(layoutDirection2);
        drawParams5.setCanvas(cp1VarCanvas);
        drawParams5.m4691setSizeuvyYCjk(jM5556toSizeozmzZPI2);
        cp1VarCanvas.save();
        wh4.m5070drawRectnJ9OG0$default(up1Var, e92.b.m1610getBlack0d7_KjU(), 0L, jM5556toSizeozmzZPI2, 0.0f, null, null, u31.b.m4595getClear0nO6VwU(), 58, null);
        gm6Var.invoke(up1Var);
        cp1VarCanvas.restore();
        up1.a drawParams6 = up1Var.getDrawParams();
        drawParams6.setDensity(cz3VarComponent2);
        drawParams6.setLayoutDirection(ti8VarComponent3);
        drawParams6.setCanvas(cp1VarComponent4);
        drawParams6.m4691setSizeuvyYCjk(jM4688component4NHjbRc2);
        uf7VarM5033ImageBitmapx__hDU$default.prepareToDraw();
        return uf7VarM5033ImageBitmapx__hDU$default;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p91)) {
            return false;
        }
        p91 p91Var = (p91) obj;
        return t08.areEqual(this.a, p91Var.a) && t08.areEqual(this.b, p91Var.b) && t08.areEqual(this.c, p91Var.c) && t08.areEqual(this.d, p91Var.d);
    }

    public int hashCode() {
        uf7 uf7Var = this.a;
        int iHashCode = (uf7Var == null ? 0 : uf7Var.hashCode()) * 31;
        cp1 cp1Var = this.b;
        int iHashCode2 = (iHashCode + (cp1Var == null ? 0 : cp1Var.hashCode())) * 31;
        up1 up1Var = this.c;
        int iHashCode3 = (iHashCode2 + (up1Var == null ? 0 : up1Var.hashCode())) * 31;
        w1c w1cVar = this.d;
        return iHashCode3 + (w1cVar != null ? w1cVar.hashCode() : 0);
    }

    @dza
    public final w1c obtainPath() {
        w1c w1cVar = this.d;
        if (w1cVar != null) {
            return w1cVar;
        }
        w1c w1cVarPath = hu.Path();
        this.d = w1cVarPath;
        return w1cVarPath;
    }

    @dza
    public String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }

    public p91(@k1b uf7 uf7Var, @k1b cp1 cp1Var, @k1b up1 up1Var, @k1b w1c w1cVar) {
        this.a = uf7Var;
        this.b = cp1Var;
        this.c = up1Var;
        this.d = w1cVar;
    }

    public /* synthetic */ p91(uf7 uf7Var, cp1 cp1Var, up1 up1Var, w1c w1cVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : uf7Var, (i & 2) != 0 ? null : cp1Var, (i & 4) != 0 ? null : up1Var, (i & 8) != 0 ? null : w1cVar);
    }
}
