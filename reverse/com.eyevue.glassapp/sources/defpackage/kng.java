package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,262:1\n1223#2,6:263\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n*L\n119#1:263,6\n*E\n"})
public final class kng {

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", f = "TransformableState.kt", i = {}, l = {l17.r}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gdd.g c;
        public final /* synthetic */ long d;
        public final /* synthetic */ my<kib> e;

        /* JADX INFO: renamed from: kng$a$a, reason: collision with other inner class name */
        public static final class C0473a extends ah8 implements gm6<ly<kib, ty>, u1h> {
            public final /* synthetic */ gdd.g a;
            public final /* synthetic */ ing b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0473a(gdd.g gVar, ing ingVar) {
                super(1);
                this.a = gVar;
                this.b = ingVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<kib, ty> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<kib, ty> lyVar) {
                ing.m2296transformByd4ec7I$default(this.b, 0.0f, kib.m2903minusMKHz9U(lyVar.getValue().m2909unboximpl(), this.a.a), 0.0f, 5, null);
                this.a.a = lyVar.getValue().m2909unboximpl();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.g gVar, long j, my<kib> myVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = gVar;
            this.d = j;
            this.e = myVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, this.e, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ing ingVar = (ing) this.b;
                oy oyVar = new oy(ibh.getVectorConverter(kib.b), kib.m2888boximpl(this.c.a), null, 0L, 0L, false, 60, null);
                kib kibVarM2888boximpl = kib.m2888boximpl(this.d);
                my<kib> myVar = this.e;
                C0473a c0473a = new C0473a(this.c, ingVar);
                this.a = 1;
                if (vrf.animateTo$default(oyVar, kibVarM2888boximpl, myVar, false, c0473a, this, 4, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2", f = "TransformableState.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gdd.e c;
        public final /* synthetic */ float d;
        public final /* synthetic */ my<Float> e;

        public static final class a extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ ing b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.e eVar, ing ingVar) {
                super(1);
                this.a = eVar;
                this.b = ingVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                ing.m2296transformByd4ec7I$default(this.b, 0.0f, 0L, lyVar.getValue().floatValue() - this.a.a, 3, null);
                this.a.a = lyVar.getValue().floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.e eVar, float f, my<Float> myVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = eVar;
            this.d = f;
            this.e = myVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, this.e, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ing ingVar = (ing) this.b;
                oy oyVarAnimationState$default = py.AnimationState$default(this.c.a, 0.0f, 0L, 0L, false, 30, null);
                Float fBoxFloat = fb1.boxFloat(this.d);
                my<Float> myVar = this.e;
                a aVar = new a(this.c, ingVar);
                this.a = 1;
                if (vrf.animateTo$default(oyVarAnimationState$default, fBoxFloat, myVar, false, aVar, this, 4, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", f = "TransformableState.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gdd.e c;
        public final /* synthetic */ float d;
        public final /* synthetic */ my<Float> e;

        public static final class a extends ah8 implements gm6<ly<Float, sy>, u1h> {
            public final /* synthetic */ gdd.e a;
            public final /* synthetic */ ing b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.e eVar, ing ingVar) {
                super(1);
                this.a = eVar;
                this.b = ingVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(ly<Float, sy> lyVar) {
                invoke2(lyVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza ly<Float, sy> lyVar) {
                ing.m2296transformByd4ec7I$default(this.b, this.a.a == 0.0f ? 1.0f : lyVar.getValue().floatValue() / this.a.a, 0L, 0.0f, 6, null);
                this.a.a = lyVar.getValue().floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(gdd.e eVar, float f, my<Float> myVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = eVar;
            this.d = f;
            this.e = myVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, this.e, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ing ingVar = (ing) this.b;
                oy oyVarAnimationState$default = py.AnimationState$default(this.c.a, 0.0f, 0L, 0L, false, 30, null);
                Float fBoxFloat = fb1.boxFloat(this.d);
                my<Float> myVar = this.e;
                a aVar = new a(this.c, ingVar);
                this.a = 1;
                if (vrf.animateTo$default(oyVarAnimationState$default, fBoxFloat, myVar, false, aVar, this, 4, null) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$panBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = new d(this.c, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            ((ing) this.b).mo2297transformByd4ec7I(1.0f, this.c, 0.0f);
            return u1h.a;
        }
    }

    public static final class e extends ah8 implements an6<Float, kib, Float, u1h> {
        public final /* synthetic */ bff<an6<Float, kib, Float, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(bff<? extends an6<? super Float, ? super kib, ? super Float, u1h>> bffVar) {
            super(3);
            this.a = bffVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Float f, kib kibVar, Float f2) {
            m2923invoked4ec7I(f.floatValue(), kibVar.m2909unboximpl(), f2.floatValue());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final void m2923invoked4ec7I(float f, long j, float f2) {
            this.a.getValue().invoke(Float.valueOf(f), kib.m2888boximpl(j), Float.valueOf(f2));
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = f;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(this.c, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            ((ing) this.b).mo2297transformByd4ec7I(1.0f, kib.b.m2915getZeroF1C5BW0(), this.c);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new g(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((g) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.c = f;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            h hVar = new h(this.c, uy2Var);
            hVar.b = obj;
            return hVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            ((ing) this.b).mo2297transformByd4ec7I(this.c, kib.b.m2915getZeroF1C5BW0(), 0.0f);
            return u1h.a;
        }
    }

    @dza
    public static final jng TransformableState(@dza an6<? super Float, ? super kib, ? super Float, u1h> an6Var) {
        return new mv3(an6Var);
    }

    @k1b
    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ, reason: not valid java name */
    public static final Object m2920animatePanByubNVwUQ(@dza jng jngVar, long j, @dza my<kib> myVar, @dza uy2<? super u1h> uy2Var) {
        gdd.g gVar = new gdd.g();
        gVar.a = kib.b.m2915getZeroF1C5BW0();
        Object objTransform$default = jng.transform$default(jngVar, null, new a(gVar, j, myVar, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }

    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ Object m2921animatePanByubNVwUQ$default(jng jngVar, long j, my myVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            myVar = new pcf(0.0f, 200.0f, null, 5, null);
        }
        return m2920animatePanByubNVwUQ(jngVar, j, myVar, uy2Var);
    }

    @k1b
    public static final Object animateRotateBy(@dza jng jngVar, float f2, @dza my<Float> myVar, @dza uy2<? super u1h> uy2Var) {
        Object objTransform$default = jng.transform$default(jngVar, null, new b(new gdd.e(), f2, myVar, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }

    public static /* synthetic */ Object animateRotateBy$default(jng jngVar, float f2, my myVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            myVar = new pcf(0.0f, 200.0f, null, 5, null);
        }
        return animateRotateBy(jngVar, f2, myVar, uy2Var);
    }

    @k1b
    public static final Object animateZoomBy(@dza jng jngVar, float f2, @dza my<Float> myVar, @dza uy2<? super u1h> uy2Var) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("zoom value should be greater than 0");
        }
        gdd.e eVar = new gdd.e();
        eVar.a = 1.0f;
        Object objTransform$default = jng.transform$default(jngVar, null, new c(eVar, f2, myVar, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }

    public static /* synthetic */ Object animateZoomBy$default(jng jngVar, float f2, my myVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            myVar = new pcf(0.0f, 200.0f, null, 5, null);
        }
        return animateZoomBy(jngVar, f2, myVar, uy2Var);
    }

    @k1b
    /* JADX INFO: renamed from: panBy-d-4ec7I, reason: not valid java name */
    public static final Object m2922panByd4ec7I(@dza jng jngVar, long j, @dza uy2<? super u1h> uy2Var) {
        Object objTransform$default = jng.transform$default(jngVar, null, new d(j, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }

    @dza
    @rk2
    public static final jng rememberTransformableState(@dza an6<? super Float, ? super kib, ? super Float, u1h> an6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1681419281, i, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:116)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(an6Var, jm2Var, i & 14);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = TransformableState(new e(bffVarRememberUpdatedState));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jng jngVar = (jng) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jngVar;
    }

    @k1b
    public static final Object rotateBy(@dza jng jngVar, float f2, @dza uy2<? super u1h> uy2Var) {
        Object objTransform$default = jng.transform$default(jngVar, null, new f(f2, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }

    @k1b
    public static final Object stopTransformation(@dza jng jngVar, @dza tqa tqaVar, @dza uy2<? super u1h> uy2Var) {
        Object objTransform = jngVar.transform(tqaVar, new g(null), uy2Var);
        return objTransform == w08.getCOROUTINE_SUSPENDED() ? objTransform : u1h.a;
    }

    public static /* synthetic */ Object stopTransformation$default(jng jngVar, tqa tqaVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return stopTransformation(jngVar, tqaVar, uy2Var);
    }

    @k1b
    public static final Object zoomBy(@dza jng jngVar, float f2, @dza uy2<? super u1h> uy2Var) {
        Object objTransform$default = jng.transform$default(jngVar, null, new h(f2, null), uy2Var, 1, null);
        return objTransform$default == w08.getCOROUTINE_SUSPENDED() ? objTransform$default : u1h.a;
    }
}
