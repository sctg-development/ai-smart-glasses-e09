package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,507:1\n503#1,4:515\n503#1,4:519\n503#1,4:523\n77#2:508\n1223#3,6:509\n148#4:527\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n351#1:515,4\n395#1:519,4\n477#1:523,4\n258#1:508\n260#1:509,6\n463#1:527\n*E\n"})
public final class b6f {
    public static final float a = yf4.m5426constructorimpl(400);
    public static final float b = 0.0f;
    public static final float c = 0.0f;
    public static final boolean d = false;

    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {334}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
    public static final class a extends xy2 {
        public float a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return b6f.animateDecay(null, 0.0f, null, null, null, this);
        }
    }

    public static final class b extends ah8 implements gm6<ly<Float, sy>, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ gdd.e b;
        public final /* synthetic */ c9e c;
        public final /* synthetic */ gm6<Float, u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f, gdd.e eVar, c9e c9eVar, gm6<? super Float, u1h> gm6Var) {
            super(1);
            this.a = f;
            this.b = eVar;
            this.c = c9eVar;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Float, sy> lyVar) {
            if (Math.abs(lyVar.getValue().floatValue()) < Math.abs(this.a)) {
                b6f.animateDecay$consumeDelta(lyVar, this.c, this.d, lyVar.getValue().floatValue() - this.b.a);
                this.b.a = lyVar.getValue().floatValue();
                return;
            }
            float fCoerceToTarget = b6f.coerceToTarget(lyVar.getValue().floatValue(), this.a);
            b6f.animateDecay$consumeDelta(lyVar, this.c, this.d, fCoerceToTarget - this.b.a);
            lyVar.cancelAnimation();
            this.b.a = fCoerceToTarget;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0, 0}, l = {379}, m = "animateWithTarget", n = {"animationState", "consumedUpToNow", "targetOffset", "initialVelocity"}, s = {"L$0", "L$1", "F$0", "F$1"})
    public static final class c extends xy2 {
        public float a;
        public float b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return b6f.animateWithTarget(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    public static final class d extends ah8 implements gm6<ly<Float, sy>, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ gdd.e b;
        public final /* synthetic */ c9e c;
        public final /* synthetic */ gm6<Float, u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(float f, gdd.e eVar, c9e c9eVar, gm6<? super Float, u1h> gm6Var) {
            super(1);
            this.a = f;
            this.b = eVar;
            this.c = c9eVar;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
            invoke2(lyVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ly<Float, sy> lyVar) {
            float fCoerceToTarget = b6f.coerceToTarget(lyVar.getValue().floatValue(), this.a);
            float f = fCoerceToTarget - this.b.a;
            float fScrollBy = this.c.scrollBy(f);
            this.d.invoke(Float.valueOf(fScrollBy));
            if (Math.abs(f - fScrollBy) > 0.5f || fCoerceToTarget != lyVar.getValue().floatValue()) {
                lyVar.cancelAnimation();
            }
            this.b.a += fScrollBy;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object animateDecay(c9e c9eVar, float f, oy<Float, sy> oyVar, ij3<Float> ij3Var, gm6<? super Float, u1h> gm6Var, uy2<? super jy<Float, sy>> uy2Var) {
        a aVar;
        gdd.e eVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.e eVar2 = new gdd.e();
            boolean z = oyVar.getVelocity().floatValue() == 0.0f;
            b bVar = new b(f, eVar2, c9eVar, gm6Var);
            aVar.b = oyVar;
            aVar.c = eVar2;
            aVar.a = f;
            aVar.e = 1;
            if (vrf.animateDecay(oyVar, ij3Var, !z, bVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f = aVar.a;
            eVar = (gdd.e) aVar.c;
            oyVar = (oy) aVar.b;
            opd.throwOnFailure(obj);
        }
        return new jy(fb1.boxFloat(f - eVar.a), oyVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateDecay$consumeDelta(ly<Float, sy> lyVar, c9e c9eVar, gm6<? super Float, u1h> gm6Var, float f) {
        float fScrollBy = c9eVar.scrollBy(f);
        gm6Var.invoke(Float.valueOf(fScrollBy));
        if (Math.abs(f - fScrollBy) > 0.5f) {
            lyVar.cancelAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object animateWithTarget(c9e c9eVar, float f, float f2, oy<Float, sy> oyVar, my<Float> myVar, gm6<? super Float, u1h> gm6Var, uy2<? super jy<Float, sy>> uy2Var) {
        c cVar;
        float f3;
        gdd.e eVar;
        float f4;
        oy<Float, sy> oyVar2;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.f = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        c cVar2 = cVar;
        Object obj = cVar2.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.f;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.e eVar2 = new gdd.e();
            float fFloatValue = oyVar.getVelocity().floatValue();
            Float fBoxFloat = fb1.boxFloat(f);
            boolean z = oyVar.getVelocity().floatValue() == 0.0f;
            d dVar = new d(f2, eVar2, c9eVar, gm6Var);
            cVar2.c = oyVar;
            cVar2.d = eVar2;
            f3 = f;
            cVar2.a = f3;
            cVar2.b = fFloatValue;
            cVar2.f = 1;
            if (vrf.animateTo(oyVar, fBoxFloat, myVar, !z, dVar, cVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
            f4 = fFloatValue;
            oyVar2 = oyVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f4 = cVar2.b;
            float f5 = cVar2.a;
            eVar = (gdd.e) cVar2.d;
            oy<Float, sy> oyVar3 = (oy) cVar2.c;
            opd.throwOnFailure(obj);
            f3 = f5;
            oyVar2 = oyVar3;
        }
        return new jy(fb1.boxFloat(f3 - eVar.a), py.copy$default((oy) oyVar2, 0.0f, coerceToTarget(oyVar2.getVelocity().floatValue(), f4), 0L, 0L, false, 29, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object approach(c9e c9eVar, float f, float f2, n40<Float, sy> n40Var, gm6<? super Float, u1h> gm6Var, uy2<? super jy<Float, sy>> uy2Var) {
        return n40Var.approachAnimation(c9eVar, fb1.boxFloat(f), fb1.boxFloat(f2), gm6Var, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX INFO: renamed from: calculateFinalOffset-Fhqu1e0, reason: not valid java name */
    public static final float m873calculateFinalOffsetFhqu1e0(int i, float f, float f2) {
        pk5.a aVar = pk5.b;
        if (pk5.m3859equalsimpl0(i, aVar.m3863getClosestItembbeMdSM())) {
            if (Math.abs(f2) <= Math.abs(f)) {
                f = f2;
            }
        } else if (pk5.m3859equalsimpl0(i, aVar.m3864getNextItembbeMdSM())) {
            f = f2;
        } else if (!pk5.m3859equalsimpl0(i, aVar.m3865getPreviousItembbeMdSM())) {
            f = 0.0f;
        }
        if (calculateFinalOffset_Fhqu1e0$isValidDistance(f)) {
            return f;
        }
        return 0.0f;
    }

    private static final boolean calculateFinalOffset_Fhqu1e0$isValidDistance(float f) {
        return (f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float coerceToTarget(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return f2 > 0.0f ? y6d.coerceAtMost(f, f2) : y6d.coerceAtLeast(f, f2);
    }

    private static final <T extends Comparable<? super T>> T component1(l32<T> l32Var) {
        return l32Var.getStart();
    }

    private static final <T extends Comparable<? super T>> T component2(l32<T> l32Var) {
        return l32Var.getEndInclusive();
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    public static final float getMinFlingVelocityDp() {
        return a;
    }

    @dza
    @rk2
    public static final lyf rememberSnapFlingBehavior(@dza c6f c6fVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1921733134, i, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:256)");
        }
        Object obj = (cz3) jm2Var.consume(yn2.getLocalDensity());
        ij3 ij3VarRememberSplineBasedDecay = zbf.rememberSplineBasedDecay(jm2Var, 0);
        boolean zChanged = jm2Var.changed(ij3VarRememberSplineBasedDecay) | ((((i & 14) ^ 6) > 4 && jm2Var.changed(c6fVar)) || (i & 6) == 4) | jm2Var.changed(obj);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = snapFlingBehavior(c6fVar, ij3VarRememberSplineBasedDecay, ny.spring$default(0.0f, 400.0f, null, 5, null));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        lyf lyfVar = (lyf) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lyfVar;
    }

    @dza
    public static final lyf snapFlingBehavior(@dza c6f c6fVar, @dza ij3<Float> ij3Var, @dza my<Float> myVar) {
        return new a6f(c6fVar, ij3Var, myVar);
    }
}
