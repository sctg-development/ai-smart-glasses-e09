package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h89 {

    @si3(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super s68>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zkc c;
        public final /* synthetic */ x1g d;

        /* JADX INFO: renamed from: h89$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0393a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ zkc b;
            public final /* synthetic */ x1g c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0393a(zkc zkcVar, x1g x1gVar, uy2<? super C0393a> uy2Var) {
                super(2, uy2Var);
                this.b = zkcVar;
                this.c = x1gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0393a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0393a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    zkc zkcVar = this.b;
                    x1g x1gVar = this.c;
                    this.a = 1;
                    if (h89.detectPreDragGesturesWithObserver(zkcVar, x1gVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ zkc b;
            public final /* synthetic */ x1g c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(zkc zkcVar, x1g x1gVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = zkcVar;
                this.c = x1gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    zkc zkcVar = this.b;
                    x1g x1gVar = this.c;
                    this.a = 1;
                    if (h89.detectDragGesturesWithObserver(zkcVar, x1gVar, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zkc zkcVar, x1g x1gVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = zkcVar;
            this.d = x1gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super s68> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            v13 v13Var = v13.UNDISPATCHED;
            of1.launch$default(r13Var, null, v13Var, new C0393a(this.c, this.d, null), 1, null);
            return of1.launch$default(r13Var, null, v13Var, new b(this.c, this.d, null), 1, null);
        }
    }

    public static final class b extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(x1g x1gVar) {
            super(1);
            this.a = x1gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m2139invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m2139invokek4lQ0M(long j) {
            this.a.mo2556onStartk4lQ0M(j);
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(x1g x1gVar) {
            super(0);
            this.a = x1gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onStop();
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(x1g x1gVar) {
            super(0);
            this.a = x1gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onCancel();
        }
    }

    public static final class e extends ah8 implements wm6<okc, kib, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(x1g x1gVar) {
            super(2);
            this.a = x1gVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
            m2140invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m2140invokeUv8p0NA(@dza okc okcVar, long j) {
            this.a.mo2555onDragk4lQ0M(j);
        }
    }

    public static final class f extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(x1g x1gVar) {
            super(1);
            this.a = x1gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m2141invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m2141invokek4lQ0M(long j) {
            this.a.mo2556onStartk4lQ0M(j);
        }
    }

    public static final class g extends ah8 implements dm6<u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(x1g x1gVar) {
            super(0);
            this.a = x1gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onStop();
        }
    }

    public static final class h extends ah8 implements dm6<u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(x1g x1gVar) {
            super(0);
            this.a = x1gVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onCancel();
        }
    }

    public static final class i extends ah8 implements wm6<okc, kib, u1h> {
        public final /* synthetic */ x1g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(x1g x1gVar) {
            super(2);
            this.a = x1gVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(okc okcVar, kib kibVar) {
            m2142invokeUv8p0NA(okcVar, kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m2142invokeUv8p0NA(@dza okc okcVar, long j) {
            this.a.mo2555onDragk4lQ0M(j);
        }
    }

    @p9f({"SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,126:1\n101#2,2:127\n33#2,6:129\n103#2:135\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n104#1:127,2\n104#1:129,6\n104#1:135\n*E\n"})
    @si3(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {99, 103}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    public static final class j extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ x1g d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(x1g x1gVar, uy2<? super j> uy2Var) {
            super(2, uy2Var);
            this.d = x1gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            j jVar = new j(this.d, uy2Var);
            jVar.c = obj;
            return jVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((j) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x006b  */
        /* JADX WARN: Code duplicated, block: B:21:0x007f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0089 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:0x0086 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:17:0x005e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0086
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r12.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r12.a
                okc r1 = (defpackage.okc) r1
                java.lang.Object r4 = r12.c
                ll0 r4 = (defpackage.ll0) r4
                defpackage.opd.throwOnFailure(r13)
                goto L5e
            L1a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L22:
                java.lang.Object r1 = r12.c
                ll0 r1 = (defpackage.ll0) r1
                defpackage.opd.throwOnFailure(r13)
                goto L43
            L2a:
                defpackage.opd.throwOnFailure(r13)
                java.lang.Object r13 = r12.c
                r1 = r13
                ll0 r1 = (defpackage.ll0) r1
                r12.c = r1
                r12.b = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r4 = r1
                r7 = r12
                java.lang.Object r13 = defpackage.exf.awaitFirstDown$default(r4, r5, r6, r7, r8, r9)
                if (r13 != r0) goto L43
                return r0
            L43:
                okc r13 = (defpackage.okc) r13
                x1g r4 = r12.d
                long r5 = r13.m3606getPositionF1C5BW0()
                r4.mo2554onDownk4lQ0M(r5)
                r4 = r1
                r1 = r13
            L50:
                r12.c = r4
                r12.a = r1
                r12.b = r2
                r13 = 0
                java.lang.Object r13 = defpackage.ll0.awaitPointerEvent$default(r4, r13, r12, r3, r13)
                if (r13 != r0) goto L5e
                return r0
            L5e:
                akc r13 = (defpackage.akc) r13
                java.util.List r13 = r13.getChanges()
                int r5 = r13.size()
                r6 = 0
            L69:
                if (r6 >= r5) goto L89
                java.lang.Object r7 = r13.get(r6)
                okc r7 = (defpackage.okc) r7
                long r8 = r7.m3604getIdJ3iCeTQ()
                long r10 = r1.m3604getIdJ3iCeTQ()
                boolean r8 = defpackage.mkc.m3288equalsimpl0(r8, r10)
                if (r8 == 0) goto L86
                boolean r7 = r7.getPressed()
                if (r7 == 0) goto L86
                goto L50
            L86:
                int r6 = r6 + 1
                goto L69
            L89:
                x1g r13 = r12.d
                r13.onUp()
                u1h r13 = defpackage.u1h.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: h89.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @k1b
    public static final Object detectDownAndDragGesturesWithObserver(@dza zkc zkcVar, @dza x1g x1gVar, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(zkcVar, x1gVar, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @k1b
    public static final Object detectDragGesturesAfterLongPressWithObserver(@dza zkc zkcVar, @dza x1g x1gVar, @dza uy2<? super u1h> uy2Var) {
        Object objDetectDragGesturesAfterLongPress = vg4.detectDragGesturesAfterLongPress(zkcVar, new b(x1gVar), new c(x1gVar), new d(x1gVar), new e(x1gVar), uy2Var);
        return objDetectDragGesturesAfterLongPress == w08.getCOROUTINE_SUSPENDED() ? objDetectDragGesturesAfterLongPress : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object detectDragGesturesWithObserver(zkc zkcVar, x1g x1gVar, uy2<? super u1h> uy2Var) {
        Object objDetectDragGestures = vg4.detectDragGestures(zkcVar, new f(x1gVar), new g(x1gVar), new h(x1gVar), new i(x1gVar), uy2Var);
        return objDetectDragGestures == w08.getCOROUTINE_SUSPENDED() ? objDetectDragGestures : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object detectPreDragGesturesWithObserver(zkc zkcVar, x1g x1gVar, uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new j(x1gVar, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }
}
