package defpackage;

import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,376:1\n33#2,6:377\n101#2,2:383\n33#2,6:385\n103#2:391\n86#2,2:392\n33#2,6:394\n88#2:400\n86#2,2:401\n33#2,6:403\n88#2:409\n101#2,2:410\n33#2,6:412\n103#2:418\n101#2,2:419\n33#2,6:421\n103#2:427\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n196#1:377,6\n197#1:383,2\n197#1:385,6\n197#1:391\n281#1:392,2\n281#1:394,6\n281#1:400\n306#1:401,2\n306#1:403,6\n306#1:409\n311#1:410,2\n311#1:412,6\n311#1:418\n321#1:419,2\n321#1:421,6\n321#1:427\n*E\n"})
public final class exf {

    @dza
    public static final an6<vsc, kib, uy2<? super u1h>, Object> a = new a(null);

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements an6<vsc, kib, uy2<? super u1h>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(vsc vscVar, kib kibVar, uy2<? super u1h> uy2Var) {
            return m1749invoked4ec7I(vscVar, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m1749invoked4ec7I(@dza vsc vscVar, long j, @k1b uy2<? super u1h> uy2Var) {
            return new a(uy2Var).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {279}, m = "awaitFirstDown", n = {"$this$awaitFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return exf.awaitFirstDown(null, false, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {rb2.p}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    public static final class c extends jpd implements wm6<ll0, uy2<? super okc>, Object> {
        public long a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ okc d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(okc okcVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.d = okcVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.d, uy2Var);
            cVar.c = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super okc> uy2Var) {
            return ((c) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0046 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:12:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r11.b
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                long r3 = r11.a
                java.lang.Object r1 = r11.c
                ll0 r1 = (defpackage.ll0) r1
                defpackage.opd.throwOnFailure(r12)
                goto L47
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1d:
                defpackage.opd.throwOnFailure(r12)
                java.lang.Object r12 = r11.c
                ll0 r12 = (defpackage.ll0) r12
                okc r1 = r11.d
                long r3 = r1.getUptimeMillis()
                bgh r1 = r12.getViewConfiguration()
                long r5 = r1.getDoubleTapMinTimeMillis()
                long r3 = r3 + r5
                r1 = r12
            L34:
                r11.c = r1
                r11.a = r3
                r11.b = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r5 = r1
                r8 = r11
                java.lang.Object r12 = defpackage.exf.awaitFirstDown$default(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L47
                return r0
            L47:
                okc r12 = (defpackage.okc) r12
                long r5 = r12.getUptimeMillis()
                int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r5 < 0) goto L34
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: exf.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {rb2.s}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
    public static final class d extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return exf.consumeUntilUp(null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {rb2.n}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zkc c;
        public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> d;
        public final /* synthetic */ gm6<kib, u1h> e;
        public final /* synthetic */ wsc f;

        @p9f({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1#2:377\n*E\n"})
        @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0}, l = {237, 245}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ r13 c;
            public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> d;
            public final /* synthetic */ gm6<kib, u1h> e;
            public final /* synthetic */ wsc f;

            /* JADX INFO: renamed from: exf$e$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0345a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0345a(wsc wscVar, uy2<? super C0345a> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0345a(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0345a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        wsc wscVar = this.b;
                        this.a = 1;
                        if (wscVar.reset(this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {uq9.t2}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> b;
                public final /* synthetic */ wsc c;
                public final /* synthetic */ okc d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, wsc wscVar, okc okcVar, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.b = an6Var;
                    this.c = wscVar;
                    this.d = okcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new b(this.b, this.c, this.d, uy2Var);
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
                        an6<vsc, kib, uy2<? super u1h>, Object> an6Var = this.b;
                        wsc wscVar = this.c;
                        kib kibVarM2888boximpl = kib.m2888boximpl(this.d.m3606getPositionF1C5BW0());
                        this.a = 1;
                        if (an6Var.invoke(wscVar, kibVarM2888boximpl, this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(wsc wscVar, uy2<? super c> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new c(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.cancel();
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(wsc wscVar, uy2<? super d> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new d(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.release();
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(r13 r13Var, an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, gm6<? super kib, u1h> gm6Var, wsc wscVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = r13Var;
                this.d = an6Var;
                this.e = gm6Var;
                this.f = wscVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0081  */
            /* JADX WARN: Code duplicated, block: B:22:0x0093  */
            /* JADX WARN: Code duplicated, block: B:24:0x00b2  */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                ll0 ll0Var;
                Object objAwaitFirstDown$default;
                Object objWaitForUpOrCancellation$default;
                okc okcVar;
                gm6<kib, u1h> gm6Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        ll0 ll0Var2 = (ll0) this.b;
                        opd.throwOnFailure(obj);
                        ll0Var = ll0Var2;
                        objAwaitFirstDown$default = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                        objWaitForUpOrCancellation$default = obj;
                    }
                    okcVar = (okc) objWaitForUpOrCancellation$default;
                    if (okcVar == null) {
                        of1.launch$default(this.c, null, null, new c(this.f, null), 3, null);
                    } else {
                        okcVar.consume();
                        of1.launch$default(this.c, null, null, new d(this.f, null), 3, null);
                        gm6Var = this.e;
                        if (gm6Var != null) {
                            gm6Var.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                        }
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                ll0Var = (ll0) this.b;
                of1.launch$default(this.c, null, null, new C0345a(this.f, null), 3, null);
                this.b = ll0Var;
                this.a = 1;
                objAwaitFirstDown$default = exf.awaitFirstDown$default(ll0Var, false, null, this, 3, null);
                if (objAwaitFirstDown$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                okc okcVar2 = (okc) objAwaitFirstDown$default;
                okcVar2.consume();
                if (this.d != exf.a) {
                    of1.launch$default(this.c, null, null, new b(this.d, this.f, okcVar2, null), 3, null);
                }
                this.b = null;
                this.a = 2;
                objWaitForUpOrCancellation$default = exf.waitForUpOrCancellation$default(ll0Var, null, this, 1, null);
                if (objWaitForUpOrCancellation$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                okcVar = (okc) objWaitForUpOrCancellation$default;
                if (okcVar == null) {
                    of1.launch$default(this.c, null, null, new c(this.f, null), 3, null);
                } else {
                    okcVar.consume();
                    of1.launch$default(this.c, null, null, new d(this.f, null), 3, null);
                    gm6Var = this.e;
                    if (gm6Var != null) {
                        gm6Var.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                    }
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(zkc zkcVar, an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, gm6<? super kib, u1h> gm6Var, wsc wscVar, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = zkcVar;
            this.d = an6Var;
            this.e = gm6Var;
            this.f = wscVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            e eVar = new e(this.c, this.d, this.e, this.f, uy2Var);
            eVar.b = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                zkc zkcVar = this.c;
                a aVar = new a(r13Var, this.d, this.e, this.f, null);
                this.a = 1;
                if (wd6.awaitEachGesture(zkcVar, aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zkc c;
        public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> d;
        public final /* synthetic */ gm6<kib, u1h> e;
        public final /* synthetic */ gm6<kib, u1h> f;
        public final /* synthetic */ gm6<kib, u1h> m;

        @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {100, 114, 129, 141, 156, 178}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "secondDown"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2"})
        public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> C;
            public final /* synthetic */ gm6<kib, u1h> F;
            public final /* synthetic */ gm6<kib, u1h> H;
            public final /* synthetic */ gm6<kib, u1h> L;
            public final /* synthetic */ wsc M;
            public Object a;
            public Object b;
            public Object c;
            public long d;
            public int e;
            public /* synthetic */ Object f;
            public final /* synthetic */ r13 m;

            /* JADX INFO: renamed from: exf$f$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0346a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0346a(wsc wscVar, uy2<? super C0346a> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0346a(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0346a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.release();
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(wsc wscVar, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new b(this.b, uy2Var);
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
                        wsc wscVar = this.b;
                        this.a = 1;
                        if (wscVar.reset(this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> b;
                public final /* synthetic */ wsc c;
                public final /* synthetic */ okc d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, wsc wscVar, okc okcVar, uy2<? super c> uy2Var) {
                    super(2, uy2Var);
                    this.b = an6Var;
                    this.c = wscVar;
                    this.d = okcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new c(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        an6<vsc, kib, uy2<? super u1h>, Object> an6Var = this.b;
                        wsc wscVar = this.c;
                        kib kibVarM2888boximpl = kib.m2888boximpl(this.d.m3606getPositionF1C5BW0());
                        this.a = 1;
                        if (an6Var.invoke(wscVar, kibVarM2888boximpl, this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {BuiltinOperator.MATRIX_SET_DIAG}, m = "invokeSuspend", n = {}, s = {})
            public static final class d extends jpd implements wm6<ll0, uy2<? super okc>, Object> {
                public int a;
                public /* synthetic */ Object b;

                public d(uy2<? super d> uy2Var) {
                    super(2, uy2Var);
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    d dVar = new d(uy2Var);
                    dVar.b = obj;
                    return dVar;
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super okc> uy2Var) {
                    return ((d) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        ll0 ll0Var = (ll0) this.b;
                        this.a = 1;
                        obj = exf.waitForUpOrCancellation$default(ll0Var, null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(wsc wscVar, uy2<? super e> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new e(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.cancel();
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: exf$f$a$f, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0347f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0347f(wsc wscVar, uy2<? super C0347f> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0347f(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0347f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.release();
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(wsc wscVar, uy2<? super g> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new g(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    w08.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    this.b.release();
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
            public static final class h extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ wsc b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(wsc wscVar, uy2<? super h> uy2Var) {
                    super(2, uy2Var);
                    this.b = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new h(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((h) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        wsc wscVar = this.b;
                        this.a = 1;
                        if (wscVar.reset(this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
            public static final class i extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ an6<vsc, kib, uy2<? super u1h>, Object> b;
                public final /* synthetic */ wsc c;
                public final /* synthetic */ okc d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public i(an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, wsc wscVar, okc okcVar, uy2<? super i> uy2Var) {
                    super(2, uy2Var);
                    this.b = an6Var;
                    this.c = wscVar;
                    this.d = okcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new i(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((i) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        an6<vsc, kib, uy2<? super u1h>, Object> an6Var = this.b;
                        wsc wscVar = this.c;
                        kib kibVarM2888boximpl = kib.m2888boximpl(this.d.m3606getPositionF1C5BW0());
                        this.a = 1;
                        if (an6Var.invoke(wscVar, kibVarM2888boximpl, this) == coroutine_suspended) {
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

            @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", f = "TapGestureDetector.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
            public static final class j extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
                public int a;
                public /* synthetic */ Object b;
                public final /* synthetic */ r13 c;
                public final /* synthetic */ gm6<kib, u1h> d;
                public final /* synthetic */ gm6<kib, u1h> e;
                public final /* synthetic */ gdd.h<okc> f;
                public final /* synthetic */ wsc m;

                /* JADX INFO: renamed from: exf$f$a$j$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0348a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public int a;
                    public final /* synthetic */ wsc b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0348a(wsc wscVar, uy2<? super C0348a> uy2Var) {
                        super(2, uy2Var);
                        this.b = wscVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new C0348a(this.b, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0348a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        w08.getCOROUTINE_SUSPENDED();
                        if (this.a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                        this.b.release();
                        return u1h.a;
                    }
                }

                @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public int a;
                    public final /* synthetic */ wsc b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(wsc wscVar, uy2<? super b> uy2Var) {
                        super(2, uy2Var);
                        this.b = wscVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new b(this.b, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        w08.getCOROUTINE_SUSPENDED();
                        if (this.a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                        this.b.cancel();
                        return u1h.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public j(r13 r13Var, gm6<? super kib, u1h> gm6Var, gm6<? super kib, u1h> gm6Var2, gdd.h<okc> hVar, wsc wscVar, uy2<? super j> uy2Var) {
                    super(2, uy2Var);
                    this.c = r13Var;
                    this.d = gm6Var;
                    this.e = gm6Var2;
                    this.f = hVar;
                    this.m = wscVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    j jVar = new j(this.c, this.d, this.e, this.f, this.m, uy2Var);
                    jVar.b = obj;
                    return jVar;
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((j) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        ll0 ll0Var = (ll0) this.b;
                        this.a = 1;
                        obj = exf.waitForUpOrCancellation$default(ll0Var, null, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    okc okcVar = (okc) obj;
                    if (okcVar != null) {
                        okcVar.consume();
                        of1.launch$default(this.c, null, null, new C0348a(this.m, null), 3, null);
                        this.d.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                        return u1h.a;
                    }
                    of1.launch$default(this.c, null, null, new b(this.m, null), 3, null);
                    gm6<kib, u1h> gm6Var = this.e;
                    if (gm6Var == null) {
                        return null;
                    }
                    gm6Var.invoke(kib.m2888boximpl(this.f.a.m3606getPositionF1C5BW0()));
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(r13 r13Var, an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, gm6<? super kib, u1h> gm6Var, gm6<? super kib, u1h> gm6Var2, gm6<? super kib, u1h> gm6Var3, wsc wscVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.m = r13Var;
                this.C = an6Var;
                this.F = gm6Var;
                this.H = gm6Var2;
                this.L = gm6Var3;
                this.M = wscVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.m, this.C, this.F, this.H, this.L, this.M, uy2Var);
                aVar.f = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:32:0x00f1 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:33:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:36:0x00fb A[Catch: dkc -> 0x010c, TryCatch #4 {dkc -> 0x010c, blocks: (B:34:0x00f5, B:36:0x00fb, B:38:0x0110), top: B:93:0x00f5 }] */
            /* JADX WARN: Code duplicated, block: B:38:0x0110 A[Catch: dkc -> 0x010c, TRY_LEAVE, TryCatch #4 {dkc -> 0x010c, blocks: (B:34:0x00f5, B:36:0x00fb, B:38:0x0110), top: B:93:0x00f5 }] */
            /* JADX WARN: Code duplicated, block: B:42:0x012a  */
            /* JADX WARN: Code duplicated, block: B:45:0x0148 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:49:0x015f  */
            /* JADX WARN: Code duplicated, block: B:51:0x0163  */
            /* JADX WARN: Code duplicated, block: B:53:0x0167  */
            /* JADX WARN: Code duplicated, block: B:54:0x0176  */
            /* JADX WARN: Code duplicated, block: B:56:0x018b A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:57:0x018c  */
            /* JADX WARN: Code duplicated, block: B:60:0x0191  */
            /* JADX WARN: Code duplicated, block: B:62:0x0195  */
            /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
            /* JADX WARN: Code duplicated, block: B:65:0x01be  */
            /* JADX WARN: Code duplicated, block: B:68:0x01ef A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:72:0x01f7  */
            /* JADX WARN: Code duplicated, block: B:75:0x020a  */
            /* JADX WARN: Code duplicated, block: B:78:0x0224 A[RETURN] */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object objAwaitFirstDown$default;
                ll0 ll0Var;
                okc okcVar;
                long longPressTimeoutMillis;
                gdd.h hVar;
                Object objWithTimeout;
                ll0 ll0Var2;
                okc okcVar2;
                gdd.h hVar2;
                ll0 ll0Var3;
                gm6<kib, u1h> gm6Var;
                T t;
                T t2;
                T t3;
                Object objAwaitSecondDown;
                ll0 ll0Var4;
                gm6<kib, u1h> gm6Var2;
                okc okcVar3;
                okc okcVar4;
                ll0 ll0Var5;
                gdd.h hVar3;
                j jVar;
                gm6<kib, u1h> gm6Var3;
                gm6<kib, u1h> gm6Var4;
                gm6<kib, u1h> gm6Var5;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                switch (this.e) {
                    case 0:
                        opd.throwOnFailure(obj);
                        ll0 ll0Var6 = (ll0) this.f;
                        this.f = ll0Var6;
                        this.e = 1;
                        objAwaitFirstDown$default = exf.awaitFirstDown$default(ll0Var6, false, null, this, 3, null);
                        if (objAwaitFirstDown$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ll0Var = ll0Var6;
                        okcVar = (okc) objAwaitFirstDown$default;
                        okcVar.consume();
                        of1.launch$default(this.m, null, null, new b(this.M, null), 3, null);
                        if (this.C != exf.a) {
                            of1.launch$default(this.m, null, null, new c(this.C, this.M, okcVar, null), 3, null);
                        }
                        if (this.F != null) {
                            longPressTimeoutMillis = ll0Var.getViewConfiguration().getLongPressTimeoutMillis();
                        } else {
                            longPressTimeoutMillis = 4611686018427387903L;
                        }
                        hVar = new gdd.h();
                        try {
                            d dVar = new d(null);
                            this.f = ll0Var;
                            this.a = okcVar;
                            this.b = hVar;
                            this.c = hVar;
                            this.d = longPressTimeoutMillis;
                            this.e = 2;
                            objWithTimeout = ll0Var.withTimeout(longPressTimeoutMillis, dVar, this);
                            if (objWithTimeout == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ll0Var2 = ll0Var;
                            okcVar2 = okcVar;
                            hVar2 = hVar;
                            t = objWithTimeout;
                            try {
                                hVar.a = t;
                                t2 = hVar2.a;
                                if (t2 == 0) {
                                    of1.launch$default(this.m, null, null, new e(this.M, null), 3, null);
                                } else {
                                    ((okc) t2).consume();
                                    of1.launch$default(this.m, null, null, new C0347f(this.M, null), 3, null);
                                }
                                break;
                            } catch (dkc unused) {
                                hVar = hVar2;
                                okcVar = okcVar2;
                                ll0Var3 = ll0Var2;
                                gm6Var = this.F;
                                if (gm6Var != null) {
                                    gm6Var.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                                }
                                this.f = ll0Var3;
                                this.a = hVar;
                                this.b = null;
                                this.c = null;
                                this.d = longPressTimeoutMillis;
                                this.e = 3;
                                if (exf.consumeUntilUp(ll0Var3, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                of1.launch$default(this.m, null, null, new g(this.M, null), 3, null);
                                hVar2 = hVar;
                                ll0Var2 = ll0Var3;
                            }
                            t3 = hVar2.a;
                            if (t3 != 0) {
                                if (this.H == null) {
                                    gm6Var2 = this.L;
                                    if (gm6Var2 != null) {
                                        gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    this.f = ll0Var2;
                                    this.a = hVar2;
                                    this.b = null;
                                    this.c = null;
                                    this.d = longPressTimeoutMillis;
                                    this.e = 4;
                                    objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    ll0Var4 = ll0Var2;
                                    okcVar3 = (okc) objAwaitSecondDown;
                                    if (okcVar3 == null) {
                                        gm6Var3 = this.L;
                                        if (gm6Var3 != null) {
                                            gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                        }
                                    } else {
                                        of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                        if (this.C != exf.a) {
                                            of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                        }
                                        try {
                                            jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                            this.f = ll0Var4;
                                            this.a = hVar2;
                                            this.b = okcVar3;
                                            this.e = 5;
                                            if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } catch (dkc unused2) {
                                            okcVar4 = okcVar3;
                                            ll0Var5 = ll0Var4;
                                            hVar3 = hVar2;
                                            gm6Var4 = this.L;
                                            if (gm6Var4 != null) {
                                                gm6Var4.invoke(kib.m2888boximpl(((okc) hVar3.a).m3606getPositionF1C5BW0()));
                                            }
                                            gm6Var5 = this.F;
                                            if (gm6Var5 != null) {
                                                gm6Var5.invoke(kib.m2888boximpl(okcVar4.m3606getPositionF1C5BW0()));
                                            }
                                            this.f = null;
                                            this.a = null;
                                            this.b = null;
                                            this.e = 6;
                                            if (exf.consumeUntilUp(ll0Var5, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            of1.launch$default(this.m, null, null, new C0346a(this.M, null), 3, null);
                                        }
                                    }
                                }
                            }
                            return u1h.a;
                        } catch (dkc unused3) {
                            ll0Var3 = ll0Var;
                            gm6Var = this.F;
                            if (gm6Var != null) {
                                gm6Var.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                            }
                            this.f = ll0Var3;
                            this.a = hVar;
                            this.b = null;
                            this.c = null;
                            this.d = longPressTimeoutMillis;
                            this.e = 3;
                            if (exf.consumeUntilUp(ll0Var3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            of1.launch$default(this.m, null, null, new g(this.M, null), 3, null);
                            hVar2 = hVar;
                            ll0Var2 = ll0Var3;
                            t3 = hVar2.a;
                            if (t3 != 0) {
                                if (this.H == null) {
                                    gm6Var2 = this.L;
                                    if (gm6Var2 != null) {
                                        gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    this.f = ll0Var2;
                                    this.a = hVar2;
                                    this.b = null;
                                    this.c = null;
                                    this.d = longPressTimeoutMillis;
                                    this.e = 4;
                                    objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    ll0Var4 = ll0Var2;
                                    okcVar3 = (okc) objAwaitSecondDown;
                                    if (okcVar3 == null) {
                                        gm6Var3 = this.L;
                                        if (gm6Var3 != null) {
                                            gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                        }
                                    } else {
                                        of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                        if (this.C != exf.a) {
                                            of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                        }
                                        jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                        this.f = ll0Var4;
                                        this.a = hVar2;
                                        this.b = okcVar3;
                                        this.e = 5;
                                        if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                }
                            }
                            return u1h.a;
                        }
                    case 1:
                        ll0 ll0Var7 = (ll0) this.f;
                        opd.throwOnFailure(obj);
                        ll0Var = ll0Var7;
                        objAwaitFirstDown$default = obj;
                        okcVar = (okc) objAwaitFirstDown$default;
                        okcVar.consume();
                        of1.launch$default(this.m, null, null, new b(this.M, null), 3, null);
                        if (this.C != exf.a) {
                            of1.launch$default(this.m, null, null, new c(this.C, this.M, okcVar, null), 3, null);
                        }
                        if (this.F != null) {
                            longPressTimeoutMillis = ll0Var.getViewConfiguration().getLongPressTimeoutMillis();
                        } else {
                            longPressTimeoutMillis = 4611686018427387903L;
                        }
                        hVar = new gdd.h();
                        d dVar2 = new d(null);
                        this.f = ll0Var;
                        this.a = okcVar;
                        this.b = hVar;
                        this.c = hVar;
                        this.d = longPressTimeoutMillis;
                        this.e = 2;
                        objWithTimeout = ll0Var.withTimeout(longPressTimeoutMillis, dVar2, this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ll0Var2 = ll0Var;
                        okcVar2 = okcVar;
                        hVar2 = hVar;
                        t = objWithTimeout;
                        hVar.a = t;
                        t2 = hVar2.a;
                        if (t2 == 0) {
                            of1.launch$default(this.m, null, null, new e(this.M, null), 3, null);
                        } else {
                            ((okc) t2).consume();
                            of1.launch$default(this.m, null, null, new C0347f(this.M, null), 3, null);
                        }
                        t3 = hVar2.a;
                        if (t3 != 0) {
                            if (this.H == null) {
                                gm6Var2 = this.L;
                                if (gm6Var2 != null) {
                                    gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                }
                            } else {
                                this.f = ll0Var2;
                                this.a = hVar2;
                                this.b = null;
                                this.c = null;
                                this.d = longPressTimeoutMillis;
                                this.e = 4;
                                objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ll0Var4 = ll0Var2;
                                okcVar3 = (okc) objAwaitSecondDown;
                                if (okcVar3 == null) {
                                    gm6Var3 = this.L;
                                    if (gm6Var3 != null) {
                                        gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                    if (this.C != exf.a) {
                                        of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                    }
                                    jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                    this.f = ll0Var4;
                                    this.a = hVar2;
                                    this.b = okcVar3;
                                    this.e = 5;
                                    if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return u1h.a;
                    case 2:
                        longPressTimeoutMillis = this.d;
                        hVar = (gdd.h) this.c;
                        gdd.h hVar4 = (gdd.h) this.b;
                        okcVar = (okc) this.a;
                        ll0Var = (ll0) this.f;
                        try {
                            opd.throwOnFailure(obj);
                            ll0Var2 = ll0Var;
                            okcVar2 = okcVar;
                            hVar2 = hVar4;
                            t = obj;
                            hVar.a = t;
                            t2 = hVar2.a;
                            if (t2 == 0) {
                                of1.launch$default(this.m, null, null, new e(this.M, null), 3, null);
                            } else {
                                ((okc) t2).consume();
                                of1.launch$default(this.m, null, null, new C0347f(this.M, null), 3, null);
                            }
                            break;
                        } catch (dkc unused4) {
                            hVar = hVar4;
                            ll0Var3 = ll0Var;
                            gm6Var = this.F;
                            if (gm6Var != null) {
                                gm6Var.invoke(kib.m2888boximpl(okcVar.m3606getPositionF1C5BW0()));
                            }
                            this.f = ll0Var3;
                            this.a = hVar;
                            this.b = null;
                            this.c = null;
                            this.d = longPressTimeoutMillis;
                            this.e = 3;
                            if (exf.consumeUntilUp(ll0Var3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            of1.launch$default(this.m, null, null, new g(this.M, null), 3, null);
                            hVar2 = hVar;
                            ll0Var2 = ll0Var3;
                            t3 = hVar2.a;
                            if (t3 != 0) {
                                if (this.H == null) {
                                    gm6Var2 = this.L;
                                    if (gm6Var2 != null) {
                                        gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    this.f = ll0Var2;
                                    this.a = hVar2;
                                    this.b = null;
                                    this.c = null;
                                    this.d = longPressTimeoutMillis;
                                    this.e = 4;
                                    objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                    if (objAwaitSecondDown == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    ll0Var4 = ll0Var2;
                                    okcVar3 = (okc) objAwaitSecondDown;
                                    if (okcVar3 == null) {
                                        gm6Var3 = this.L;
                                        if (gm6Var3 != null) {
                                            gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                        }
                                    } else {
                                        of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                        if (this.C != exf.a) {
                                            of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                        }
                                        jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                        this.f = ll0Var4;
                                        this.a = hVar2;
                                        this.b = okcVar3;
                                        this.e = 5;
                                        if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                }
                            }
                            return u1h.a;
                        }
                        t3 = hVar2.a;
                        if (t3 != 0) {
                            if (this.H == null) {
                                gm6Var2 = this.L;
                                if (gm6Var2 != null) {
                                    gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                }
                            } else {
                                this.f = ll0Var2;
                                this.a = hVar2;
                                this.b = null;
                                this.c = null;
                                this.d = longPressTimeoutMillis;
                                this.e = 4;
                                objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ll0Var4 = ll0Var2;
                                okcVar3 = (okc) objAwaitSecondDown;
                                if (okcVar3 == null) {
                                    gm6Var3 = this.L;
                                    if (gm6Var3 != null) {
                                        gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                    if (this.C != exf.a) {
                                        of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                    }
                                    jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                    this.f = ll0Var4;
                                    this.a = hVar2;
                                    this.b = okcVar3;
                                    this.e = 5;
                                    if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return u1h.a;
                    case 3:
                        longPressTimeoutMillis = this.d;
                        hVar = (gdd.h) this.a;
                        ll0Var3 = (ll0) this.f;
                        opd.throwOnFailure(obj);
                        of1.launch$default(this.m, null, null, new g(this.M, null), 3, null);
                        hVar2 = hVar;
                        ll0Var2 = ll0Var3;
                        t3 = hVar2.a;
                        if (t3 != 0) {
                            if (this.H == null) {
                                gm6Var2 = this.L;
                                if (gm6Var2 != null) {
                                    gm6Var2.invoke(kib.m2888boximpl(((okc) t3).m3606getPositionF1C5BW0()));
                                }
                            } else {
                                this.f = ll0Var2;
                                this.a = hVar2;
                                this.b = null;
                                this.c = null;
                                this.d = longPressTimeoutMillis;
                                this.e = 4;
                                objAwaitSecondDown = exf.awaitSecondDown(ll0Var2, (okc) t3, this);
                                if (objAwaitSecondDown == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ll0Var4 = ll0Var2;
                                okcVar3 = (okc) objAwaitSecondDown;
                                if (okcVar3 == null) {
                                    gm6Var3 = this.L;
                                    if (gm6Var3 != null) {
                                        gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                                    }
                                } else {
                                    of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                                    if (this.C != exf.a) {
                                        of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                                    }
                                    jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                                    this.f = ll0Var4;
                                    this.a = hVar2;
                                    this.b = okcVar3;
                                    this.e = 5;
                                    if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                        }
                        return u1h.a;
                    case 4:
                        longPressTimeoutMillis = this.d;
                        gdd.h hVar5 = (gdd.h) this.a;
                        ll0Var4 = (ll0) this.f;
                        opd.throwOnFailure(obj);
                        hVar2 = hVar5;
                        objAwaitSecondDown = obj;
                        okcVar3 = (okc) objAwaitSecondDown;
                        if (okcVar3 == null) {
                            gm6Var3 = this.L;
                            if (gm6Var3 != null) {
                                gm6Var3.invoke(kib.m2888boximpl(((okc) hVar2.a).m3606getPositionF1C5BW0()));
                            }
                        } else {
                            of1.launch$default(this.m, null, null, new h(this.M, null), 3, null);
                            if (this.C != exf.a) {
                                of1.launch$default(this.m, null, null, new i(this.C, this.M, okcVar3, null), 3, null);
                            }
                            jVar = new j(this.m, this.H, this.L, hVar2, this.M, null);
                            this.f = ll0Var4;
                            this.a = hVar2;
                            this.b = okcVar3;
                            this.e = 5;
                            if (ll0Var4.withTimeout(longPressTimeoutMillis, jVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return u1h.a;
                    case 5:
                        okcVar4 = (okc) this.b;
                        hVar3 = (gdd.h) this.a;
                        ll0Var5 = (ll0) this.f;
                        try {
                            opd.throwOnFailure(obj);
                            break;
                        } catch (dkc unused5) {
                            gm6Var4 = this.L;
                            if (gm6Var4 != null) {
                                gm6Var4.invoke(kib.m2888boximpl(((okc) hVar3.a).m3606getPositionF1C5BW0()));
                            }
                            gm6Var5 = this.F;
                            if (gm6Var5 != null) {
                                gm6Var5.invoke(kib.m2888boximpl(okcVar4.m3606getPositionF1C5BW0()));
                            }
                            this.f = null;
                            this.a = null;
                            this.b = null;
                            this.e = 6;
                            if (exf.consumeUntilUp(ll0Var5, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            of1.launch$default(this.m, null, null, new C0346a(this.M, null), 3, null);
                        }
                        return u1h.a;
                    case 6:
                        opd.throwOnFailure(obj);
                        of1.launch$default(this.m, null, null, new C0346a(this.M, null), 3, null);
                        return u1h.a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(zkc zkcVar, an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, gm6<? super kib, u1h> gm6Var, gm6<? super kib, u1h> gm6Var2, gm6<? super kib, u1h> gm6Var3, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = zkcVar;
            this.d = an6Var;
            this.e = gm6Var;
            this.f = gm6Var2;
            this.m = gm6Var3;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(this.c, this.d, this.e, this.f, this.m, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                wsc wscVar = new wsc(this.c);
                zkc zkcVar = this.c;
                a aVar = new a(r13Var, this.d, this.e, this.f, this.m, wscVar, null);
                this.a = 1;
                if (wd6.awaitEachGesture(zkcVar, aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 1, 1}, l = {305, 320}, m = "waitForUpOrCancellation", n = {"$this$waitForUpOrCancellation", "pass", "$this$waitForUpOrCancellation", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class g extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public g(uy2<? super g> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return exf.waitForUpOrCancellation(null, null, this);
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compatibility. Use version with PointerEventPass instead.")
    public static final /* synthetic */ Object awaitFirstDown(ll0 ll0Var, boolean z, uy2 uy2Var) {
        return awaitFirstDown(ll0Var, z, ckc.Main, uy2Var);
    }

    public static /* synthetic */ Object awaitFirstDown$default(ll0 ll0Var, boolean z, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return awaitFirstDown(ll0Var, z, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object awaitSecondDown(ll0 ll0Var, okc okcVar, uy2<? super okc> uy2Var) {
        return ll0Var.withTimeoutOrNull(ll0Var.getViewConfiguration().getDoubleTapTimeoutMillis(), new c(okcVar, null), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[LOOP:0: B:19:0x0050->B:20:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[LOOP:1: B:22:0x0066->B:26:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0068
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object consumeUntilUp(defpackage.ll0 r8, defpackage.uy2<? super defpackage.u1h> r9) {
        /*
            boolean r0 = r9 instanceof exf.d
            if (r0 == 0) goto L13
            r0 = r9
            exf$d r0 = (exf.d) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            exf$d r0 = new exf$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.b
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.a
            ll0 r8 = (defpackage.ll0) r8
            defpackage.opd.throwOnFailure(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            defpackage.opd.throwOnFailure(r9)
        L38:
            r0.a = r8
            r0.c = r3
            r9 = 0
            java.lang.Object r9 = defpackage.ll0.awaitPointerEvent$default(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            akc r9 = (defpackage.akc) r9
            java.util.List r2 = r9.getChanges()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            okc r7 = (defpackage.okc) r7
            r7.consume()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.getChanges()
            int r2 = r9.size()
        L66:
            if (r5 >= r2) goto L78
            java.lang.Object r4 = r9.get(r5)
            okc r4 = (defpackage.okc) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L75
            goto L38
        L75:
            int r5 = r5 + 1
            goto L66
        L78:
            u1h r8 = defpackage.u1h.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exf.consumeUntilUp(ll0, uy2):java.lang.Object");
    }

    @k1b
    public static final Object detectTapAndPress(@dza zkc zkcVar, @dza an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @k1b gm6<? super kib, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new e(zkcVar, an6Var, gm6Var, new wsc(zkcVar), null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    public static /* synthetic */ Object detectTapAndPress$default(zkc zkcVar, an6 an6Var, gm6 gm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            an6Var = a;
        }
        if ((i & 2) != 0) {
            gm6Var = null;
        }
        return detectTapAndPress(zkcVar, an6Var, gm6Var, uy2Var);
    }

    @k1b
    public static final Object detectTapGestures(@dza zkc zkcVar, @k1b gm6<? super kib, u1h> gm6Var, @k1b gm6<? super kib, u1h> gm6Var2, @dza an6<? super vsc, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @k1b gm6<? super kib, u1h> gm6Var3, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new f(zkcVar, an6Var, gm6Var2, gm6Var, gm6Var3, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    public static /* synthetic */ Object detectTapGestures$default(zkc zkcVar, gm6 gm6Var, gm6 gm6Var2, an6 an6Var, gm6 gm6Var3, uy2 uy2Var, int i, Object obj) {
        gm6 gm6Var4 = (i & 1) != 0 ? null : gm6Var;
        gm6 gm6Var5 = (i & 2) != 0 ? null : gm6Var2;
        if ((i & 4) != 0) {
            an6Var = a;
        }
        return detectTapGestures(zkcVar, gm6Var4, gm6Var5, an6Var, (i & 8) != 0 ? null : gm6Var3, uy2Var);
    }

    public static /* synthetic */ Object waitForUpOrCancellation$default(ll0 ll0Var, ckc ckcVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            ckcVar = ckc.Main;
        }
        return waitForUpOrCancellation(ll0Var, ckcVar, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[LOOP:0: B:19:0x005d->B:26:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public static final java.lang.Object awaitFirstDown(@defpackage.dza defpackage.ll0 r9, boolean r10, @defpackage.dza defpackage.ckc r11, @defpackage.dza defpackage.uy2<? super defpackage.okc> r12) {
        /*
            boolean r0 = r12 instanceof exf.b
            if (r0 == 0) goto L13
            r0 = r12
            exf$b r0 = (exf.b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            exf$b r0 = new exf$b
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r9 = r0.c
            java.lang.Object r10 = r0.b
            ckc r10 = (defpackage.ckc) r10
            java.lang.Object r11 = r0.a
            ll0 r11 = (defpackage.ll0) r11
            defpackage.opd.throwOnFailure(r12)
            r8 = r10
            r10 = r9
            r9 = r11
            r11 = r8
            goto L51
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            defpackage.opd.throwOnFailure(r12)
        L42:
            r0.a = r9
            r0.b = r11
            r0.c = r10
            r0.e = r3
            java.lang.Object r12 = r9.awaitPointerEvent(r11, r0)
            if (r12 != r1) goto L51
            return r1
        L51:
            akc r12 = (defpackage.akc) r12
            java.util.List r2 = r12.getChanges()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5d:
            if (r6 >= r4) goto L77
            java.lang.Object r7 = r2.get(r6)
            okc r7 = (defpackage.okc) r7
            if (r10 == 0) goto L6c
            boolean r7 = defpackage.bkc.changedToDown(r7)
            goto L70
        L6c:
            boolean r7 = defpackage.bkc.changedToDownIgnoreConsumed(r7)
        L70:
            if (r7 != 0) goto L74
            r2 = r5
            goto L78
        L74:
            int r6 = r6 + 1
            goto L5d
        L77:
            r2 = r3
        L78:
            if (r2 == 0) goto L42
            java.util.List r9 = r12.getChanges()
            java.lang.Object r9 = r9.get(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exf.awaitFirstDown(ll0, boolean, ckc, uy2):java.lang.Object");
    }

    public static /* synthetic */ Object awaitFirstDown$default(ll0 ll0Var, boolean z, ckc ckcVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            ckcVar = ckc.Main;
        }
        return awaitFirstDown(ll0Var, z, ckcVar, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[LOOP:1: B:23:0x007c->B:45:0x00e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public static final java.lang.Object waitForUpOrCancellation(@defpackage.dza defpackage.ll0 r18, @defpackage.dza defpackage.ckc r19, @defpackage.dza defpackage.uy2<? super defpackage.okc> r20) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exf.waitForUpOrCancellation(ll0, ckc, uy2):java.lang.Object");
    }
}
