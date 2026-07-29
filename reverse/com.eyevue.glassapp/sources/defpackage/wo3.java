package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wo3 implements eh4 {

    @dza
    public final gm6<kib, u1h> a;

    @dza
    public final gg4 b = new b();

    @dza
    public final hra c = new hra();

    @si3(c = "androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2", f = "Draggable2D.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ tqa c;
        public final /* synthetic */ wm6<gg4, uy2<? super u1h>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(tqa tqaVar, wm6<? super gg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = tqaVar;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return wo3.this.new a(this.c, this.d, uy2Var);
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
                hra hraVar = wo3.this.c;
                gg4 gg4Var = wo3.this.b;
                tqa tqaVar = this.c;
                wm6<gg4, uy2<? super u1h>, Object> wm6Var = this.d;
                this.a = 1;
                if (hraVar.mutateWith(gg4Var, tqaVar, wm6Var, this) == coroutine_suspended) {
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

    public static final class b implements gg4 {
        public b() {
        }

        @Override // defpackage.gg4
        /* JADX INFO: renamed from: dragBy-k-4lQ0M */
        public void mo1956dragByk4lQ0M(long j) {
            wo3.this.getOnDelta().invoke(kib.m2888boximpl(j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wo3(@dza gm6<? super kib, u1h> gm6Var) {
        this.a = gm6Var;
    }

    @Override // defpackage.eh4
    /* JADX INFO: renamed from: dispatchRawDelta-k-4lQ0M */
    public void mo1682dispatchRawDeltak4lQ0M(long j) {
        this.a.invoke(kib.m2888boximpl(j));
    }

    @Override // defpackage.eh4
    @k1b
    public Object drag(@dza tqa tqaVar, @dza wm6<? super gg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(tqaVar, wm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @dza
    public final gm6<kib, u1h> getOnDelta() {
        return this.a;
    }
}
