package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,520:1\n81#2:521\n107#2,2:522\n81#2:524\n107#2,2:525\n75#3:527\n108#3,2:528\n270#4:530\n271#4:551\n184#5,6:531\n272#5,14:537\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n*L\n193#1:521\n193#1:522,2\n195#1:524\n195#1:525,2\n232#1:527\n232#1:528,2\n246#1:530\n246#1:551\n246#1:531,6\n246#1:537,14\n*E\n"})
public final class pbh extends vvb {
    public static final int o = 8;

    @dza
    public final jqa g;

    @dza
    public final jqa h;

    @dza
    public final ebh i;

    @k1b
    public in2 j;

    @dza
    public final uoa k;
    public float l;

    @k1b
    public j92 m;
    public int n;

    public static final class a extends ah8 implements dm6<u1h> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (pbh.this.n == pbh.this.getInvalidateCount()) {
                pbh pbhVar = pbh.this;
                pbhVar.setInvalidateCount(pbhVar.getInvalidateCount() + 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pbh() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getInvalidateCount() {
        return this.k.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInvalidateCount(int i) {
        this.k.setIntValue(i);
    }

    @Override // defpackage.vvb
    public boolean a(float f) {
        this.l = f;
        return true;
    }

    @Override // defpackage.vvb
    public boolean b(@k1b j92 j92Var) {
        this.m = j92Var;
        return true;
    }

    @Override // defpackage.vvb
    public void d(@dza wh4 wh4Var) {
        ebh ebhVar = this.i;
        j92 intrinsicColorFilter$ui_release = this.m;
        if (intrinsicColorFilter$ui_release == null) {
            intrinsicColorFilter$ui_release = ebhVar.getIntrinsicColorFilter$ui_release();
        }
        if (getAutoMirror$ui_release() && wh4Var.getLayoutDirection() == ti8.Rtl) {
            long jMo4388getCenterF1C5BW0 = wh4Var.mo4388getCenterF1C5BW0();
            ph4 drawContext = wh4Var.getDrawContext();
            long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.getTransform().mo2193scale0AR0LA0(-1.0f, 1.0f, jMo4388getCenterF1C5BW0);
                ebhVar.draw(wh4Var, this.l, intrinsicColorFilter$ui_release);
                drawContext.getCanvas().restore();
                drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            } catch (Throwable th) {
                drawContext.getCanvas().restore();
                drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                throw th;
            }
        } else {
            ebhVar.draw(wh4Var, this.l, intrinsicColorFilter$ui_release);
        }
        this.n = getInvalidateCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAutoMirror$ui_release() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: getBitmapConfig-_sVssgQ$ui_release, reason: not valid java name */
    public final int m3842getBitmapConfig_sVssgQ$ui_release() {
        return this.i.m1658getCacheBitmapConfig_sVssgQ$ui_release();
    }

    @k1b
    public final in2 getComposition$ui_release() {
        return this.j;
    }

    @k1b
    public final j92 getIntrinsicColorFilter$ui_release() {
        return this.i.getIntrinsicColorFilter$ui_release();
    }

    @Override // defpackage.vvb
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo3843getIntrinsicSizeNHjbRc() {
        return m3844getSizeNHjbRc$ui_release();
    }

    @dza
    public final String getName$ui_release() {
        return this.i.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getSize-NH-jbRc$ui_release, reason: not valid java name */
    public final long m3844getSizeNHjbRc$ui_release() {
        return ((v3f) this.g.getValue()).m4823unboximpl();
    }

    @dza
    public final ebh getVector$ui_release() {
        return this.i;
    }

    /* JADX INFO: renamed from: getViewportSize-NH-jbRc$ui_release, reason: not valid java name */
    public final long m3845getViewportSizeNHjbRc$ui_release() {
        return this.i.m1659getViewportSizeNHjbRc$ui_release();
    }

    public final void setAutoMirror$ui_release(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    public final void setComposition$ui_release(@k1b in2 in2Var) {
        this.j = in2Var;
    }

    public final void setIntrinsicColorFilter$ui_release(@k1b j92 j92Var) {
        this.i.setIntrinsicColorFilter$ui_release(j92Var);
    }

    public final void setName$ui_release(@dza String str) {
        this.i.setName(str);
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk$ui_release, reason: not valid java name */
    public final void m3846setSizeuvyYCjk$ui_release(long j) {
        this.g.setValue(v3f.m4806boximpl(j));
    }

    /* JADX INFO: renamed from: setViewportSize-uvyYCjk$ui_release, reason: not valid java name */
    public final void m3847setViewportSizeuvyYCjk$ui_release(long j) {
        this.i.m1660setViewportSizeuvyYCjk$ui_release(j);
    }

    public pbh(@dza zy6 zy6Var) {
        this.g = o7f.mutableStateOf$default(v3f.m4806boximpl(v3f.b.m4827getZeroNHjbRc()), null, 2, null);
        this.h = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        ebh ebhVar = new ebh(zy6Var);
        ebhVar.setInvalidateCallback$ui_release(new a());
        this.i = ebhVar;
        this.k = v6f.mutableIntStateOf(0);
        this.l = 1.0f;
        this.n = -1;
    }

    public /* synthetic */ pbh(zy6 zy6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new zy6() : zy6Var);
    }
}
