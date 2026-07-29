package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nAwaitFirstLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaitFirstLayoutModifier.kt\nandroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class il0 implements zlb {
    public static final int c = 0;
    public boolean a;

    @k1b
    public uy2<? super u1h> b;

    @si3(c = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", f = "AwaitFirstLayoutModifier.kt", i = {0, 0}, l = {35}, m = "waitForFirstLayout", n = {"this", "oldContinuation"}, s = {"L$0", "L$1"})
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
            return il0.this.waitForFirstLayout(this);
        }
    }

    @Override // defpackage.zlb
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        if (this.a) {
            return;
        }
        this.a = true;
        uy2<? super u1h> uy2Var = this.b;
        if (uy2Var != null) {
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
        this.b = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object waitForFirstLayout(@dza uy2<? super u1h> uy2Var) throws Throwable {
        a aVar;
        uy2<? super u1h> uy2Var2;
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
            if (!this.a) {
                uy2<? super u1h> uy2Var3 = this.b;
                aVar.a = this;
                aVar.b = uy2Var3;
                aVar.e = 1;
                d2e d2eVar = new d2e(v08.intercepted(aVar));
                this.b = d2eVar;
                Object orThrow = d2eVar.getOrThrow();
                if (orThrow == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(aVar);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uy2Var2 = uy2Var3;
            }
            return u1h.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uy2Var2 = (uy2) aVar.b;
        opd.throwOnFailure(obj);
        if (uy2Var2 != null) {
            lpd.a aVar2 = lpd.b;
            uy2Var2.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
        return u1h.a;
    }
}
