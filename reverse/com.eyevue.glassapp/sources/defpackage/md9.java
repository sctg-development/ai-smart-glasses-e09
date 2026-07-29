package defpackage;

import android.view.View;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,494:1\n81#2:495\n107#2,2:496\n1#3:498\n*S KotlinDebug\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n*L\n284#1:495\n284#1:496,2\n*E\n"})
public final class md9 extends e.d implements cv6, th4, qee, zgb {
    public static final int v1 = 8;

    @dza
    public gm6<? super cz3, kib> X;

    @k1b
    public gm6<? super cz3, kib> Y;

    @k1b
    public gm6<? super dg4, u1h> Z;
    public float g1;
    public boolean h1;
    public long i1;
    public float j1;
    public float k1;
    public boolean l1;

    @dza
    public hgc m1;

    @k1b
    public View n1;

    @k1b
    public cz3 o1;

    @k1b
    public ggc p1;

    @dza
    public final jqa q1;

    @k1b
    public bff<kib> r1;
    public long s1;

    @k1b
    public xu7 t1;

    @k1b
    public zr1<u1h> u1;

    public static final class a extends ah8 implements dm6<kib> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ kib invoke() {
            return kib.m2888boximpl(m3279invokeF1C5BW0());
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m3279invokeF1C5BW0() {
            ri8 layoutCoordinates = md9.this.getLayoutCoordinates();
            return layoutCoordinates != null ? si8.positionInRoot(layoutCoordinates) : kib.b.m2914getUnspecifiedF1C5BW0();
        }
    }

    public static final class b extends ah8 implements dm6<kib> {
        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ kib invoke() {
            return kib.m2888boximpl(m3280invokeF1C5BW0());
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m3280invokeF1C5BW0() {
            return md9.this.s1;
        }
    }

    @si3(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", i = {}, l = {380, 384}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public static final class a extends ah8 implements gm6<Long, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Long l) {
                invoke(l.longValue());
                return u1h.a;
            }

            public final void invoke(long j) {
            }
        }

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return md9.this.new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        /* JADX WARN: Code duplicated, block: B:15:0x0031 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x003a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:21:0x0045). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x003a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r4.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.opd.throwOnFailure(r5)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                defpackage.opd.throwOnFailure(r5)
                goto L32
            L1e:
                defpackage.opd.throwOnFailure(r5)
            L21:
                md9 r5 = defpackage.md9.this
                zr1 r5 = defpackage.md9.access$getDrawSignalChannel$p(r5)
                if (r5 == 0) goto L32
                r4.a = r3
                java.lang.Object r5 = r5.receive(r4)
                if (r5 != r0) goto L32
                return r0
            L32:
                md9 r5 = defpackage.md9.this
                ggc r5 = defpackage.md9.access$getMagnifier$p(r5)
                if (r5 == 0) goto L21
                md9$c$a r5 = md9.c.a.a
                r4.a = r2
                java.lang.Object r5 = defpackage.gia.withFrameMillis(r5, r4)
                if (r5 != r0) goto L45
                return r0
            L45:
                md9 r5 = defpackage.md9.this
                ggc r5 = defpackage.md9.access$getMagnifier$p(r5)
                if (r5 == 0) goto L21
                r5.updateContent()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: md9.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            md9.this.updateMagnifier();
        }
    }

    public /* synthetic */ md9(gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar, oo3 oo3Var) {
        this(gm6Var, gm6Var2, gm6Var3, f, z, j, f2, f3, z2, hgcVar);
    }

