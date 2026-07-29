package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public class g02 extends p0 {
    public static final int A1 = 0;

    @si3(c = "androidx.compose.foundation.ClickableNode$clickPointerInput$2", f = "Clickable.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements an6<vsc, kib, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ long c;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(vsc vscVar, kib kibVar, uy2<? super u1h> uy2Var) {
            return m1915invoked4ec7I(vscVar, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m1915invoked4ec7I(@dza vsc vscVar, long j, @k1b uy2<? super u1h> uy2Var) {
            a aVar = g02.this.new a(uy2Var);
            aVar.b = vscVar;
            aVar.c = j;
            return aVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                vsc vscVar = (vsc) this.b;
                long j = this.c;
                if (g02.this.getEnabled()) {
                    g02 g02Var = g02.this;
                    this.a = 1;
                    if (g02Var.e(vscVar, j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public static final class b extends ah8 implements gm6<kib, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m1916invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1916invokek4lQ0M(long j) {
            if (g02.this.getEnabled()) {
                g02.this.d().invoke();
            }
        }
    }

    public /* synthetic */ g02(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(voaVar, ho7Var, z, str, asdVar, dm6Var);
    }

    public static /* synthetic */ Object h(g02 g02Var, zkc zkcVar, uy2<? super u1h> uy2Var) {
        Object objDetectTapAndPress = exf.detectTapAndPress(zkcVar, g02Var.new a(null), g02Var.new b(), uy2Var);
        return objDetectTapAndPress == w08.getCOROUTINE_SUSPENDED() ? objDetectTapAndPress : u1h.a;
    }

    @Override // defpackage.p0
    @k1b
    public Object clickPointerInput(@dza zkc zkcVar, @dza uy2<? super u1h> uy2Var) {
        return h(this, zkcVar, uy2Var);
    }

    /* JADX INFO: renamed from: update-QzZPfjk, reason: not valid java name */
    public final void m1914updateQzZPfjk(@k1b voa voaVar, @k1b ho7 ho7Var, boolean z, @k1b String str, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        g(voaVar, ho7Var, z, str, asdVar, dm6Var);
    }

    private g02(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6<u1h> dm6Var) {
        super(voaVar, ho7Var, z, str, asdVar, dm6Var, null);
    }
}
