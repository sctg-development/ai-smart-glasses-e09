package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSimpleActor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleActor.kt\nandroidx/datastore/core/SimpleActor\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,127:1\n548#2,5:128\n*S KotlinDebug\n*F\n+ 1 SimpleActor.kt\nandroidx/datastore/core/SimpleActor\n*L\n104#1:128,5\n*E\n"})
public final class pte<T> {

    @dza
    public final r13 a;

    @dza
    public final wm6<T, uy2<? super u1h>, Object> b;

    @dza
    public final zr1<T> c;

    @dza
    public final gb0 d;

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ gm6<Throwable, u1h> a;
        public final /* synthetic */ pte<T> b;
        public final /* synthetic */ wm6<T, Throwable, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Throwable, u1h> gm6Var, pte<T> pteVar, wm6<? super T, ? super Throwable, u1h> wm6Var) {
            super(1);
            this.a = gm6Var;
            this.b = pteVar;
            this.c = wm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            u1h u1hVar;
            this.a.invoke(th);
            this.b.c.close(th);
            do {
                Object objM4516getOrNullimpl = ts1.m4516getOrNullimpl(this.b.c.mo878tryReceivePtdJZtk());
                if (objM4516getOrNullimpl != null) {
                    this.c.invoke((T) objM4516getOrNullimpl, th);
                    u1hVar = u1h.a;
                } else {
                    u1hVar = null;
                }
            } while (u1hVar != null);
        }
    }

    @si3(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", i = {}, l = {121, 121}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ pte<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(pte<T> pteVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = pteVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0050 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.opd.throwOnFailure(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.a
                wm6 r1 = (defpackage.wm6) r1
                defpackage.opd.throwOnFailure(r6)
                goto L51
            L22:
                defpackage.opd.throwOnFailure(r6)
                pte<T> r6 = r5.c
                gb0 r6 = defpackage.pte.access$getRemainingMessages$p(r6)
                int r6 = r6.get()
                if (r6 <= 0) goto L6c
            L31:
                pte<T> r6 = r5.c
                r13 r6 = defpackage.pte.access$getScope$p(r6)
                defpackage.s13.ensureActive(r6)
                pte<T> r6 = r5.c
                wm6 r1 = defpackage.pte.access$getConsumeMessage$p(r6)
                pte<T> r6 = r5.c
                zr1 r6 = defpackage.pte.access$getMessageQueue$p(r6)
                r5.a = r1
                r5.b = r3
                java.lang.Object r6 = r6.receive(r5)
                if (r6 != r0) goto L51
                return r0
            L51:
                r4 = 0
                r5.a = r4
                r5.b = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
                return r0
            L5d:
                pte<T> r6 = r5.c
                gb0 r6 = defpackage.pte.access$getRemainingMessages$p(r6)
                int r6 = r6.decrementAndGet()
                if (r6 != 0) goto L31
                u1h r6 = defpackage.u1h.a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: pte.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pte(@dza r13 r13Var, @dza gm6<? super Throwable, u1h> gm6Var, @dza wm6<? super T, ? super Throwable, u1h> wm6Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var2) {
        t08.checkNotNullParameter(r13Var, "scope");
        t08.checkNotNullParameter(gm6Var, "onComplete");
        t08.checkNotNullParameter(wm6Var, "onUndeliveredElement");
        t08.checkNotNullParameter(wm6Var2, "consumeMessage");
        this.a = r13Var;
        this.b = wm6Var2;
        this.c = ms1.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.d = new gb0(0);
        s68 s68Var = (s68) r13Var.getCoroutineContext().get(s68.y);
        if (s68Var != null) {
            s68Var.invokeOnCompletion(new a(gm6Var, this, wm6Var));
        }
    }

    public final void offer(T t) throws Throwable {
        Object objMo1088trySendJP2dKIU = this.c.mo1088trySendJP2dKIU(t);
        if (objMo1088trySendJP2dKIU instanceof ts1.a) {
            Throwable thM4515exceptionOrNullimpl = ts1.m4515exceptionOrNullimpl(objMo1088trySendJP2dKIU);
            if (thM4515exceptionOrNullimpl != null) {
                throw thM4515exceptionOrNullimpl;
            }
            throw new o32("Channel was closed normally");
        }
        if (!ts1.m4521isSuccessimpl(objMo1088trySendJP2dKIU)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.d.getAndIncrement() == 0) {
            of1.launch$default(this.a, null, null, new b(this, null), 3, null);
        }
    }
}
