package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,651:1\n81#2:652\n107#2,2:653\n81#2:655\n107#2,2:656\n696#3:658\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n*L\n121#1:652\n121#1:653,2\n127#1:655\n127#1:656,2\n148#1:658\n*E\n"})
public final class ebh extends y9h {
    public static final int o = 8;

    @dza
    public final zy6 c;

    @dza
    public String d;
    public boolean e;

    @dza
    public final nh4 f;

    @dza
    public dm6<u1h> g;

    @dza
    public final jqa h;

    @k1b
    public j92 i;

    @dza
    public final jqa j;
    public long k;
    public float l;
    public float m;

    @dza
    public final gm6<wh4, u1h> n;

    public static final class a extends ah8 implements gm6<y9h, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(y9h y9hVar) {
            invoke2(y9hVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y9h y9hVar) {
            ebh.this.doInvalidate();
        }
    }

    @p9f({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,651:1\n189#2:652\n272#2,14:653\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n*L\n139#1:652\n139#1:653,14\n*E\n"})
    public static final class b extends ah8 implements gm6<wh4, u1h> {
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
            zy6 root = ebh.this.getRoot();
            ebh ebhVar = ebh.this;
            float f = ebhVar.l;
            float f2 = ebhVar.m;
            long jM2915getZeroF1C5BW0 = kib.b.m2915getZeroF1C5BW0();
            ph4 drawContext = wh4Var.getDrawContext();
            long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.getTransform().mo2193scale0AR0LA0(f, f2, jM2915getZeroF1C5BW0);
                root.draw(wh4Var);
            } finally {
                drawContext.getCanvas().restore();
                drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            }
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public ebh(@dza zy6 zy6Var) {
        super(null);
        this.c = zy6Var;
        zy6Var.setInvalidateListener$ui_release(new a());
        this.d = "";
        this.e = true;
        this.f = new nh4();
        this.g = c.a;
        this.h = o7f.mutableStateOf$default(null, null, 2, null);
        v3f.a aVar = v3f.b;
        this.j = o7f.mutableStateOf$default(v3f.m4806boximpl(aVar.m4827getZeroNHjbRc()), null, 2, null);
        this.k = aVar.m4826getUnspecifiedNHjbRc();
        this.l = 1.0f;
        this.m = 1.0f;
        this.n = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInvalidate() {
        this.e = true;
        this.g.invoke();
    }

    public final void draw(@dza wh4 wh4Var, float f, @k1b j92 j92Var) {
        int iM4854getAlpha8_sVssgQ = (this.c.isTintable() && this.c.m6356getTintColor0d7_KjU() != 16 && nbh.tintableWithAlphaMask(getIntrinsicColorFilter$ui_release()) && nbh.tintableWithAlphaMask(j92Var)) ? vf7.b.m4854getAlpha8_sVssgQ() : vf7.b.m4855getArgb8888_sVssgQ();
        if (this.e || !v3f.m4814equalsimpl0(this.k, wh4Var.mo4389getSizeNHjbRc()) || !vf7.m4850equalsimpl0(iM4854getAlpha8_sVssgQ, m1658getCacheBitmapConfig_sVssgQ$ui_release())) {
            this.i = vf7.m4850equalsimpl0(iM4854getAlpha8_sVssgQ, vf7.b.m4854getAlpha8_sVssgQ()) ? j92.a.m2432tintxETnrds$default(j92.b, this.c.m6356getTintColor0d7_KjU(), 0, 2, null) : null;
            this.l = v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc()) / v3f.m4818getWidthimpl(m1659getViewportSizeNHjbRc$ui_release());
            this.m = v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()) / v3f.m4815getHeightimpl(m1659getViewportSizeNHjbRc$ui_release());
            this.f.m3418drawCachedImageFqjB98A(iM4854getAlpha8_sVssgQ, yu7.IntSize((int) Math.ceil(v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc())), (int) Math.ceil(v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()))), wh4Var, wh4Var.getLayoutDirection(), this.n);
            this.e = false;
            this.k = wh4Var.mo4389getSizeNHjbRc();
        }
        if (j92Var == null) {
            j92Var = getIntrinsicColorFilter$ui_release() != null ? getIntrinsicColorFilter$ui_release() : this.i;
        }
        this.f.drawInto(wh4Var, f, j92Var);
    }

    /* JADX INFO: renamed from: getCacheBitmapConfig-_sVssgQ$ui_release, reason: not valid java name */
    public final int m1658getCacheBitmapConfig_sVssgQ$ui_release() {
        uf7 mCachedImage = this.f.getMCachedImage();
        return mCachedImage != null ? mCachedImage.mo778getConfig_sVssgQ() : vf7.b.m4855getArgb8888_sVssgQ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final j92 getIntrinsicColorFilter$ui_release() {
        return (j92) this.h.getValue();
    }

    @dza
    public final dm6<u1h> getInvalidateCallback$ui_release() {
        return this.g;
    }

    @dza
    public final String getName() {
        return this.d;
    }

    @dza
    public final zy6 getRoot() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getViewportSize-NH-jbRc$ui_release, reason: not valid java name */
    public final long m1659getViewportSizeNHjbRc$ui_release() {
        return ((v3f) this.j.getValue()).m4823unboximpl();
    }

    public final void setIntrinsicColorFilter$ui_release(@k1b j92 j92Var) {
        this.h.setValue(j92Var);
    }

    public final void setInvalidateCallback$ui_release(@dza dm6<u1h> dm6Var) {
        this.g = dm6Var;
    }

    public final void setName(@dza String str) {
        this.d = str;
    }

    /* JADX INFO: renamed from: setViewportSize-uvyYCjk$ui_release, reason: not valid java name */
    public final void m1660setViewportSizeuvyYCjk$ui_release(long j) {
        this.j.setValue(v3f.m4806boximpl(j));
    }

    @dza
    public String toString() {
        String str = "Params: \tname: " + this.d + "\n\tviewportWidth: " + v3f.m4818getWidthimpl(m1659getViewportSizeNHjbRc$ui_release()) + "\n\tviewportHeight: " + v3f.m4815getHeightimpl(m1659getViewportSizeNHjbRc$ui_release()) + "\n";
        t08.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    @Override // defpackage.y9h
    public void draw(@dza wh4 wh4Var) {
        draw(wh4Var, 1.0f, null);
    }
}
