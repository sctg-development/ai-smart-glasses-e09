package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mvb implements cs5 {

    @dza
    public final lyf a;

    @dza
    public final kvb b;

    @si3(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", i = {}, l = {383}, m = "performFling", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return mvb.this.performFling(null, 0.0f, this);
        }
    }

    public static final class b extends ah8 implements gm6<Float, u1h> {
        public final /* synthetic */ c9e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c9e c9eVar) {
            super(1);
            this.b = c9eVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Float f) {
            invoke(f.floatValue());
            return u1h.a;
        }

        public final void invoke(float f) {
            mvb.this.getPagerState().updateTargetPage(this.b, fq9.roundToInt(mvb.this.getPagerState().getPageSizeWithSpacing$foundation_release() != 0 ? f / mvb.this.getPagerState().getPageSizeWithSpacing$foundation_release() : 0.0f) + mvb.this.getPagerState().getCurrentPage());
        }
    }

    public mvb(@dza lyf lyfVar, @dza kvb kvbVar) {
        this.a = lyfVar;
        this.b = kvbVar;
    }

    @dza
    public final lyf getOriginalFlingBehavior() {
        return this.a;
    }

    @dza
    public final kvb getPagerState() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.cs5
    @k1b
    public Object performFling(@dza c9e c9eVar, float f, @dza uy2<? super Float> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objPerformFling = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objPerformFling);
            lyf lyfVar = this.a;
            b bVar = new b(c9eVar);
            aVar.c = 1;
            objPerformFling = lyfVar.performFling(c9eVar, f, bVar, aVar);
            if (objPerformFling == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objPerformFling);
        }
        return fb1.boxFloat(((Number) objPerformFling).floatValue());
    }
}
