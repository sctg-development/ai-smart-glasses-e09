package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,1023:1\n603#1,5:1077\n608#1,5:1083\n603#1,5:1134\n608#1,5:1140\n205#2:1024\n205#2:1082\n205#2:1092\n205#2:1139\n44#3,20:1025\n64#3,4:1072\n107#3,6:1098\n113#3,3:1131\n267#4,4:1045\n237#4,7:1049\n248#4,3:1057\n251#4,2:1061\n272#4,2:1063\n254#4,6:1065\n274#4:1071\n267#4,4:1104\n237#4,7:1108\n248#4,3:1116\n251#4,2:1120\n272#4,2:1122\n254#4,6:1124\n274#4:1130\n1810#5:1056\n1672#5:1060\n1810#5:1115\n1672#5:1119\n1#6:1076\n26#7:1088\n26#7:1089\n26#7:1090\n26#7:1091\n38#8,5:1093\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n*L\n583#1:1077,5\n583#1:1083,5\n709#1:1134,5\n709#1:1140,5\n138#1:1024\n583#1:1082\n607#1:1092\n709#1:1139\n427#1:1025,20\n427#1:1072,4\n670#1:1098,6\n670#1:1131,3\n427#1:1045,4\n427#1:1049,7\n427#1:1057,3\n427#1:1061,2\n427#1:1063,2\n427#1:1065,6\n427#1:1071\n670#1:1104,4\n670#1:1108,7\n670#1:1116,3\n670#1:1120,2\n670#1:1122,2\n670#1:1124,6\n670#1:1130\n427#1:1056\n427#1:1060\n670#1:1115\n670#1:1119\n585#1:1088\n586#1:1089\n587#1:1090\n588#1:1091\n624#1:1093,5\n*E\n"})
public final class gx6 {

    @dza
    public static final a v = new a(null);

    @dza
    public static final gi8 w;

    @dza
    public final androidx.compose.ui.graphics.layer.a a;

    @k1b
    public final bi8 b;

    @k1b
    public Outline f;
    public long h;
    public long i;
    public float j;

    @k1b
    public vrb k;

    @k1b
    public w1c l;

    @k1b
    public w1c m;
    public boolean n;

    @k1b
    public pvb o;
    public int p;

    @dza
    public final vw1 q;
    public boolean r;
    public long s;
    public long t;
    public long u;

    @dza
    public cz3 c = qh4.getDefaultDensity();

    @dza
    public ti8 d = ti8.Ltr;

