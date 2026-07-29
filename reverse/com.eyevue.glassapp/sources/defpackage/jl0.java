package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n37#2,2:122\n13346#3,2:124\n1863#4,2:126\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n*L\n36#1:122,2\n47#1:124,2\n58#1:126,2\n*E\n"})
public final class jl0 {

    @si3(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {0}, l = {47}, m = "joinAll", n = {"$this$forEach$iv"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return jl0.joinAll((s68[]) null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {}, l = {58}, m = "joinAll", n = {}, s = {})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return jl0.joinAll((Collection<? extends s68>) null, this);
        }
    }

    @k1b
    public static final <T> Object awaitAll(@dza bw3<? extends T>[] bw3VarArr, @dza uy2<? super List<? extends T>> uy2Var) {
        return bw3VarArr.length == 0 ? t82.emptyList() : new hl0(bw3VarArr).await(uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public static final java.lang.Object joinAll(@defpackage.dza defpackage.s68[] r6, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r7) {
        /*
            boolean r0 = r7 instanceof jl0.a
            if (r0 == 0) goto L13
            r0 = r7
            jl0$a r0 = (jl0.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            jl0$a r0 = new jl0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r6 = r0.c
            int r2 = r0.b
            java.lang.Object r4 = r0.a
            s68[] r4 = (defpackage.s68[]) r4
            defpackage.opd.throwOnFailure(r7)
            r7 = r4
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            defpackage.opd.throwOnFailure(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.a = r7
            r0.b = r2
            r0.c = r6
            r0.e = r3
            java.lang.Object r4 = r4.join(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L42
        L57:
            u1h r6 = defpackage.u1h.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl0.joinAll(s68[], uy2):java.lang.Object");
    }

    @k1b
    public static final <T> Object awaitAll(@dza Collection<? extends bw3<? extends T>> collection, @dza uy2<? super List<? extends T>> uy2Var) {
        return collection.isEmpty() ? t82.emptyList() : new hl0((bw3[]) collection.toArray(new bw3[0])).await(uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final Object joinAll(@dza Collection<? extends s68> collection, @dza uy2<? super u1h> uy2Var) {
        b bVar;
        Iterator it;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.c = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) bVar.a;
            opd.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            s68 s68Var = (s68) it.next();
            bVar.a = it;
            bVar.c = 1;
            if (s68Var.join(bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return u1h.a;
    }
}
