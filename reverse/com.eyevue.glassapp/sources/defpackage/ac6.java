package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class ac6 extends e.d {

    @k1b
    public voa X;

    @k1b
    public za6.a Y;
    public final boolean Z;

    @si3(c = "androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1", f = "Focusable.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ voa b;
        public final /* synthetic */ vw7 c;
        public final /* synthetic */ b94 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(voa voaVar, vw7 vw7Var, b94 b94Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = voaVar;
            this.c = vw7Var;
            this.d = b94Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, this.d, uy2Var);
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
                voa voaVar = this.b;
                vw7 vw7Var = this.c;
                this.a = 1;
                if (voaVar.emit(vw7Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            b94 b94Var = this.d;
            if (b94Var != null) {
                b94Var.dispose();
            }
            return u1h.a;
        }
    }

    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ voa a;
        public final /* synthetic */ vw7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(voa voaVar, vw7 vw7Var) {
            super(1);
            this.a = voaVar;
            this.b = vw7Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.tryEmit(this.b);
        }
    }

    public ac6(@k1b voa voaVar) {
        this.X = voaVar;
    }

    private final void disposeInteractionSource() {
        za6.a aVar;
        voa voaVar = this.X;
        if (voaVar != null && (aVar = this.Y) != null) {
            voaVar.tryEmit(new za6.b(aVar));
        }
        this.Y = null;
    }

    private final void emitWithFallback(voa voaVar, vw7 vw7Var) {
        if (!isAttached()) {
            voaVar.tryEmit(vw7Var);
        } else {
            s68 s68Var = (s68) getCoroutineScope().getCoroutineContext().get(s68.y);
            of1.launch$default(getCoroutineScope(), null, null, new a(voaVar, vw7Var, s68Var != null ? s68Var.invokeOnCompletion(new b(voaVar, vw7Var)) : null, null), 3, null);
        }
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Z;
    }

    public final void setFocus(boolean z) {
        voa voaVar = this.X;
        if (voaVar != null) {
            if (!z) {
                za6.a aVar = this.Y;
                if (aVar != null) {
                    emitWithFallback(voaVar, new za6.b(aVar));
                    this.Y = null;
                    return;
                }
                return;
            }
            za6.a aVar2 = this.Y;
            if (aVar2 != null) {
                emitWithFallback(voaVar, new za6.b(aVar2));
                this.Y = null;
            }
            za6.a aVar3 = new za6.a();
            emitWithFallback(voaVar, aVar3);
            this.Y = aVar3;
        }
    }

    public final void update(@k1b voa voaVar) {
        if (t08.areEqual(this.X, voaVar)) {
            return;
        }
        disposeInteractionSource();
        this.X = voaVar;
    }
}
