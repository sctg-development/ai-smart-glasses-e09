package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldLayoutStateCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,458:1\n232#1,4:466\n237#1:476\n81#2:459\n107#2,2:460\n81#2:462\n107#2,2:463\n2420#3:465\n2302#3:470\n1843#3:471\n2303#3,2:473\n2302#3:477\n1843#3:478\n2303#3,2:480\n89#4:472\n89#4:479\n1#5:475\n1#5:482\n1#5:483\n1240#6:484\n*S KotlinDebug\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n*L\n213#1:466,4\n213#1:476\n65#1:459\n65#1:460,2\n69#1:462\n69#1:463,2\n157#1:465\n213#1:470\n213#1:471\n213#1:473,2\n235#1:477\n235#1:478\n235#1:480,2\n213#1:472\n235#1:479\n213#1:475\n235#1:482\n270#1:484\n*E\n"})
@ddf(parameters = 1)
public final class z2g implements bff<d5g>, qff {
    public static final int e = 0;

    @k1b
    public q5g c;

    @dza
    public final jqa a = j7f.mutableStateOf(null, c.e.getMutationPolicy());

    @dza
    public final jqa b = j7f.mutableStateOf(null, b.g.getMutationPolicy());

    @dza
    public a d = new a();

    public static final class a extends sff {

        @k1b
        public CharSequence d;

        @k1b
        public e6g e;

        @k1b
        public s6g f;
        public boolean g;
        public boolean h;

        @k1b
        public ti8 k;

        @k1b
        public lc6.b l;

        @k1b
        public d5g n;
        public float i = Float.NaN;
        public float j = Float.NaN;
        public long m = nu2.Constraints$default(0, 0, 0, 0, 15, null);

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            a aVar = (a) sffVar;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
            this.m = aVar.m;
            this.n = aVar.n;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a();
        }

        @k1b
        /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
        public final e6g m5572getCompositionMzsxiRA() {
            return this.e;
        }

        /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
        public final long m5573getConstraintsmsEJaDk() {
            return this.m;
        }

        public final float getDensityValue() {
            return this.i;
        }

        @k1b
        public final lc6.b getFontFamilyResolver() {
            return this.l;
        }

        public final float getFontScale() {
            return this.j;
        }

        @k1b
        public final ti8 getLayoutDirection() {
            return this.k;
        }

        @k1b
        public final d5g getLayoutResult() {
            return this.n;
        }

        public final boolean getSingleLine() {
            return this.g;
        }

        public final boolean getSoftWrap() {
            return this.h;
        }

        @k1b
        public final s6g getTextStyle() {
            return this.f;
        }

        @k1b
        public final CharSequence getVisualText() {
            return this.d;
        }

        /* JADX INFO: renamed from: setComposition-OEnZFl4, reason: not valid java name */
        public final void m5574setCompositionOEnZFl4(@k1b e6g e6gVar) {
            this.e = e6gVar;
        }

        /* JADX INFO: renamed from: setConstraints-BRTryo0, reason: not valid java name */
        public final void m5575setConstraintsBRTryo0(long j) {
            this.m = j;
        }

        public final void setDensityValue(float f) {
            this.i = f;
        }

        public final void setFontFamilyResolver(@k1b lc6.b bVar) {
            this.l = bVar;
        }

        public final void setFontScale(float f) {
            this.j = f;
        }

        public final void setLayoutDirection(@k1b ti8 ti8Var) {
            this.k = ti8Var;
        }

        public final void setLayoutResult(@k1b d5g d5gVar) {
            this.n = d5gVar;
        }

        public final void setSingleLine(boolean z) {
            this.g = z;
        }

        public final void setSoftWrap(boolean z) {
            this.h = z;
        }

        public final void setTextStyle(@k1b s6g s6gVar) {
            this.f = s6gVar;
        }

        public final void setVisualText(@k1b CharSequence charSequence) {
            this.d = charSequence;
        }

