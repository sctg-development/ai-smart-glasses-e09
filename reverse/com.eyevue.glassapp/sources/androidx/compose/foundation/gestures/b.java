package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.an6;
import defpackage.co;
import defpackage.dtb;
import defpackage.dza;
import defpackage.eo;
import defpackage.fh4;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kib;
import defpackage.lch;
import defpackage.of1;
import defpackage.oib;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.uq9;
import defpackage.uy2;
import defpackage.voa;
import defpackage.vta;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xqb;
import defpackage.xw3;
import defpackage.yrf;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends d {

    @dza
    public eo<T> q1;

    @dza
    public xqb r1;

    @k1b
    public Boolean s1;

    @k1b
    public dtb t1;
    public boolean u1;

    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {uq9.B1}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements an6<co, fh4<T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<gm6<? super c.b, u1h>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ b<T> d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.b$a$a, reason: collision with other inner class name */
        public static final class C0050a extends ah8 implements gm6<c.b, u1h> {
            public final /* synthetic */ b<T> a;
            public final /* synthetic */ co b;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.b$a$a$a, reason: collision with other inner class name */
            public static final class C0051a extends ah8 implements gm6<kib, kib> {
                public final /* synthetic */ b<T> a;
                public final /* synthetic */ co b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0051a(b<T> bVar, co coVar) {
                    super(1);
                    this.a = bVar;
                    this.b = coVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ kib invoke(kib kibVar) {
                    return kib.m2888boximpl(m283invokeMKHz9U(kibVar.m2909unboximpl()));
                }

                /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
                public final long m283invokeMKHz9U(long j) {
                    float fNewOffsetForDelta$foundation_release = this.a.q1.newOffsetForDelta$foundation_release(this.a.m278toFloatk4lQ0M(j));
                    b<T> bVar = this.a;
                    long jM279toOffsettuRUvjQ = bVar.m279toOffsettuRUvjQ(fNewOffsetForDelta$foundation_release - bVar.q1.requireOffset());
                    co.dragTo$default(this.b, fNewOffsetForDelta$foundation_release, 0.0f, 2, null);
                    return jM279toOffsettuRUvjQ;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0050a(b<T> bVar, co coVar) {
                super(1);
                this.a = bVar;
                this.b = coVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(c.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza c.b bVar) {
                if (this.a.t1 != null) {
                    dtb dtbVar = this.a.t1;
                    t08.checkNotNull(dtbVar);
                    dtbVar.mo928applyToScrollRhakbz0(this.a.m276reverseIfNeededMKHz9U(bVar.m285getDeltaF1C5BW0()), vta.b.m4964getUserInputWNlRxjI(), new C0051a(this.a, this.b));
                } else {
                    co coVar = this.b;
                    eo eoVar = this.a.q1;
                    b<T> bVar2 = this.a;
                    co.dragTo$default(coVar, eoVar.newOffsetForDelta$foundation_release(bVar2.m278toFloatk4lQ0M(bVar2.m276reverseIfNeededMKHz9U(bVar.m285getDeltaF1C5BW0()))), 0.0f, 2, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super gm6<? super c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, b<T> bVar, uy2<? super a> uy2Var) {
            super(3, uy2Var);
            this.c = wm6Var;
            this.d = bVar;
        }

        @Override // defpackage.an6
        @k1b
        public final Object invoke(@dza co coVar, @dza fh4<T> fh4Var, @k1b uy2<? super u1h> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = coVar;
            return aVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                co coVar = (co) this.b;
                wm6<gm6<? super c.b, u1h>, uy2<? super u1h>, Object> wm6Var = this.c;
                C0050a c0050a = new C0050a(this.d, coVar);
                this.a = 1;
                if (wm6Var.invoke(c0050a, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.b$b, reason: collision with other inner class name */
    @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", i = {}, l = {275, MediaPlayer.Event.ESDeleted}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0052b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ b<T> c;
        public final /* synthetic */ long d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.b$b$a */
        @si3(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", i = {0}, l = {280}, m = "invokeSuspend", n = {"availableVelocity"}, s = {"J$0"})
        public static final class a extends yrf implements wm6<kch, uy2<? super kch>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ long c;
            public final /* synthetic */ b<T> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b<T> bVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.d = bVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.d, uy2Var);
                aVar.c = ((kch) obj).m2589unboximpl();
                return aVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(kch kchVar, uy2<? super kch> uy2Var) {
                return m284invokesFctU(kchVar.m2589unboximpl(), uy2Var);
            }

            @k1b
            /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
            public final Object m284invokesFctU(long j, @k1b uy2<? super kch> uy2Var) {
                return ((a) create(kch.m2571boximpl(j), uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                b<T> bVar;
                long j;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    long j2 = this.c;
                    b<T> bVar2 = this.d;
                    eo eoVar = bVar2.q1;
                    float fM277toFloatTH1AsA0 = this.d.m277toFloatTH1AsA0(j2);
                    this.a = bVar2;
                    this.c = j2;
                    this.b = 1;
                    Object obj2 = eoVar.settle(fM277toFloatTH1AsA0, this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = obj2;
                    j = j2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.c;
                    bVar = (b) this.a;
                    opd.throwOnFailure(obj);
                }
                long jM280toVelocityadjELrA = bVar.m280toVelocityadjELrA(((Number) obj).floatValue());
                float fRequireOffset = this.d.q1.requireOffset();
                float fMinAnchor = this.d.q1.getAnchors().minAnchor();
                if (fRequireOffset >= this.d.q1.getAnchors().maxAnchor() || fRequireOffset <= fMinAnchor) {
                    j = jM280toVelocityadjELrA;
                }
                return kch.m2571boximpl(j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0052b(b<T> bVar, long j, uy2<? super C0052b> uy2Var) {
            super(2, uy2Var);
            this.c = bVar;
            this.d = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new C0052b(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((C0052b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            b<T> bVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                if (this.c.t1 == null) {
                    b<T> bVar2 = this.c;
                    eo eoVar = bVar2.q1;
                    b<T> bVar3 = this.c;
                    float fM277toFloatTH1AsA0 = bVar3.m277toFloatTH1AsA0(bVar3.m275reverseIfNeededAH228Gc(this.d));
                    this.a = bVar2;
                    this.b = 1;
                    Object obj2 = eoVar.settle(fM277toFloatTH1AsA0, this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = obj2;
                    bVar.m280toVelocityadjELrA(((Number) obj).floatValue());
                } else {
                    dtb dtbVar = this.c.t1;
                    t08.checkNotNull(dtbVar);
                    long jM275reverseIfNeededAH228Gc = this.c.m275reverseIfNeededAH228Gc(this.d);
                    a aVar = new a(this.c, null);
                    this.b = 2;
                    if (dtbVar.mo927applyToFlingBMRW4eQ(jM275reverseIfNeededAH228Gc, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                bVar = (b) this.a;
                opd.throwOnFailure(obj);
                bVar.m280toVelocityadjELrA(((Number) obj).floatValue());
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public b(@dza eo<T> eoVar, @dza xqb xqbVar, boolean z, @k1b Boolean bool, @k1b voa voaVar, @k1b dtb dtbVar, boolean z2) {
        super(androidx.compose.foundation.gestures.a.a, z, voaVar, xqbVar);
        this.q1 = eoVar;
        this.r1 = xqbVar;
        this.s1 = bool;
        this.t1 = dtbVar;
        this.u1 = z2;
    }

    private final boolean isReverseDirection() {
        Boolean bool = this.s1;
        if (bool == null) {
            return xw3.requireLayoutDirection(this) == ti8.Rtl && this.r1 == xqb.Horizontal;
        }
        t08.checkNotNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m275reverseIfNeededAH228Gc(long j) {
        return kch.m2586timesadjELrA(j, isReverseDirection() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m276reverseIfNeededMKHz9U(long j) {
        return kib.m2906timestuRUvjQ(j, isReverseDirection() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m277toFloatTH1AsA0(long j) {
        return this.r1 == xqb.Vertical ? kch.m2581getYimpl(j) : kch.m2580getXimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m278toFloatk4lQ0M(long j) {
        return this.r1 == xqb.Vertical ? kib.m2900getYimpl(j) : kib.m2899getXimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m279toOffsettuRUvjQ(float f) {
        xqb xqbVar = this.r1;
        float f2 = xqbVar == xqb.Horizontal ? f : 0.0f;
        if (xqbVar != xqb.Vertical) {
            f = 0.0f;
        }
        return oib.Offset(f2, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toVelocity-adjELrA, reason: not valid java name */
    public final long m280toVelocityadjELrA(float f) {
        xqb xqbVar = this.r1;
        float f2 = xqbVar == xqb.Horizontal ? f : 0.0f;
        if (xqbVar != xqb.Vertical) {
            f = 0.0f;
        }
        return lch.Velocity(f2, f);
    }

    @Override // androidx.compose.foundation.gestures.d
    @k1b
    public Object drag(@dza wm6<? super gm6<? super c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAnchoredDrag$default = eo.anchoredDrag$default(this.q1, null, new a(wm6Var, this, null), uy2Var, 1, null);
        return objAnchoredDrag$default == w08.getCOROUTINE_SUSPENDED() ? objAnchoredDrag$default : u1h.a;
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public void mo281onDragStartedk4lQ0M(long j) {
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0, reason: not valid java name */
    public void mo282onDragStoppedTH1AsA0(long j) {
        if (isAttached()) {
            of1.launch$default(getCoroutineScope(), null, null, new C0052b(this, j, null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.gestures.d
    public boolean startDragImmediately() {
        return this.u1;
    }

    public final void update(@dza eo<T> eoVar, @dza xqb xqbVar, boolean z, @k1b Boolean bool, @k1b voa voaVar, @k1b dtb dtbVar, boolean z2) {
        boolean z3;
        boolean z4;
        if (t08.areEqual(this.q1, eoVar)) {
            z3 = false;
        } else {
            this.q1 = eoVar;
            z3 = true;
        }
        if (this.r1 != xqbVar) {
            this.r1 = xqbVar;
            z3 = true;
        }
        if (t08.areEqual(this.s1, bool)) {
            z4 = z3;
        } else {
            this.s1 = bool;
            z4 = true;
        }
        this.u1 = z2;
        this.t1 = dtbVar;
        d.update$default(this, null, z, voaVar, xqbVar, z4, 1, null);
    }
}
