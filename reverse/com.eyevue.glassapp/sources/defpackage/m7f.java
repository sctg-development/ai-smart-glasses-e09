package defpackage;

import androidx.mediarouter.media.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,183:1\n1223#2,6:184\n296#3,2:190\n267#3,4:192\n237#3,7:196\n248#3,3:204\n251#3,2:208\n272#3:210\n298#3,2:211\n273#3:213\n254#3,6:214\n274#3:220\n300#3:221\n1810#4:203\n1672#4:207\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n*L\n64#1:184,6\n182#1:190,2\n182#1:192,4\n182#1:196,7\n182#1:204,3\n182#1:208,2\n182#1:210\n182#1:211,2\n182#1:213\n182#1:214,6\n182#1:220\n182#1:221\n182#1:203\n182#1:207\n*E\n"})
public final /* synthetic */ class m7f {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", i = {}, l = {66, 67}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<R> extends yrf implements wm6<vvc<R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ y03 c;
        public final /* synthetic */ iu5<T> d;

        /* JADX INFO: renamed from: m7f$a$a, reason: collision with other inner class name */
        public static final class C0537a<T> implements dv5 {
            public final /* synthetic */ vvc<R> a;

            public C0537a(vvc<R> vvcVar) {
                this.a = vvcVar;
            }

            @Override // defpackage.dv5
            @k1b
            public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                this.a.setValue(t);
                return u1h.a;
            }
        }

        @si3(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ iu5<T> b;
            public final /* synthetic */ vvc<R> c;

            /* JADX INFO: renamed from: m7f$a$b$a, reason: collision with other inner class name */
            public static final class C0538a<T> implements dv5 {
                public final /* synthetic */ vvc<R> a;

                public C0538a(vvc<R> vvcVar) {
                    this.a = vvcVar;
                }

                @Override // defpackage.dv5
                @k1b
                public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                    this.a.setValue(t);
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(iu5<? extends T> iu5Var, vvc<R> vvcVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = iu5Var;
                this.c = vvcVar;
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

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to m7f$a$b for r4v1 'this'  uy2
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r5)
                    goto L2c
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    defpackage.opd.throwOnFailure(r5)
                    iu5<T> r5 = r4.b
                    m7f$a$b$a r1 = new m7f$a$b$a
                    vvc<R> r3 = r4.c
                    r1.<init>(r3)
                    r4.a = r2
                    java.lang.Object r5 = r5.collect(r1, r4)
                    if (r5 != r0) goto L2c
                    return r0
                L2c:
                    u1h r5 = defpackage.u1h.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: m7f.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(y03 y03Var, iu5<? extends T> iu5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = y03Var;
            this.d = iu5Var;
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
        public final Object invoke(@dza vvc<R> vvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(vvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to m7f$a<R> for r6v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                defpackage.opd.throwOnFailure(r7)
                goto L4f
            L1b:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.b
                vvc r7 = (defpackage.vvc) r7
                y03 r1 = r6.c
                tr4 r4 = defpackage.tr4.a
                boolean r1 = defpackage.t08.areEqual(r1, r4)
                if (r1 == 0) goto L3c
                iu5<T> r1 = r6.d
                m7f$a$a r2 = new m7f$a$a
                r2.<init>(r7)
                r6.a = r3
                java.lang.Object r7 = r1.collect(r2, r6)
                if (r7 != r0) goto L4f
                return r0
            L3c:
                y03 r1 = r6.c
                m7f$a$b r3 = new m7f$a$b
                iu5<T> r4 = r6.d
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.a = r2
                java.lang.Object r7 = defpackage.mf1.withContext(r1, r3, r6)
                if (r7 != r0) goto L4f
                return r0
            L4f:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: m7f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,183:1\n138#2,5:184\n138#2,5:189\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1\n*L\n141#1:184,5\n164#1:189,5\n*E\n"})
    @si3(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {146, 150, ftg.N}, m = "invokeSuspend", n = {"$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "found", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    public static final class b<T> extends yrf implements wm6<dv5<? super T>, uy2<? super u1h>, Object> {
        public /* synthetic */ Object C;
        public final /* synthetic */ dm6<T> F;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public int f;
        public int m;

        @p9f({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1\n+ 2 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n*L\n1#1,183:1\n52#2:184\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1\n*L\n118#1:184\n*E\n"})
        public static final class a extends ah8 implements gm6<Object, u1h> {
            public final /* synthetic */ eqa<Object> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(eqa<Object> eqaVar) {
                super(1);
                this.a = eqaVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
                invoke2(obj);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza Object obj) {
                if (obj instanceof rff) {
                    h9d.a aVar = h9d.b;
                    ((rff) obj).m4131recordReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(4));
                }
                this.a.add(obj);
            }
        }

        /* JADX INFO: renamed from: m7f$b$b, reason: collision with other inner class name */
        @p9f({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1\n+ 2 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n58#2,2:184\n61#2:219\n62#2:223\n296#3,2:186\n267#3,4:188\n237#3,7:192\n248#3,3:200\n251#3,2:204\n272#3:206\n298#3:207\n299#3:209\n273#3:210\n254#3,6:211\n274#3:217\n300#3:218\n1810#4:199\n1672#4:203\n52#5:208\n1747#6,3:220\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1\n*L\n129#1:184,2\n129#1:219\n129#1:223\n129#1:186,2\n129#1:188,4\n129#1:192,7\n129#1:200,3\n129#1:204,2\n129#1:206\n129#1:207\n129#1:209\n129#1:210\n129#1:211,6\n129#1:217\n129#1:218\n129#1:199\n129#1:203\n130#1:208\n129#1:220,3\n*E\n"})
        public static final class C0539b extends ah8 implements wm6<Set<? extends Object>, j6f, u1h> {
            public final /* synthetic */ zr1<Set<Object>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0539b(zr1<Set<Object>> zr1Var) {
                super(2);
                this.a = zr1Var;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(Set<? extends Object> set, j6f j6fVar) {
                invoke2(set, j6fVar);
                return u1h.a;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x005e A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:21:0x0060 A[LOOP:0: B:7:0x0019->B:21:0x0060, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:41:0x0063 A[SYNTHETIC] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza Set<? extends Object> set, @dza j6f j6fVar) {
                T next;
                if (!(set instanceof q5e)) {
                    Set<? extends Object> set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator<T> it = set2.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                                if (!(next instanceof rff)) {
                                    break;
                                } else {
                                    h9d.a aVar = h9d.b;
                                }
                            }
                        } while (!((rff) next).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(4)));
                        this.a.mo1088trySendJP2dKIU(set);
                    }
                }
                o5e<T> set$runtime_release = ((q5e) set).getSet$runtime_release();
                Object[] objArr = set$runtime_release.b;
                long[] jArr = set$runtime_release.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    loop0: while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    Object obj = objArr[(i << 3) + i3];
                                    if (!(obj instanceof rff)) {
                                        break loop0;
                                    }
                                    h9d.a aVar2 = h9d.b;
                                    if (((rff) obj).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(4))) {
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                    this.a.mo1088trySendJP2dKIU(set);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(dm6<? extends T> dm6Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.F = dm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.F, uy2Var);
            bVar.C = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza dv5<? super T> dv5Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e1 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:32:0x00dd, B:34:0x00e1, B:39:0x00eb, B:42:0x00f9, B:46:0x010f, B:48:0x0118, B:56:0x0134, B:57:0x0137, B:15:0x0050, B:43:0x0104, B:45:0x010c, B:54:0x0130, B:55:0x0133), top: B:71:0x0050, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f9 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:32:0x00dd, B:34:0x00e1, B:39:0x00eb, B:42:0x00f9, B:46:0x010f, B:48:0x0118, B:56:0x0134, B:57:0x0137, B:15:0x0050, B:43:0x0104, B:45:0x010c, B:54:0x0130, B:55:0x0133), top: B:71:0x0050, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0118 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:32:0x00dd, B:34:0x00e1, B:39:0x00eb, B:42:0x00f9, B:46:0x010f, B:48:0x0118, B:56:0x0134, B:57:0x0137, B:15:0x0050, B:43:0x0104, B:45:0x010c, B:54:0x0130, B:55:0x0133), top: B:71:0x0050, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x012c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x0139  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:42:0x00f9, B:58:0x0138], limit reached: 76 */
        /* JADX WARN: Type inference failed for: r10v1, types: [dv5, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v1, types: [dv5, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 334
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: m7f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @dza
    @rk2
    public static final <T> bff<T> collectAsState(@dza eff<? extends T> effVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1439883919, i, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:47)");
        }
        bff<T> bffVarCollectAsState = j7f.collectAsState(effVar, effVar.getValue(), y03Var2, jm2Var, (i & 14) | ((i << 3) & j.b), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarCollectAsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean intersects$SnapshotStateKt__SnapshotFlowKt(eqa<Object> eqaVar, Set<? extends Object> set) {
        Object[] objArr = eqaVar.b;
        long[] jArr = eqaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && set.contains(objArr[(i << 3) + i3])) {
                        return true;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return false;
                }
            }
            if (i == length) {
                return false;
            }
            i++;
        }
    }

    @dza
    public static final <T> iu5<T> snapshotFlow(@dza dm6<? extends T> dm6Var) {
        return mv5.flow(new b(dm6Var, null));
    }

    @dza
    @rk2
    public static final <T extends R, R> bff<R> collectAsState(@dza iu5<? extends T> iu5Var, R r, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-606625098, i, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:63)");
        }
        boolean zChangedInstance = jm2Var.changedInstance(y03Var2) | jm2Var.changedInstance(iu5Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(y03Var2, iu5Var, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        bff<R> bffVarProduceState = j7f.produceState(r, iu5Var, y03Var2, (wm6) objRememberedValue, jm2Var, ((i >> 3) & 14) | ((i << 3) & 112) | (i & j.b));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarProduceState;
    }
}
