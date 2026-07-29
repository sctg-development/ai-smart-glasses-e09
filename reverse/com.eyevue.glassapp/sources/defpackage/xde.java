package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,109:1\n1223#2,6:110\n1223#2,6:116\n1223#2,6:122\n81#3:128\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n78#1:110,6\n79#1:116,6\n83#1:122,6\n78#1:128\n*E\n"})
public final class xde {

    @dza
    public static final ty a = new ty(Float.NaN, Float.NaN);

    @dza
    public static final wtg<kib, ty> b = ibh.TwoWayConverter(a.a, b.a);
    public static final long c;

    @dza
    public static final pcf<kib> d;

    public static final class a extends ah8 implements gm6<kib, ty> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ ty invoke(kib kibVar) {
            return m5188invokek4lQ0M(kibVar.m2909unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final ty m5188invokek4lQ0M(long j) {
            return oib.m3586isSpecifiedk4lQ0M(j) ? new ty(kib.m2899getXimpl(j), kib.m2900getYimpl(j)) : xde.a;
        }
    }

    public static final class b extends ah8 implements gm6<ty, kib> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ kib invoke(ty tyVar) {
            return kib.m2888boximpl(m5189invoketuRUvjQ(tyVar));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m5189invoketuRUvjQ(@dza ty tyVar) {
            return oib.Offset(tyVar.getV1(), tyVar.getV2());
        }
    }

    @p9f({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,109:1\n1223#2,6:110\n81#3:116\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n*L\n67#1:110,6\n66#1:116\n*E\n"})
    public static final class c extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ dm6<kib> a;
        public final /* synthetic */ gm6<dm6<kib>, e> b;

        public static final class a extends ah8 implements dm6<kib> {
            public final /* synthetic */ bff<kib> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(bff<kib> bffVar) {
                super(0);
                this.a = bffVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ kib invoke() {
                return kib.m2888boximpl(m5190invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m5190invokeF1C5BW0() {
                return c.invoke$lambda$0(this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(dm6<kib> dm6Var, gm6<? super dm6<kib>, ? extends e> gm6Var) {
            super(3);
            this.a = dm6Var;
            this.b = gm6Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$0(bff<kib> bffVar) {
            return bffVar.getValue().m2909unboximpl();
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(759876635);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(759876635, i, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)");
            }
            bff bffVarRememberAnimatedMagnifierPosition = xde.rememberAnimatedMagnifierPosition(this.a, jm2Var, 0);
            gm6<dm6<kib>, e> gm6Var = this.b;
            boolean zChanged = jm2Var.changed(bffVarRememberAnimatedMagnifierPosition);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(bffVarRememberAnimatedMagnifierPosition);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            e eVarInvoke = gm6Var.invoke((dm6) objRememberedValue);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarInvoke;
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ bff<kib> c;
        public final /* synthetic */ qw<kib, ty> d;

        public static final class a extends ah8 implements dm6<kib> {
            public final /* synthetic */ bff<kib> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(bff<kib> bffVar) {
                super(0);
                this.a = bffVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ kib invoke() {
                return kib.m2888boximpl(m5191invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m5191invokeF1C5BW0() {
                return xde.rememberAnimatedMagnifierPosition$lambda$1(this.a);
            }
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ qw<kib, ty> a;
            public final /* synthetic */ r13 b;

            @si3(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
            public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ qw<kib, ty> b;
                public final /* synthetic */ long c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(qw<kib, ty> qwVar, long j, uy2<? super a> uy2Var) {
                    super(2, uy2Var);
                    this.b = qwVar;
                    this.c = j;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new a(this.b, this.c, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        qw<kib, ty> qwVar = this.b;
                        kib kibVarM2888boximpl = kib.m2888boximpl(this.c);
                        pcf<kib> magnifierSpringSpec = xde.getMagnifierSpringSpec();
                        this.a = 1;
                        if (qw.animateTo$default(qwVar, kibVarM2888boximpl, magnifierSpringSpec, null, null, this, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            public b(qw<kib, ty> qwVar, r13 r13Var) {
                this.a = qwVar;
                this.b = r13Var;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return m5192emit3MmeM6k(((kib) obj).m2909unboximpl(), uy2Var);
            }

            @k1b
            /* JADX INFO: renamed from: emit-3MmeM6k, reason: not valid java name */
            public final Object m5192emit3MmeM6k(long j, @dza uy2<? super u1h> uy2Var) {
                if (oib.m3586isSpecifiedk4lQ0M(this.a.getValue().m2909unboximpl()) && oib.m3586isSpecifiedk4lQ0M(j) && kib.m2900getYimpl(this.a.getValue().m2909unboximpl()) != kib.m2900getYimpl(j)) {
                    of1.launch$default(this.b, null, null, new a(this.a, j, null), 3, null);
                    return u1h.a;
                }
                Object objSnapTo = this.a.snapTo(kib.m2888boximpl(j), uy2Var);
                return objSnapTo == w08.getCOROUTINE_SUSPENDED() ? objSnapTo : u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(bff<kib> bffVar, qw<kib, ty> qwVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = bffVar;
            this.d = qwVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = new d(this.c, this.d, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new a(this.c));
                b bVar = new b(this.d, r13Var);
                this.a = 1;
                if (iu5VarSnapshotFlow.collect(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    static {
        long jOffset = oib.Offset(0.01f, 0.01f);
        c = jOffset;
        d = new pcf<>(0.0f, 0.0f, kib.m2888boximpl(jOffset), 3, null);
    }

    @dza
    public static final e animatedSelectionMagnifier(@dza e eVar, @dza dm6<kib> dm6Var, @dza gm6<? super dm6<kib>, ? extends e> gm6Var) {
        return androidx.compose.ui.c.composed$default(eVar, null, new c(dm6Var, gm6Var), 1, null);
    }

    @dza
    public static final pcf<kib> getMagnifierSpringSpec() {
        return d;
    }

    public static final long getOffsetDisplacementThreshold() {
        return c;
    }

    @dza
    public static final wtg<kib, ty> getUnspecifiedSafeOffsetVectorConverter() {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @rk2
    public static final bff<kib> rememberAnimatedMagnifierPosition(dm6<kib> dm6Var, jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1589795249, i, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = j7f.derivedStateOf(dm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        bff bffVar = (bff) objRememberedValue;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new qw(kib.m2888boximpl(rememberAnimatedMagnifierPosition$lambda$1(bffVar)), b, kib.m2888boximpl(c), null, 8, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        qw qwVar = (qw) objRememberedValue2;
        u1h u1hVar = u1h.a;
        boolean zChangedInstance = jm2Var.changedInstance(qwVar);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == aVar.getEmpty()) {
            objRememberedValue3 = new d(bffVar, qwVar, null);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        dp4.LaunchedEffect(u1hVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2Var, 6);
        bff<kib> bffVarAsState = qwVar.asState();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long rememberAnimatedMagnifierPosition$lambda$1(bff<kib> bffVar) {
        return bffVar.getValue().m2909unboximpl();
    }
}
