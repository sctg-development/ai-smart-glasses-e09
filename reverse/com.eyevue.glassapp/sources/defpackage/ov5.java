package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ov5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public boolean d;
        public /* synthetic */ Object e;
        public int f;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ov5.emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
        }
    }

    @dza
    public static final <T> iu5<T> consumeAsFlow(@dza bad<? extends T> badVar) {
        return new bs1(badVar, true, null, 0, null, 28, null);
    }

    @k1b
    public static final <T> Object emitAll(@dza dv5<? super T> dv5Var, @dza bad<? extends T> badVar, @dza uy2<? super u1h> uy2Var) {
        Object objEmitAllImpl$FlowKt__ChannelsKt = emitAllImpl$FlowKt__ChannelsKt(dv5Var, badVar, true, uy2Var);
        return objEmitAllImpl$FlowKt__ChannelsKt == w08.getCOROUTINE_SUSPENDED() ? objEmitAllImpl$FlowKt__ChannelsKt : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final <T> java.lang.Object emitAllImpl$FlowKt__ChannelsKt(defpackage.dv5<? super T> r6, defpackage.bad<? extends T> r7, boolean r8, defpackage.uy2<? super defpackage.u1h> r9) {
        /*
            boolean r0 = r9 instanceof ov5.a
            if (r0 == 0) goto L13
            r0 = r9
            ov5$a r0 = (ov5.a) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ov5$a r0 = new ov5$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.d
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            dv5 r2 = (defpackage.dv5) r2
            defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.d
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            dv5 r2 = (defpackage.dv5) r2
            defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            defpackage.opd.throwOnFailure(r9)
            defpackage.mv5.ensureActive(r6)
            ls1 r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.a = r6     // Catch: java.lang.Throwable -> L3c
            r0.b = r7     // Catch: java.lang.Throwable -> L3c
            r0.c = r9     // Catch: java.lang.Throwable -> L3c
            r0.d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.hasNext(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            return r1
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.a = r2     // Catch: java.lang.Throwable -> L3c
            r0.b = r7     // Catch: java.lang.Throwable -> L3c
            r0.c = r6     // Catch: java.lang.Throwable -> L3c
            r0.d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            defpackage.ws1.cancelConsumed(r7, r6)
        L9a:
            u1h r6 = defpackage.u1h.a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            defpackage.ws1.cancelConsumed(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov5.emitAllImpl$FlowKt__ChannelsKt(dv5, bad, boolean, uy2):java.lang.Object");
    }

    @dza
    public static final <T> bad<T> produceIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var) {
        return gs1.asChannelFlow(iu5Var).produceImpl(r13Var);
    }

    @dza
    public static final <T> iu5<T> receiveAsFlow(@dza bad<? extends T> badVar) {
        return new bs1(badVar, false, null, 0, null, 28, null);
    }
}
