package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.an6;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fb1;
import defpackage.gm6;
import defpackage.hh4;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kh4;
import defpackage.kib;
import defpackage.of1;
import defpackage.okc;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.tqa;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.voa;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xqb;
import defpackage.yg4;
import defpackage.yrf;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class f extends d {
    public static final int w1 = 8;

    @dza
    public kh4 q1;

    @dza
    public xqb r1;
    public boolean s1;

    @dza
    public an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> t1;

    @dza
    public an6<? super r13, ? super Float, ? super uy2<? super u1h>, ? extends Object> u1;
    public boolean v1;

    @si3(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<yg4, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ f d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.f$a$a, reason: collision with other inner class name */
        public static final class C0058a extends ah8 implements gm6<androidx.compose.foundation.gestures.c.b, u1h> {
            public final /* synthetic */ yg4 a;
            public final /* synthetic */ f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0058a(yg4 yg4Var, f fVar) {
                super(1);
                this.a = yg4Var;
                this.b = fVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.foundation.gestures.c.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza androidx.compose.foundation.gestures.c.b bVar) {
                this.a.dragBy(hh4.m2177toFloat3MmeM6k(this.b.m298reverseIfNeededMKHz9U(bVar.m285getDeltaF1C5BW0()), this.b.r1));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, f fVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = fVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yg4 yg4Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(yg4Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                yg4 yg4Var = (yg4) this.b;
                wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> wm6Var = this.c;
                C0058a c0058a = new C0058a(yg4Var, this.d);
                this.a = 1;
                if (wm6Var.invoke(c0058a, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", f = "Draggable.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = f.this.new b(this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                an6 an6Var = f.this.t1;
                kib kibVarM2888boximpl = kib.m2888boximpl(this.d);
                this.a = 1;
                if (an6Var.invoke(r13Var, kibVarM2888boximpl, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.d = j;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = f.this.new c(this.d, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                an6 an6Var = f.this.u1;
                Float fBoxFloat = fb1.boxFloat(hh4.m2178toFloatsFctU(f.this.m297reverseIfNeededAH228Gc(this.d), f.this.r1));
                this.a = 1;
                if (an6Var.invoke(r13Var, fBoxFloat, this) == coroutine_suspended) {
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

    public f(@dza kh4 kh4Var, @dza gm6<? super okc, Boolean> gm6Var, @dza xqb xqbVar, boolean z, @k1b voa voaVar, boolean z2, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super Float, ? super uy2<? super u1h>, ? extends Object> an6Var2, boolean z3) {
        super(gm6Var, z, voaVar, xqbVar);
        this.q1 = kh4Var;
        this.r1 = xqbVar;
        this.s1 = z2;
        this.t1 = an6Var;
        this.u1 = an6Var2;
        this.v1 = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m297reverseIfNeededAH228Gc(long j) {
        return kch.m2586timesadjELrA(j, this.v1 ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m298reverseIfNeededMKHz9U(long j) {
        return kib.m2906timestuRUvjQ(j, this.v1 ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.d
    @k1b
    public Object drag(@dza wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objDrag = this.q1.drag(tqa.UserInput, new a(wm6Var, this, null), uy2Var);
        return objDrag == w08.getCOROUTINE_SUSPENDED() ? objDrag : u1h.a;
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo281onDragStartedk4lQ0M(long j) {
        if (!isAttached() || t08.areEqual(this.t1, hh4.a)) {
            return;
        }
        of1.launch$default(getCoroutineScope(), null, null, new b(j, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo282onDragStoppedTH1AsA0(long j) {
        if (!isAttached() || t08.areEqual(this.u1, hh4.b)) {
            return;
        }
        of1.launch$default(getCoroutineScope(), null, null, new c(j, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.d
    public boolean startDragImmediately() {
        return this.s1;
    }

    public final void update(@dza kh4 kh4Var, @dza gm6<? super okc, Boolean> gm6Var, @dza xqb xqbVar, boolean z, @k1b voa voaVar, boolean z2, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super Float, ? super uy2<? super u1h>, ? extends Object> an6Var2, boolean z3) {
        boolean z4;
        boolean z5;
        if (t08.areEqual(this.q1, kh4Var)) {
            z4 = false;
        } else {
            this.q1 = kh4Var;
            z4 = true;
        }
        if (this.r1 != xqbVar) {
            this.r1 = xqbVar;
            z4 = true;
        }
        if (this.v1 != z3) {
            this.v1 = z3;
            z5 = true;
        } else {
            z5 = z4;
        }
        this.t1 = an6Var;
        this.u1 = an6Var2;
        this.s1 = z2;
        update(gm6Var, z, voaVar, xqbVar, z5);
    }
}