    /* JADX INFO: renamed from: getAnchorPositionInRoot-F1C5BW0, reason: not valid java name */
    private final long m3271getAnchorPositionInRootF1C5BW0() {
        if (this.r1 == null) {
            this.r1 = j7f.derivedStateOf(new a());
        }
        bff<kib> bffVar = this.r1;
        return bffVar != null ? bffVar.getValue().m2909unboximpl() : kib.b.m2914getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 getLayoutCoordinates() {
        return (ri8) this.q1.getValue();
    }

    private final void recreateMagnifier() {
        ggc ggcVar = this.p1;
        if (ggcVar != null) {
            ggcVar.dismiss();
        }
        View viewRequireView = this.n1;
        if (viewRequireView == null) {
            viewRequireView = yw3.requireView(this);
        }
        View view = viewRequireView;
        this.n1 = view;
        cz3 cz3VarRequireDensity = this.o1;
        if (cz3VarRequireDensity == null) {
            cz3VarRequireDensity = xw3.requireDensity(this);
        }
        cz3 cz3Var = cz3VarRequireDensity;
        this.o1 = cz3Var;
        this.p1 = this.m1.mo2173createnHHXs2Y(view, this.h1, this.i1, this.j1, this.k1, this.l1, cz3Var, this.g1);
        updateSizeIfNecessary();
    }

    private final void setLayoutCoordinates(ri8 ri8Var) {
        this.q1.setValue(ri8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    public final void updateMagnifier() {
        long jM2914getUnspecifiedF1C5BW0;
        cz3 cz3VarRequireDensity = this.o1;
        if (cz3VarRequireDensity == null) {
            cz3VarRequireDensity = xw3.requireDensity(this);
            this.o1 = cz3VarRequireDensity;
        }
        long jM2909unboximpl = this.X.invoke(cz3VarRequireDensity).m2909unboximpl();
        if (!oib.m3586isSpecifiedk4lQ0M(jM2909unboximpl) || !oib.m3586isSpecifiedk4lQ0M(m3271getAnchorPositionInRootF1C5BW0())) {
            this.s1 = kib.b.m2914getUnspecifiedF1C5BW0();
            ggc ggcVar = this.p1;
            if (ggcVar != null) {
                ggcVar.dismiss();
                return;
            }
            return;
        }
        this.s1 = kib.m2904plusMKHz9U(m3271getAnchorPositionInRootF1C5BW0(), jM2909unboximpl);
        gm6<? super cz3, kib> gm6Var = this.Y;
        if (gm6Var != null) {
            kib kibVarM2888boximpl = kib.m2888boximpl(gm6Var.invoke(cz3VarRequireDensity).m2909unboximpl());
            if (!oib.m3586isSpecifiedk4lQ0M(kibVarM2888boximpl.m2909unboximpl())) {
                kibVarM2888boximpl = null;
            }
            if (kibVarM2888boximpl != null) {
                jM2914getUnspecifiedF1C5BW0 = kib.m2904plusMKHz9U(m3271getAnchorPositionInRootF1C5BW0(), kibVarM2888boximpl.m2909unboximpl());
            } else {
                jM2914getUnspecifiedF1C5BW0 = kib.b.m2914getUnspecifiedF1C5BW0();
            }
        } else {
            jM2914getUnspecifiedF1C5BW0 = kib.b.m2914getUnspecifiedF1C5BW0();
        }
        long j = jM2914getUnspecifiedF1C5BW0;
        if (this.p1 == null) {
            recreateMagnifier();
        }
        ggc ggcVar2 = this.p1;
        if (ggcVar2 != null) {
            ggcVar2.mo1958updateWko1d7g(this.s1, j, this.g1);
        }
        updateSizeIfNecessary();
    }

    private final void updateSizeIfNecessary() {
        cz3 cz3Var;
        ggc ggcVar = this.p1;
        if (ggcVar == null || (cz3Var = this.o1) == null || xu7.m5245equalsimpl(ggcVar.mo1957getSizeYbymL2g(), this.t1)) {
            return;
        }
        gm6<? super dg4, u1h> gm6Var = this.Z;
        if (gm6Var != null) {
            gm6Var.invoke(dg4.m1321boximpl(cz3Var.mo646toDpSizekrfVVM(yu7.m5556toSizeozmzZPI(ggcVar.mo1957getSizeYbymL2g()))));
        }
        this.t1 = xu7.m5240boximpl(ggcVar.mo1957getSizeYbymL2g());
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        dfeVar.set(nd9.getMagnifierPositionInRoot(), new b());
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        lv2Var.drawContent();
        zr1<u1h> zr1Var = this.u1;
        if (zr1Var != null) {
            ts1.m4511boximpl(zr1Var.mo1088trySendJP2dKIU(u1h.a));
        }
    }

    public final boolean getClippingEnabled() {
        return this.l1;
    }

    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m3272getCornerRadiusD9Ej5fM() {
        return this.j1;
    }

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m3273getElevationD9Ej5fM() {
        return this.k1;
    }

    @k1b
    public final gm6<cz3, kib> getMagnifierCenter() {
        return this.Y;
    }

    @k1b
    public final gm6<dg4, u1h> getOnSizeChanged() {
        return this.Z;
    }

    @dza
    public final hgc getPlatformMagnifierFactory() {
        return this.m1;
    }

    /* JADX INFO: renamed from: getSize-MYxV2XQ, reason: not valid java name */
    public final long m3274getSizeMYxV2XQ() {
        return this.i1;
    }

    @dza
    public final gm6<cz3, kib> getSourceCenter() {
        return this.X;
    }

    public final boolean getUseTextDefault() {
        return this.h1;
    }

    public final float getZoom() {
        return this.g1;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        onObservedReadsChanged();
        this.u1 = ms1.Channel$default(0, null, null, 7, null);
        of1.launch$default(getCoroutineScope(), null, null, new c(null), 3, null);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        ggc ggcVar = this.p1;
        if (ggcVar != null) {
            ggcVar.dismiss();
        }
        this.p1 = null;
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        setLayoutCoordinates(ri8Var);
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        ahb.observeReads(this, new d());
    }

    public final void setClippingEnabled(boolean z) {
        this.l1 = z;
    }

    /* JADX INFO: renamed from: setCornerRadius-0680j_4, reason: not valid java name */
    public final void m3275setCornerRadius0680j_4(float f) {
        this.j1 = f;
    }

    /* JADX INFO: renamed from: setElevation-0680j_4, reason: not valid java name */
    public final void m3276setElevation0680j_4(float f) {
        this.k1 = f;
    }

    public final void setMagnifierCenter(@k1b gm6<? super cz3, kib> gm6Var) {
        this.Y = gm6Var;
    }

    public final void setOnSizeChanged(@k1b gm6<? super dg4, u1h> gm6Var) {
        this.Z = gm6Var;
    }

    public final void setPlatformMagnifierFactory(@dza hgc hgcVar) {
        this.m1 = hgcVar;
    }

    /* JADX INFO: renamed from: setSize-EaSLcWc, reason: not valid java name */
    public final void m3277setSizeEaSLcWc(long j) {
        this.i1 = j;
    }

    public final void setSourceCenter(@dza gm6<? super cz3, kib> gm6Var) {
        this.X = gm6Var;
    }

    public final void setUseTextDefault(boolean z) {
        this.h1 = z;
    }

    public final void setZoom(float f) {
        this.g1 = f;
    }

    /* JADX INFO: renamed from: update-5F03MCQ, reason: not valid java name */
    public final void m3278update5F03MCQ(@dza gm6<? super cz3, kib> gm6Var, @k1b gm6<? super cz3, kib> gm6Var2, float f, boolean z, long j, float f2, float f3, boolean z2, @k1b gm6<? super dg4, u1h> gm6Var3, @dza hgc hgcVar) {
        float f4 = this.g1;
        long j2 = this.i1;
        float f5 = this.j1;
        boolean z3 = this.h1;
        float f6 = this.k1;
        boolean z4 = this.l1;
        hgc hgcVar2 = this.m1;
        View view = this.n1;
        cz3 cz3Var = this.o1;
        this.X = gm6Var;
        this.Y = gm6Var2;
        this.g1 = f;
        this.h1 = z;
        this.i1 = j;
        this.j1 = f2;
        this.k1 = f3;
        this.l1 = z2;
        this.Z = gm6Var3;
        this.m1 = hgcVar;
        View viewRequireView = yw3.requireView(this);
        cz3 cz3VarRequireDensity = xw3.requireDensity(this);
        if (this.p1 != null && ((!nd9.equalsIncludingNaN(f, f4) && !hgcVar.getCanUpdateZoom()) || !dg4.m1330equalsimpl0(j, j2) || !yf4.m5431equalsimpl0(f2, f5) || !yf4.m5431equalsimpl0(f3, f6) || z != z3 || z2 != z4 || !t08.areEqual(hgcVar, hgcVar2) || !t08.areEqual(viewRequireView, view) || !t08.areEqual(cz3VarRequireDensity, cz3Var))) {
            recreateMagnifier();
        }
        updateMagnifier();
    }

    public /* synthetic */ md9(gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar, int i, oo3 oo3Var) {
        this(gm6Var, (i & 2) != 0 ? null : gm6Var2, (i & 4) != 0 ? null : gm6Var3, (i & 8) != 0 ? Float.NaN : f, (i & 16) != 0 ? false : z, (i & 32) != 0 ? dg4.b.m1342getUnspecifiedMYxV2XQ() : j, (i & 64) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, (i & 128) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f3, (i & 256) != 0 ? true : z2, (i & 512) != 0 ? hgc.a.getForCurrentPlatform() : hgcVar, null);
    }

    private md9(gm6<? super cz3, kib> gm6Var, gm6<? super cz3, kib> gm6Var2, gm6<? super dg4, u1h> gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar) {
        this.X = gm6Var;
        this.Y = gm6Var2;
        this.Z = gm6Var3;
        this.g1 = f;
        this.h1 = z;
        this.i1 = j;
        this.j1 = f2;
        this.k1 = f3;
        this.l1 = z2;
        this.m1 = hgcVar;
        this.q1 = j7f.mutableStateOf(null, j7f.neverEqualPolicy());
        this.s1 = kib.b.m2914getUnspecifiedF1C5BW0();
    }
}
