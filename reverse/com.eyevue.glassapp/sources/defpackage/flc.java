package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class flc {

    @p9f({"SMAP\nPointerMoveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,57:1\n329#2:58\n*S KotlinDebug\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2\n*L\n40#1:58\n*E\n"})
    @si3(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", f = "PointerMoveDetector.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ zkc b;
        public final /* synthetic */ ckc c;
        public final /* synthetic */ gm6<kib, u1h> d;

        /* JADX INFO: renamed from: flc$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nPointerMoveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
        @si3(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", f = "PointerMoveDetector.kt", i = {0, 0}, l = {44}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "previousPosition"}, s = {"L$0", "L$1"})
        public static final class C0367a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ y03 d;
            public final /* synthetic */ ckc e;
            public final /* synthetic */ gm6<kib, u1h> f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0367a(y03 y03Var, ckc ckcVar, gm6<? super kib, u1h> gm6Var, uy2<? super C0367a> uy2Var) {
                super(2, uy2Var);
                this.d = y03Var;
                this.e = ckcVar;
                this.f = gm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0367a c0367a = new C0367a(this.d, this.e, this.f, uy2Var);
                c0367a.c = obj;
                return c0367a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0367a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0034  */
            /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:16:0x0055  */
            /* JADX WARN: Code duplicated, block: B:17:0x0057  */
            /* JADX WARN: Code duplicated, block: B:19:0x0061  */
            /* JADX WARN: Code duplicated, block: B:20:0x0063  */
            /* JADX WARN: Code duplicated, block: B:22:0x006d  */
            /* JADX WARN: Code duplicated, block: B:25:0x008c  */
            /* JADX WARN: Code duplicated, block: B:27:0x008f  */
            /* JADX WARN: Type inference failed for: r8v15, types: [T, kib] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:14:0x0043). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x008c
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r7.b
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r7.a
                    gdd$h r1 = (gdd.h) r1
                    java.lang.Object r3 = r7.c
                    ll0 r3 = (defpackage.ll0) r3
                    defpackage.opd.throwOnFailure(r8)
                    goto L43
                L17:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L1f:
                    defpackage.opd.throwOnFailure(r8)
                    java.lang.Object r8 = r7.c
                    ll0 r8 = (defpackage.ll0) r8
                    gdd$h r1 = new gdd$h
                    r1.<init>()
                    r3 = r8
                L2c:
                    y03 r8 = r7.d
                    boolean r8 = defpackage.x68.isActive(r8)
                    if (r8 == 0) goto La3
                    ckc r8 = r7.e
                    r7.c = r3
                    r7.a = r1
                    r7.b = r2
                    java.lang.Object r8 = r3.awaitPointerEvent(r8, r7)
                    if (r8 != r0) goto L43
                    return r0
                L43:
                    akc r8 = (defpackage.akc) r8
                    int r4 = r8.m175getType7fucELk()
                    ekc$a r5 = defpackage.ekc.b
                    int r6 = r5.m1692getMove7fucELk()
                    boolean r6 = defpackage.ekc.m1686equalsimpl0(r4, r6)
                    if (r6 == 0) goto L57
                    r6 = r2
                    goto L5f
                L57:
                    int r6 = r5.m1690getEnter7fucELk()
                    boolean r6 = defpackage.ekc.m1686equalsimpl0(r4, r6)
                L5f:
                    if (r6 == 0) goto L63
                    r4 = r2
                    goto L6b
                L63:
                    int r5 = r5.m1691getExit7fucELk()
                    boolean r4 = defpackage.ekc.m1686equalsimpl0(r4, r5)
                L6b:
                    if (r4 == 0) goto L2c
                    java.util.List r8 = r8.getChanges()
                    java.lang.Object r8 = defpackage.d92.first(r8)
                    okc r8 = (defpackage.okc) r8
                    long r4 = r8.m3606getPositionF1C5BW0()
                    kib r8 = defpackage.kib.m2888boximpl(r4)
                    long r4 = r8.m2909unboximpl()
                    T r6 = r1.a
                    boolean r4 = defpackage.kib.m2895equalsimpl(r4, r6)
                    if (r4 != 0) goto L8c
                    goto L8d
                L8c:
                    r8 = 0
                L8d:
                    if (r8 == 0) goto L2c
                    gm6<kib, u1h> r4 = r7.f
                    long r5 = r8.m2909unboximpl()
                    kib r8 = defpackage.kib.m2888boximpl(r5)
                    r1.a = r8
                    kib r8 = defpackage.kib.m2888boximpl(r5)
                    r4.invoke(r8)
                    goto L2c
                La3:
                    u1h r8 = defpackage.u1h.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: flc.a.C0367a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(zkc zkcVar, ckc ckcVar, gm6<? super kib, u1h> gm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = zkcVar;
            this.c = ckcVar;
            this.d = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                y03 context = getContext();
                zkc zkcVar = this.b;
                C0367a c0367a = new C0367a(context, this.c, this.d, null);
                this.a = 1;
                if (zkcVar.awaitPointerEventScope(c0367a, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @k1b
    public static final Object detectMoves(@dza zkc zkcVar, @dza ckc ckcVar, @dza gm6<? super kib, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(zkcVar, ckcVar, gm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    public static /* synthetic */ Object detectMoves$default(zkc zkcVar, ckc ckcVar, gm6 gm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            ckcVar = ckc.Initial;
        }
        return detectMoves(zkcVar, ckcVar, gm6Var, uy2Var);
    }
}
