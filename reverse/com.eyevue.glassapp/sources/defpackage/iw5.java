package defpackage;

import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,328:1\n268#1,3:330\n268#1,3:333\n257#1:336\n259#1:338\n268#1,3:339\n257#1:342\n259#1:344\n268#1,3:345\n257#1:348\n259#1:350\n268#1,3:351\n105#2:329\n105#2:337\n105#2:343\n105#2:349\n105#2:354\n105#2:355\n105#2:358\n37#3,2:356\n37#3,2:359\n*S KotlinDebug\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n71#1:330,3\n99#1:333,3\n115#1:336\n115#1:338\n134#1:339,3\n152#1:342\n152#1:344\n173#1:345,3\n193#1:348\n193#1:350\n216#1:351,3\n28#1:329\n115#1:337\n152#1:343\n193#1:349\n233#1:354\n257#1:355\n284#1:358\n283#1:356,2\n302#1:359,2\n*E\n"})
public final /* synthetic */ class iw5 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n258#2,2:109\n*E\n"})
    public static final class a<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ en6 b;

        /* JADX INFO: renamed from: iw5$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,258:1\n116#2,5:259\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0433a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ en6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0433a(uy2 uy2Var, en6 en6Var) {
                super(3, uy2Var);
                this.d = en6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                C0433a c0433a = new C0433a(uy2Var, this.d);
                c0433a.b = dv5Var;
                c0433a.c = objArr;
                return c0433a.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                dv5 dv5Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                dv5Var = (dv5) this.b;
                Object[] objArr = (Object[]) this.c;
                en6 en6Var = this.d;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                this.b = dv5Var;
                this.a = 1;
                wp7.mark(6);
                obj = en6Var.invoke(obj2, obj3, obj4, this);
                wp7.mark(7);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.b = null;
                this.a = 2;
                if (dv5Var.emit(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public a(iu5[] iu5VarArr, en6 en6Var) {
            this.a = iu5VarArr;
            this.b = en6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCombineInternal = jb2.combineInternal(dv5Var, this.a, iw5.nullArrayFactory$FlowKt__ZipKt(), new C0433a(null, this.b), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n258#2,2:109\n*E\n"})
    public static final class b<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ hn6 b;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,258:1\n153#2,6:259\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ hn6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, hn6 hn6Var) {
                super(3, uy2Var);
                this.d = hn6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                dv5 dv5Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                dv5Var = (dv5) this.b;
                Object[] objArr = (Object[]) this.c;
                hn6 hn6Var = this.d;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                this.b = dv5Var;
                this.a = 1;
                wp7.mark(6);
                obj = hn6Var.invoke(obj2, obj3, obj4, obj5, this);
                wp7.mark(7);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.b = null;
                this.a = 2;
                if (dv5Var.emit(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public b(iu5[] iu5VarArr, hn6 hn6Var) {
            this.a = iu5VarArr;
            this.b = hn6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCombineInternal = jb2.combineInternal(dv5Var, this.a, iw5.nullArrayFactory$FlowKt__ZipKt(), new a(null, this.b), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n258#2,2:109\n*E\n"})
    public static final class c<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ kn6 b;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,258:1\n194#2,7:259\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", i = {}, l = {259, 258}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ kn6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, kn6 kn6Var) {
                super(3, uy2Var);
                this.d = kn6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                dv5 dv5Var;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i == 1) {
                        dv5Var = (dv5) this.b;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                dv5Var = (dv5) this.b;
                Object[] objArr = (Object[]) this.c;
                kn6 kn6Var = this.d;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                this.b = dv5Var;
                this.a = 1;
                wp7.mark(6);
                obj = kn6Var.invoke(obj2, obj3, obj4, obj5, obj6, this);
                wp7.mark(7);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.b = null;
                this.a = 2;
                if (dv5Var.emit(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public c(iu5[] iu5VarArr, kn6 kn6Var) {
            this.a = iu5VarArr;
            this.b = kn6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCombineInternal = jb2.combineInternal(dv5Var, this.a, iw5.nullArrayFactory$FlowKt__ZipKt(), new a(null, this.b), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n29#2,2:109\n*E\n"})
    public static final class d<R> implements iu5<R> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ iu5 b;
        public final /* synthetic */ an6 c;

        public d(iu5 iu5Var, iu5 iu5Var2, an6 an6Var) {
            this.a = iu5Var;
            this.b = iu5Var2;
            this.c = an6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCombineInternal = jb2.combineInternal(dv5Var, new iu5[]{this.a, this.b}, iw5.nullArrayFactory$FlowKt__ZipKt(), new g(this.c, null), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n234#2,2:109\n*E\n"})
    public static final class e<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ wm6 b;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return e.this.collect(null, this);
            }
        }

        public e(iu5[] iu5VarArr, wm6 wm6Var) {
            this.a = iu5VarArr;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            iu5[] iu5VarArr = this.a;
            t08.needClassReification();
            h hVar = new h(this.a);
            t08.needClassReification();
            Object objCombineInternal = jb2.combineInternal(dv5Var, iu5VarArr, hVar, new i(this.b, null), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5[] iu5VarArr = this.a;
            t08.needClassReification();
            h hVar = new h(this.a);
            t08.needClassReification();
            i iVar = new i(this.b, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, hVar, iVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n285#2,5:109\n*E\n"})
    public static final class f<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ wm6 b;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        public f(iu5[] iu5VarArr, wm6 wm6Var) {
            this.a = iu5VarArr;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            iu5[] iu5VarArr = this.a;
            t08.needClassReification();
            j jVar = new j(this.a);
            t08.needClassReification();
            Object objCombineInternal = jb2.combineInternal(dv5Var, iu5VarArr, jVar, new k(this.b, null), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5[] iu5VarArr = this.a;
            t08.needClassReification();
            j jVar = new j(this.a);
            t08.needClassReification();
            k kVar = new k(this.b, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, jVar, kVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", i = {}, l = {29, 29}, m = "invokeSuspend", n = {}, s = {})
    public static final class g<R> extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ an6<T1, T2, uy2<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var, uy2<? super g> uy2Var) {
            super(3, uy2Var);
            this.d = an6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
            g gVar = new g(this.d, uy2Var);
            gVar.b = dv5Var;
            gVar.c = objArr;
            return gVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to iw5$g<R> for r6v1 'this'  java.lang.Object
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.opd.throwOnFailure(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.b
                dv5 r1 = (defpackage.dv5) r1
                defpackage.opd.throwOnFailure(r7)
                goto L40
            L22:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.b
                r1 = r7
                dv5 r1 = (defpackage.dv5) r1
                java.lang.Object r7 = r6.c
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                an6<T1, T2, uy2<? super R>, java.lang.Object> r4 = r6.d
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.b = r1
                r6.a = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L40
                return r0
            L40:
                r3 = 0
                r6.b = r3
                r6.a = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L4c
                return r0
            L4c:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: iw5.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class h<T> implements dm6<T[]> {
        public final /* synthetic */ iu5<T>[] a;

        /* JADX WARN: Multi-variable type inference failed */
        public h(iu5<? extends T>[] iu5VarArr) {
            this.a = iu5VarArr;
        }

        @Override // defpackage.dm6
        public final T[] invoke() {
            int length = this.a.length;
            t08.reifiedOperationMarker(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$5$2", f = "Zip.kt", i = {}, l = {234, 234}, m = "invokeSuspend", n = {}, s = {})
    public static final class i<R, T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6<T[], uy2<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super i> uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
            t08.needClassReification();
            i iVar = new i(this.d, uy2Var);
            iVar.b = dv5Var;
            iVar.c = tArr;
            return iVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            dv5 dv5Var;
            dv5 dv5Var2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    dv5 dv5Var3 = (dv5) this.b;
                    opd.throwOnFailure(obj);
                    dv5Var2 = dv5Var3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            dv5Var = (dv5) this.b;
            Object[] objArr = (Object[]) this.c;
            wm6<T[], uy2<? super R>, Object> wm6Var = this.d;
            this.b = dv5Var;
            this.a = 1;
            obj = wm6Var.invoke(objArr, this);
            if (obj == coroutine_suspended) {
                dv5Var2 = dv5Var;
                return coroutine_suspended;
            }
            dv5Var2 = dv5Var;
            this.b = null;
            this.a = 2;
            if (dv5Var2.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            Object objInvoke = this.d.invoke((Object[]) this.c, this);
            wp7.mark(0);
            dv5Var.emit(objInvoke, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class j<T> implements dm6<T[]> {
        public final /* synthetic */ iu5<T>[] a;

        public j(iu5<T>[] iu5VarArr) {
            this.a = iu5VarArr;
        }

        @Override // defpackage.dm6
        public final T[] invoke() {
            int length = this.a.length;
            t08.reifiedOperationMarker(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$6$2", f = "Zip.kt", i = {}, l = {288, 288}, m = "invokeSuspend", n = {}, s = {})
    public static final class k<R, T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6<T[], uy2<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super k> uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
            t08.needClassReification();
            k kVar = new k(this.d, uy2Var);
            kVar.b = dv5Var;
            kVar.c = tArr;
            return kVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            dv5 dv5Var;
            dv5 dv5Var2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    dv5 dv5Var3 = (dv5) this.b;
                    opd.throwOnFailure(obj);
                    dv5Var2 = dv5Var3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            dv5Var = (dv5) this.b;
            Object[] objArr = (Object[]) this.c;
            wm6<T[], uy2<? super R>, Object> wm6Var = this.d;
            this.b = dv5Var;
            this.a = 1;
            obj = wm6Var.invoke(objArr, this);
            if (obj == coroutine_suspended) {
                dv5Var2 = dv5Var;
                return coroutine_suspended;
            }
            dv5Var2 = dv5Var;
            this.b = null;
            this.a = 2;
            if (dv5Var2.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            Object objInvoke = this.d.invoke((Object[]) this.c, this);
            wp7.mark(0);
            dv5Var.emit(objInvoke, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class l<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5[] c;
        public final /* synthetic */ en6 d;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,269:1\n72#2,5:270\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$1", f = "Zip.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ en6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, en6 en6Var) {
                super(3, uy2Var);
                this.d = en6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    en6 en6Var = this.d;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    this.a = 1;
                    wp7.mark(6);
                    Object objInvoke = en6Var.invoke(dv5Var, obj2, obj3, this);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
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
        public l(iu5[] iu5VarArr, uy2 uy2Var, en6 en6Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = en6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            l lVar = new l(this.c, uy2Var, this.d);
            lVar.b = obj;
            return lVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((l) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                a aVar = new a(null, this.d);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class m<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5[] c;
        public final /* synthetic */ en6 d;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,269:1\n100#2,5:270\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$1", f = "Zip.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ en6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, en6 en6Var) {
                super(3, uy2Var);
                this.d = en6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    en6 en6Var = this.d;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    this.a = 1;
                    wp7.mark(6);
                    Object objInvoke = en6Var.invoke(dv5Var, obj2, obj3, this);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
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
        public m(iu5[] iu5VarArr, uy2 uy2Var, en6 en6Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = en6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            m mVar = new m(this.c, uy2Var, this.d);
            mVar.b = obj;
            return mVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((m) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                a aVar = new a(null, this.d);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class n<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5[] c;
        public final /* synthetic */ hn6 d;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,269:1\n135#2,6:270\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$1", f = "Zip.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ hn6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, hn6 hn6Var) {
                super(3, uy2Var);
                this.d = hn6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    hn6 hn6Var = this.d;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    this.a = 1;
                    wp7.mark(6);
                    Object objInvoke = hn6Var.invoke(dv5Var, obj2, obj3, obj4, this);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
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
        public n(iu5[] iu5VarArr, uy2 uy2Var, hn6 hn6Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = hn6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            n nVar = new n(this.c, uy2Var, this.d);
            nVar.b = obj;
            return nVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((n) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                a aVar = new a(null, this.d);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class o<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5[] c;
        public final /* synthetic */ kn6 d;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,269:1\n174#2,7:270\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$1", f = "Zip.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ kn6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, kn6 kn6Var) {
                super(3, uy2Var);
                this.d = kn6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    kn6 kn6Var = this.d;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    this.a = 1;
                    wp7.mark(6);
                    Object objInvoke = kn6Var.invoke(dv5Var, obj2, obj3, obj4, obj5, this);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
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
        public o(iu5[] iu5VarArr, uy2 uy2Var, kn6 kn6Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = kn6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            o oVar = new o(this.c, uy2Var, this.d);
            oVar.b = obj;
            return oVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((o) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                a aVar = new a(null, this.d);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class p<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5[] c;
        public final /* synthetic */ nn6 d;

        @p9f({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,269:1\n217#2,8:270\n*E\n"})
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", f = "Zip.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements an6<dv5<? super R>, Object[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ nn6 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(uy2 uy2Var, nn6 nn6Var) {
                super(3, uy2Var);
                this.d = nn6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, Object[] objArr, uy2<? super u1h> uy2Var) {
                a aVar = new a(uy2Var, this.d);
                aVar.b = dv5Var;
                aVar.c = objArr;
                return aVar.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    nn6 nn6Var = this.d;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    Object obj6 = objArr[4];
                    this.a = 1;
                    wp7.mark(6);
                    Object objInvoke = nn6Var.invoke(dv5Var, obj2, obj3, obj4, obj5, obj6, this);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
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
        public p(iu5[] iu5VarArr, uy2 uy2Var, nn6 nn6Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = nn6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            p pVar = new p(this.c, uy2Var, this.d);
            pVar.b = obj;
            return pVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((p) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                a aVar = new a(null, this.d);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", f = "Zip.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    public static final class q<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T>[] c;
        public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        public static final class a<T> implements dm6<T[]> {
            public final /* synthetic */ iu5<T>[] a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(iu5<? extends T>[] iu5VarArr) {
                this.a = iu5VarArr;
            }

            @Override // defpackage.dm6
            public final T[] invoke() {
                int length = this.a.length;
                t08.reifiedOperationMarker(0, "T?");
                return (T[]) new Object[length];
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", f = "Zip.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
        public static final class b<T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super b> uy2Var) {
                super(3, uy2Var);
                this.d = an6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
                t08.needClassReification();
                b bVar = new b(this.d, uy2Var);
                bVar.b = dv5Var;
                bVar.c = tArr;
                return bVar.invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
                    dv5<? super R> dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    an6<dv5<? super R>, T[], uy2<? super u1h>, Object> an6Var = this.d;
                    this.b = null;
                    this.a = 1;
                    if (an6Var.invoke(dv5Var, objArr, this) == coroutine_suspended) {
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

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend$$forInline(Object obj) {
                this.d.invoke((dv5) this.b, (Object[]) this.c, this);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(iu5<? extends T>[] iu5VarArr, an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super q> uy2Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            q qVar = new q(this.c, this.d, uy2Var);
            qVar.b = obj;
            return qVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((q) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5<T>[] iu5VarArr = this.c;
                t08.needClassReification();
                a aVar = new a(this.c);
                t08.needClassReification();
                b bVar = new b(this.d, null);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, aVar, bVar, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            iu5<T>[] iu5VarArr = this.c;
            t08.needClassReification();
            a aVar = new a(this.c);
            t08.needClassReification();
            b bVar = new b(this.d, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, aVar, bVar, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
    public static final class r<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T>[] c;
        public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        public static final class a<T> implements dm6<T[]> {
            public final /* synthetic */ iu5<T>[] a;

            public a(iu5<T>[] iu5VarArr) {
                this.a = iu5VarArr;
            }

            @Override // defpackage.dm6
            public final T[] invoke() {
                int length = this.a.length;
                t08.reifiedOperationMarker(0, "T?");
                return (T[]) new Object[length];
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
        public static final class b<T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super b> uy2Var) {
                super(3, uy2Var);
                this.d = an6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
                t08.needClassReification();
                b bVar = new b(this.d, uy2Var);
                bVar.b = dv5Var;
                bVar.c = tArr;
                return bVar.invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
                    dv5<? super R> dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    an6<dv5<? super R>, T[], uy2<? super u1h>, Object> an6Var = this.d;
                    this.b = null;
                    this.a = 1;
                    if (an6Var.invoke(dv5Var, objArr, this) == coroutine_suspended) {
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

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend$$forInline(Object obj) {
                this.d.invoke((dv5) this.b, (Object[]) this.c, this);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(iu5<T>[] iu5VarArr, an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super r> uy2Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            r rVar = new r(this.c, this.d, uy2Var);
            rVar.b = obj;
            return rVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((r) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5<T>[] iu5VarArr = this.c;
                t08.needClassReification();
                a aVar = new a(this.c);
                t08.needClassReification();
                b bVar = new b(this.d, null);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, aVar, bVar, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            iu5<T>[] iu5VarArr = this.c;
            t08.needClassReification();
            a aVar = new a(this.c);
            t08.needClassReification();
            b bVar = new b(this.d, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, aVar, bVar, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class s<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T>[] c;
        public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1", f = "Zip.kt", i = {}, l = {MediaPlayer.Event.SeekableChanged}, m = "invokeSuspend", n = {}, s = {})
        public static final class a<T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super a> uy2Var) {
                super(3, uy2Var);
                this.d = an6Var;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
                t08.needClassReification();
                a aVar = new a(this.d, uy2Var);
                aVar.b = dv5Var;
                aVar.c = tArr;
                return aVar.invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
                    dv5<? super R> dv5Var = (dv5) this.b;
                    Object[] objArr = (Object[]) this.c;
                    an6<dv5<? super R>, T[], uy2<? super u1h>, Object> an6Var = this.d;
                    this.b = null;
                    this.a = 1;
                    if (an6Var.invoke(dv5Var, objArr, this) == coroutine_suspended) {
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

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend$$forInline(Object obj) {
                this.d.invoke((dv5) this.b, (Object[]) this.c, this);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(iu5<? extends T>[] iu5VarArr, an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super s> uy2Var) {
            super(2, uy2Var);
            this.c = iu5VarArr;
            this.d = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            s sVar = new s(this.c, this.d, uy2Var);
            sVar.b = obj;
            return sVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((s) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5 dv5Var = (dv5) this.b;
                iu5<T>[] iu5VarArr = this.c;
                dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
                t08.needClassReification();
                a aVar = new a(this.d, null);
                this.a = 1;
                if (jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            iu5<T>[] iu5VarArr = this.c;
            dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
            t08.needClassReification();
            a aVar = new a(this.d, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, aVar, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,108:1\n258#2,2:109\n*E\n"})
    public static final class t<R> implements iu5<R> {
        public final /* synthetic */ iu5[] a;
        public final /* synthetic */ wm6 b;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return t.this.collect(null, this);
            }
        }

        public t(iu5[] iu5VarArr, wm6 wm6Var) {
            this.a = iu5VarArr;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            iu5[] iu5VarArr = this.a;
            dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
            t08.needClassReification();
            Object objCombineInternal = jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, new u(this.b, null), uy2Var);
            return objCombineInternal == w08.getCOROUTINE_SUSPENDED() ? objCombineInternal : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5[] iu5VarArr = this.a;
            dm6 dm6VarNullArrayFactory$FlowKt__ZipKt = iw5.nullArrayFactory$FlowKt__ZipKt();
            t08.needClassReification();
            u uVar = new u(this.b, null);
            wp7.mark(0);
            jb2.combineInternal(dv5Var, iu5VarArr, dm6VarNullArrayFactory$FlowKt__ZipKt, uVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$1$1", f = "Zip.kt", i = {}, l = {258, 258}, m = "invokeSuspend", n = {}, s = {})
    public static final class u<R, T> extends yrf implements an6<dv5<? super R>, T[], uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ wm6<T[], uy2<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super u> uy2Var) {
            super(3, uy2Var);
            this.d = wm6Var;
        }

        @Override // defpackage.an6
        public final Object invoke(dv5<? super R> dv5Var, T[] tArr, uy2<? super u1h> uy2Var) {
            t08.needClassReification();
            u uVar = new u(this.d, uy2Var);
            uVar.b = dv5Var;
            uVar.c = tArr;
            return uVar.invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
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
            dv5 dv5Var;
            dv5 dv5Var2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    dv5 dv5Var3 = (dv5) this.b;
                    opd.throwOnFailure(obj);
                    dv5Var2 = dv5Var3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            dv5Var = (dv5) this.b;
            Object[] objArr = (Object[]) this.c;
            wm6<T[], uy2<? super R>, Object> wm6Var = this.d;
            this.b = dv5Var;
            this.a = 1;
            obj = wm6Var.invoke(objArr, this);
            if (obj == coroutine_suspended) {
                dv5Var2 = dv5Var;
                return coroutine_suspended;
            }
            dv5Var2 = dv5Var;
            this.b = null;
            this.a = 2;
            if (dv5Var2.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object invokeSuspend$$forInline(Object obj) {
            dv5 dv5Var = (dv5) this.b;
            Object objInvoke = this.d.invoke((Object[]) this.c, this);
            wp7.mark(0);
            dv5Var.emit(objInvoke, this);
            wp7.mark(1);
            return u1h.a;
        }
    }

    public static final class v implements dm6 {
        public static final v a = new v();

        @Override // defpackage.dm6
        public final Void invoke() {
            return null;
        }
    }

    @dza
    public static final <T1, T2, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return mv5.flowCombine(iu5Var, iu5Var2, an6Var);
    }

    @dza
    public static final <T1, T2, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @lf1 @dza en6<? super dv5<? super R>, ? super T1, ? super T2, ? super uy2<? super u1h>, ? extends Object> en6Var) {
        return mv5.flow(new m(new iu5[]{iu5Var, iu5Var2}, null, en6Var));
    }

    private static final /* synthetic */ <T, R> iu5<R> combineTransformUnsafe$FlowKt__ZipKt(iu5<? extends T>[] iu5VarArr, @lf1 an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var) {
        t08.needClassReification();
        return mv5.flow(new s(iu5VarArr, an6Var, null));
    }

    private static final /* synthetic */ <T, R> iu5<R> combineUnsafe$FlowKt__ZipKt(iu5<? extends T>[] iu5VarArr, wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var) {
        t08.needClassReification();
        return new t(iu5VarArr, wm6Var);
    }

    @fb8(name = "flowCombine")
    @dza
    public static final <T1, T2, R> iu5<R> flowCombine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return new d(iu5Var, iu5Var2, an6Var);
    }

    @fb8(name = "flowCombineTransform")
    @dza
    public static final <T1, T2, R> iu5<R> flowCombineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @lf1 @dza en6<? super dv5<? super R>, ? super T1, ? super T2, ? super uy2<? super u1h>, ? extends Object> en6Var) {
        return mv5.flow(new l(new iu5[]{iu5Var, iu5Var2}, null, en6Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> dm6<T[]> nullArrayFactory$FlowKt__ZipKt() {
        return v.a;
    }

    @dza
    public static final <T1, T2, R> iu5<R> zip(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return jb2.zipImpl(iu5Var, iu5Var2, an6Var);
    }

    @dza
    public static final <T1, T2, T3, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @lf1 @dza en6<? super T1, ? super T2, ? super T3, ? super uy2<? super R>, ? extends Object> en6Var) {
        return new a(new iu5[]{iu5Var, iu5Var2, iu5Var3}, en6Var);
    }

    @dza
    public static final <T1, T2, T3, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @lf1 @dza hn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super uy2<? super u1h>, ? extends Object> hn6Var) {
        return mv5.flow(new n(new iu5[]{iu5Var, iu5Var2, iu5Var3}, null, hn6Var));
    }

    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza hn6<? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super R>, ? extends Object> hn6Var) {
        return new b(new iu5[]{iu5Var, iu5Var2, iu5Var3, iu5Var4}, hn6Var);
    }

    @dza
    public static final <T1, T2, T3, T4, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @lf1 @dza kn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super uy2<? super u1h>, ? extends Object> kn6Var) {
        return mv5.flow(new o(new iu5[]{iu5Var, iu5Var2, iu5Var3, iu5Var4}, null, kn6Var));
    }

    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combine(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @dza kn6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super R>, ? extends Object> kn6Var) {
        return new c(new iu5[]{iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5}, kn6Var);
    }

    @dza
    public static final <T1, T2, T3, T4, T5, R> iu5<R> combineTransform(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza iu5<? extends T3> iu5Var3, @dza iu5<? extends T4> iu5Var4, @dza iu5<? extends T5> iu5Var5, @lf1 @dza nn6<? super dv5<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super uy2<? super u1h>, ? extends Object> nn6Var) {
        return mv5.flow(new p(new iu5[]{iu5Var, iu5Var2, iu5Var3, iu5Var4, iu5Var5}, null, nn6Var));
    }

    public static final /* synthetic */ <T, R> iu5<R> combine(Iterable<? extends iu5<? extends T>> iterable, wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var) {
        iu5[] iu5VarArr = (iu5[]) d92.toList(iterable).toArray(new iu5[0]);
        t08.needClassReification();
        return new f(iu5VarArr, wm6Var);
    }

    public static final /* synthetic */ <T, R> iu5<R> combineTransform(iu5<? extends T>[] iu5VarArr, @lf1 an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var) {
        t08.needClassReification();
        return mv5.flow(new q(iu5VarArr, an6Var, null));
    }

    public static final /* synthetic */ <T, R> iu5<R> combineTransform(Iterable<? extends iu5<? extends T>> iterable, @lf1 an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var) {
        iu5[] iu5VarArr = (iu5[]) d92.toList(iterable).toArray(new iu5[0]);
        t08.needClassReification();
        return mv5.flow(new r(iu5VarArr, an6Var, null));
    }

    public static final /* synthetic */ <T, R> iu5<R> combine(iu5<? extends T>[] iu5VarArr, wm6<? super T[], ? super uy2<? super R>, ? extends Object> wm6Var) {
        t08.needClassReification();
        return new e(iu5VarArr, wm6Var);
    }
}
