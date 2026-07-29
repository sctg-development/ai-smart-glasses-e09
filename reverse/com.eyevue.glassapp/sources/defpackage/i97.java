package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class i97 extends e.d implements wkc {

    @dza
    public voa X;

    @k1b
    public g97.a Y;

    @si3(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0, 0}, l = {111}, m = "emitEnter", n = {"this", "interaction"}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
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
            return i97.this.emitEnter(this);
        }
    }

    @si3(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0}, l = {119}, m = "emitExit", n = {"this"}, s = {"L$0"})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return i97.this.emitExit(this);
        }
    }

    @si3(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return i97.this.new c(uy2Var);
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
                i97 i97Var = i97.this;
                this.a = 1;
                if (i97Var.emitEnter(this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return i97.this.new d(uy2Var);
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
                i97 i97Var = i97.this;
                this.a = 1;
                if (i97Var.emitExit(this) == coroutine_suspended) {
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

    public i97(@dza voa voaVar) {
        this.X = voaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emitEnter(uy2<? super u1h> uy2Var) {
        a aVar;
        i97 i97Var;
        g97.a aVar2;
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
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (this.Y == null) {
                g97.a aVar3 = new g97.a();
                voa voaVar = this.X;
                aVar.a = this;
                aVar.b = aVar3;
                aVar.e = 1;
                if (voaVar.emit(aVar3, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i97Var = this;
                aVar2 = aVar3;
            }
            return u1h.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aVar2 = (g97.a) aVar.b;
        i97Var = (i97) aVar.a;
        opd.throwOnFailure(obj);
        i97Var.Y = aVar2;
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emitExit(uy2<? super u1h> uy2Var) {
        b bVar;
        i97 i97Var;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            g97.a aVar = this.Y;
            if (aVar != null) {
                g97.b bVar2 = new g97.b(aVar);
                voa voaVar = this.X;
                bVar.a = this;
                bVar.d = 1;
                if (voaVar.emit(bVar2, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i97Var = this;
            }
            return u1h.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i97Var = (i97) bVar.a;
        opd.throwOnFailure(obj);
        i97Var.Y = null;
        return u1h.a;
    }

    private final void tryEmitExit() {
        g97.a aVar = this.Y;
        if (aVar != null) {
            this.X.tryEmit(new g97.b(aVar));
            this.Y = null;
        }
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        tryEmitExit();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        tryEmitExit();
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        if (ckcVar == ckc.Main) {
            int iM175getType7fucELk = akcVar.m175getType7fucELk();
            ekc.a aVar = ekc.b;
            if (ekc.m1686equalsimpl0(iM175getType7fucELk, aVar.m1690getEnter7fucELk())) {
                of1.launch$default(getCoroutineScope(), null, null, new c(null), 3, null);
            } else if (ekc.m1686equalsimpl0(iM175getType7fucELk, aVar.m1691getExit7fucELk())) {
                of1.launch$default(getCoroutineScope(), null, null, new d(null), 3, null);
            }
        }
    }

    public final void updateInteractionSource(@dza voa voaVar) {
        if (t08.areEqual(this.X, voaVar)) {
            return;
        }
        tryEmitExit();
        this.X = voaVar;
    }
}
