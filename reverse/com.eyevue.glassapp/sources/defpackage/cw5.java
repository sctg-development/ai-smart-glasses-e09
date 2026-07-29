package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n49#2:215\n51#2:219\n49#2:220\n51#2:224\n46#3:216\n51#3:218\n46#3:221\n51#3:223\n105#4:217\n105#4:222\n105#4:225\n1#5:226\n*S KotlinDebug\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n43#1:215\n43#1:219\n70#1:220\n70#1:224\n43#1:216\n43#1:218\n70#1:221\n70#1:223\n43#1:217\n70#1:222\n78#1:225\n*E\n"})
public final /* synthetic */ class cw5 {
    public static final int a = avf.systemProp(mv5.a, 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a<R> implements iu5<iu5<? extends R>> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        /* JADX INFO: renamed from: cw5$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n50#2:50\n*E\n"})
        public static final class C0308a<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            /* JADX INFO: renamed from: cw5$a$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2", f = "Merge.kt", i = {}, l = {50, 50}, m = "emit", n = {}, s = {})
            public static final class C0309a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;

                public C0309a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return C0308a.this.emit(null, this);
                }
            }

            public C0308a(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                C0309a c0309a;
                dv5 dv5Var;
                if (uy2Var instanceof C0309a) {
                    c0309a = (C0309a) uy2Var;
                    int i = c0309a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0309a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0309a = new C0309a(uy2Var);
                    }
                } else {
                    c0309a = new C0309a(uy2Var);
                }
                Object obj2 = c0309a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0309a.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) c0309a.c;
                        opd.throwOnFailure(obj2);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj2);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                c0309a.c = dv5Var3;
                c0309a.b = 1;
                Object objInvoke = wm6Var.invoke(obj, c0309a);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = objInvoke;
                dv5Var = dv5Var3;
                c0309a.c = null;
                c0309a.b = 2;
                if (dv5Var.emit(obj2, c0309a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public a(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new C0308a(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", i = {}, l = {u0d.w, u0d.w}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<R, T> extends yrf implements an6<dv5<? super R>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6<T, uy2<? super iu5<? extends R>>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var, uy2<? super b> uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T t, uy2<? super u1h> uy2Var) {
            b bVar = new b(this.d, uy2Var);
            bVar.b = dv5Var;
            bVar.c = t;
            return bVar.invokeSuspend(u1h.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to cw5$b<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.opd.throwOnFailure(r6)
                goto L47
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.b
                dv5 r1 = (defpackage.dv5) r1
                defpackage.opd.throwOnFailure(r6)
                goto L39
            L22:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r1 = r6
                dv5 r1 = (defpackage.dv5) r1
                java.lang.Object r6 = r5.c
                wm6<T, uy2<? super iu5<? extends R>>, java.lang.Object> r4 = r5.d
                r5.b = r1
                r5.a = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                iu5 r6 = (defpackage.iu5) r6
                r3 = 0
                r5.b = r3
                r5.a = r2
                java.lang.Object r6 = defpackage.mv5.emitAll(r1, r6, r5)
                if (r6 != r0) goto L47
                return r0
            L47:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: cw5.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to cw5$b<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.b
                dv5 r3 = (defpackage.dv5) r3
                java.lang.Object r0 = r2.c
                wm6<T, uy2<? super iu5<? extends R>>, java.lang.Object> r1 = r2.d
                java.lang.Object r0 = r1.invoke(r0, r2)
                iu5 r0 = (defpackage.iu5) r0
                r1 = 0
                defpackage.wp7.mark(r1)
                defpackage.mv5.emitAll(r3, r0, r2)
                r3 = 1
                defpackage.wp7.mark(r3)
                u1h r3 = defpackage.u1h.a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: cw5.b.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c<R> implements iu5<iu5<? extends R>> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n50#2:50\n*E\n"})
        public static final class a<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            /* JADX INFO: renamed from: cw5$c$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2", f = "Merge.kt", i = {}, l = {50, 50}, m = "emit", n = {}, s = {})
            public static final class C0310a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;

                public C0310a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                C0310a c0310a;
                dv5 dv5Var;
                if (uy2Var instanceof C0310a) {
                    c0310a = (C0310a) uy2Var;
                    int i = c0310a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0310a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0310a = new C0310a(uy2Var);
                    }
                } else {
                    c0310a = new C0310a(uy2Var);
                }
                Object obj2 = c0310a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0310a.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) c0310a.c;
                        opd.throwOnFailure(obj2);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj2);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                c0310a.c = dv5Var3;
                c0310a.b = 1;
                Object objInvoke = wm6Var.invoke(obj, c0310a);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = objInvoke;
                dv5Var = dv5Var3;
                c0310a.c = null;
                c0310a.b = 2;
                if (dv5Var.emit(obj2, c0310a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public c(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new a(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,108:1\n79#2,2:109\n*E\n"})
    public static final class d<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;

        public d(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCollect = this.a.collect(new e(dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    public static final class e<T> implements dv5 {
        public final /* synthetic */ dv5<T> a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$1$1", f = "Merge.kt", i = {}, l = {79}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ e<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(e<? super T> eVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.b = eVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit((iu5) null, (uy2<? super u1h>) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(dv5<? super T> dv5Var) {
            this.a = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object emit(iu5<? extends T> iu5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.c = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                dv5<T> dv5Var = this.a;
                aVar.c = 1;
                if (mv5.emitAll(dv5Var, iu5Var, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }

        @Override // defpackage.dv5
        public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
            return emit((iu5) obj, (uy2<? super u1h>) uy2Var);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", i = {}, l = {213, 213}, m = "invokeSuspend", n = {}, s = {})
    public static final class f<R, T> extends yrf implements an6<dv5<? super R>, T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6<T, uy2<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super f> uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T t, uy2<? super u1h> uy2Var) {
            f fVar = new f(this.d, uy2Var);
            fVar.b = dv5Var;
            fVar.c = t;
            return fVar.invokeSuspend(u1h.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to cw5$f<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.opd.throwOnFailure(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.b
                dv5 r1 = (defpackage.dv5) r1
                defpackage.opd.throwOnFailure(r6)
                goto L39
            L22:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r1 = r6
                dv5 r1 = (defpackage.dv5) r1
                java.lang.Object r6 = r5.c
                wm6<T, uy2<? super R>, java.lang.Object> r4 = r5.d
                r5.b = r1
                r5.a = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                r3 = 0
                r5.b = r3
                r5.a = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L45
                return r0
            L45:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: cw5.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapConcat(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return mv5.flattenConcat(new a(iu5Var, wm6Var));
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return mv5.transformLatest(iu5Var, new b(wm6Var, null));
    }

    @q55
    @dza
    public static final <T, R> iu5<R> flatMapMerge(@dza iu5<? extends T> iu5Var, int i, @dza wm6<? super T, ? super uy2<? super iu5<? extends R>>, ? extends Object> wm6Var) {
        return mv5.flattenMerge(new c(iu5Var, wm6Var), i);
    }

    public static /* synthetic */ iu5 flatMapMerge$default(iu5 iu5Var, int i, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = a;
        }
        return mv5.flatMapMerge(iu5Var, i, wm6Var);
    }

    @q55
    @dza
    public static final <T> iu5<T> flattenConcat(@dza iu5<? extends iu5<? extends T>> iu5Var) {
        return new d(iu5Var);
    }

    @q55
    @dza
    public static final <T> iu5<T> flattenMerge(@dza iu5<? extends iu5<? extends T>> iu5Var, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i).toString());
        }
        if (i == 1) {
            return mv5.flattenConcat(iu5Var);
        }
        return new hs1(iu5Var, i, null, 0, null, 28, null);
    }

    public static /* synthetic */ iu5 flattenMerge$default(iu5 iu5Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = a;
        }
        return mv5.flattenMerge(iu5Var, i);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return a;
    }

    @nw5
    public static /* synthetic */ void getDEFAULT_CONCURRENCY$annotations() {
    }

    @nw5
    public static /* synthetic */ void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
    }

    @q55
    @dza
    public static final <T, R> iu5<R> mapLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return mv5.transformLatest(iu5Var, new f(wm6Var, null));
    }

    @dza
    public static final <T> iu5<T> merge(@dza Iterable<? extends iu5<? extends T>> iterable) {
        return new ns1(iterable, null, 0, null, 14, null);
    }

    @q55
    @dza
    public static final <T, R> iu5<R> transformLatest(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return new ks1(an6Var, iu5Var, null, 0, null, 28, null);
    }

    @dza
    public static final <T> iu5<T> merge(@dza iu5<? extends T>... iu5VarArr) {
        return mv5.merge(a80.asIterable(iu5VarArr));
    }
}
