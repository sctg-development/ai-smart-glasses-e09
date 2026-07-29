package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xo3 implements kh4 {

    @dza
    public final gm6<Float, u1h> a;

    @dza
    public final yg4 b = new b();

    @dza
    public final hra c = new hra();

    @si3(c = "androidx.compose.foundation.gestures.DefaultDraggableState$drag$2", f = "Draggable.kt", i = {}, l = {623}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ tqa c;
        public final /* synthetic */ wm6<yg4, uy2<? super u1h>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(tqa tqaVar, wm6<? super yg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = tqaVar;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return xo3.this.new a(this.c, this.d, uy2Var);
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
                hra hraVar = xo3.this.c;
                yg4 yg4Var = xo3.this.b;
                tqa tqaVar = this.c;
                wm6<yg4, uy2<? super u1h>, Object> wm6Var = this.d;
                this.a = 1;
                if (hraVar.mutateWith(yg4Var, tqaVar, wm6Var, this) == coroutine_suspended) {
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

    public static final class b implements yg4 {
        public b() {
        }

        @Override // defpackage.yg4
        public void dragBy(float f) {
            xo3.this.getOnDelta().invoke(Float.valueOf(f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xo3(@dza gm6<? super Float, u1h> gm6Var) {
        this.a = gm6Var;
    }

    @Override // defpackage.kh4
    public void dispatchRawDelta(float f) {
        this.a.invoke(Float.valueOf(f));
    }

    @Override // defpackage.kh4
    @k1b
    public Object drag(@dza tqa tqaVar, @dza wm6<? super yg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(tqaVar, wm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @dza
    public final gm6<Float, u1h> getOnDelta() {
        return this.a;
    }
}
