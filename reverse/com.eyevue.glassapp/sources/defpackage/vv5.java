package defpackage;

import androidx.lifecycle.x;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n1#2:408\n*E\n"})
public final /* synthetic */ class vv5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n14#2:408\n14#2:410\n1#3:409\n54#4,5:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n212#1:408\n215#1:410\n222#1:411,5\n*E\n"})
    @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {uq9.E1, 415}, m = "invokeSuspend", n = {"downstream", x.g, "lastValue", "timeoutMillis", "downstream", x.g, "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    public static final class a<T> extends yrf implements an6<r13, dv5<? super T>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ gm6<T, Long> f;
        public final /* synthetic */ iu5<T> m;

        /* JADX INFO: renamed from: vv5$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n*L\n226#1:408\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", i = {}, l = {rb2.h}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0747a extends yrf implements gm6<uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ dv5<T> b;
            public final /* synthetic */ gdd.h<Object> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0747a(dv5<? super T> dv5Var, gdd.h<Object> hVar, uy2<? super C0747a> uy2Var) {
                super(1, uy2Var);
                this.b = dv5Var;
                this.c = hVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(uy2<?> uy2Var) {
                return new C0747a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.gm6
            public final Object invoke(uy2<? super u1h> uy2Var) {
                return ((C0747a) create(uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5<T> dv5Var = this.b;
                    usf usfVar = d1b.a;
                    T t = this.c.a;
                    if (t == usfVar) {
                        t = null;
                    }
                    this.a = 1;
                    if (dv5Var.emit(t, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                this.c.a = null;
                return u1h.a;
            }
        }

        @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n529#2,2:408\n544#2:410\n545#2:413\n1#3:411\n14#4:412\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n*L\n232#1:408,2\n233#1:410\n233#1:413\n236#1:412\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {236}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
        public static final class b extends yrf implements wm6<ts1<? extends Object>, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ gdd.h<Object> d;
            public final /* synthetic */ dv5<T> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(gdd.h<Object> hVar, dv5<? super T> dv5Var, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.d = hVar;
                this.e = dv5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                b bVar = new b(this.d, this.e, uy2Var);
                bVar.c = obj;
                return bVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(ts1<? extends Object> ts1Var, uy2<? super u1h> uy2Var) {
                return m4970invokeWpGqRn0(ts1Var.m4523unboximpl(), uy2Var);
            }

            /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
            public final Object m4970invokeWpGqRn0(Object obj, uy2<? super u1h> uy2Var) {
                return ((b) create(ts1.m4511boximpl(obj), uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference failed for: r7v6, types: [T, usf] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to vv5$a$b for r6v1 'this'  uy2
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
                    int r1 = r6.b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r6.a
                    gdd$h r0 = (gdd.h) r0
                    defpackage.opd.throwOnFailure(r7)
                    goto L4f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    defpackage.opd.throwOnFailure(r7)
                    java.lang.Object r7 = r6.c
                    ts1 r7 = (defpackage.ts1) r7
                    java.lang.Object r7 = r7.m4523unboximpl()
                    gdd$h<java.lang.Object> r1 = r6.d
                    boolean r3 = r7 instanceof ts1.c
                    if (r3 != 0) goto L2e
                    r1.a = r7
                L2e:
                    dv5<T> r4 = r6.e
                    if (r3 == 0) goto L56
                    java.lang.Throwable r3 = defpackage.ts1.m4515exceptionOrNullimpl(r7)
                    if (r3 != 0) goto L55
                    T r3 = r1.a
                    if (r3 == 0) goto L50
                    usf r5 = defpackage.d1b.a
                    if (r3 != r5) goto L41
                    r3 = 0
                L41:
                    r6.c = r7
                    r6.a = r1
                    r6.b = r2
                    java.lang.Object r7 = r4.emit(r3, r6)
                    if (r7 != r0) goto L4e
                    return r0
                L4e:
                    r0 = r1
                L4f:
                    r1 = r0
                L50:
                    usf r7 = defpackage.d1b.c
                    r1.a = r7
                    goto L56
                L55:
                    throw r3
                L56:
                    u1h r7 = defpackage.u1h.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: vv5.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", i = {}, l = {qm2.m}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<yvc<? super Object>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ iu5<T> c;

            /* JADX INFO: renamed from: vv5$a$c$a, reason: collision with other inner class name */
            public static final class C0748a<T> implements dv5 {
                public final /* synthetic */ yvc<Object> a;

                /* JADX INFO: renamed from: vv5$a$c$a$a, reason: collision with other inner class name */
                @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", i = {}, l = {qm2.m}, m = "emit", n = {}, s = {})
                public static final class C0749a extends xy2 {
                    public /* synthetic */ Object a;
                    public final /* synthetic */ C0748a<T> b;
                    public int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0749a(C0748a<? super T> c0748a, uy2<? super C0749a> uy2Var) {
                        super(uy2Var);
                        this.b = c0748a;
                    }

                    @Override // defpackage.wo0
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= Integer.MIN_VALUE;
                        return this.b.emit(null, this);
                    }
                }

                public C0748a(yvc<Object> yvcVar) {
                    this.a = yvcVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
                @Override // defpackage.dv5
                public final Object emit(T t, uy2<? super u1h> uy2Var) {
                    C0749a c0749a;
                    if (uy2Var instanceof C0749a) {
                        c0749a = (C0749a) uy2Var;
                        int i = c0749a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0749a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0749a = new C0749a(this, uy2Var);
                        }
                    } else {
                        c0749a = new C0749a(this, uy2Var);
                    }
                    Object obj = c0749a.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0749a.c;
                    if (i2 == 0) {
                        opd.throwOnFailure(obj);
                        yvc<Object> yvcVar = this.a;
                        if (t == null) {
                            t = (T) d1b.a;
                        }
                        c0749a.c = 1;
                        if (yvcVar.send(t, c0749a) == coroutine_suspended) {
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
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(iu5<? extends T> iu5Var, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.c = iu5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                c cVar = new c(this.c, uy2Var);
                cVar.b = obj;
                return cVar;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
                return ((c) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    yvc yvcVar = (yvc) this.b;
                    iu5<T> iu5Var = this.c;
                    C0748a c0748a = new C0748a(yvcVar);
                    this.a = 1;
                    if (iu5Var.collect(c0748a, this) == coroutine_suspended) {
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

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(yvc<? super Object> yvcVar, uy2<? super u1h> uy2Var) {
                return invoke2((yvc<Object>) yvcVar, uy2Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super T, Long> gm6Var, iu5<? extends T> iu5Var, uy2<? super a> uy2Var) {
            super(3, uy2Var);
            this.f = gm6Var;
            this.m = iu5Var;
        }

        @Override // defpackage.an6
        public final Object invoke(r13 r13Var, dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar = new a(this.f, this.m, uy2Var);
            aVar.d = r13Var;
            aVar.e = dv5Var;
            return aVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0066  */
        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0075  */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:38:0x00e4 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:38:0x00e4
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vv5.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", i = {0, 1, 2}, l = {307, 309, 310}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    public static final class b extends yrf implements wm6<yvc<? super u1h>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = j;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super u1h> yvcVar, uy2<? super u1h> uy2Var) {
            return ((b) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x005c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:15:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x005c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r7.a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L22
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.b
                yvc r1 = (defpackage.yvc) r1
                defpackage.opd.throwOnFailure(r8)
                goto L50
            L22:
                java.lang.Object r1 = r7.b
                yvc r1 = (defpackage.yvc) r1
                defpackage.opd.throwOnFailure(r8)
                goto L3f
            L2a:
                defpackage.opd.throwOnFailure(r8)
                java.lang.Object r8 = r7.b
                r1 = r8
                yvc r1 = (defpackage.yvc) r1
                long r5 = r7.c
                r7.b = r1
                r7.a = r4
                java.lang.Object r8 = defpackage.qw3.delay(r5, r7)
                if (r8 != r0) goto L3f
                return r0
            L3f:
                pfe r8 = r1.getChannel()
                u1h r4 = defpackage.u1h.a
                r7.b = r1
                r7.a = r3
                java.lang.Object r8 = r8.send(r4, r7)
                if (r8 != r0) goto L50
                return r0
            L50:
                long r4 = r7.c
                r7.b = r1
                r7.a = r2
                java.lang.Object r8 = defpackage.qw3.delay(r4, r7)
                if (r8 != r0) goto L3f
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vv5.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n54#2,5:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n278#1:408,5\n*E\n"})
    @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {412}, m = "invokeSuspend", n = {"downstream", x.g, "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class c<T> extends yrf implements an6<r13, dv5<? super T>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ long f;
        public final /* synthetic */ iu5<T> m;

        @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n529#2,2:408\n544#2:410\n545#2:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n*L\n281#1:408,2\n282#1:410\n282#1:412\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<ts1<? extends Object>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ gdd.h<Object> c;
            public final /* synthetic */ bad<u1h> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gdd.h<Object> hVar, bad<u1h> badVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = hVar;
                this.d = badVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(ts1<? extends Object> ts1Var, uy2<? super u1h> uy2Var) {
                return m4971invokeWpGqRn0(ts1Var.m4523unboximpl(), uy2Var);
            }

            /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
            public final Object m4971invokeWpGqRn0(Object obj, uy2<? super u1h> uy2Var) {
                return ((a) create(ts1.m4511boximpl(obj), uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) throws Throwable {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                T t = (T) ((ts1) this.b).m4523unboximpl();
                gdd.h<Object> hVar = this.c;
                boolean z = t instanceof ts1.c;
                if (!z) {
                    hVar.a = t;
                }
                bad<u1h> badVar = this.d;
                if (z) {
                    Throwable thM4515exceptionOrNullimpl = ts1.m4515exceptionOrNullimpl(t);
                    if (thM4515exceptionOrNullimpl != null) {
                        throw thM4515exceptionOrNullimpl;
                    }
                    badVar.cancel((CancellationException) new qw1());
                    hVar.a = (T) d1b.c;
                }
                return u1h.a;
            }
        }

        @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n*L\n293#1:408\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<u1h, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ gdd.h<Object> b;
            public final /* synthetic */ dv5<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(gdd.h<Object> hVar, dv5<? super T> dv5Var, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = hVar;
                this.c = dv5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(u1h u1hVar, uy2<? super u1h> uy2Var) {
                return ((b) create(u1hVar, uy2Var)).invokeSuspend(u1h.a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to vv5$c$b for r5v1 'this'  uy2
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
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r6)
                    goto L36
                Lf:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L17:
                    defpackage.opd.throwOnFailure(r6)
                    gdd$h<java.lang.Object> r6 = r5.b
                    T r1 = r6.a
                    if (r1 != 0) goto L23
                    u1h r6 = defpackage.u1h.a
                    return r6
                L23:
                    r3 = 0
                    r6.a = r3
                    dv5<T> r6 = r5.c
                    usf r4 = defpackage.d1b.a
                    if (r1 != r4) goto L2d
                    r1 = r3
                L2d:
                    r5.a = r2
                    java.lang.Object r6 = r6.emit(r1, r5)
                    if (r6 != r0) goto L36
                    return r0
                L36:
                    u1h r6 = defpackage.u1h.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: vv5.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: vv5$c$c, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0750c extends yrf implements wm6<yvc<? super Object>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ iu5<T> c;

            /* JADX INFO: renamed from: vv5$c$c$a */
            public static final class a<T> implements dv5 {
                public final /* synthetic */ yvc<Object> a;

                /* JADX INFO: renamed from: vv5$c$c$a$a, reason: collision with other inner class name */
                @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", i = {}, l = {273}, m = "emit", n = {}, s = {})
                public static final class C0751a extends xy2 {
                    public /* synthetic */ Object a;
                    public final /* synthetic */ a<T> b;
                    public int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0751a(a<? super T> aVar, uy2<? super C0751a> uy2Var) {
                        super(uy2Var);
                        this.b = aVar;
                    }

                    @Override // defpackage.wo0
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= Integer.MIN_VALUE;
                        return this.b.emit(null, this);
                    }
                }

                public a(yvc<Object> yvcVar) {
                    this.a = yvcVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
                @Override // defpackage.dv5
                public final Object emit(T t, uy2<? super u1h> uy2Var) {
                    C0751a c0751a;
                    if (uy2Var instanceof C0751a) {
                        c0751a = (C0751a) uy2Var;
                        int i = c0751a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0751a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0751a = new C0751a(this, uy2Var);
                        }
                    } else {
                        c0751a = new C0751a(this, uy2Var);
                    }
                    Object obj = c0751a.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0751a.c;
                    if (i2 == 0) {
                        opd.throwOnFailure(obj);
                        yvc<Object> yvcVar = this.a;
                        if (t == null) {
                            t = (T) d1b.a;
                        }
                        c0751a.c = 1;
                        if (yvcVar.send(t, c0751a) == coroutine_suspended) {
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
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0750c(iu5<? extends T> iu5Var, uy2<? super C0750c> uy2Var) {
                super(2, uy2Var);
                this.c = iu5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                C0750c c0750c = new C0750c(this.c, uy2Var);
                c0750c.b = obj;
                return c0750c;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
                return ((C0750c) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    yvc yvcVar = (yvc) this.b;
                    iu5<T> iu5Var = this.c;
                    a aVar = new a(yvcVar);
                    this.a = 1;
                    if (iu5Var.collect(aVar, this) == coroutine_suspended) {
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

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(yvc<? super Object> yvcVar, uy2<? super u1h> uy2Var) {
                return invoke2((yvc<Object>) yvcVar, uy2Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(long j, iu5<? extends T> iu5Var, uy2<? super c> uy2Var) {
            super(3, uy2Var);
            this.f = j;
            this.m = iu5Var;
        }

        @Override // defpackage.an6
        public final Object invoke(r13 r13Var, dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            c cVar = new c(this.f, this.m, uy2Var);
            cVar.d = r13Var;
            cVar.e = dv5Var;
            return cVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            dv5 dv5Var;
            bad<u1h> badVarFixedPeriodTicker;
            bad badVar;
            gdd.h hVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.d;
                dv5 dv5Var2 = (dv5) this.e;
                bad badVarProduce$default = uvc.produce$default(r13Var, null, -1, new C0750c(this.m, null), 1, null);
                gdd.h hVar2 = new gdd.h();
                dv5Var = dv5Var2;
                badVarFixedPeriodTicker = mv5.fixedPeriodTicker(r13Var, this.f);
                badVar = badVarProduce$default;
                hVar = hVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                badVarFixedPeriodTicker = (bad) this.b;
                hVar = (gdd.h) this.a;
                badVar = (bad) this.e;
                dv5Var = (dv5) this.d;
                opd.throwOnFailure(obj);
            }
            while (hVar.a != d1b.c) {
                nce nceVar = new nce(getContext());
                nceVar.invoke(badVar.getOnReceiveCatching(), new a(hVar, badVarFixedPeriodTicker, null));
                nceVar.invoke(badVarFixedPeriodTicker.getOnReceive(), new b(hVar, dv5Var, null));
                this.d = dv5Var;
                this.e = badVar;
                this.a = hVar;
                this.b = badVarFixedPeriodTicker;
                this.c = 1;
                if (nceVar.doSelect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n+ 2 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 3 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n27#2:408\n28#2:414\n54#3,5:409\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n*L\n392#1:408\n392#1:414\n392#1:409,5\n*E\n"})
    @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", i = {0, 0}, l = {413}, m = "invokeSuspend", n = {"downStream", x.g}, s = {"L$0", "L$1"})
    public static final class d<T> extends yrf implements an6<r13, dv5<? super T>, uy2<? super u1h>, Object> {
        public long a;
        public int b;
        public /* synthetic */ Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ long e;
        public final /* synthetic */ iu5<T> f;

        @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n529#2,2:408\n562#2:410\n563#2:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n*L\n394#1:408,2\n396#1:410\n396#1:412\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", i = {0}, l = {395}, m = "invokeSuspend", n = {"$this$onSuccess_u2dWpGqRn0$iv"}, s = {"L$0"})
        public static final class a extends yrf implements wm6<ts1<? extends T>, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ dv5<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(dv5<? super T> dv5Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = dv5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(Object obj, uy2<? super Boolean> uy2Var) {
                return m4972invokeWpGqRn0(((ts1) obj).m4523unboximpl(), uy2Var);
            }

            /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
            public final Object m4972invokeWpGqRn0(Object obj, uy2<? super Boolean> uy2Var) {
                return ((a) create(ts1.m4511boximpl(obj), uy2Var)).invokeSuspend(u1h.a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to vv5$d$a for r4v1 'this'  uy2
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r0 = r4.b
                    defpackage.opd.throwOnFailure(r5)
                    goto L36
                L11:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L19:
                    defpackage.opd.throwOnFailure(r5)
                    java.lang.Object r5 = r4.b
                    ts1 r5 = (defpackage.ts1) r5
                    java.lang.Object r5 = r5.m4523unboximpl()
                    dv5<T> r1 = r4.c
                    boolean r3 = r5 instanceof ts1.c
                    if (r3 != 0) goto L37
                    r4.b = r5
                    r4.a = r2
                    java.lang.Object r1 = r1.emit(r5, r4)
                    if (r1 != r0) goto L35
                    return r0
                L35:
                    r0 = r5
                L36:
                    r5 = r0
                L37:
                    boolean r0 = r5 instanceof ts1.a
                    if (r0 == 0) goto L49
                    java.lang.Throwable r5 = defpackage.ts1.m4515exceptionOrNullimpl(r5)
                    if (r5 != 0) goto L48
                    r5 = 0
                    java.lang.Boolean r5 = defpackage.fb1.boxBoolean(r5)
                    return r5
                L48:
                    throw r5
                L49:
                    java.lang.Boolean r5 = defpackage.fb1.boxBoolean(r2)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: vv5.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @si3(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements gm6<uy2<?>, Object> {
            public int a;
            public final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, uy2<? super b> uy2Var) {
                super(1, uy2Var);
                this.b = j;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(uy2<?> uy2Var) {
                return new b(this.b, uy2Var);
            }

            @Override // defpackage.gm6
            public final Object invoke(uy2<?> uy2Var) {
                return ((b) create(uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                throw new kcg("Timed out waiting for " + ((Object) dl4.m1399toStringimpl(this.b)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(long j, iu5<? extends T> iu5Var, uy2<? super d> uy2Var) {
            super(3, uy2Var);
            this.e = j;
            this.f = iu5Var;
        }

        @Override // defpackage.an6
        public final Object invoke(r13 r13Var, dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            d dVar = new d(this.e, this.f, uy2Var);
            dVar.c = r13Var;
            dVar.d = dv5Var;
            return dVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0074 -> B:14:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r9.b
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                long r4 = r9.a
                java.lang.Object r1 = r9.d
                bad r1 = (defpackage.bad) r1
                java.lang.Object r6 = r9.c
                dv5 r6 = (defpackage.dv5) r6
                defpackage.opd.throwOnFailure(r10)
                goto L77
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L22:
                defpackage.opd.throwOnFailure(r10)
                java.lang.Object r10 = r9.c
                r13 r10 = (defpackage.r13) r10
                java.lang.Object r1 = r9.d
                dv5 r1 = (defpackage.dv5) r1
                long r4 = r9.e
                dl4$a r6 = defpackage.dl4.b
                long r6 = r6.m1450getZEROUwyO8pc()
                int r4 = defpackage.dl4.m1358compareToLRDsOJo(r4, r6)
                if (r4 <= 0) goto L82
                iu5<T> r4 = r9.f
                r5 = 0
                r6 = 2
                iu5 r4 = defpackage.mv5.buffer$default(r4, r5, r3, r6, r3)
                bad r10 = defpackage.mv5.produceIn(r4, r10)
                long r4 = r9.e
                r6 = r1
                r1 = r10
            L4b:
                nce r10 = new nce
                y03 r7 = r9.getContext()
                r10.<init>(r7)
                ice r7 = r1.getOnReceiveCatching()
                vv5$d$a r8 = new vv5$d$a
                r8.<init>(r6, r3)
                r10.invoke(r7, r8)
                vv5$d$b r7 = new vv5$d$b
                r7.<init>(r4, r3)
                defpackage.znb.m5658onTimeout8Mi8wO0(r10, r4, r7)
                r9.c = r6
                r9.d = r1
                r9.a = r4
                r9.b = r2
                java.lang.Object r10 = r10.doSelect(r9)
                if (r10 != r0) goto L77
                return r0
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L4b
                u1h r10 = defpackage.u1h.a
                return r10
            L82:
                kcg r10 = new kcg
                java.lang.String r0 = "Timed out immediately"
                r10.<init>(r0)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: vv5.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @nw5
    @dza
    public static final <T> iu5<T> debounce(@dza iu5<? extends T> iu5Var, final long j) {
        if (j >= 0) {
            return j == 0 ? iu5Var : debounceInternal$FlowKt__DelayKt(iu5Var, new gm6() { // from class: uv5
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return Long.valueOf(vv5.debounce$lambda$1$FlowKt__DelayKt(j, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long debounce$lambda$1$FlowKt__DelayKt(long j, Object obj) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long debounce$lambda$2$FlowKt__DelayKt(gm6 gm6Var, Object obj) {
        return qw3.m4012toDelayMillisLRDsOJo(((dl4) gm6Var.invoke(obj)).m1405unboximpl());
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m4966debounceHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return mv5.debounce(iu5Var, qw3.m4012toDelayMillisLRDsOJo(j));
    }

    @ysb
    @nw5
    @dza
    @fb8(name = "debounceDuration")
    public static final <T> iu5<T> debounceDuration(@dza iu5<? extends T> iu5Var, @dza final gm6<? super T, dl4> gm6Var) {
        return debounceInternal$FlowKt__DelayKt(iu5Var, new gm6() { // from class: tv5
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return Long.valueOf(vv5.debounce$lambda$2$FlowKt__DelayKt(gm6Var, obj));
            }
        });
    }

    private static final <T> iu5<T> debounceInternal$FlowKt__DelayKt(iu5<? extends T> iu5Var, gm6<? super T, Long> gm6Var) {
        return jv5.scopedFlow(new a(gm6Var, iu5Var, null));
    }

    @dza
    public static final bad<u1h> fixedPeriodTicker(@dza r13 r13Var, long j) {
        return uvc.produce$default(r13Var, null, 0, new b(j, null), 1, null);
    }

    @nw5
    @dza
    public static final <T> iu5<T> sample(@dza iu5<? extends T> iu5Var, long j) {
        if (j > 0) {
            return jv5.scopedFlow(new c(j, iu5Var, null));
        }
        throw new IllegalArgumentException("Sample period should be positive");
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m4967sampleHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return mv5.sample(iu5Var, qw3.m4012toDelayMillisLRDsOJo(j));
    }

    @nw5
    @dza
    /* JADX INFO: renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> iu5<T> m4968timeoutHG0u8IE(@dza iu5<? extends T> iu5Var, long j) {
        return m4969timeoutInternalHG0u8IE$FlowKt__DelayKt(iu5Var, j);
    }

    /* JADX INFO: renamed from: timeoutInternal-HG0u8IE$FlowKt__DelayKt, reason: not valid java name */
    private static final <T> iu5<T> m4969timeoutInternalHG0u8IE$FlowKt__DelayKt(iu5<? extends T> iu5Var, long j) {
        return jv5.scopedFlow(new d(j, iu5Var, null));
    }

    @ysb
    @nw5
    @dza
    public static final <T> iu5<T> debounce(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, Long> gm6Var) {
        return debounceInternal$FlowKt__DelayKt(iu5Var, gm6Var);
    }
}