    @dza
    public gm6<? super wh4, u1h> e = b.a;
    public boolean g = true;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends ah8 implements gm6<wh4, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
        }
    }

    @si3(c = "androidx.compose.ui.graphics.layer.GraphicsLayer", f = "AndroidGraphicsLayer.android.kt", i = {}, l = {847}, m = "toImageBitmap", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return gx6.this.toImageBitmap(this);
        }
    }

    static {
        gi8 gi8Var;
        if (Build.VERSION.SDK_INT >= 28) {
            gi8Var = ki8.a;
        } else {
            gi8Var = trf.a.isLockHardwareCanvasAvailable() ? ii8.a : hi8.a;
        }
        w = gi8Var;
    }

    public gx6(@dza androidx.compose.ui.graphics.layer.a aVar, @k1b bi8 bi8Var) {
        this.a = aVar;
        this.b = bi8Var;
        kib.a aVar2 = kib.b;
        this.h = aVar2.m2915getZeroF1C5BW0();
        this.i = v3f.b.m4826getUnspecifiedNHjbRc();
        this.q = new vw1();
        aVar.setClip(false);
        this.s = gu7.b.m2089getZeronOccac();
        this.t = xu7.b.m5253getZeroYbymL2g();
        this.u = aVar2.m2914getUnspecifiedF1C5BW0();
    }

    private final void addSubLayer(gx6 gx6Var) {
        if (this.q.onDependencyAdded(gx6Var)) {
            gx6Var.onAddedToParentLayer();
        }
    }

    private final void configureOutline() {
        if (this.g) {
            if (getClip() || getShadowElevation() > 0.0f) {
                w1c w1cVar = this.l;
                if (w1cVar != null) {
                    Outline outlineUpdatePathOutline = updatePathOutline(w1cVar);
                    outlineUpdatePathOutline.setAlpha(getAlpha());
                    this.a.setOutline(outlineUpdatePathOutline);
                } else {
                    Outline outlineObtainAndroidOutline = obtainAndroidOutline();
                    long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.t);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != rp7.d) {
                        jM5556toSizeozmzZPI = j2;
                    }
                    outlineObtainAndroidOutline.setRoundRect(Math.round(kib.m2899getXimpl(j)), Math.round(kib.m2900getYimpl(j)), Math.round(kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(jM5556toSizeozmzZPI)), Math.round(kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(jM5556toSizeozmzZPI)), this.j);
                    outlineObtainAndroidOutline.setAlpha(getAlpha());
                    this.a.setOutline(outlineObtainAndroidOutline);
                }
            } else {
                this.a.setOutline(null);
            }
        }
        this.g = false;
    }

    private final void discardContentIfReleasedAndHaveNoParentLayerUsages() {
        if (this.r && this.p == 0) {
            bi8 bi8Var = this.b;
            if (bi8Var != null) {
                bi8Var.release(this);
            } else {
                discardDisplayList$ui_graphics_release();
            }
        }
    }

    public static /* synthetic */ void getClip$annotations() {
    }

    private final Outline obtainAndroidOutline() {
        Outline outline = this.f;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.f = outline2;
        return outline2;
    }

    private final void onAddedToParentLayer() {
        this.p++;
    }

    private final void onRemovedFromParentLayer() {
        this.p--;
        discardContentIfReleasedAndHaveNoParentLayerUsages();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005a->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[EDGE_INSN: B:34:0x0094->B:31:0x0094 BREAK  A[LOOP:0: B:20:0x005a->B:30:0x0091], SYNTHETIC] */
    private final void recordInternal() {
        vw1 vw1Var = this.q;
        vw1Var.b = vw1Var.a;
        eqa eqaVar = vw1Var.c;
        if (eqaVar != null && eqaVar.isNotEmpty()) {
            eqa eqaVarMutableScatterSetOf = vw1Var.d;
            if (eqaVarMutableScatterSetOf == null) {
                eqaVarMutableScatterSetOf = p5e.mutableScatterSetOf();
                vw1Var.d = eqaVarMutableScatterSetOf;
            }
            eqaVarMutableScatterSetOf.addAll(eqaVar);
            eqaVar.clear();
        }
        vw1Var.e = true;
        this.a.record(this.c, this.d, this, this.e);
        vw1Var.e = false;
        gx6 gx6Var = vw1Var.b;
        if (gx6Var != null) {
            gx6Var.onRemovedFromParentLayer();
        }
        eqa eqaVar2 = vw1Var.d;
        if (eqaVar2 == null || !eqaVar2.isNotEmpty()) {
            return;
        }
        Object[] objArr = eqaVar2.b;
        long[] jArr = eqaVar2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((gx6) objArr[(i << 3) + i3]).onRemovedFromParentLayer();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        eqaVar2.clear();
    }

    private final void recreateDisplayListIfNeeded() {
        if (this.a.getHasDisplayList()) {
            return;
        }
        try {
            recordInternal();
        } catch (Throwable unused) {
        }
    }

    private final void resetOutlineParams() {
        this.k = null;
        this.l = null;
        this.i = v3f.b.m4826getUnspecifiedNHjbRc();
        this.h = kib.b.m2915getZeroF1C5BW0();
        this.j = 0.0f;
        this.g = true;
        this.n = false;
    }

    private final <T> T resolveOutlinePosition(wm6<? super kib, ? super v3f, ? extends T> wm6Var) {
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.t);
        long j = this.h;
        long j2 = this.i;
        if (j2 != rp7.d) {
            jM5556toSizeozmzZPI = j2;
        }
        return wm6Var.invoke(kib.m2888boximpl(j), v3f.m4806boximpl(jM5556toSizeozmzZPI));
    }

    /* JADX INFO: renamed from: setPosition-VbeCjmY, reason: not valid java name */
    private final void m2090setPositionVbeCjmY(long j, long j2) {
        this.a.mo637setPositionH0pRuoY(gu7.m2079getXimpl(j), gu7.m2080getYimpl(j), j2);
    }

    /* JADX INFO: renamed from: setRectOutline-tz77jQw$default, reason: not valid java name */
    public static /* synthetic */ void m2091setRectOutlinetz77jQw$default(gx6 gx6Var, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        if ((i & 2) != 0) {
            j2 = v3f.b.m4826getUnspecifiedNHjbRc();
        }
        gx6Var.m2106setRectOutlinetz77jQw(j, j2);
    }

    /* JADX INFO: renamed from: setRoundRectOutline-TNW_H78$default, reason: not valid java name */
    public static /* synthetic */ void m2092setRoundRectOutlineTNW_H78$default(gx6 gx6Var, long j, long j2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = v3f.b.m4826getUnspecifiedNHjbRc();
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        gx6Var.m2107setRoundRectOutlineTNW_H78(j3, j4, f);
    }

    /* JADX INFO: renamed from: setSize-ozmzZPI, reason: not valid java name */
    private final void m2093setSizeozmzZPI(long j) {
        if (xu7.m5246equalsimpl0(this.t, j)) {
            return;
        }
        this.t = j;
        m2090setPositionVbeCjmY(this.s, j);
        if (this.i == rp7.d) {
            this.g = true;
            configureOutline();
        }
    }

    private final void transformCanvas(Canvas canvas) {
        float fM2079getXimpl = gu7.m2079getXimpl(this.s);
        float fM2080getYimpl = gu7.m2080getYimpl(this.s);
        float fM2079getXimpl2 = gu7.m2079getXimpl(this.s) + xu7.m5248getWidthimpl(this.t);
        float fM2080getYimpl2 = gu7.m2080getYimpl(this.s) + xu7.m5247getHeightimpl(this.t);
        float alpha = getAlpha();
        j92 colorFilter = getColorFilter();
        int iM2095getBlendMode0nO6VwU = m2095getBlendMode0nO6VwU();
        if (alpha < 1.0f || !u31.m4591equalsimpl0(iM2095getBlendMode0nO6VwU, u31.b.m4622getSrcOver0nO6VwU()) || colorFilter != null || hn2.m2210equalsimpl0(m2096getCompositingStrategyke2Ky5w(), hn2.b.m2216getOffscreenke2Ky5w())) {
            pvb pvbVarPaint = this.o;
            if (pvbVarPaint == null) {
                pvbVarPaint = tt.Paint();
                this.o = pvbVarPaint;
            }
            pvbVarPaint.setAlpha(alpha);
            pvbVarPaint.mo3887setBlendModes9anfk8(iM2095getBlendMode0nO6VwU);
            pvbVarPaint.setColorFilter(colorFilter);
            canvas.saveLayer(fM2079getXimpl, fM2080getYimpl, fM2079getXimpl2, fM2080getYimpl2, pvbVarPaint.asFrameworkPaint());
        } else {
            canvas.save();
        }
        canvas.translate(fM2079getXimpl, fM2080getYimpl);
        canvas.concat(this.a.calculateMatrix());
    }

    private final Outline updatePathOutline(w1c w1cVar) {
        Outline outlineObtainAndroidOutline = obtainAndroidOutline();
        int i = Build.VERSION.SDK_INT;
        if (i > 28 || w1cVar.isConvex()) {
            if (i > 30) {
                asb.a.setPath(outlineObtainAndroidOutline, w1cVar);
            } else {
                if (!(w1cVar instanceof au)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineObtainAndroidOutline.setConvexPath(((au) w1cVar).getInternalPath());
            }
            this.n = !outlineObtainAndroidOutline.canClip();
        } else {
            Outline outline = this.f;
            if (outline != null) {
                outline.setEmpty();
            }
            this.n = true;
            this.a.setInvalidated(true);
        }
        this.l = w1cVar;
        return outlineObtainAndroidOutline;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[LOOP:0: B:10:0x0020->B:20:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[EDGE_INSN: B:25:0x005a->B:21:0x005a BREAK  A[LOOP:0: B:10:0x0020->B:20:0x0057], SYNTHETIC] */
    public final void discardDisplayList$ui_graphics_release() {
        vw1 vw1Var = this.q;
        gx6 gx6Var = vw1Var.a;
        if (gx6Var != null) {
            gx6Var.onRemovedFromParentLayer();
            vw1Var.a = null;
        }
        eqa eqaVar = vw1Var.c;
        if (eqaVar != null) {
            Object[] objArr = eqaVar.b;
            long[] jArr = eqaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ((gx6) objArr[(i << 3) + i3]).onRemovedFromParentLayer();
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            eqaVar.clear();
        }
        this.a.discardDisplayList();
    }

    public final void draw$ui_graphics_release(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        if (this.r) {
            return;
        }
        recreateDisplayListIfNeeded();
        configureOutline();
        boolean z = true;
        boolean z2 = getShadowElevation() > 0.0f;
        if (z2) {
            cp1Var.enableZ();
        }
        Canvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        boolean zIsHardwareAccelerated = nativeCanvas.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            nativeCanvas.save();
            transformCanvas(nativeCanvas);
        }
        if (!this.n && (zIsHardwareAccelerated || !getClip())) {
            z = false;
        }
        if (z) {
            cp1Var.save();
            vrb outline = getOutline();
            if (outline instanceof vrb.b) {
                cp1.m1066clipRectmtrdDE$default(cp1Var, outline.getBounds(), 0, 2, null);
            } else if (outline instanceof vrb.c) {
                w1c w1cVarPath = this.m;
                if (w1cVarPath != null) {
                    w1cVarPath.rewind();
                } else {
                    w1cVarPath = hu.Path();
                    this.m = w1cVarPath;
                }
                w1c.addRoundRect$default(w1cVarPath, ((vrb.c) outline).getRoundRect(), null, 2, null);
                cp1.m1064clipPathmtrdDE$default(cp1Var, w1cVarPath, 0, 2, null);
            } else if (outline instanceof vrb.a) {
                cp1.m1064clipPathmtrdDE$default(cp1Var, ((vrb.a) outline).getPath(), 0, 2, null);
            }
        }
        if (gx6Var != null) {
            gx6Var.addSubLayer(this);
        }
        this.a.draw(cp1Var);
        if (z) {
            cp1Var.restore();
        }
        if (z2) {
            cp1Var.disableZ();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        nativeCanvas.restore();
    }

    public final void drawForPersistence$ui_graphics_release(@dza cp1 cp1Var) {
        if (bq.getNativeCanvas(cp1Var).isHardwareAccelerated()) {
            recreateDisplayListIfNeeded();
            this.a.draw(cp1Var);
        }
    }

    @c0g
    public final void emulateTrimMemory$ui_graphics_release() {
        this.a.discardDisplayList();
    }

    public final float getAlpha() {
        return this.a.getAlpha();
    }

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    public final long m2094getAmbientShadowColor0d7_KjU() {
        return this.a.mo628getAmbientShadowColor0d7_KjU();
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2095getBlendMode0nO6VwU() {
        return this.a.mo629getBlendMode0nO6VwU();
    }

    public final float getCameraDistance() {
        return this.a.getCameraDistance();
    }

    public final boolean getClip() {
        return this.a.getClip();
    }

    @k1b
    public final j92 getColorFilter() {
        return this.a.getColorFilter();
    }

    /* JADX INFO: renamed from: getCompositingStrategy-ke2Ky5w, reason: not valid java name */
    public final int m2096getCompositingStrategyke2Ky5w() {
        return this.a.mo630getCompositingStrategyke2Ky5w();
    }

    @dza
    public final androidx.compose.ui.graphics.layer.a getImpl$ui_graphics_release() {
        return this.a;
    }

    public final long getLayerId() {
        return this.a.getLayerId();
    }

    @dza
    public final vrb getOutline() {
        vrb vrbVar = this.k;
        w1c w1cVar = this.l;
        if (vrbVar != null) {
            return vrbVar;
        }
        if (w1cVar != null) {
            vrb.a aVar = new vrb.a(w1cVar);
            this.k = aVar;
            return aVar;
        }
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.t);
        long j = this.h;
        long j2 = this.i;
        if (j2 != rp7.d) {
            jM5556toSizeozmzZPI = j2;
        }
        float fM2899getXimpl = kib.m2899getXimpl(j);
        float fM2900getYimpl = kib.m2900getYimpl(j);
        float fM4818getWidthimpl = fM2899getXimpl + v3f.m4818getWidthimpl(jM5556toSizeozmzZPI);
        float fM4815getHeightimpl = fM2900getYimpl + v3f.m4815getHeightimpl(jM5556toSizeozmzZPI);
        float f = this.j;
        vrb cVar = f > 0.0f ? new vrb.c(gtd.m2067RoundRectgG7oq9Y(fM2899getXimpl, fM2900getYimpl, fM4818getWidthimpl, fM4815getHeightimpl, p03.CornerRadius$default(f, 0.0f, 2, null))) : new vrb.b(new ocd(fM2899getXimpl, fM2900getYimpl, fM4818getWidthimpl, fM4815getHeightimpl));
        this.k = cVar;
        return cVar;
    }

    public final long getOwnerViewId() {
        return this.a.getOwnerId();
    }

    /* JADX INFO: renamed from: getPivotOffset-F1C5BW0, reason: not valid java name */
    public final long m2097getPivotOffsetF1C5BW0() {
        return this.u;
    }

    @k1b
    public final mhd getRenderEffect() {
        return this.a.getRenderEffect();
    }

    public final float getRotationX() {
        return this.a.getRotationX();
    }

    public final float getRotationY() {
        return this.a.getRotationY();
    }

    public final float getRotationZ() {
        return this.a.getRotationZ();
    }

    public final float getScaleX() {
        return this.a.getScaleX();
    }

    public final float getScaleY() {
        return this.a.getScaleY();
    }

    public final float getShadowElevation() {
        return this.a.getShadowElevation();
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m2098getSizeYbymL2g() {
        return this.t;
    }

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    public final long m2099getSpotShadowColor0d7_KjU() {
        return this.a.mo632getSpotShadowColor0d7_KjU();
    }

    /* JADX INFO: renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m2100getTopLeftnOccac() {
        return this.s;
    }

    public final float getTranslationX() {
        return this.a.getTranslationX();
    }

    public final float getTranslationY() {
        return this.a.getTranslationY();
    }

    public final boolean isReleased() {
        return this.r;
    }

    /* JADX INFO: renamed from: record-mL-hObY, reason: not valid java name */
    public final void m2101recordmLhObY(@dza cz3 cz3Var, @dza ti8 ti8Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        m2093setSizeozmzZPI(j);
        this.c = cz3Var;
        this.d = ti8Var;
        this.e = gm6Var;
        this.a.setInvalidated(true);
        recordInternal();
    }

    public final void release$ui_graphics_release() {
        if (this.r) {
            return;
        }
        this.r = true;
        discardContentIfReleasedAndHaveNoParentLayerUsages();
    }

    public final void setAlpha(float f) {
        if (this.a.getAlpha() == f) {
            return;
        }
        this.a.setAlpha(f);
    }

    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    public final void m2102setAmbientShadowColor8_81llA(long j) {
        if (e92.m1585equalsimpl0(j, this.a.mo628getAmbientShadowColor0d7_KjU())) {
            return;
        }
        this.a.mo633setAmbientShadowColor8_81llA(j);
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m2103setBlendModes9anfk8(int i) {
        if (u31.m4591equalsimpl0(this.a.mo629getBlendMode0nO6VwU(), i)) {
            return;
        }
        this.a.mo634setBlendModes9anfk8(i);
    }

    public final void setCameraDistance(float f) {
        if (this.a.getCameraDistance() == f) {
            return;
        }
        this.a.setCameraDistance(f);
    }

    public final void setClip(boolean z) {
        if (this.a.getClip() != z) {
            this.a.setClip(z);
            this.g = true;
            configureOutline();
        }
    }

    public final void setColorFilter(@k1b j92 j92Var) {
        if (t08.areEqual(this.a.getColorFilter(), j92Var)) {
            return;
        }
        this.a.setColorFilter(j92Var);
    }

    /* JADX INFO: renamed from: setCompositingStrategy-Wpw9cng, reason: not valid java name */
    public final void m2104setCompositingStrategyWpw9cng(int i) {
        if (hn2.m2210equalsimpl0(this.a.mo630getCompositingStrategyke2Ky5w(), i)) {
            return;
        }
        this.a.mo635setCompositingStrategyWpw9cng(i);
    }

    public final void setPathOutline(@dza w1c w1cVar) {
        resetOutlineParams();
        this.l = w1cVar;
        configureOutline();
    }

    /* JADX INFO: renamed from: setPivotOffset-k-4lQ0M, reason: not valid java name */
    public final void m2105setPivotOffsetk4lQ0M(long j) {
        if (kib.m2896equalsimpl0(this.u, j)) {
            return;
        }
        this.u = j;
        this.a.mo636setPivotOffsetk4lQ0M(j);
    }

    /* JADX INFO: renamed from: setRectOutline-tz77jQw, reason: not valid java name */
    public final void m2106setRectOutlinetz77jQw(long j, long j2) {
        m2107setRoundRectOutlineTNW_H78(j, j2, 0.0f);
    }

    public final void setRenderEffect(@k1b mhd mhdVar) {
        if (t08.areEqual(this.a.getRenderEffect(), mhdVar)) {
            return;
        }
        this.a.setRenderEffect(mhdVar);
    }

    public final void setRotationX(float f) {
        if (this.a.getRotationX() == f) {
            return;
        }
        this.a.setRotationX(f);
    }

    public final void setRotationY(float f) {
        if (this.a.getRotationY() == f) {
            return;
        }
        this.a.setRotationY(f);
    }

    public final void setRotationZ(float f) {
        if (this.a.getRotationZ() == f) {
            return;
        }
        this.a.setRotationZ(f);
    }

    /* JADX INFO: renamed from: setRoundRectOutline-TNW_H78, reason: not valid java name */
    public final void m2107setRoundRectOutlineTNW_H78(long j, long j2, float f) {
        if (kib.m2896equalsimpl0(this.h, j) && v3f.m4814equalsimpl0(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        resetOutlineParams();
        this.h = j;
        this.i = j2;
        this.j = f;
        configureOutline();
    }

    public final void setScaleX(float f) {
        if (this.a.getScaleX() == f) {
            return;
        }
        this.a.setScaleX(f);
    }

    public final void setScaleY(float f) {
        if (this.a.getScaleY() == f) {
            return;
        }
        this.a.setScaleY(f);
    }

    public final void setShadowElevation(float f) {
        if (this.a.getShadowElevation() == f) {
            return;
        }
        this.a.setShadowElevation(f);
        this.a.setClip(getClip() || f > 0.0f);
        this.g = true;
        configureOutline();
    }

    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    public final void m2108setSpotShadowColor8_81llA(long j) {
        if (e92.m1585equalsimpl0(j, this.a.mo632getSpotShadowColor0d7_KjU())) {
            return;
        }
        this.a.mo638setSpotShadowColor8_81llA(j);
    }

    /* JADX INFO: renamed from: setTopLeft--gyyYBs, reason: not valid java name */
    public final void m2109setTopLeftgyyYBs(long j) {
        if (gu7.m2078equalsimpl0(this.s, j)) {
            return;
        }
        this.s = j;
        m2090setPositionVbeCjmY(j, this.t);
    }

    public final void setTranslationX(float f) {
        if (this.a.getTranslationX() == f) {
            return;
        }
        this.a.setTranslationX(f);
    }

    public final void setTranslationY(float f) {
        if (this.a.getTranslationY() == f) {
            return;
        }
        this.a.setTranslationY(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object toImageBitmap(@dza uy2<? super uf7> uy2Var) {
        c cVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object bitmap = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(bitmap);
            gi8 gi8Var = w;
            cVar.c = 1;
            bitmap = gi8Var.toBitmap(this, cVar);
            if (bitmap == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(bitmap);
        }
        return bt.asImageBitmap((Bitmap) bitmap);
    }
}
