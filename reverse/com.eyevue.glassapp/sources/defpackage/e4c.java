package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class e4c implements fia {
    public static final int c = 8;

    @dza
    public final fia a;

    @dza
    public final sh8 b = new sh8();

    @si3(c = "androidx.compose.runtime.PausableMonotonicFrameClock", f = "PausableMonotonicFrameClock.kt", i = {0, 0}, l = {62, 63}, m = "withFrameNanos", n = {"this", "onFrame"}, s = {"L$0", "L$1"})
    public static final class a<R> extends xy2 {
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
            return e4c.this.withFrameNanos(null, this);
        }
    }

    public e4c(@dza fia fiaVar) {
        this.a = fiaVar;
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) fia.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) fia.a.get(this, cVar);
    }

    public final boolean isPaused() {
        return !this.b.isOpen();
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return fia.a.minusKey(this, cVar);
    }

    public final void pause() {
        this.b.closeLatch();
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return fia.a.plus(this, y03Var);
    }

    public final void resume() {
        this.b.openLatch();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.fia
    @k1b
    public <R> Object withFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        a aVar;
        e4c e4cVar;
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
        Object objWithFrameNanos = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                gm6Var = (gm6) aVar.b;
                e4cVar = (e4c) aVar.a;
                opd.throwOnFailure(objWithFrameNanos);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(objWithFrameNanos);
            }
        }
        opd.throwOnFailure(objWithFrameNanos);
        sh8 sh8Var = this.b;
        aVar.a = this;
        aVar.b = gm6Var;
        aVar.e = 1;
        if (sh8Var.await(aVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        e4cVar = this;
        fia fiaVar = e4cVar.a;
        aVar.a = null;
        aVar.b = null;
        aVar.e = 2;
        objWithFrameNanos = fiaVar.withFrameNanos(gm6Var, aVar);
        return objWithFrameNanos == coroutine_suspended ? coroutine_suspended : objWithFrameNanos;
    }
}