        @dza
        public String toString() {
            return "CacheRecord(visualText=" + ((Object) this.d) + ", composition=" + this.e + ", textStyle=" + this.f + ", singleLine=" + this.g + ", softWrap=" + this.h + ", densityValue=" + this.i + ", fontScale=" + this.j + ", layoutDirection=" + this.k + ", fontFamilyResolver=" + this.l + ", constraints=" + ((Object) ku2.m2967toStringimpl(this.m)) + ", layoutResult=" + this.n + ')';
        }
    }

    public static final class b {

        @dza
        public static final C0808b g = new C0808b(null);

        @dza
        public static final h7f<b> h = new a();

        @dza
        public final cz3 a;

        @dza
        public final ti8 b;

        @dza
        public final lc6.b c;
        public final long d;
        public final float e;
        public final float f;

        public static final class a implements h7f<b> {
            @Override // defpackage.h7f
            public boolean equivalent(@k1b b bVar, @k1b b bVar2) {
                if (bVar == null || bVar2 == null) {
                    if ((bVar == null) ^ (bVar2 == null)) {
                        return false;
                    }
                } else if (bVar.getDensityValue() != bVar2.getDensityValue() || bVar.getFontScale() != bVar2.getFontScale() || bVar.getLayoutDirection() != bVar2.getLayoutDirection() || !t08.areEqual(bVar.getFontFamilyResolver(), bVar2.getFontFamilyResolver()) || !ku2.m2955equalsimpl0(bVar.m5576getConstraintsmsEJaDk(), bVar2.m5576getConstraintsmsEJaDk())) {
                    return false;
                }
                return true;
            }
        }

        /* JADX INFO: renamed from: z2g$b$b, reason: collision with other inner class name */
        public static final class C0808b {
            public /* synthetic */ C0808b(oo3 oo3Var) {
                this();
            }

            @dza
            public final h7f<b> getMutationPolicy() {
                return b.h;
            }

            private C0808b() {
            }
        }

        public /* synthetic */ b(cz3 cz3Var, ti8 ti8Var, lc6.b bVar, long j, oo3 oo3Var) {
            this(cz3Var, ti8Var, bVar, j);
        }

        /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
        public final long m5576getConstraintsmsEJaDk() {
            return this.d;
        }

        @dza
        public final cz3 getDensity() {
            return this.a;
        }

        public final float getDensityValue() {
            return this.e;
        }

        @dza
        public final lc6.b getFontFamilyResolver() {
            return this.c;
        }

        public final float getFontScale() {
            return this.f;
        }

        @dza
        public final ti8 getLayoutDirection() {
            return this.b;
        }

        @dza
        public String toString() {
            return "MeasureInputs(density=" + this.a + ", densityValue=" + this.e + ", fontScale=" + this.f + ", layoutDirection=" + this.b + ", fontFamilyResolver=" + this.c + ", constraints=" + ((Object) ku2.m2967toStringimpl(this.d)) + ')';
        }

        private b(cz3 cz3Var, ti8 ti8Var, lc6.b bVar, long j) {
            this.a = cz3Var;
            this.b = ti8Var;
            this.c = bVar;
            this.d = j;
            this.e = cz3Var.getDensity();
            this.f = cz3Var.getFontScale();
        }
    }

    public static final class c {

        @dza
        public static final b e = new b(null);

        @dza
        public static final h7f<c> f = new a();

        @dza
        public final sng a;

        @dza
        public final s6g b;
        public final boolean c;
        public final boolean d;

        public static final class a implements h7f<c> {
            @Override // defpackage.h7f
            public boolean equivalent(@k1b c cVar, @k1b c cVar2) {
                if (cVar == null || cVar2 == null) {
                    if ((cVar == null) ^ (cVar2 == null)) {
                        return false;
                    }
                } else if (cVar.getTextFieldState() != cVar2.getTextFieldState() || !t08.areEqual(cVar.getTextStyle(), cVar2.getTextStyle()) || cVar.getSingleLine() != cVar2.getSingleLine() || cVar.getSoftWrap() != cVar2.getSoftWrap()) {
                    return false;
                }
                return true;
            }
        }

        public static final class b {
            public /* synthetic */ b(oo3 oo3Var) {
                this();
            }

            @dza
            public final h7f<c> getMutationPolicy() {
                return c.f;
            }

            private b() {
            }
        }

        public c(@dza sng sngVar, @dza s6g s6gVar, boolean z, boolean z2) {
            this.a = sngVar;
            this.b = s6gVar;
            this.c = z;
            this.d = z2;
        }

        public final boolean getSingleLine() {
            return this.c;
        }

        public final boolean getSoftWrap() {
            return this.d;
        }

        @dza
        public final sng getTextFieldState() {
            return this.a;
        }

        @dza
        public final s6g getTextStyle() {
            return this.b;
        }

        @dza
        public String toString() {
            return "NonMeasureInputs(textFieldState=" + this.a + ", textStyle=" + this.b + ", singleLine=" + this.c + ", softWrap=" + this.d + ')';
        }
    }

    private final d5g computeLayout(f2g f2gVar, c cVar, b bVar) {
        q5g q5gVarObtainTextMeasurer = obtainTextMeasurer(bVar);
        iz.a aVar = new iz.a(0, 1, null);
        aVar.append(f2gVar.toString());
        if (f2gVar.m1755getCompositionMzsxiRA() != null) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, o1g.b.getUnderline(), (dpe) null, (ogc) null, (fi4) null, 61439, (oo3) null), e6g.m1551getMinimpl(f2gVar.m1755getCompositionMzsxiRA().m1557unboximpl()), e6g.m1550getMaximpl(f2gVar.m1755getCompositionMzsxiRA().m1557unboximpl()));
        }
        return q5g.m3913measurexDpz5zY$default(q5gVarObtainTextMeasurer, aVar.toAnnotatedString(), cVar.getTextStyle(), 0, cVar.getSoftWrap(), cVar.getSingleLine() ? 1 : Integer.MAX_VALUE, null, bVar.m5576getConstraintsmsEJaDk(), bVar.getLayoutDirection(), bVar.getDensity(), bVar.getFontFamilyResolver(), false, 1060, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final b getMeasureInputs() {
        return (b) this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final c getNonMeasureInputs() {
        return (c) this.a.getValue();
    }

    private final d5g getOrComputeLayout(c cVar, b bVar) {
        CharSequence visualText;
        f2g visualText2 = cVar.getTextFieldState().getVisualText();
        a aVar = (a) x6f.current(this.d);
        d5g layoutResult = aVar.getLayoutResult();
        if (layoutResult != null && (visualText = aVar.getVisualText()) != null && ulf.contentEquals(visualText, visualText2) && t08.areEqual(aVar.m5572getCompositionMzsxiRA(), visualText2.m1755getCompositionMzsxiRA()) && aVar.getSingleLine() == cVar.getSingleLine() && aVar.getSoftWrap() == cVar.getSoftWrap() && aVar.getLayoutDirection() == bVar.getLayoutDirection() && aVar.getDensityValue() == bVar.getDensity().getDensity() && aVar.getFontScale() == bVar.getDensity().getFontScale() && ku2.m2955equalsimpl0(aVar.m5573getConstraintsmsEJaDk(), bVar.m5576getConstraintsmsEJaDk()) && t08.areEqual(aVar.getFontFamilyResolver(), bVar.getFontFamilyResolver()) && !layoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts()) {
            s6g textStyle = aVar.getTextStyle();
            boolean zHasSameLayoutAffectingAttributes = textStyle != null ? textStyle.hasSameLayoutAffectingAttributes(cVar.getTextStyle()) : false;
            s6g textStyle2 = aVar.getTextStyle();
            boolean zHasSameDrawAffectingAttributes = textStyle2 != null ? textStyle2.hasSameDrawAffectingAttributes(cVar.getTextStyle()) : false;
            if (zHasSameLayoutAffectingAttributes && zHasSameDrawAffectingAttributes) {
                return layoutResult;
            }
            if (zHasSameLayoutAffectingAttributes) {
                return d5g.m1241copyO0kMr_c$default(layoutResult, new c5g(layoutResult.getLayoutInput().getText(), cVar.getTextStyle(), layoutResult.getLayoutInput().getPlaceholders(), layoutResult.getLayoutInput().getMaxLines(), layoutResult.getLayoutInput().getSoftWrap(), layoutResult.getLayoutInput().m998getOverflowgIe3tQ8(), layoutResult.getLayoutInput().getDensity(), layoutResult.getLayoutInput().getLayoutDirection(), layoutResult.getLayoutInput().getFontFamilyResolver(), layoutResult.getLayoutInput().m997getConstraintsmsEJaDk(), (oo3) null), 0L, 2, null);
            }
        }
        d5g d5gVarComputeLayout = computeLayout(visualText2, cVar, bVar);
        if (!t08.areEqual(d5gVarComputeLayout, layoutResult)) {
            j6f current = j6f.e.getCurrent();
            if (!current.getReadOnly()) {
                a aVar2 = this.d;
                synchronized (x6f.getLock()) {
                    a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                    aVar3.setVisualText(visualText2);
                    aVar3.m5574setCompositionOEnZFl4(visualText2.m1755getCompositionMzsxiRA());
                    aVar3.setSingleLine(cVar.getSingleLine());
                    aVar3.setSoftWrap(cVar.getSoftWrap());
                    aVar3.setTextStyle(cVar.getTextStyle());
                    aVar3.setLayoutDirection(bVar.getLayoutDirection());
                    aVar3.setDensityValue(bVar.getDensityValue());
                    aVar3.setFontScale(bVar.getFontScale());
                    aVar3.m5575setConstraintsBRTryo0(bVar.m5576getConstraintsmsEJaDk());
                    aVar3.setFontFamilyResolver(bVar.getFontFamilyResolver());
                    aVar3.setLayoutResult(d5gVarComputeLayout);
                    u1h u1hVar = u1h.a;
                }
                x6f.notifyWrite(current, this);
            }
        }
        return d5gVarComputeLayout;
    }

    private final q5g obtainTextMeasurer(b bVar) {
        q5g q5gVar = this.c;
        if (q5gVar != null) {
            return q5gVar;
        }
        q5g q5gVar2 = new q5g(bVar.getFontFamilyResolver(), bVar.getDensity(), bVar.getLayoutDirection(), 1);
        this.c = q5gVar2;
        return q5gVar2;
    }

    private final void setMeasureInputs(b bVar) {
        this.b.setValue(bVar);
    }

    private final void setNonMeasureInputs(c cVar) {
        this.a.setValue(cVar);
    }

    private final void updateCacheIfWritable(gm6<? super a, u1h> gm6Var) {
        j6f current = j6f.e.getCurrent();
        if (current.getReadOnly()) {
            return;
        }
        a aVar = this.d;
        synchronized (x6f.getLock()) {
            try {
                gm6Var.invoke(x6f.writableRecord(aVar, this, current));
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        x6f.notifyWrite(current, this);
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.d;
    }

    @dza
    /* JADX INFO: renamed from: layoutWithNewMeasureInputs--hBUhpc, reason: not valid java name */
    public final d5g m5571layoutWithNewMeasureInputshBUhpc(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza lc6.b bVar, long j) {
        b bVar2 = new b(cz3Var, ti8Var, bVar, j, null);
        setMeasureInputs(bVar2);
        c nonMeasureInputs = getNonMeasureInputs();
        if (nonMeasureInputs != null) {
            return getOrComputeLayout(nonMeasureInputs, bVar2);
        }
        throw new IllegalStateException("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
    }

    @Override // defpackage.qff
    @dza
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        return sffVar3;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
        this.d = (a) sffVar;
    }

    public final void updateNonMeasureInputs(@dza sng sngVar, @dza s6g s6gVar, boolean z, boolean z2) {
        setNonMeasureInputs(new c(sngVar, s6gVar, z, z2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.bff
    @k1b
    public d5g getValue() {
        b measureInputs;
        c nonMeasureInputs = getNonMeasureInputs();
        if (nonMeasureInputs == null || (measureInputs = getMeasureInputs()) == null) {
            return null;
        }
        return getOrComputeLayout(nonMeasureInputs, measureInputs);
    }
}
