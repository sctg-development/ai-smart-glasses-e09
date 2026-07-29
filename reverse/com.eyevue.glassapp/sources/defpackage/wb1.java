package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,179:1\n1208#2:180\n1187#2,2:181\n460#3,11:183\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n*L\n110#1:180\n110#1:181,2\n113#1:183,11\n*E\n"})
@u55
public final class wb1 implements vb1 {

    @dza
    public final pqa<yb1> a = new pqa<>(new yb1[16], 0);

    @si3(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", i = {0, 0, 0, 0}, l = {114}, m = "bringIntoView", n = {"rect", "content$iv", "size$iv", "i$iv"}, s = {"L$0", "L$1", "I$0", "I$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public int m;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return wb1.this.bringIntoView(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r8 >= r2) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0064 -> B:20:0x0067). Please report as a decompilation issue!!! */
    @Override // defpackage.vb1
    @defpackage.k1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object bringIntoView(@defpackage.k1b defpackage.ocd r8, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof wb1.a
            if (r0 == 0) goto L13
            r0 = r9
            wb1$a r0 = (wb1.a) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            wb1$a r0 = new wb1$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.d
            int r2 = r0.c
            java.lang.Object r4 = r0.b
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r5 = r0.a
            ocd r5 = (defpackage.ocd) r5
            defpackage.opd.throwOnFailure(r9)
            r9 = r5
            goto L67
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            defpackage.opd.throwOnFailure(r9)
            pqa<yb1> r9 = r7.a
            int r2 = r9.getSize()
            if (r2 <= 0) goto L6a
            java.lang.Object[] r9 = r9.getContent()
            r4 = 0
            r6 = r9
            r9 = r8
            r8 = r4
            r4 = r6
        L52:
            r5 = r4[r8]
            yb1 r5 = (defpackage.yb1) r5
            r0.a = r9
            r0.b = r4
            r0.c = r2
            r0.d = r8
            r0.m = r3
            java.lang.Object r5 = defpackage.z8e.scrollIntoView(r5, r9, r0)
            if (r5 != r1) goto L67
            return r1
        L67:
            int r8 = r8 + r3
            if (r8 < r2) goto L52
        L6a:
            u1h r8 = defpackage.u1h.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.bringIntoView(ocd, uy2):java.lang.Object");
    }

    @dza
    public final pqa<yb1> getModifiers() {
        return this.a;
    }
}
