package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class ks1<T, R> extends is1<T, R> {

    @dza
    public final an6<dv5<? super R>, T, uy2<? super u1h>, Object> e;

    @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ ks1<T, R> c;
        public final /* synthetic */ dv5<R> d;

        /* JADX INFO: renamed from: ks1$a$a, reason: collision with other inner class name */
        public static final class C0474a<T> implements dv5 {
            public final /* synthetic */ gdd.h<s68> a;
            public final /* synthetic */ r13 b;
            public final /* synthetic */ ks1<T, R> c;
            public final /* synthetic */ dv5<R> d;

            /* JADX INFO: renamed from: ks1$a$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0475a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ ks1<T, R> b;
                public final /* synthetic */ dv5<R> c;
                public final /* synthetic */ T d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0475a(ks1<T, R> ks1Var, dv5<? super R> dv5Var, T t, uy2<? super C0475a> uy2Var) {
                    super(2, uy2Var);
                    this.b = ks1Var;
                    this.c = dv5Var;
                    this.d = t;
                }

                @Override // defpackage.wo0
                public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                    return new C0475a(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                    return ((C0475a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        an6 an6Var = this.b.e;
                        dv5<R> dv5Var = this.c;
                        T t = this.d;
                        this.a = 1;
                        if (an6Var.invoke(dv5Var, t, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: ks1$a$a$b */
            @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {26}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
            public static final class b extends xy2 {
                public Object a;
                public Object b;
                public Object c;
                public /* synthetic */ Object d;
                public final /* synthetic */ C0474a<T> e;
                public int f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0474a<? super T> c0474a, uy2<? super b> uy2Var) {
                    super(uy2Var);
                    this.e = c0474a;
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.d = obj;
                    this.f |= Integer.MIN_VALUE;
                    return this.e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0474a(gdd.h<s68> hVar, r13 r13Var, ks1<T, R> ks1Var, dv5<? super R> dv5Var) {
                this.a = hVar;
                this.b = r13Var;
                this.c = ks1Var;
                this.d = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                b bVar;
                C0474a<T> c0474a;
                if (uy2Var instanceof b) {
                    bVar = (b) uy2Var;
                    int i = bVar.f;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        bVar.f = i - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, uy2Var);
                    }
                } else {
                    bVar = new b(this, uy2Var);
                }
                Object obj = bVar.d;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = bVar.f;
                if (i2 == 0) {
                    opd.throwOnFailure(obj);
                    s68 s68Var = this.a.a;
                    if (s68Var != null) {
                        s68Var.cancel((CancellationException) new qw1());
                        bVar.a = this;
                        bVar.b = t;
                        bVar.c = s68Var;
                        bVar.f = 1;
                        if (s68Var.join(bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c0474a = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t = (T) bVar.b;
                    c0474a = (C0474a) bVar.a;
                    opd.throwOnFailure(obj);
                }
                c0474a.a.a = (T) of1.launch$default(c0474a.b, null, v13.UNDISPATCHED, new C0475a(c0474a.c, c0474a.d, t, null), 1, null);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ks1<T, R> ks1Var, dv5<? super R> dv5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = ks1Var;
            this.d = dv5Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to ks1$a for r7v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r7.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                defpackage.opd.throwOnFailure(r8)
                java.lang.Object r8 = r7.b
                r13 r8 = (defpackage.r13) r8
                gdd$h r1 = new gdd$h
                r1.<init>()
                ks1<T, R> r3 = r7.c
                iu5<S> r4 = r3.d
                ks1$a$a r5 = new ks1$a$a
                dv5<R> r6 = r7.d
                r5.<init>(r1, r8, r3, r6)
                r7.a = r2
                java.lang.Object r8 = r4.collect(r5, r7)
                if (r8 != r0) goto L37
                return r0
            L37:
                u1h r8 = defpackage.u1h.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ks1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ ks1(an6 an6Var, iu5 iu5Var, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(an6Var, iu5Var, (i2 & 4) != 0 ? tr4.a : y03Var, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? pe1.SUSPEND : pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public es1<R> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new ks1(this.e, this.d, y03Var, i, pe1Var);
    }

    @Override // defpackage.is1
    @k1b
    public Object g(@dza dv5<? super R> dv5Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(this, dv5Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ks1(@dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza iu5<? extends T> iu5Var, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(iu5Var, y03Var, i, pe1Var);
        this.e = an6Var;
    }
}
