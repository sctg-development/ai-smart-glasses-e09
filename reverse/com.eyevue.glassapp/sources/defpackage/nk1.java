package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
public final class nk1 implements cz3 {
    public static final int e = 0;

    @dza
    public xe1 a = mr4.a;

    @k1b
    public vh4 b;

    @k1b
    public lv2 c;

    @k1b
    public dm6<? extends ex6> d;

    public static final class a extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ gm6<wh4, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super wh4, u1h> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            this.a.invoke(lv2Var);
            lv2Var.drawContent();
        }
    }

    @p9f({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope$record$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,425:1\n256#2:426\n317#2,38:427\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope$record$1\n*L\n348#1:426\n349#1:427,38\n*E\n"})
    public static final class b extends ah8 implements gm6<wh4, u1h> {
        public final /* synthetic */ cz3 b;
        public final /* synthetic */ ti8 c;
        public final /* synthetic */ long d;
        public final /* synthetic */ gm6<lv2, u1h> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(cz3 cz3Var, ti8 ti8Var, long j, gm6<? super lv2, u1h> gm6Var) {
            super(1);
            this.b = cz3Var;
            this.c = ti8Var;
            this.d = j;
            this.e = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            lv2 contentDrawScope$ui_release = nk1.this.getContentDrawScope$ui_release();
            t08.checkNotNull(contentDrawScope$ui_release);
            cz3 cz3Var = this.b;
            ti8 ti8Var = this.c;
            long j = this.d;
            gm6<lv2, u1h> gm6Var = this.e;
            cp1 canvas = wh4Var.getDrawContext().getCanvas();
            long jSize = c4f.Size(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
            cz3 density = contentDrawScope$ui_release.getDrawContext().getDensity();
            ti8 layoutDirection = contentDrawScope$ui_release.getDrawContext().getLayoutDirection();
            cp1 canvas2 = contentDrawScope$ui_release.getDrawContext().getCanvas();
            long jMo3854getSizeNHjbRc = contentDrawScope$ui_release.getDrawContext().mo3854getSizeNHjbRc();
            gx6 graphicsLayer = contentDrawScope$ui_release.getDrawContext().getGraphicsLayer();
            ph4 drawContext = contentDrawScope$ui_release.getDrawContext();
            drawContext.setDensity(cz3Var);
            drawContext.setLayoutDirection(ti8Var);
            drawContext.setCanvas(canvas);
            drawContext.mo3855setSizeuvyYCjk(jSize);
            drawContext.setGraphicsLayer(null);
            canvas.save();
            try {
                gm6Var.invoke(contentDrawScope$ui_release);
            } finally {
                canvas.restore();
                ph4 drawContext2 = contentDrawScope$ui_release.getDrawContext();
                drawContext2.setDensity(density);
                drawContext2.setLayoutDirection(layoutDirection);
                drawContext2.setCanvas(canvas2);
                drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext2.setGraphicsLayer(graphicsLayer);
            }
        }
    }

    /* JADX INFO: renamed from: record-TdoYBX4$default, reason: not valid java name */
    public static /* synthetic */ void m3421recordTdoYBX4$default(nk1 nk1Var, gx6 gx6Var, cz3 cz3Var, ti8 ti8Var, long j, gm6 gm6Var, int i, Object obj) {
        cz3 cz3Var2 = (i & 1) != 0 ? nk1Var : cz3Var;
        if ((i & 2) != 0) {
            ti8Var = nk1Var.getLayoutDirection();
        }
        ti8 ti8Var2 = ti8Var;
        if ((i & 4) != 0) {
            j = yu7.m5555toIntSizeuvyYCjk(nk1Var.m3422getSizeNHjbRc());
        }
        nk1Var.m3423recordTdoYBX4(gx6Var, cz3Var2, ti8Var2, j, gm6Var);
    }

    @dza
    public final xe1 getCacheParams$ui_release() {
        return this.a;
    }

    @k1b
    public final lv2 getContentDrawScope$ui_release() {
        return this.c;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a.getDensity().getDensity();
    }

    @k1b
    public final vh4 getDrawResult$ui_release() {
        return this.b;
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.a.getDensity().getFontScale();
    }

    @k1b
    public final dm6<ex6> getGraphicsContextProvider$ui_release() {
        return this.d;
    }

    @dza
    public final ti8 getLayoutDirection() {
        return this.a.getLayoutDirection();
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m3422getSizeNHjbRc() {
        return this.a.mo2294getSizeNHjbRc();
    }

    @dza
    public final gx6 obtainGraphicsLayer() {
        dm6<? extends ex6> dm6Var = this.d;
        t08.checkNotNull(dm6Var);
        return dm6Var.invoke().createGraphicsLayer();
    }

    @dza
    public final vh4 onDrawBehind(@dza gm6<? super wh4, u1h> gm6Var) {
        return onDrawWithContent(new a(gm6Var));
    }

    @dza
    public final vh4 onDrawWithContent(@dza gm6<? super lv2, u1h> gm6Var) {
        vh4 vh4Var = new vh4(gm6Var);
        this.b = vh4Var;
        return vh4Var;
    }

    /* JADX INFO: renamed from: record-TdoYBX4, reason: not valid java name */
    public final void m3423recordTdoYBX4(@dza gx6 gx6Var, @dza cz3 cz3Var, @dza ti8 ti8Var, long j, @dza gm6<? super lv2, u1h> gm6Var) {
        gx6Var.m2101recordmLhObY(cz3Var, ti8Var, j, new b(cz3Var, ti8Var, j, gm6Var));
    }

    public final void setCacheParams$ui_release(@dza xe1 xe1Var) {
        this.a = xe1Var;
    }

    public final void setContentDrawScope$ui_release(@k1b lv2 lv2Var) {
        this.c = lv2Var;
    }

    public final void setDrawResult$ui_release(@k1b vh4 vh4Var) {
        this.b = vh4Var;
    }

    public final void setGraphicsContextProvider$ui_release(@k1b dm6<? extends ex6> dm6Var) {
        this.d = dm6Var;
    }
}
