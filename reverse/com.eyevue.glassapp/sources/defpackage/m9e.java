package defpackage;

import androidx.compose.foundation.gestures.g;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class m9e {
    public static final int k = 8;

    @dza
    public h9e a;

    @k1b
    public dtb b;

    @dza
    public cs5 c;

    @dza
    public xqb d;
    public boolean e;

    @dza
    public pta f;
    public int g = vta.b.m4964getUserInputWNlRxjI();

    @dza
    public c9e h = g.b;

    @dza
    public final c i = new c();

    @dza
    public final gm6<kib, kib> j = new e();

    @si3(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", i = {0}, l = {769}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return m9e.this.m3233doFlingAnimationQWom1Mo(0L, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {782}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<uta, uy2<? super u1h>, Object> {
        public final /* synthetic */ long C;
        public Object a;
        public Object b;
        public long c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ gdd.g m;

        public static final class a implements c9e {
            public final /* synthetic */ m9e a;
            public final /* synthetic */ uta b;

            public a(m9e m9eVar, uta utaVar) {
                this.a = m9eVar;
                this.b = utaVar;
            }

            @Override // defpackage.c9e
            public float scrollBy(float f) {
                m9e m9eVar = this.a;
                return m9eVar.reverseIfNeeded(m9eVar.m3238toFloatk4lQ0M(this.b.mo3241scrollByWithOverscrollOzD1aCk(m9eVar.m3236reverseIfNeededMKHz9U(m9eVar.m3239toOffsettuRUvjQ(f)), vta.b.m4963getSideEffectWNlRxjI())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.g gVar, long j, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.m = gVar;
            this.C = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = m9e.this.new b(this.m, this.C, uy2Var);
            bVar.e = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza uta utaVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(utaVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            m9e m9eVar;
            gdd.g gVar;
            m9e m9eVar2;
            long j;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.d;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a(m9e.this, (uta) this.e);
                m9eVar = m9e.this;
                gdd.g gVar2 = this.m;
                long j2 = this.C;
                cs5 cs5Var = m9eVar.c;
                long j3 = gVar2.a;
                float fReverseIfNeeded = m9eVar.reverseIfNeeded(m9eVar.m3231toFloatTH1AsA0(j2));
                this.e = m9eVar;
                this.a = m9eVar;
                this.b = gVar2;
                this.c = j3;
                this.d = 1;
                Object objPerformFling = cs5Var.performFling(aVar, fReverseIfNeeded, this);
                if (objPerformFling == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gVar = gVar2;
                obj = objPerformFling;
                m9eVar2 = m9eVar;
                j = j3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.c;
                gVar = (gdd.g) this.b;
                m9eVar = (m9e) this.a;
                m9eVar2 = (m9e) this.e;
                opd.throwOnFailure(obj);
            }
            gVar.a = m9eVar.m3232updateQWom1Mo(j, m9eVar2.reverseIfNeeded(((Number) obj).floatValue()));
            return u1h.a;
        }
    }

    public static final class c implements uta {
        public c() {
        }

        @Override // defpackage.uta
        /* JADX INFO: renamed from: scrollBy-OzD1aCk, reason: not valid java name */
        public long mo3240scrollByOzD1aCk(long j, int i) {
            return m9e.this.m3229performScroll3eAAhYA(m9e.this.h, j, i);
        }

        @Override // defpackage.uta
        /* JADX INFO: renamed from: scrollByWithOverscroll-OzD1aCk, reason: not valid java name */
        public long mo3241scrollByWithOverscrollOzD1aCk(long j, int i) {
            m9e.this.g = i;
            dtb dtbVar = m9e.this.b;
            if (dtbVar != null && m9e.this.getShouldDispatchOverscroll()) {
                return dtbVar.mo928applyToScrollRhakbz0(j, m9e.this.g, m9e.this.j);
            }
            return m9e.this.m3229performScroll3eAAhYA(m9e.this.h, j, i);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {745, 748, 751}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
    public static final class d extends yrf implements wm6<kch, uy2<? super kch>, Object> {
        public long a;
        public int b;
        public /* synthetic */ long c;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = m9e.this.new d(uy2Var);
            dVar.c = ((kch) obj).m2589unboximpl();
            return dVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(kch kchVar, uy2<? super kch> uy2Var) {
            return m3242invokesFctU(kchVar.m2589unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
        public final Object m3242invokesFctU(long j, @k1b uy2<? super kch> uy2Var) {
            return ((d) create(kch.m2571boximpl(j), uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0088  */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object objM3877dispatchPreFlingQWom1Mo;
            long j;
            Object objM3233doFlingAnimationQWom1Mo;
            long j2;
            long j3;
            long jM2589unboximpl;
            Object objM3875dispatchPostFlingRZ2iAVY;
            long j4;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i != 0) {
                if (i == 1) {
                    j = this.c;
                    opd.throwOnFailure(obj);
                    objM3877dispatchPreFlingQWom1Mo = obj;
                } else if (i == 2) {
                    j2 = this.a;
                    long j5 = this.c;
                    opd.throwOnFailure(obj);
                    objM3233doFlingAnimationQWom1Mo = obj;
                    j3 = j5;
                    jM2589unboximpl = ((kch) objM3233doFlingAnimationQWom1Mo).m2589unboximpl();
                    pta ptaVar = m9e.this.f;
                    long jM2583minusAH228Gc = kch.m2583minusAH228Gc(j2, jM2589unboximpl);
                    this.c = j3;
                    this.a = jM2589unboximpl;
                    this.b = 3;
                    objM3875dispatchPostFlingRZ2iAVY = ptaVar.m3875dispatchPostFlingRZ2iAVY(jM2583minusAH228Gc, jM2589unboximpl, this);
                    if (objM3875dispatchPostFlingRZ2iAVY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j4 = j3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j6 = this.a;
                    j4 = this.c;
                    opd.throwOnFailure(obj);
                    jM2589unboximpl = j6;
                    objM3875dispatchPostFlingRZ2iAVY = obj;
                }
                return kch.m2571boximpl(kch.m2583minusAH228Gc(j4, kch.m2583minusAH228Gc(jM2589unboximpl, ((kch) objM3875dispatchPostFlingRZ2iAVY).m2589unboximpl())));
            }
            opd.throwOnFailure(obj);
            long j7 = this.c;
            pta ptaVar2 = m9e.this.f;
            this.c = j7;
            this.b = 1;
            objM3877dispatchPreFlingQWom1Mo = ptaVar2.m3877dispatchPreFlingQWom1Mo(j7, this);
            if (objM3877dispatchPreFlingQWom1Mo == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = j7;
            long jM2583minusAH228Gc2 = kch.m2583minusAH228Gc(j, ((kch) objM3877dispatchPreFlingQWom1Mo).m2589unboximpl());
            m9e m9eVar = m9e.this;
            this.c = j;
            this.a = jM2583minusAH228Gc2;
            this.b = 2;
            objM3233doFlingAnimationQWom1Mo = m9eVar.m3233doFlingAnimationQWom1Mo(jM2583minusAH228Gc2, this);
            if (objM3233doFlingAnimationQWom1Mo == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = jM2583minusAH228Gc2;
            j3 = j;
            jM2589unboximpl = ((kch) objM3233doFlingAnimationQWom1Mo).m2589unboximpl();
            pta ptaVar3 = m9e.this.f;
            long jM2583minusAH228Gc3 = kch.m2583minusAH228Gc(j2, jM2589unboximpl);
            this.c = j3;
            this.a = jM2589unboximpl;
            this.b = 3;
            objM3875dispatchPostFlingRZ2iAVY = ptaVar3.m3875dispatchPostFlingRZ2iAVY(jM2583minusAH228Gc3, jM2589unboximpl, this);
            if (objM3875dispatchPostFlingRZ2iAVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            j4 = j3;
            return kch.m2571boximpl(kch.m2583minusAH228Gc(j4, kch.m2583minusAH228Gc(jM2589unboximpl, ((kch) objM3875dispatchPostFlingRZ2iAVY).m2589unboximpl())));
        }
    }

    public static final class e extends ah8 implements gm6<kib, kib> {
        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ kib invoke(kib kibVar) {
            return kib.m2888boximpl(m3243invokeMKHz9U(kibVar.m2909unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
        public final long m3243invokeMKHz9U(long j) {
            c9e c9eVar = m9e.this.h;
            m9e m9eVar = m9e.this;
            return m9eVar.m3229performScroll3eAAhYA(c9eVar, j, m9eVar.g);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", i = {}, l = {804}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<uta, uy2<? super u1h>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(wm6<? super uta, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = m9e.this.new f(this.d, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m9e.this.h = (c9e) this.b;
                wm6<uta, uy2<? super u1h>, Object> wm6Var = this.d;
                c cVar = m9e.this.i;
                this.a = 1;
                if (wm6Var.invoke(cVar, this) == coroutine_suspended) {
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

    public m9e(@dza h9e h9eVar, @k1b dtb dtbVar, @dza cs5 cs5Var, @dza xqb xqbVar, boolean z, @dza pta ptaVar) {
        this.a = h9eVar;
        this.b = dtbVar;
        this.c = cs5Var;
        this.d = xqbVar;
        this.e = z;
        this.f = ptaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShouldDispatchOverscroll() {
        return this.a.getCanScrollForward() || this.a.getCanScrollBackward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: performScroll-3eAAhYA, reason: not valid java name */
    public final long m3229performScroll3eAAhYA(c9e c9eVar, long j, int i) {
        long jM3878dispatchPreScrollOzD1aCk = this.f.m3878dispatchPreScrollOzD1aCk(j, i);
        long jM2903minusMKHz9U = kib.m2903minusMKHz9U(j, jM3878dispatchPreScrollOzD1aCk);
        long jM3236reverseIfNeededMKHz9U = m3236reverseIfNeededMKHz9U(m3239toOffsettuRUvjQ(c9eVar.scrollBy(m3238toFloatk4lQ0M(m3236reverseIfNeededMKHz9U(m3237singleAxisOffsetMKHz9U(jM2903minusMKHz9U))))));
        return kib.m2904plusMKHz9U(kib.m2904plusMKHz9U(jM3878dispatchPreScrollOzD1aCk, jM3236reverseIfNeededMKHz9U), this.f.m3876dispatchPostScrollDzOQY0M(jM3236reverseIfNeededMKHz9U, kib.m2903minusMKHz9U(jM2903minusMKHz9U, jM3236reverseIfNeededMKHz9U), i));
    }

    public static /* synthetic */ Object scroll$default(m9e m9eVar, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return m9eVar.scroll(tqaVar, wm6Var, uy2Var);
    }

    /* JADX INFO: renamed from: singleAxisVelocity-AH228Gc, reason: not valid java name */
    private final long m3230singleAxisVelocityAH228Gc(long j) {
        return this.d == xqb.Horizontal ? kch.m2576copyOhffZ5M$default(j, 0.0f, 0.0f, 1, null) : kch.m2576copyOhffZ5M$default(j, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m3231toFloatTH1AsA0(long j) {
        return this.d == xqb.Horizontal ? kch.m2580getXimpl(j) : kch.m2581getYimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: update-QWom1Mo, reason: not valid java name */
    public final long m3232updateQWom1Mo(long j, float f2) {
        return this.d == xqb.Horizontal ? kch.m2576copyOhffZ5M$default(j, f2, 0.0f, 2, null) : kch.m2576copyOhffZ5M$default(j, 0.0f, f2, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    /* JADX INFO: renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    public final Object m3233doFlingAnimationQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        a aVar;
        gdd.g gVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            gdd.g gVar2 = new gdd.g();
            gVar2.a = j;
            tqa tqaVar = tqa.Default;
            wm6<? super uta, ? super uy2<? super u1h>, ? extends Object> bVar = new b(gVar2, j, null);
            aVar.a = gVar2;
            aVar.d = 1;
            if (scroll(tqaVar, bVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            gVar = gVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (gdd.g) aVar.a;
            opd.throwOnFailure(obj);
        }
        return kch.m2571boximpl(gVar.a);
    }

    public final boolean isVertical() {
        return this.d == xqb.Vertical;
    }

    @k1b
    /* JADX INFO: renamed from: onDragStopped-sF-c-tU, reason: not valid java name */
    public final Object m3234onDragStoppedsFctU(long j, @dza uy2<? super u1h> uy2Var) {
        long jM3230singleAxisVelocityAH228Gc = m3230singleAxisVelocityAH228Gc(j);
        d dVar = new d(null);
        dtb dtbVar = this.b;
        if (dtbVar == null || !getShouldDispatchOverscroll()) {
            Object objInvoke = dVar.invoke(kch.m2571boximpl(jM3230singleAxisVelocityAH228Gc), uy2Var);
            return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
        }
        Object objMo927applyToFlingBMRW4eQ = dtbVar.mo927applyToFlingBMRW4eQ(jM3230singleAxisVelocityAH228Gc, dVar, uy2Var);
        return objMo927applyToFlingBMRW4eQ == w08.getCOROUTINE_SUSPENDED() ? objMo927applyToFlingBMRW4eQ : u1h.a;
    }

    /* JADX INFO: renamed from: performRawScroll-MK-Hz9U, reason: not valid java name */
    public final long m3235performRawScrollMKHz9U(long j) {
        return this.a.isScrollInProgress() ? kib.b.m2915getZeroF1C5BW0() : m3239toOffsettuRUvjQ(reverseIfNeeded(this.a.dispatchRawDelta(reverseIfNeeded(m3238toFloatk4lQ0M(j)))));
    }

    public final float reverseIfNeeded(float f2) {
        return this.e ? f2 * (-1) : f2;
    }

    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m3236reverseIfNeededMKHz9U(long j) {
        return this.e ? kib.m2906timestuRUvjQ(j, -1.0f) : j;
    }

    @k1b
    public final Object scroll(@dza tqa tqaVar, @dza wm6<? super uta, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objScroll = this.a.scroll(tqaVar, new f(wm6Var, null), uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    public final boolean shouldScrollImmediately() {
        if (!this.a.isScrollInProgress()) {
            dtb dtbVar = this.b;
            if (!(dtbVar != null ? dtbVar.isInProgress() : false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: singleAxisOffset-MK-Hz9U, reason: not valid java name */
    public final long m3237singleAxisOffsetMKHz9U(long j) {
        return this.d == xqb.Horizontal ? kib.m2893copydBAh8RU$default(j, 0.0f, 0.0f, 1, null) : kib.m2893copydBAh8RU$default(j, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m3238toFloatk4lQ0M(long j) {
        return this.d == xqb.Horizontal ? kib.m2899getXimpl(j) : kib.m2900getYimpl(j);
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m3239toOffsettuRUvjQ(float f2) {
        if (f2 == 0.0f) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        return this.d == xqb.Horizontal ? oib.Offset(f2, 0.0f) : oib.Offset(0.0f, f2);
    }

    public final boolean update(@dza h9e h9eVar, @dza xqb xqbVar, @k1b dtb dtbVar, boolean z, @dza cs5 cs5Var, @dza pta ptaVar) {
        boolean z2;
        boolean z3 = true;
        if (t08.areEqual(this.a, h9eVar)) {
            z2 = false;
        } else {
            this.a = h9eVar;
            z2 = true;
        }
        this.b = dtbVar;
        if (this.d != xqbVar) {
            this.d = xqbVar;
            z2 = true;
        }
        if (this.e != z) {
            this.e = z;
        } else {
            z3 = z2;
        }
        this.c = cs5Var;
        this.f = ptaVar;
        return z3;
    }
}
