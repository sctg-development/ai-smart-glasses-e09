package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
public final /* synthetic */ class gw5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {210, 214, uq9.E1, 221}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ mre b;
        public final /* synthetic */ iu5<T> c;
        public final /* synthetic */ fqa<T> d;
        public final /* synthetic */ T e;

        /* JADX INFO: renamed from: gw5$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0381a extends yrf implements wm6<Integer, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ int b;

            public C0381a(uy2<? super C0381a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                C0381a c0381a = new C0381a(uy2Var);
                c0381a.b = ((Number) obj).intValue();
                return c0381a;
            }

            public final Object invoke(int i, uy2<? super Boolean> uy2Var) {
                return ((C0381a) create(Integer.valueOf(i), uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return fb1.boxBoolean(this.b > 0);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(Integer num, uy2<? super Boolean> uy2Var) {
                return invoke(num.intValue(), uy2Var);
            }
        }

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<kre, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ iu5<T> c;
            public final /* synthetic */ fqa<T> d;
            public final /* synthetic */ T e;

            /* JADX INFO: renamed from: gw5$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0382a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[kre.values().length];
                    try {
                        iArr[kre.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[kre.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[kre.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(iu5<? extends T> iu5Var, fqa<T> fqaVar, T t, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = iu5Var;
                this.d = fqaVar;
                this.e = t;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                b bVar = new b(this.c, this.d, this.e, uy2Var);
                bVar.b = obj;
                return bVar;
            }

            @Override // defpackage.wm6
            public final Object invoke(kre kreVar, uy2<? super u1h> uy2Var) {
                return ((b) create(kreVar, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    int i2 = C0382a.a[((kre) this.b).ordinal()];
                    if (i2 == 1) {
                        iu5<T> iu5Var = this.c;
                        dv5 dv5Var = this.d;
                        this.a = 1;
                        if (iu5Var.collect(dv5Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i2 != 2) {
                        if (i2 != 3) {
                            throw new ixa();
                        }
                        T t = this.e;
                        if (t == vqe.a) {
                            this.d.resetReplayCache();
                        } else {
                            fb1.boxBoolean(this.d.tryEmit(t));
                        }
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
        /* JADX WARN: Multi-variable type inference failed */
        public a(mre mreVar, iu5<? extends T> iu5Var, fqa<T> fqaVar, T t, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = mreVar;
            this.c = iu5Var;
            this.d = fqaVar;
            this.e = t;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(this.b, this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0068 A[RETURN] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            iu5<T> iu5Var;
            dv5 dv5Var;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        opd.throwOnFailure(obj);
                        iu5Var = this.c;
                        dv5Var = this.d;
                        this.a = 3;
                        if (iu5Var.collect(dv5Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                opd.throwOnFailure(obj);
            } else {
                opd.throwOnFailure(obj);
                mre mreVar = this.b;
                mre.a aVar = mre.a;
                if (mreVar == aVar.getEagerly()) {
                    iu5<T> iu5Var2 = this.c;
                    dv5 dv5Var2 = this.d;
                    this.a = 1;
                    if (iu5Var2.collect(dv5Var2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (this.b == aVar.getLazily()) {
                    eff<Integer> subscriptionCount = this.d.getSubscriptionCount();
                    C0381a c0381a = new C0381a(null);
                    this.a = 2;
                    if (mv5.first(subscriptionCount, c0381a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iu5Var = this.c;
                    dv5Var = this.d;
                    this.a = 3;
                    if (iu5Var.collect(dv5Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    iu5 iu5VarDistinctUntilChanged = mv5.distinctUntilChanged(this.b.command(this.d.getSubscriptionCount()));
                    b bVar = new b(this.c, this.d, this.e, null);
                    this.a = 4;
                    if (mv5.collectLatest(iu5VarDistinctUntilChanged, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T> c;
        public final /* synthetic */ ff2<eff<T>> d;

        @p9f({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
        public static final class a<T> implements dv5 {
            public final /* synthetic */ gdd.h<kqa<T>> a;
            public final /* synthetic */ r13 b;
            public final /* synthetic */ ff2<eff<T>> c;

            public a(gdd.h<kqa<T>> hVar, r13 r13Var, ff2<eff<T>> ff2Var) {
                this.a = hVar;
                this.b = r13Var;
                this.c = ff2Var;
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, eff, kqa] */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                gdd.h<kqa<T>> hVar = this.a;
                kqa<T> kqaVar = hVar.a;
                if (kqaVar != null) {
                    kqaVar.setValue(t);
                } else {
                    r13 r13Var = this.b;
                    ff2<eff<T>> ff2Var = this.c;
                    ?? r4 = (T) gff.MutableStateFlow(t);
                    ff2Var.complete(new k9d(r4, x68.getJob(r13Var.getCoroutineContext())));
                    hVar.a = r4;
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(iu5<? extends T> iu5Var, ff2<eff<T>> ff2Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = iu5Var;
            this.d = ff2Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to gw5$b for r6v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> Lf
                goto L37
            Lf:
                r7 = move-exception
                goto L3a
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L19:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.b
                r13 r7 = (defpackage.r13) r7
                gdd$h r1 = new gdd$h     // Catch: java.lang.Throwable -> Lf
                r1.<init>()     // Catch: java.lang.Throwable -> Lf
                iu5<T> r3 = r6.c     // Catch: java.lang.Throwable -> Lf
                gw5$b$a r4 = new gw5$b$a     // Catch: java.lang.Throwable -> Lf
                ff2<eff<T>> r5 = r6.d     // Catch: java.lang.Throwable -> Lf
                r4.<init>(r1, r7, r5)     // Catch: java.lang.Throwable -> Lf
                r6.a = r2     // Catch: java.lang.Throwable -> Lf
                java.lang.Object r7 = r3.collect(r4, r6)     // Catch: java.lang.Throwable -> Lf
                if (r7 != r0) goto L37
                return r0
            L37:
                u1h r7 = defpackage.u1h.a
                return r7
            L3a:
                ff2<eff<T>> r0 = r6.d
                r0.completeExceptionally(r7)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: gw5.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @dza
    public static final <T> tqe<T> asSharedFlow(@dza fqa<T> fqaVar) {
        return new i9d(fqaVar, null);
    }

    @dza
    public static final <T> eff<T> asStateFlow(@dza kqa<T> kqaVar) {
        return new k9d(kqaVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final <T> lre<T> configureSharing$FlowKt__ShareKt(iu5<? extends T> iu5Var, int i) {
        es1 es1Var;
        iu5<T> iu5VarDropChannelOperators;
        int iCoerceAtLeast = y6d.coerceAtLeast(i, zr1.h.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core()) - i;
        if (!(iu5Var instanceof es1) || (iu5VarDropChannelOperators = (es1Var = (es1) iu5Var).dropChannelOperators()) == null) {
            return new lre<>(iu5Var, iCoerceAtLeast, pe1.SUSPEND, tr4.a);
        }
        int i2 = es1Var.b;
        if (i2 != -3 && i2 != -2 && i2 != 0) {
            iCoerceAtLeast = i2;
        } else if (es1Var.c == pe1.SUSPEND) {
            if (i2 == 0) {
                iCoerceAtLeast = 0;
            }
        } else if (i == 0) {
            iCoerceAtLeast = 1;
        } else {
            iCoerceAtLeast = 0;
        }
        return new lre<>(iu5VarDropChannelOperators, iCoerceAtLeast, es1Var.c, es1Var.a);
    }

    private static final <T> s68 launchSharing$FlowKt__ShareKt(r13 r13Var, y03 y03Var, iu5<? extends T> iu5Var, fqa<T> fqaVar, mre mreVar, T t) {
        return mf1.launch(r13Var, y03Var, t08.areEqual(mreVar, mre.a.getEagerly()) ? v13.DEFAULT : v13.UNDISPATCHED, new a(mreVar, iu5Var, fqaVar, t, null));
    }

    private static final <T> void launchSharingDeferred$FlowKt__ShareKt(r13 r13Var, y03 y03Var, iu5<? extends T> iu5Var, ff2<eff<T>> ff2Var) {
        of1.launch$default(r13Var, y03Var, null, new b(iu5Var, ff2Var, null), 2, null);
    }

    @dza
    public static final <T> tqe<T> onSubscription(@dza tqe<? extends T> tqeVar, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new jof(tqeVar, wm6Var);
    }

    @dza
    public static final <T> tqe<T> shareIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza mre mreVar, int i) {
        lre lreVarConfigureSharing$FlowKt__ShareKt = configureSharing$FlowKt__ShareKt(iu5Var, i);
        fqa fqaVarMutableSharedFlow = vqe.MutableSharedFlow(i, lreVarConfigureSharing$FlowKt__ShareKt.b, lreVarConfigureSharing$FlowKt__ShareKt.c);
        return new i9d(fqaVarMutableSharedFlow, launchSharing$FlowKt__ShareKt(r13Var, lreVarConfigureSharing$FlowKt__ShareKt.d, lreVarConfigureSharing$FlowKt__ShareKt.a, fqaVarMutableSharedFlow, mreVar, vqe.a));
    }

    public static /* synthetic */ tqe shareIn$default(iu5 iu5Var, r13 r13Var, mre mreVar, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return mv5.shareIn(iu5Var, r13Var, mreVar, i);
    }

    @dza
    public static final <T> eff<T> stateIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza mre mreVar, T t) {
        lre lreVarConfigureSharing$FlowKt__ShareKt = configureSharing$FlowKt__ShareKt(iu5Var, 1);
        kqa kqaVarMutableStateFlow = gff.MutableStateFlow(t);
        return new k9d(kqaVarMutableStateFlow, launchSharing$FlowKt__ShareKt(r13Var, lreVarConfigureSharing$FlowKt__ShareKt.d, lreVarConfigureSharing$FlowKt__ShareKt.a, kqaVarMutableStateFlow, mreVar, t));
    }

    @k1b
    public static final <T> Object stateIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var, @dza uy2<? super eff<? extends T>> uy2Var) {
        lre lreVarConfigureSharing$FlowKt__ShareKt = configureSharing$FlowKt__ShareKt(iu5Var, 1);
        ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
        launchSharingDeferred$FlowKt__ShareKt(r13Var, lreVarConfigureSharing$FlowKt__ShareKt.d, lreVarConfigureSharing$FlowKt__ShareKt.a, ff2VarCompletableDeferred$default);
        return ff2VarCompletableDeferred$default.await(uy2Var);
    }
}
