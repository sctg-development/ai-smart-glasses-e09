package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/RelativeScroller\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1#2:320\n*E\n"})
public final class ufd {
    public final int a;

    @dza
    public final wm6<Float, uy2<? super Float>, Object> b;
    public float c;

    @si3(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {306}, m = "scrollBy", n = {"this"}, s = {"L$0"})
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
            return ufd.this.scrollBy(0.0f, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ufd(int i, @dza wm6<? super Float, ? super uy2<? super Float>, ? extends Object> wm6Var) {
        this.a = i;
        this.b = wm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object scrollBy(float f, uy2<? super u1h> uy2Var) {
        a aVar;
        ufd ufdVar;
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
        Object objInvoke = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(objInvoke);
            wm6<Float, uy2<? super Float>, Object> wm6Var = this.b;
            Float fBoxFloat = fb1.boxFloat(f);
            aVar.a = this;
            aVar.d = 1;
            objInvoke = wm6Var.invoke(fBoxFloat, aVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            ufdVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ufdVar = (ufd) aVar.a;
            opd.throwOnFailure(objInvoke);
        }
        ufdVar.c += ((Number) objInvoke).floatValue();
        return u1h.a;
    }

    public final float getScrollAmount() {
        return this.c;
    }

    public final int mapOffsetToViewport(int i) {
        return y6d.coerceIn(i - fq9.roundToInt(this.c), 0, this.a);
    }

    public final void reset() {
        this.c = 0.0f;
    }

    @k1b
    public final Object scrollRangeIntoView(int i, int i2, @dza uy2<? super u1h> uy2Var) {
        if (i > i2) {
            throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
        }
        int i3 = i2 - i;
        int i4 = this.a;
        if (i3 > i4) {
            throw new IllegalArgumentException(("Expected range (" + i3 + ") to be ≤ viewportSize=" + this.a).toString());
        }
        float f = i;
        float f2 = this.c;
        if (f >= f2 && i2 <= i4 + f2) {
            return u1h.a;
        }
        if (f >= f2) {
            i = i2 - i4;
        }
        Object objScrollTo = scrollTo(i, uy2Var);
        return objScrollTo == w08.getCOROUTINE_SUSPENDED() ? objScrollTo : u1h.a;
    }

    @k1b
    public final Object scrollTo(float f, @dza uy2<? super u1h> uy2Var) {
        Object objScrollBy = scrollBy(f - this.c, uy2Var);
        return objScrollBy == w08.getCOROUTINE_SUSPENDED() ? objScrollBy : u1h.a;
    }
}
