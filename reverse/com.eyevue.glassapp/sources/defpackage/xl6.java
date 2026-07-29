package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xl6 {

    @p9f({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt$reportWhenComplete$1\n*L\n1#1,190:1\n*E\n"})
    @si3(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", i = {0}, l = {185}, m = "reportWhenComplete", n = {"$this$reportWhenComplete"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return xl6.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, u1h] */
    @k1b
    public static final Object reportWhenComplete(@dza wl6 wl6Var, @dza gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        wl6 wl6Var2;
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
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                wl6Var.addReporter();
                if (wl6Var.isFullyDrawnReported()) {
                    return u1h.a;
                }
                aVar.a = wl6Var;
                aVar.c = 1;
                if (gm6Var.invoke(aVar) == coroutine_suspended) {
                    wl6Var2 = wl6Var;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wl6 wl6Var3 = (wl6) aVar.a;
                opd.throwOnFailure(obj);
                wl6Var2 = wl6Var3;
            }
            wl6Var2 = wl6Var;
            wp7.finallyStart(1);
            wl6Var2.removeReporter();
            wp7.finallyEnd(1);
            wl6Var = u1h.a;
            return wl6Var;
        } catch (Throwable th) {
            wp7.finallyStart(1);
            wl6Var.removeReporter();
            wp7.finallyEnd(1);
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(wl6 wl6Var, gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, uy2<? super u1h> uy2Var) {
        wl6Var.addReporter();
        if (wl6Var.isFullyDrawnReported()) {
            return u1h.a;
        }
        try {
            gm6Var.invoke(uy2Var);
            return u1h.a;
        } finally {
            wp7.finallyStart(1);
            wl6Var.removeReporter();
            wp7.finallyEnd(1);
        }
    }
}
