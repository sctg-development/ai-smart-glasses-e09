package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.an6;
import defpackage.ddf;
import defpackage.dh4;
import defpackage.dza;
import defpackage.eh4;
import defpackage.gg4;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kch;
import defpackage.kib;
import defpackage.of1;
import defpackage.okc;
import defpackage.oo3;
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
import defpackage.yrf;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class e extends d {
    public static final int x1 = 8;

    @dza
    public eh4 q1;
    public boolean r1;
    public boolean s1;

    @dza
    public an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> t1;

    @dza
    public gm6<? super kib, u1h> u1;

    @dza
    public an6<? super r13, ? super kch, ? super uy2<? super u1h>, ? extends Object> v1;

    @dza
    public gm6<? super kch, u1h> w1;

    @si3(c = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", f = "Draggable2D.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<gg4, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ e d;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.e$a$a, reason: collision with other inner class name */
        public static final class C0057a extends ah8 implements gm6<androidx.compose.foundation.gestures.c.b, u1h> {
            public final /* synthetic */ gg4 a;
            public final /* synthetic */ e b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0057a(gg4 gg4Var, e eVar) {
                super(1);
                this.a = gg4Var;
                this.b = eVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.foundation.gestures.c.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza androidx.compose.foundation.gestures.c.b bVar) {
                this.a.mo1956dragByk4lQ0M(this.b.m294reverseIfNeededMKHz9U(bVar.m285getDeltaF1C5BW0()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, ? super uy2<? super u1h>, ? extends Object> wm6Var, e eVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = eVar;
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
        public final Object invoke(@dza gg4 gg4Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(gg4Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gg4 gg4Var = (gg4) this.b;
                wm6<gm6<? super androidx.compose.foundation.gestures.c.b, u1h>, uy2<? super u1h>, Object> wm6Var = this.c;
                C0057a c0057a = new C0057a(gg4Var, this.d);
                this.a = 1;
                if (wm6Var.invoke(c0057a, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.Draggable2DNode$onDragStarted$1", f = "Draggable2D.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {})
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
            b bVar = e.this.new b(this.d, uy2Var);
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
                an6 an6Var = e.this.t1;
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

    @si3(c = "androidx.compose.foundation.gestures.Draggable2DNode$onDragStopped$1", f = "Draggable2D.kt", i = {}, l = {436}, m = "invokeSuspend", n = {}, s = {})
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
            c cVar = e.this.new c(this.d, uy2Var);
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
                an6 an6Var = e.this.v1;
                kch kchVarM2571boximpl = kch.m2571boximpl(e.this.m293reverseIfNeededAH228Gc(this.d));
                this.a = 1;
                if (an6Var.invoke(r13Var, kchVarM2571boximpl, this) == coroutine_suspended) {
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

    public /* synthetic */ e(eh4 eh4Var, gm6 gm6Var, boolean z, voa voaVar, boolean z2, boolean z3, an6 an6Var, gm6 gm6Var2, an6 an6Var2, gm6 gm6Var3, int i, oo3 oo3Var) {
        this(eh4Var, gm6Var, z, voaVar, z2, z3, (i & 64) != 0 ? dh4.a : an6Var, (i & 128) != 0 ? dh4.b : gm6Var2, (i & 256) != 0 ? dh4.c : an6Var2, (i & 512) != 0 ? dh4.d : gm6Var3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m293reverseIfNeededAH228Gc(long j) {
        return kch.m2586timesadjELrA(j, this.s1 ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m294reverseIfNeededMKHz9U(long j) {
        return kib.m2906timestuRUvjQ(j, this.s1 ? -1.0f : 1.0f);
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
        this.u1.invoke(kib.m2888boximpl(j));
        if (!isAttached() || this.t1 == dh4.a) {
            return;
        }
        of1.launch$default(getCoroutineScope(), null, null, new b(j, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.d
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo282onDragStoppedTH1AsA0(long j) {
        this.w1.invoke(kch.m2571boximpl(j));
        if (!isAttached() || this.v1 == dh4.c) {
            return;
        }
        of1.launch$default(getCoroutineScope(), null, null, new c(j, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.d
    public boolean startDragImmediately() {
        return this.r1;
    }

    public final void update(@dza eh4 eh4Var, @dza gm6<? super okc, Boolean> gm6Var, boolean z, @k1b voa voaVar, boolean z2, boolean z3, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super kch, ? super uy2<? super u1h>, ? extends Object> an6Var2, @dza gm6<? super kib, u1h> gm6Var2, @dza gm6<? super kch, u1h> gm6Var3) {
        boolean z4;
        if (t08.areEqual(this.q1, eh4Var)) {
            z4 = false;
        } else {
            this.q1 = eh4Var;
            z4 = true;
        }
        if (this.s1 != z3) {
            this.s1 = z3;
            z4 = true;
        }
        this.t1 = an6Var;
        this.v1 = an6Var2;
        this.u1 = gm6Var2;
        this.w1 = gm6Var3;
        this.r1 = z2;
        update(gm6Var, z, voaVar, null, z4);
    }

    public e(@dza eh4 eh4Var, @dza gm6<? super okc, Boolean> gm6Var, boolean z, @k1b voa voaVar, boolean z2, boolean z3, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza gm6<? super kib, u1h> gm6Var2, @dza an6<? super r13, ? super kch, ? super uy2<? super u1h>, ? extends Object> an6Var2, @dza gm6<? super kch, u1h> gm6Var3) {
        super(gm6Var, z, voaVar, null);
        this.q1 = eh4Var;
        this.r1 = z2;
        this.s1 = z3;
        this.t1 = an6Var;
        this.u1 = gm6Var2;
        this.v1 = an6Var2;
        this.w1 = gm6Var3;
    }
}
