package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nWhileSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,29:1\n54#2,5:30\n*S KotlinDebug\n*F\n+ 1 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n*L\n27#1:30,5\n*E\n"})
public final class hrh {

    @si3(c = "kotlinx.coroutines.selects.WhileSelectKt", f = "WhileSelect.kt", i = {0}, l = {34}, m = "whileSelect", n = {"builder"}, s = {"L$0"})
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
            return hrh.whileSelect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.q55
    @defpackage.k1b
    public static final java.lang.Object whileSelect(@defpackage.dza defpackage.gm6<? super defpackage.ece<? super java.lang.Boolean>, defpackage.u1h> r4, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r5) {
        /*
            boolean r0 = r5 instanceof hrh.a
            if (r0 == 0) goto L13
            r0 = r5
            hrh$a r0 = (hrh.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            hrh$a r0 = new hrh$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.b
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.a
            gm6 r4 = (defpackage.gm6) r4
            defpackage.opd.throwOnFailure(r5)
            goto L4f
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.opd.throwOnFailure(r5)
        L38:
            nce r5 = new nce
            y03 r2 = r0.getContext()
            r5.<init>(r2)
            r4.invoke(r5)
            r0.a = r4
            r0.c = r3
            java.lang.Object r5 = r5.doSelect(r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L38
            u1h r4 = defpackage.u1h.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hrh.whileSelect(gm6, uy2):java.lang.Object");
    }

    @q55
    private static final Object whileSelect$$forInline(gm6<? super ece<? super Boolean>, u1h> gm6Var, uy2<? super u1h> uy2Var) {
        wp7.mark(3);
        throw null;
    }
}
