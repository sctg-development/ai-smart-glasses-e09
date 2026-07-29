package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n*L\n1#1,875:1\n135#2:876\n135#2:877\n806#3,5:878\n806#3,5:883\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n*L\n664#1:876\n674#1:877\n585#1:878,5\n691#1:883,5\n*E\n"})
public final class bs implements dtb {
    public static final int i = 0;

    @k1b
    public kib a;

    @dza
    public final tn4 b;

    @dza
    public final jqa<u1h> c;
    public boolean d;
    public boolean e;
    public long f;

    @k1b
    public mkc g;

    @dza
    public final e h;

    @si3(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", i = {1, 1}, l = {533, 559}, m = "applyToFling-BMRW4eQ", n = {"this", "remainingVelocity"}, s = {"L$0", "J$0"})
    public static final class a extends xy2 {
        public Object a;
        public long b;
        public /* synthetic */ Object c;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return bs.this.mo927applyToFlingBMRW4eQ(0L, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1", f = "AndroidOverscroll.android.kt", i = {}, l = {638}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        @p9f({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$effectModifier$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,875:1\n235#2,3:876\n33#2,4:879\n238#2,2:883\n38#2:885\n240#2:886\n116#2,2:887\n33#2,6:889\n118#2:895\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$effectModifier$1$1\n*L\n643#1:876,3\n643#1:879,4\n643#1:883,2\n643#1:885\n643#1:886\n647#1:887,2\n647#1:889,6\n647#1:895\n*E\n"})
        @si3(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1$1", f = "AndroidOverscroll.android.kt", i = {0, 1}, l = {639, 643}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
        public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ bs c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(bs bsVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = bsVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0099  */
            /* JADX WARN: Code duplicated, block: B:28:0x00af A[LOOP:1: B:24:0x0097->B:28:0x00af, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:30:0x00b3 BREAK  A[LOOP:1: B:24:0x0097->B:28:0x00af], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0064 -> B:17:0x0067). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 232
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: bs.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = bs.this.new b(uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                a aVar = new a(bs.this, null);
                this.a = 1;
                if (wd6.awaitEachGesture(zkcVar, aVar, this) == coroutine_suspended) {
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

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n*L\n1#1,178:1\n665#2,3:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("overscroll");
            ms7Var.setValue(bs.this);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n*L\n1#1,178:1\n675#2,3:179\n*E\n"})
    public static final class d extends ah8 implements gm6<ms7, u1h> {
        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("overscroll");
            ms7Var.setValue(bs.this);
        }
    }

    public bs(@dza Context context, @dza btb btbVar) {
        e rh4Var;
        tn4 tn4Var = new tn4(context, p92.m3839toArgb8_81llA(btbVar.m942getGlowColor0d7_KjU()));
        this.b = tn4Var;
        u1h u1hVar = u1h.a;
        this.c = j7f.mutableStateOf(u1hVar, j7f.neverEqualPolicy());
        this.d = true;
        this.f = v3f.b.m4827getZeroNHjbRc();
        e eVarPointerInput = zrf.pointerInput(e.m0, u1hVar, new b(null));
        if (Build.VERSION.SDK_INT >= 31) {
            rh4Var = new ei4(this, tn4Var, js7.isDebugInspectorInfoEnabled() ? new c() : js7.getNoInspectorInfo());
        } else {
            rh4Var = new rh4(this, tn4Var, btbVar, js7.isDebugInspectorInfoEnabled() ? new d() : js7.getNoInspectorInfo());
        }
        this.h = eVarPointerInput.then(rh4Var);
    }

    private final void animateToRelease() {
        boolean zIsFinished;
        tn4 tn4Var = this.b;
        EdgeEffect edgeEffect = tn4Var.d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = tn4Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = tn4Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = tn4Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            invalidateOverscroll$foundation_release();
        }
    }

    @mkh
    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
    }

    /* JADX INFO: renamed from: pullBottom-k-4lQ0M, reason: not valid java name */
    private final float m922pullBottomk4lQ0M(long j) {
        float fM2899getXimpl = kib.m2899getXimpl(m929displacementF1C5BW0$foundation_release());
        float fM2900getYimpl = kib.m2900getYimpl(j) / v3f.m4815getHeightimpl(this.f);
        EdgeEffect orCreateBottomEffect = this.b.getOrCreateBottomEffect();
        sn4 sn4Var = sn4.a;
        return sn4Var.getDistanceCompat(orCreateBottomEffect) == 0.0f ? (-sn4Var.onPullDistanceCompat(orCreateBottomEffect, -fM2900getYimpl, 1 - fM2899getXimpl)) * v3f.m4815getHeightimpl(this.f) : kib.m2900getYimpl(j);
    }

    /* JADX INFO: renamed from: pullLeft-k-4lQ0M, reason: not valid java name */
    private final float m923pullLeftk4lQ0M(long j) {
        float fM2900getYimpl = kib.m2900getYimpl(m929displacementF1C5BW0$foundation_release());
        float fM2899getXimpl = kib.m2899getXimpl(j) / v3f.m4818getWidthimpl(this.f);
        EdgeEffect orCreateLeftEffect = this.b.getOrCreateLeftEffect();
        sn4 sn4Var = sn4.a;
        return sn4Var.getDistanceCompat(orCreateLeftEffect) == 0.0f ? sn4Var.onPullDistanceCompat(orCreateLeftEffect, fM2899getXimpl, 1 - fM2900getYimpl) * v3f.m4818getWidthimpl(this.f) : kib.m2899getXimpl(j);
    }

    /* JADX INFO: renamed from: pullRight-k-4lQ0M, reason: not valid java name */
    private final float m924pullRightk4lQ0M(long j) {
        float fM2900getYimpl = kib.m2900getYimpl(m929displacementF1C5BW0$foundation_release());
        float fM2899getXimpl = kib.m2899getXimpl(j) / v3f.m4818getWidthimpl(this.f);
        EdgeEffect orCreateRightEffect = this.b.getOrCreateRightEffect();
        sn4 sn4Var = sn4.a;
        return sn4Var.getDistanceCompat(orCreateRightEffect) == 0.0f ? (-sn4Var.onPullDistanceCompat(orCreateRightEffect, -fM2899getXimpl, fM2900getYimpl)) * v3f.m4818getWidthimpl(this.f) : kib.m2899getXimpl(j);
    }

    /* JADX INFO: renamed from: pullTop-k-4lQ0M, reason: not valid java name */
    private final float m925pullTopk4lQ0M(long j) {
        float fM2899getXimpl = kib.m2899getXimpl(m929displacementF1C5BW0$foundation_release());
        float fM2900getYimpl = kib.m2900getYimpl(j) / v3f.m4815getHeightimpl(this.f);
        EdgeEffect orCreateTopEffect = this.b.getOrCreateTopEffect();
        sn4 sn4Var = sn4.a;
        return sn4Var.getDistanceCompat(orCreateTopEffect) == 0.0f ? sn4Var.onPullDistanceCompat(orCreateTopEffect, fM2900getYimpl, fM2899getXimpl) * v3f.m4815getHeightimpl(this.f) : kib.m2900getYimpl(j);
    }

    /* JADX INFO: renamed from: releaseOppositeOverscroll-k-4lQ0M, reason: not valid java name */
    private final boolean m926releaseOppositeOverscrollk4lQ0M(long j) {
        boolean z;
        boolean z2 = true;
        if (!this.b.isLeftAnimating() || kib.m2899getXimpl(j) >= 0.0f) {
            z = false;
        } else {
            sn4.a.onReleaseWithOppositeDelta(this.b.getOrCreateLeftEffect(), kib.m2899getXimpl(j));
            z = !this.b.isLeftAnimating();
        }
        if (this.b.isRightAnimating() && kib.m2899getXimpl(j) > 0.0f) {
            sn4.a.onReleaseWithOppositeDelta(this.b.getOrCreateRightEffect(), kib.m2899getXimpl(j));
            z = z || !this.b.isRightAnimating();
        }
        if (this.b.isTopAnimating() && kib.m2900getYimpl(j) < 0.0f) {
            sn4.a.onReleaseWithOppositeDelta(this.b.getOrCreateTopEffect(), kib.m2900getYimpl(j));
            z = z || !this.b.isTopAnimating();
        }
        if (!this.b.isBottomAnimating() || kib.m2900getYimpl(j) <= 0.0f) {
            return z;
        }
        sn4.a.onReleaseWithOppositeDelta(this.b.getOrCreateBottomEffect(), kib.m2900getYimpl(j));
        if (!z && this.b.isBottomAnimating()) {
            z2 = false;
        }
        return z2;
    }

    private final boolean stopOverscrollAnimation() {
        boolean z;
        if (this.b.isLeftStretched()) {
            m923pullLeftk4lQ0M(kib.b.m2915getZeroF1C5BW0());
            z = true;
        } else {
            z = false;
        }
        if (this.b.isRightStretched()) {
            m924pullRightk4lQ0M(kib.b.m2915getZeroF1C5BW0());
            z = true;
        }
        if (this.b.isTopStretched()) {
            m925pullTopk4lQ0M(kib.b.m2915getZeroF1C5BW0());
            z = true;
        }
        if (!this.b.isBottomStretched()) {
            return z;
        }
        m922pullBottomk4lQ0M(kib.b.m2915getZeroF1C5BW0());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dtb
    @k1b
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    public Object mo927applyToFlingBMRW4eQ(long j, @dza wm6<? super kch, ? super uy2<? super kch>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        float fM2580getXimpl;
        float fM2581getYimpl;
        long jM2583minusAH228Gc;
        bs bsVar;
        long jM2583minusAH228Gc2;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i2 = aVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.e = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objInvoke = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = aVar.e;
        if (i3 != 0) {
            if (i3 == 1) {
                opd.throwOnFailure(objInvoke);
                return u1h.a;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jM2583minusAH228Gc = aVar.b;
            bsVar = (bs) aVar.a;
            opd.throwOnFailure(objInvoke);
            jM2583minusAH228Gc2 = kch.m2583minusAH228Gc(jM2583minusAH228Gc, ((kch) objInvoke).m2589unboximpl());
            bsVar.e = false;
            if (kch.m2580getXimpl(jM2583minusAH228Gc2) > 0.0f) {
                sn4.a.onAbsorbCompat(bsVar.b.getOrCreateLeftEffect(), fq9.roundToInt(kch.m2580getXimpl(jM2583minusAH228Gc2)));
            } else if (kch.m2580getXimpl(jM2583minusAH228Gc2) < 0.0f) {
                sn4.a.onAbsorbCompat(bsVar.b.getOrCreateRightEffect(), -fq9.roundToInt(kch.m2580getXimpl(jM2583minusAH228Gc2)));
            }
            if (kch.m2581getYimpl(jM2583minusAH228Gc2) > 0.0f) {
                sn4.a.onAbsorbCompat(bsVar.b.getOrCreateTopEffect(), fq9.roundToInt(kch.m2581getYimpl(jM2583minusAH228Gc2)));
            } else if (kch.m2581getYimpl(jM2583minusAH228Gc2) < 0.0f) {
                sn4.a.onAbsorbCompat(bsVar.b.getOrCreateBottomEffect(), -fq9.roundToInt(kch.m2581getYimpl(jM2583minusAH228Gc2)));
            }
            if (!kch.m2579equalsimpl0(jM2583minusAH228Gc2, kch.b.m2591getZero9UxMQ8M())) {
                bsVar.invalidateOverscroll$foundation_release();
            }
            bsVar.animateToRelease();
            return u1h.a;
        }
        opd.throwOnFailure(objInvoke);
        if (v3f.m4820isEmptyimpl(this.f)) {
            kch kchVarM2571boximpl = kch.m2571boximpl(j);
            aVar.e = 1;
            if (wm6Var.invoke(kchVarM2571boximpl, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
        if (kch.m2580getXimpl(j) > 0.0f && this.b.isLeftStretched()) {
            sn4.a.onAbsorbCompat(this.b.getOrCreateLeftEffect(), fq9.roundToInt(kch.m2580getXimpl(j)));
            fM2580getXimpl = kch.m2580getXimpl(j);
        } else if (kch.m2580getXimpl(j) >= 0.0f || !this.b.isRightStretched()) {
            fM2580getXimpl = 0.0f;
        } else {
            sn4.a.onAbsorbCompat(this.b.getOrCreateRightEffect(), -fq9.roundToInt(kch.m2580getXimpl(j)));
            fM2580getXimpl = kch.m2580getXimpl(j);
        }
        if (kch.m2581getYimpl(j) > 0.0f && this.b.isTopStretched()) {
            sn4.a.onAbsorbCompat(this.b.getOrCreateTopEffect(), fq9.roundToInt(kch.m2581getYimpl(j)));
            fM2581getYimpl = kch.m2581getYimpl(j);
        } else if (kch.m2581getYimpl(j) >= 0.0f || !this.b.isBottomStretched()) {
            fM2581getYimpl = 0.0f;
        } else {
            sn4.a.onAbsorbCompat(this.b.getOrCreateBottomEffect(), -fq9.roundToInt(kch.m2581getYimpl(j)));
            fM2581getYimpl = kch.m2581getYimpl(j);
        }
        long jVelocity = lch.Velocity(fM2580getXimpl, fM2581getYimpl);
        if (!kch.m2579equalsimpl0(jVelocity, kch.b.m2591getZero9UxMQ8M())) {
            invalidateOverscroll$foundation_release();
        }
        jM2583minusAH228Gc = kch.m2583minusAH228Gc(j, jVelocity);
        kch kchVarM2571boximpl2 = kch.m2571boximpl(jM2583minusAH228Gc);
        aVar.a = this;
        aVar.b = jM2583minusAH228Gc;
        aVar.e = 2;
        objInvoke = wm6Var.invoke(kchVarM2571boximpl2, aVar);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        bsVar = this;
        jM2583minusAH228Gc2 = kch.m2583minusAH228Gc(jM2583minusAH228Gc, ((kch) objInvoke).m2589unboximpl());
        bsVar.e = false;
        if (kch.m2580getXimpl(jM2583minusAH228Gc2) > 0.0f) {
            sn4.a.onAbsorbCompat(bsVar.b.getOrCreateLeftEffect(), fq9.roundToInt(kch.m2580getXimpl(jM2583minusAH228Gc2)));
        } else if (kch.m2580getXimpl(jM2583minusAH228Gc2) < 0.0f) {
            sn4.a.onAbsorbCompat(bsVar.b.getOrCreateRightEffect(), -fq9.roundToInt(kch.m2580getXimpl(jM2583minusAH228Gc2)));
        }
        if (kch.m2581getYimpl(jM2583minusAH228Gc2) > 0.0f) {
            sn4.a.onAbsorbCompat(bsVar.b.getOrCreateTopEffect(), fq9.roundToInt(kch.m2581getYimpl(jM2583minusAH228Gc2)));
        } else if (kch.m2581getYimpl(jM2583minusAH228Gc2) < 0.0f) {
            sn4.a.onAbsorbCompat(bsVar.b.getOrCreateBottomEffect(), -fq9.roundToInt(kch.m2581getYimpl(jM2583minusAH228Gc2)));
        }
        if (!kch.m2579equalsimpl0(jM2583minusAH228Gc2, kch.b.m2591getZero9UxMQ8M())) {
            bsVar.invalidateOverscroll$foundation_release();
        }
        bsVar.animateToRelease();
        return u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b A[ADDED_TO_REGION] */
    @Override // defpackage.dtb
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    public long mo928applyToScrollRhakbz0(long j, int i2, @dza gm6<? super kib, kib> gm6Var) {
        float fM922pullBottomk4lQ0M;
        boolean z;
        boolean z2;
        if (v3f.m4820isEmptyimpl(this.f)) {
            return gm6Var.invoke(kib.m2888boximpl(j)).m2909unboximpl();
        }
        boolean z3 = true;
        if (!this.e) {
            stopOverscrollAnimation();
            this.e = true;
        }
        float fM924pullRightk4lQ0M = 0.0f;
        if (kib.m2900getYimpl(j) == 0.0f) {
            fM922pullBottomk4lQ0M = 0.0f;
        } else if (this.b.isTopStretched()) {
            fM922pullBottomk4lQ0M = m925pullTopk4lQ0M(j);
            if (!this.b.isTopStretched()) {
                this.b.getOrCreateTopEffect().onRelease();
            }
        } else if (this.b.isBottomStretched()) {
            fM922pullBottomk4lQ0M = m922pullBottomk4lQ0M(j);
            if (!this.b.isBottomStretched()) {
                this.b.getOrCreateBottomEffect().onRelease();
            }
        } else {
            fM922pullBottomk4lQ0M = 0.0f;
        }
        if (kib.m2899getXimpl(j) != 0.0f) {
            if (this.b.isLeftStretched()) {
                fM924pullRightk4lQ0M = m923pullLeftk4lQ0M(j);
                if (!this.b.isLeftStretched()) {
                    this.b.getOrCreateLeftEffect().onRelease();
                }
            } else if (this.b.isRightStretched()) {
                fM924pullRightk4lQ0M = m924pullRightk4lQ0M(j);
                if (!this.b.isRightStretched()) {
                    this.b.getOrCreateRightEffect().onRelease();
                }
            }
        }
        long jOffset = oib.Offset(fM924pullRightk4lQ0M, fM922pullBottomk4lQ0M);
        if (!kib.m2896equalsimpl0(jOffset, kib.b.m2915getZeroF1C5BW0())) {
            invalidateOverscroll$foundation_release();
        }
        long jM2903minusMKHz9U = kib.m2903minusMKHz9U(j, jOffset);
        long jM2909unboximpl = gm6Var.invoke(kib.m2888boximpl(jM2903minusMKHz9U)).m2909unboximpl();
        long jM2903minusMKHz9U2 = kib.m2903minusMKHz9U(jM2903minusMKHz9U, jM2909unboximpl);
        boolean z4 = false;
        if (vta.m4952equalsimpl0(i2, vta.b.m4964getUserInputWNlRxjI())) {
            if (kib.m2899getXimpl(jM2903minusMKHz9U2) > 0.5f) {
                m923pullLeftk4lQ0M(jM2903minusMKHz9U2);
            } else {
                if (kib.m2899getXimpl(jM2903minusMKHz9U2) < -0.5f) {
                    m924pullRightk4lQ0M(jM2903minusMKHz9U2);
                } else {
                    z = false;
                }
                if (kib.m2900getYimpl(jM2903minusMKHz9U2) > 0.5f) {
                    m925pullTopk4lQ0M(jM2903minusMKHz9U2);
                } else {
                    if (kib.m2900getYimpl(jM2903minusMKHz9U2) < -0.5f) {
                        m922pullBottomk4lQ0M(jM2903minusMKHz9U2);
                    } else {
                        z2 = false;
                    }
                    if (!z && !z2) {
                        z3 = false;
                    }
                    z4 = z3;
                }
                z2 = true;
                if (!z) {
                    z3 = false;
                }
                z4 = z3;
            }
            z = true;
            if (kib.m2900getYimpl(jM2903minusMKHz9U2) > 0.5f) {
                m925pullTopk4lQ0M(jM2903minusMKHz9U2);
            } else {
                if (kib.m2900getYimpl(jM2903minusMKHz9U2) < -0.5f) {
                    m922pullBottomk4lQ0M(jM2903minusMKHz9U2);
                } else {
                    z2 = false;
                }
                if (!z) {
                    z3 = false;
                }
                z4 = z3;
            }
            z2 = true;
            if (!z) {
                z3 = false;
            }
            z4 = z3;
        }
        if (m926releaseOppositeOverscrollk4lQ0M(j) || z4) {
            invalidateOverscroll$foundation_release();
        }
        return kib.m2904plusMKHz9U(jOffset, jM2909unboximpl);
    }

    /* JADX INFO: renamed from: displacement-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m929displacementF1C5BW0$foundation_release() {
        kib kibVar = this.a;
        long jM2909unboximpl = kibVar != null ? kibVar.m2909unboximpl() : c4f.m983getCenteruvyYCjk(this.f);
        return oib.Offset(kib.m2899getXimpl(jM2909unboximpl) / v3f.m4818getWidthimpl(this.f), kib.m2900getYimpl(jM2909unboximpl) / v3f.m4815getHeightimpl(this.f));
    }

    @Override // defpackage.dtb
    @dza
    public e getEffectModifier() {
        return this.h;
    }

    public final boolean getInvalidationEnabled$foundation_release() {
        return this.d;
    }

    @dza
    public final jqa<u1h> getRedrawSignal$foundation_release() {
        return this.c;
    }

    public final void invalidateOverscroll$foundation_release() {
        if (this.d) {
            this.c.setValue(u1h.a);
        }
    }

    @Override // defpackage.dtb
    public boolean isInProgress() {
        tn4 tn4Var = this.b;
        EdgeEffect edgeEffect = tn4Var.d;
        if (edgeEffect != null && sn4.a.getDistanceCompat(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = tn4Var.e;
        if (edgeEffect2 != null && sn4.a.getDistanceCompat(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = tn4Var.f;
        if (edgeEffect3 != null && sn4.a.getDistanceCompat(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = tn4Var.g;
        return (edgeEffect4 == null || sn4.a.getDistanceCompat(edgeEffect4) == 0.0f) ? false : true;
    }

    public final void setInvalidationEnabled$foundation_release(boolean z) {
        this.d = z;
    }

    /* JADX INFO: renamed from: updateSize-uvyYCjk$foundation_release, reason: not valid java name */
    public final void m930updateSizeuvyYCjk$foundation_release(long j) {
        boolean zM4814equalsimpl0 = v3f.m4814equalsimpl0(this.f, v3f.b.m4827getZeroNHjbRc());
        boolean zM4814equalsimpl1 = v3f.m4814equalsimpl0(j, this.f);
        this.f = j;
        if (!zM4814equalsimpl1) {
            this.b.m4506setSizeozmzZPI(yu7.IntSize(fq9.roundToInt(v3f.m4818getWidthimpl(j)), fq9.roundToInt(v3f.m4815getHeightimpl(j))));
        }
        if (zM4814equalsimpl0 || zM4814equalsimpl1) {
            return;
        }
        invalidateOverscroll$foundation_release();
        animateToRelease();
    }
}
