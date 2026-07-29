package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,124:1\n46#2,4:125\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n21#1:125,4\n*E\n"})
public final class jc1 {

    @p9f({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n1#1,48:1\n21#2:49\n*E\n"})
    public static final class a extends x0 implements h13 {
        public a(h13.b bVar) {
            super(bVar);
        }

        @Override // defpackage.h13
        public void handleException(y03 y03Var, Throwable th) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    @si3(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", i = {0, 1}, l = {26, 27}, m = "invokeSuspend", n = {"$this$broadcast", "$this$broadcast"}, s = {"L$0", "L$0"})
    public static final class b<E> extends yrf implements wm6<yvc<? super E>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ bad<E> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(bad<? extends E> badVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = badVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.d, uy2Var);
            bVar.c = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super E> yvcVar, uy2<? super u1h> uy2Var) {
            return ((b) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:18:0x0054  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0062 -> B:7:0x0019). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r6.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r4 = r6.c
                yvc r4 = (defpackage.yvc) r4
                defpackage.opd.throwOnFailure(r7)
            L19:
                r7 = r4
                goto L3c
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L23:
                java.lang.Object r1 = r6.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r4 = r6.c
                yvc r4 = (defpackage.yvc) r4
                defpackage.opd.throwOnFailure(r7)
                goto L4c
            L2f:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.c
                yvc r7 = (defpackage.yvc) r7
                bad<E> r1 = r6.d
                ls1 r1 = r1.iterator()
            L3c:
                r6.c = r7
                r6.a = r1
                r6.b = r3
                java.lang.Object r4 = r1.hasNext(r6)
                if (r4 != r0) goto L49
                return r0
            L49:
                r5 = r4
                r4 = r7
                r7 = r5
            L4c:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L65
                java.lang.Object r7 = r1.next()
                r6.c = r4
                r6.a = r1
                r6.b = r2
                java.lang.Object r7 = r4.send(r7, r6)
                if (r7 != r0) goto L19
                return r0
            L65:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: jc1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @dza
    @ehb
    public static final <E> dc1<E> broadcast(@dza final bad<? extends E> badVar, int i, @dza v13 v13Var) {
        return broadcast$default(s13.plus(s13.plus(ev6.a, g84.getUnconfined()), new a(h13.t)), null, i, v13Var, new gm6() { // from class: ic1
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return jc1.broadcast$lambda$1(badVar, (Throwable) obj);
            }
        }, new b(badVar, null), 1, null);
    }

    public static /* synthetic */ dc1 broadcast$default(bad badVar, int i, v13 v13Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if ((i2 & 2) != 0) {
            v13Var = v13.LAZY;
        }
        return broadcast(badVar, i, v13Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h broadcast$lambda$1(bad badVar, Throwable th) {
        ws1.cancelConsumed(badVar, th);
        return u1h.a;
    }

    public static /* synthetic */ dc1 broadcast$default(r13 r13Var, y03 y03Var, int i, v13 v13Var, gm6 gm6Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if ((i2 & 2) != 0) {
            i = 1;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            v13Var = v13.LAZY;
        }
        v13 v13Var2 = v13Var;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        return broadcast(r13Var, y03Var2, i3, v13Var2, gm6Var, wm6Var);
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @dza
    @ehb
    public static final <E> dc1<E> broadcast(@dza r13 r13Var, @dza y03 y03Var, int i, @dza v13 v13Var, @k1b gm6<? super Throwable, u1h> gm6Var, @lf1 @dza wm6<? super yvc<? super E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        gc1 gc1Var;
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(r13Var, y03Var);
        dc1 dc1VarBroadcastChannel = fc1.BroadcastChannel(i);
        if (v13Var.isLazy()) {
            gc1Var = new pk8(y03VarNewCoroutineContext, dc1VarBroadcastChannel, wm6Var);
        } else {
            gc1Var = new gc1(y03VarNewCoroutineContext, dc1VarBroadcastChannel, true);
        }
        if (gm6Var != null) {
            ((b78) gc1Var).invokeOnCompletion(gm6Var);
        }
        ((w0) gc1Var).start(v13Var, gc1Var, wm6Var);
        return (dc1<E>) gc1Var;
    }
}
